package com.umeng.commonsdk.proguard;

/* renamed from: com.umeng.commonsdk.proguard.af */
/* loaded from: classes2.dex */
public final class TMessage {

    /* renamed from: a */
    public final String f34539a;

    /* renamed from: b */
    public final byte f34540b;

    /* renamed from: c */
    public final int f34541c;

    public TMessage() {
        this("", (byte) 0, 0);
    }

    /* renamed from: a */
    public boolean m6935a(TMessage afVar) {
        return this.f34539a.equals(afVar.f34539a) && this.f34540b == afVar.f34540b && this.f34541c == afVar.f34541c;
    }

    public boolean equals(Object obj) {
        if (obj instanceof TMessage) {
            return m6935a((TMessage) obj);
        }
        return false;
    }

    public String toString() {
        return "<TMessage name:'" + this.f34539a + "' type: " + ((int) this.f34540b) + " seqid:" + this.f34541c + ">";
    }

    public TMessage(String str, byte b, int i) {
        this.f34539a = str;
        this.f34540b = b;
        this.f34541c = i;
    }
}
