//? if armor_policy_networking {
/*package de.zannagh.armorhider.net;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

public record ForcedArmorPolicyPayload() implements CustomPacketPayload {
    public static final Type<ForcedArmorPolicyPayload> TYPE = new Type<>(
            Identifier.fromNamespaceAndPath("armor-hider", "force_hide_armor_v1"));
    public static final ForcedArmorPolicyPayload INSTANCE = new ForcedArmorPolicyPayload();
    public static final StreamCodec<ByteBuf, ForcedArmorPolicyPayload> CODEC = StreamCodec.unit(INSTANCE);

    @Override
    public Type<ForcedArmorPolicyPayload> type() {
        return TYPE;
    }
}
*///?}
