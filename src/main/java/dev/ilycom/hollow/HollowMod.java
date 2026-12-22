package dev.ilycom.hollow;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;

public class HollowMod implements ModInitializer {
    public static final String MOD_ID = "the_hollow";
    public static final EntityType<HollowEntity> HOLLOW = Registry.register(
        Registries.ENTITY_TYPE,
        Identifier.of(MOD_ID, "hollow"),
        EntityType.Builder.create(HollowEntity::new, SpawnGroup.MONSTER)
            .dimensions(0.72f, 2.35f).maxTrackingRange(64).build()
    );

    @Override public void onInitialize() {
        ServerTickEvents.END_WORLD_TICK.register(world -> {
            for (ServerPlayerEntity player : world.getPlayers()) {
                BlockPos p = player.getBlockPos();
                if (world.getTime() % 2400 == 0 && world.random.nextFloat() < 0.18f) {
                    player.sendMessage(Text.literal("§8[?] §7Ты слышишь тихий шорох где-то рядом..."), true);
                }
                if (world.getTime() % 1200 == 0 && world.random.nextFloat() < 0.08f) {
                    player.sendMessage(Text.literal("§4ЗАДАНИЕ §7— Найди место, где тьма оставила след."), false);
                }
            }
        });
    }
}
