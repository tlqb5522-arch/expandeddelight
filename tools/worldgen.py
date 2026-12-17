# Sinh worldgen 26.3 cho Expanded Delight (chạy từ gốc repo)
import json, os, shutil
W = 'src/main/resources/data/expandeddelight/worldgen/'
shutil.rmtree(W + 'configured_feature', ignore_errors=True)
os.makedirs(W + 'feature', exist_ok=True)
def w(p, d):
    with open(W + p, 'w') as f: json.dump(d, f, indent=2)
tri = lambda n: {"type": "minecraft:trapezoid", "max": n, "min": -n, "plateau": 0}
def spread(xz, y=3): return {"type": "minecraft:offset", "x": tri(xz), "y": tri(y), "z": tri(xz)}
def pl(state, xz, ground):
    return {"feature": {"type": "minecraft:simple_block", "to_place": {"id": state}},
            "placement": [spread(xz), {"type": "minecraft:block_predicate_filter", "predicate": {"type": "minecraft:all_of", "predicates": [
                {"type": "minecraft:matching_blocks", "blocks": "minecraft:air"},
                {"type": "minecraft:matching_block_tag", "tag": ground, "offset": [0, -1, 0]}]}}]}
surface = lambda chance: [{"type": "minecraft:rarity_filter", "chance": chance}, {"type": "minecraft:in_square"},
                          {"type": "minecraft:count", "count": 64}, {"type": "minecraft:heightmap", "heightmap": "MOTION_BLOCKING"},
                          {"type": "minecraft:biome"}]
WILD = {'asparagus': ('minecraft:short_grass', 'minecraft:substrate_overworld'),
        'peanuts': ('minecraft:short_grass', 'minecraft:substrate_overworld'),
        'sweet_potato': ('minecraft:short_grass', 'minecraft:substrate_overworld'),
        'chili_pepper': ('minecraft:dead_bush', 'minecraft:sand')}
for crop, (sec, ground) in WILD.items():
    w(f'feature/wild_{crop}.json', {"type": "farmersdelight:in_order", "features": [
        pl(f'expandeddelight:wild_{crop}', 4, ground), pl(sec, 6, ground)]})
    w(f'placed_feature/patch_wild_{crop}.json', {"feature": f"expandeddelight:wild_{crop}", "placement": surface(10)})
# Việt quất mọc trên mặt nước như lá súng
w('feature/cranberries.json', {"type": "minecraft:simple_block", "to_place": {"id": "expandeddelight:cranberry_plant"}})
w('placed_feature/patch_cranberries.json', {"feature": "expandeddelight:cranberries", "placement": [
    {"type": "minecraft:rarity_filter", "chance": 10}, {"type": "minecraft:in_square"},
    {"type": "minecraft:heightmap", "heightmap": "WORLD_SURFACE_WG"}, {"type": "minecraft:biome"},
    {"type": "minecraft:count", "count": 64}, spread(6),
    {"type": "minecraft:block_predicate_filter", "predicate": {"type": "minecraft:matching_block_tag", "tag": "minecraft:air"}}]})
# Cây quế: thân thẳng 5-8, tán blob
w('feature/cinnamon_tree.json', {"type": "minecraft:tree", "below_trunk_provider": "minecraft:soil_beneath_tree", "decorators": [],
    "foliage_placer": {"type": "minecraft:blob_foliage_placer", "height": 3, "offset": 0, "radius": 2},
    "foliage_provider": {"id": "expandeddelight:cinnamon_leaves", "properties": {"distance": "7", "persistent": "false", "waterlogged": "false"}},
    "ignore_vines": True, "minimum_size": {"type": "minecraft:two_layers_feature_size", "limit": 1, "lower_size": 0, "upper_size": 2},
    "trunk_placer": {"type": "minecraft:straight_trunk_placer", "base_height": 5, "height_rand_a": 3, "height_rand_b": 0},
    "trunk_provider": {"id": "expandeddelight:cinnamon_log", "properties": {"axis": "y"}}})
w('placed_feature/cinnamon_tree.json', {"feature": "expandeddelight:cinnamon_tree", "placement": [
    {"type": "minecraft:count", "count": {"type": "minecraft:weighted_list", "distribution": [{"data": 0, "weight": 4}, {"data": 1, "weight": 1}]}},
    {"type": "minecraft:in_square"}, {"type": "minecraft:surface_water_depth_filter", "max_water_depth": 0},
    {"type": "minecraft:heightmap", "heightmap": "OCEAN_FLOOR"},
    {"type": "minecraft:block_predicate_filter", "predicate": {"type": "minecraft:would_survive", "state": "expandeddelight:cinnamon_sapling"}},
    {"type": "minecraft:biome"}]})
w('feature/salt_ore.json', {"type": "minecraft:ore", "discard_chance_on_air_exposure": 0.0, "size": 9, "targets": [
    {"state": "expandeddelight:salt_ore", "target": {"predicate_type": "minecraft:tag_match", "tag": "minecraft:stone_ore_replaceables"}},
    {"state": "expandeddelight:deepslate_salt_ore", "target": {"predicate_type": "minecraft:tag_match", "tag": "minecraft:deepslate_ore_replaceables"}}]})
w('placed_feature/salt_ore.json', {"feature": "expandeddelight:salt_ore", "placement": [
    {"type": "minecraft:count", "count": 6}, {"type": "minecraft:in_square"},
    {"type": "minecraft:height_range", "height": {"type": "minecraft:uniform", "max_inclusive": {"absolute": 60}, "min_inclusive": {"absolute": -20}}},
    {"type": "minecraft:biome"}]})
