advancement revoke @s only lootbags_overdrive:scavenger_kill
execute if entity @s[tag=lootbags_overdrive_quartermaster] run loot give @s loot lootbags_overdrive:quartermaster
execute if entity @s[tag=lootbags_overdrive_scavenger,tag=!lootbags_overdrive_quartermaster] run loot give @s loot lootbags_overdrive:scavenger
