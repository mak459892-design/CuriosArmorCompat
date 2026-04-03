package com.example.curiosarmor;

import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ItemStack;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurio;

import java.util.UUID;
import com.google.common.collect.Multimap;

public class ArmorCurio implements ICurio {
    private final ItemStack stack;

    public ArmorCurio(ItemStack stack) {
        this.stack = stack;
    }

    @Override
    public ItemStack getStack() {
        return stack;
    }

    @Override
    public Multimap<Attribute, AttributeModifier> getAttributeModifiers(SlotContext slotContext, UUID uuid) {
        if (stack.getItem() instanceof ArmorItem armorItem) {
            return armorItem.getDefaultAttributeModifiers(armorItem.getEquipmentSlot());
        }
        return ICurio.super.getAttributeModifiers(slotContext, uuid);
    }

    @Override
    public boolean canEquip(SlotContext slotContext) {
        if (stack.getItem() instanceof ArmorItem armorItem) {
            String identifier = slotContext.identifier();
            return switch (armorItem.getType()) {
                case HELMET -> identifier.equals("head");
                case CHESTPLATE -> identifier.equals("body");
                case LEGGINGS -> identifier.equals("legs");
                case BOOTS -> identifier.equals("feet");
            };
        }
        return false;
    }

    @Override
    public boolean canRender(String identifier, net.minecraft.world.entity.LivingEntity livingEntity, SlotContext slotContext) {
        // Curios API 5.x では、ICurio 自体にレンダリングのデフォルト実装がある場合があるが、
        // 基本的に防具のレンダリングは別途 ICurioRenderer を登録するのが標準的。
        // ここでは属性適用を優先し、レンダリングはCuriosの標準機能に任せるか、
        // 必要に応じて ICurioRenderer を実装する。
        return true;
    }
}
