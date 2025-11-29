package com.limit.cache.bean;

import p423f.p437x.p439c.C7234l;

/* loaded from: classes.dex */
public final class BindPhoneEvent {
    private final String mobile;

    public BindPhoneEvent(String str) {
        this.mobile = str;
    }

    public static /* synthetic */ BindPhoneEvent copy$default(BindPhoneEvent bindPhoneEvent, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = bindPhoneEvent.mobile;
        }
        return bindPhoneEvent.copy(str);
    }

    public final String component1() {
        return this.mobile;
    }

    public final BindPhoneEvent copy(String str) {
        return new BindPhoneEvent(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BindPhoneEvent) && C7234l.m30613a(this.mobile, ((BindPhoneEvent) obj).mobile);
    }

    public final String getMobile() {
        return this.mobile;
    }

    public int hashCode() {
        String str = this.mobile;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return "BindPhoneEvent(mobile=" + ((Object) this.mobile) + ')';
    }
}
