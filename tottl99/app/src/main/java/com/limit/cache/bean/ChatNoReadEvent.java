package com.limit.cache.bean;

/* loaded from: classes.dex */
public final class ChatNoReadEvent {
    private final int noRead;

    public ChatNoReadEvent(int i) {
        this.noRead = i;
    }

    public static /* synthetic */ ChatNoReadEvent copy$default(ChatNoReadEvent chatNoReadEvent, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = chatNoReadEvent.noRead;
        }
        return chatNoReadEvent.copy(i);
    }

    public final int component1() {
        return this.noRead;
    }

    public final ChatNoReadEvent copy(int i) {
        return new ChatNoReadEvent(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ChatNoReadEvent) && this.noRead == ((ChatNoReadEvent) obj).noRead;
    }

    public final int getNoRead() {
        return this.noRead;
    }

    public int hashCode() {
        return this.noRead;
    }

    public String toString() {
        return "ChatNoReadEvent(noRead=" + this.noRead + ')';
    }
}
