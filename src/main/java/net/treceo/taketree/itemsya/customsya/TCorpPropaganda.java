package net.treceo.taketree.itemsya.customsya;

import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.LodestoneTracker;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.Nullable;

public class TCorpPropaganda extends Item {
    private float curentSpeedMod = 1.0f;
    private int timeRemaining = 0;
    // The name of the modifier. This is later used to query the modifier from the attribute map
// and as such must be (semantically) unique.
    Identifier id = Identifier.fromNamespaceAndPath("taketree", "tcorp_propaganda_speedmod");
    // The modifier itself.
    AttributeModifier modifier = new AttributeModifier(
            // The name we defined earlier.
            id,
            // The amount by which we modify the attribute value.
            curentSpeedMod,
            // The operation used to apply the modifier. Possible values are:
            // - AttributeModifier.Operation.ADD_VALUE: Adds the value to the total attribute value.
            // - AttributeModifier.Operation.ADD_MULTIPLIED_BASE: Multiplies the value with the attribute base value
            //   and adds it to the total attribute value.
            // - AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL: Multiplies the value with the total attribute value,
            //   i.e. the attribute base value with all previous modifications already performed,
            //   and adds it to the total attribute value.
            AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
    );



    public TCorpPropaganda(Properties properties){
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if(!level.isClientSide()) {
            boolean altFunc = player.isCrouching();
            if (altFunc) {
                if(curentSpeedMod>0) {
                    player.sendOverlayMessage(Component.literal("Current speed modifier: +" + String.format("%.2f", (curentSpeedMod * 100)) + "%"));
                }
                else{
                    player.sendOverlayMessage(Component.literal("Current speed modifier: " + String.format("%.2f", (curentSpeedMod * 100)) + "%"));
                }
                return (InteractionResult.SUCCESS);
            } else {
                player.sendOverlayMessage(Component.literal("Time Left until next modifier: " + timeRemaining));
                return (InteractionResult.SUCCESS);
            }
        }
        else{
            return (InteractionResult.FAIL);
        }
    }

    @Override
    public void inventoryTick(ItemStack itemStack, ServerLevel level, Entity owner, @Nullable EquipmentSlot slot) {
        if(!level.isClientSide()){
            timeRemaining -= 1;
            if(timeRemaining <=0){
                //formula is a number within the range, plus the minimum
                timeRemaining = (3*20) + (int)(Math.random() * (((20*7) - (3*20)) + 1));
                curentSpeedMod = (float) ((-0.7) + (Math.random() * (0.5 + 0.7)));
                //updating modifier to account for the change in the modifier value
                modifier = new AttributeModifier(id,curentSpeedMod, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
            }
            if(owner instanceof LivingEntity livingEntity){
                AttributeMap attributes = ((LivingEntity) owner).getAttributes();
                attributes.getInstance(Attributes.ATTACK_SPEED).addOrUpdateTransientModifier(modifier);
                attributes.getInstance(Attributes.BLOCK_BREAK_SPEED).addOrUpdateTransientModifier(modifier);
                attributes.getInstance(Attributes.BURNING_TIME).addOrUpdateTransientModifier(modifier);
                attributes.getInstance(Attributes.FALL_DAMAGE_MULTIPLIER).addOrUpdateTransientModifier(modifier);
                attributes.getInstance(Attributes.GRAVITY).addOrUpdateTransientModifier(modifier);
                attributes.getInstance(Attributes.JUMP_STRENGTH).addOrUpdateTransientModifier(modifier);
                attributes.getInstance(Attributes.MINING_EFFICIENCY).addOrUpdateTransientModifier(modifier);
                attributes.getInstance(Attributes.MOVEMENT_SPEED).addOrUpdateTransientModifier(modifier);
                attributes.getInstance(Attributes.SUBMERGED_MINING_SPEED).addOrUpdateTransientModifier(modifier);
            }
        }
        else{super.inventoryTick(itemStack, level, owner, slot);}
    }
    //aka while dropped
    @Override
    public boolean onEntityItemUpdate(ItemStack stack, ItemEntity entity) {
        Level level = entity.level();
        if (!level.isClientSide()) {
            timeRemaining -= 1;
            if(timeRemaining <=0){
                //formula is a number within the range, plus the minimum
                timeRemaining = (3*20) + (int)(Math.random() * (((20*7) - (3*20)) + 1));
                curentSpeedMod = (float) ((-0.7) + (Math.random() * (0.5 + 0.7)));
                //updating modifier to account for the change in the modifier value
                modifier = new AttributeModifier(id,curentSpeedMod, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
            }
        }

        // Return false to let vanilla ItemEntity ticking logic run normally.
        // Return true if you want to completely override and bypass vanilla movement/despawn code.
        return false;
    }

}
