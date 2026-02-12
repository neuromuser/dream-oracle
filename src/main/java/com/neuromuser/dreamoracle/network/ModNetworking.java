package com.neuromuser.dreamoracle.network;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.util.Identifier;

public class ModNetworking {
    public static final Identifier DREAM_SYNC_ID = new Identifier("bedsnerf", "dream_sync");

    public static void write(PacketByteBuf buf, boolean dreaming, boolean nightmare, int sleepTicks, boolean findingChest) {
        buf.writeBoolean(dreaming);
        buf.writeBoolean(nightmare);
        buf.writeInt(sleepTicks);
        buf.writeBoolean(findingChest);
    }
}