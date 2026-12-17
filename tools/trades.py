# Giao dịch dân làng dạng data (26.3)
import json, os
R = 'src/main/resources/data/'
def w(p, d):
    os.makedirs(os.path.dirname(R + p), exist_ok=True)
    json.dump(d, open(R + p, 'w'), indent=2)
tags = {}
def sell(lvl, item, count, xp):
    tid = f'farmer/{lvl}/{item}_emerald'
    w(f'expandeddelight/villager_trade/{tid}.json', {"gives": {"id": "minecraft:emerald"}, "max_uses": 16, "reputation_discount": 0.05,
                                                     "wants": {"count": count, "id": f"expandeddelight:{item}"}, "xp": xp})
    tags.setdefault(f'farmer/level_{lvl}', []).append(f'expandeddelight:{tid}')
def wander(item):
    tid = f'wandering_trader/{item}_emerald'
    w(f'expandeddelight/villager_trade/{tid}.json', {"gives": {"id": f"expandeddelight:{item}"}, "max_uses": 1, "reputation_discount": 0.05,
                                                     "wants": {"id": "minecraft:emerald"}, "xp": 12})
    tags.setdefault('wandering_trader/common', []).append(f'expandeddelight:{tid}')
sell(1, 'asparagus', 27, 2); sell(1, 'chili_pepper', 24, 2)
sell(2, 'sweet_potato', 22, 5); sell(2, 'peanut', 30, 5)
for i in ['asparagus_seeds', 'chili_pepper_seeds', 'sweet_potato', 'peanut']: wander(i)
for t, v in tags.items():
    w(f'minecraft/tags/villager_trade/{t}.json', {"values": [{"id": x, "required": False} for x in v]})
