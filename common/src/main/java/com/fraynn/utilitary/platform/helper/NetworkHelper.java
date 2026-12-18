package com.fraynn.utilitary.platform.helper;

import com.fraynn.utilitary.platform.services.INetworkHelper;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;

import java.util.List;

public interface NetworkHelper {
    static void sendClientboundPacket(ServerPlayer player, CustomPacketPayload payload) {
        INetworkHelper.INSTANCE.sendClientboundPacket(player, payload);
    }

    static void sendClientboundPacket(ServerPlayer player, CustomPacketPayload... payloads) {
        for (CustomPacketPayload payload : payloads) {
            sendClientboundPacket(player, payload);
        }
    }

    static void sendClientboundPacket(CustomPacketPayload payload, ServerPlayer... players) {
        for (ServerPlayer player : players) {
            sendClientboundPacket(player, payload);
        }
    }

    static void sendClientboundPacket(CustomPacketPayload payload, List<ServerPlayer> players) {
        for (ServerPlayer player : players) {
            sendClientboundPacket(player, payload);
        }
    }
}
