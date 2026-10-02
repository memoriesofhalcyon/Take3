package net.treceo.taketree.myEffectsya;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.treceo.taketree.TakeTree;

public class ModEffectsya {
    public static final DeferredRegister<MobEffect> MOB_EFFECTS =
            DeferredRegister.create(BuiltInRegistries.MOB_EFFECT, TakeTree.MODID);
    public static final Holder<MobEffect> PROPAGANDA_SPEED_MOD_EFFECT = MOB_EFFECTS.register("propaganda_speed_mod",
            () -> new PropagandaSpeedModEffect(MobEffectCategory.NEUTRAL, 0xB4684D));
    public static void register(IEventBus eventBus){MOB_EFFECTS.register(eventBus);}
}