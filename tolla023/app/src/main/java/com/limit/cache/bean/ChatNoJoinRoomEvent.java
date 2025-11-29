package com.limit.cache.bean;

/* loaded from: classes.dex */
public final class ChatNoJoinRoomEvent {
    private final int roomID;

    public ChatNoJoinRoomEvent(int i) {
        this.roomID = i;
    }

    public static /* synthetic */ ChatNoJoinRoomEvent copy$default(ChatNoJoinRoomEvent chatNoJoinRoomEvent, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = chatNoJoinRoomEvent.roomID;
        }
        return chatNoJoinRoomEvent.copy(i);
    }

    public final int component1() {
        return this.roomID;
    }

    public final ChatNoJoinRoomEvent copy(int i) {
        return new ChatNoJoinRoomEvent(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ChatNoJoinRoomEvent) && this.roomID == ((ChatNoJoinRoomEvent) obj).roomID;
    }

    public final int getRoomID() {
        return this.roomID;
    }

    public int hashCode() {
        return this.roomID;
    }

    public String toString() {
        return "ChatNoJoinRoomEvent(roomID=" + this.roomID + ')';
    }
}
