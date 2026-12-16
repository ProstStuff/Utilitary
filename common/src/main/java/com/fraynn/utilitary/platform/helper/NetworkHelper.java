package com.fraynn.utilitary.platform.helper;

import com.fraynn.utilitary.platform.services.INetworkHelper;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;

public interface NetworkHelper {
    static void sendClientBoundPacket(ServerPlayer player, CustomPacketPayload payload) {
        INetworkHelper.INSTANCE.sendClientBoundPacket(player, payload);
    }

    static void sendClientBoundPacket(ServerPlayer player, CustomPacketPayload... payloads) {
        for (CustomPacketPayload payload : payloads) {
            sendClientBoundPacket(player, payload);
        }
    }

    static void sendClientBoundPacket(CustomPacketPayload payload, ServerPlayer... players) {
        for (ServerPlayer player : players) {
            sendClientBoundPacket(player, payload);
        }
    }
}
