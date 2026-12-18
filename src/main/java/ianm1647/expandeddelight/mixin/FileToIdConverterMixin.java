package ianm1647.expandeddelight.mixin;

import java.util.LinkedHashMap;
import java.util.Map;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.FileToIdConverter;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Crate Delight và More Delight (bản 26.3) có sẵn dữ liệu tương thích Expanded Delight
 * (bật khi có mod "expandeddelight") nhưng lại tham chiếu tới vật phẩm mà chính chúng
 * không đăng ký, khiến việc nạp dữ liệu thất bại. Lọc bỏ đúng các tệp đó khi vật phẩm
 * đích không tồn tại; nếu sau này các mod kia đăng ký lại vật phẩm thì tệp được giữ nguyên.
 */
@Mixin(FileToIdConverter.class)
public abstract class FileToIdConverterMixin {
    @Inject(method = "listMatchingResources", at = @At("RETURN"), cancellable = true)
    private void expandeddelight$dropBrokenCompat(ResourceManager manager, CallbackInfoReturnable<Map<Identifier, Resource>> cir) {
        Map<Identifier, Resource> map = cir.getReturnValue();
        Map<Identifier, Resource> out = null;
        for (Map.Entry<Identifier, Resource> e : map.entrySet()) {
            if (isBroken(e.getKey(), e.getValue())) {
                if (out == null) out = new LinkedHashMap<>(map);
                out.remove(e.getKey());
            }
        }
        if (out != null) cir.setReturnValue(out);
    }

    private static boolean isBroken(Identifier file, Resource res) {
        String ns = file.getNamespace(), path = file.getPath();
        // cratedelight:loot_table/blocks/<tên>.json -> cần vật phẩm cratedelight:<tên>
        if (ns.equals("cratedelight") && path.startsWith("loot_table/blocks/") && path.endsWith(".json")) {
            String name = path.substring("loot_table/blocks/".length(), path.length() - 5);
            return !BuiltInRegistries.ITEM.containsKey(Identifier.fromNamespaceAndPath("cratedelight", name));
        }
        // Công thức bánh mì kẹp của More Delight đặt trong không gian tên expandeddelight
        if (ns.equals("expandeddelight") && path.startsWith("recipe/minecraft/") && "moredelight".equals(res.sourcePackId())) {
            return !BuiltInRegistries.ITEM.containsKey(Identifier.fromNamespaceAndPath("moredelight", "toast_with_cheese"));
        }
        return false;
    }
}
