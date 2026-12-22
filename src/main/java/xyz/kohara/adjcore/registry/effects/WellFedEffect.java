package xyz.kohara.adjcore.registry.effects;

import dev.shadowsoffire.attributeslib.api.ALObjects;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import org.jetbrains.annotations.NotNull;
import xyz.kohara.adjcore.registry.ADJAttributes;

public class WellFedEffect extends MobEffect {

	private final double potencyMul;
	private final String uuid;

	public WellFedEffect(double potencyMul, String uuid) {
		super(MobEffectCategory.BENEFICIAL, 0xFFFFFF);
		this.potencyMul = potencyMul;
		this.uuid = uuid;
	}

	@Override
	public void addAttributeModifiers(@NotNull LivingEntity livingEntity, @NotNull AttributeMap attributeMap, int amplifier) {
		super.addAttributeModifiers(livingEntity, attributeMap, amplifier);

		this.addAttributeModifier(Attributes.ARMOR, this.uuid, 2.0D * potencyMul, AttributeModifier.Operation.ADDITION);
		this.addAttributeModifier(ADJAttributes.ALL_DAMAGE_DEALT.get(), this.uuid, 0.05D * potencyMul, AttributeModifier.Operation.MULTIPLY_BASE);
		this.addAttributeModifier(Attributes.MOVEMENT_SPEED, this.uuid, 0.06D * potencyMul, AttributeModifier.Operation.MULTIPLY_BASE);
		this.addAttributeModifier(Attributes.ATTACK_SPEED, this.uuid, 0.04D * potencyMul, AttributeModifier.Operation.MULTIPLY_BASE);
		this.addAttributeModifier(ADJAttributes.HEALTH_REGEN.get(), this.uuid, 0.5D * potencyMul, AttributeModifier.Operation.ADDITION);
		this.addAttributeModifier(ALObjects.Attributes.MINING_SPEED.get(), this.uuid, 0.05D * potencyMul, AttributeModifier.Operation.ADDITION);
	}
}
