package com.fraynn.utilitary.platform.services;

import com.fraynn.utilitary.platform.ServiceUtil;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;

public interface INetworkHelper {
    INetworkHelper INSTANCE = ServiceUtil.load(INetworkHelper.class);

    void sendClientBoundPacket(ServerPlayer player, CustomPacketPayload payload);
}
