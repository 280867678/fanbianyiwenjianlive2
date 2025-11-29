package com.limit.cache.bean;

import com.limit.cache.bean.chat.msg.ReceiptItemBean;
import java.util.List;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class ChatMessageListEvent {
    private final List<ReceiptItemBean> list;

    public ChatMessageListEvent(List<ReceiptItemBean> list) {
        C7603l.m1980e(list, "list");
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ChatMessageListEvent copy$default(ChatMessageListEvent chatMessageListEvent, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = chatMessageListEvent.list;
        }
        return chatMessageListEvent.copy(list);
    }

    public final List<ReceiptItemBean> component1() {
        return this.list;
    }

    public final ChatMessageListEvent copy(List<ReceiptItemBean> list) {
        C7603l.m1980e(list, "list");
        return new ChatMessageListEvent(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ChatMessageListEvent) && C7603l.m1984a(this.list, ((ChatMessageListEvent) obj).list);
    }

    public final List<ReceiptItemBean> getList() {
        return this.list;
    }

    public int hashCode() {
        return this.list.hashCode();
    }

    public String toString() {
        return "ChatMessageListEvent(list=" + this.list + ')';
    }
}
