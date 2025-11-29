package com.limit.cache.bean;

import com.limit.cache.bean.chat.msg.ReceiptUInfoBean;
import com.limit.cache.p343f.p344j.EnumC5596b;
import java.util.List;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class ChatUserEvent {
    private final ReceiptUInfoBean bean;
    private final List<ReceiptUInfoBean> list;
    private final int roomID;
    private final EnumC5596b type;

    /* JADX WARN: Multi-variable type inference failed */
    public ChatUserEvent(int i, EnumC5596b enumC5596b, ReceiptUInfoBean receiptUInfoBean, List<? extends ReceiptUInfoBean> list) {
        C7603l.m1980e(enumC5596b, "type");
        this.roomID = i;
        this.type = enumC5596b;
        this.bean = receiptUInfoBean;
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ChatUserEvent copy$default(ChatUserEvent chatUserEvent, int i, EnumC5596b enumC5596b, ReceiptUInfoBean receiptUInfoBean, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = chatUserEvent.roomID;
        }
        if ((i2 & 2) != 0) {
            enumC5596b = chatUserEvent.type;
        }
        if ((i2 & 4) != 0) {
            receiptUInfoBean = chatUserEvent.bean;
        }
        if ((i2 & 8) != 0) {
            list = chatUserEvent.list;
        }
        return chatUserEvent.copy(i, enumC5596b, receiptUInfoBean, list);
    }

    public final int component1() {
        return this.roomID;
    }

    public final EnumC5596b component2() {
        return this.type;
    }

    public final ReceiptUInfoBean component3() {
        return this.bean;
    }

    public final List<ReceiptUInfoBean> component4() {
        return this.list;
    }

    public final ChatUserEvent copy(int i, EnumC5596b enumC5596b, ReceiptUInfoBean receiptUInfoBean, List<? extends ReceiptUInfoBean> list) {
        C7603l.m1980e(enumC5596b, "type");
        return new ChatUserEvent(i, enumC5596b, receiptUInfoBean, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChatUserEvent)) {
            return false;
        }
        ChatUserEvent chatUserEvent = (ChatUserEvent) obj;
        return this.roomID == chatUserEvent.roomID && this.type == chatUserEvent.type && C7603l.m1984a(this.bean, chatUserEvent.bean) && C7603l.m1984a(this.list, chatUserEvent.list);
    }

    public final ReceiptUInfoBean getBean() {
        return this.bean;
    }

    public final List<ReceiptUInfoBean> getList() {
        return this.list;
    }

    public final int getRoomID() {
        return this.roomID;
    }

    public final EnumC5596b getType() {
        return this.type;
    }

    public int hashCode() {
        int hashCode = ((this.roomID * 31) + this.type.hashCode()) * 31;
        ReceiptUInfoBean receiptUInfoBean = this.bean;
        int i = 0;
        int hashCode2 = (hashCode + (receiptUInfoBean == null ? 0 : receiptUInfoBean.hashCode())) * 31;
        List<ReceiptUInfoBean> list = this.list;
        if (list != null) {
            i = list.hashCode();
        }
        return hashCode2 + i;
    }

    public String toString() {
        return "ChatUserEvent(roomID=" + this.roomID + ", type=" + this.type + ", bean=" + this.bean + ", list=" + this.list + ')';
    }
}
