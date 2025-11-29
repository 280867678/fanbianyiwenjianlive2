package com.limit.cache.bean;

import com.limit.cache.bean.chat.msg.ReceiptItemBean;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class ChatMessageEvent {
    private final ReceiptItemBean bean;

    public ChatMessageEvent(ReceiptItemBean receiptItemBean) {
        this.bean = receiptItemBean;
    }

    public static /* synthetic */ ChatMessageEvent copy$default(ChatMessageEvent chatMessageEvent, ReceiptItemBean receiptItemBean, int i, Object obj) {
        if ((i & 1) != 0) {
            receiptItemBean = chatMessageEvent.bean;
        }
        return chatMessageEvent.copy(receiptItemBean);
    }

    public final ReceiptItemBean component1() {
        return this.bean;
    }

    public final ChatMessageEvent copy(ReceiptItemBean receiptItemBean) {
        return new ChatMessageEvent(receiptItemBean);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ChatMessageEvent) && C7603l.m1984a(this.bean, ((ChatMessageEvent) obj).bean);
    }

    public final ReceiptItemBean getBean() {
        return this.bean;
    }

    public int hashCode() {
        ReceiptItemBean receiptItemBean = this.bean;
        if (receiptItemBean == null) {
            return 0;
        }
        return receiptItemBean.hashCode();
    }

    public String toString() {
        return "ChatMessageEvent(bean=" + this.bean + ')';
    }
}
