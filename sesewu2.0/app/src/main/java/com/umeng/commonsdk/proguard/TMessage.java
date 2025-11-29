package com.umeng.commonsdk.proguard;

import tencent.p583s1.outline;

/* renamed from: com.umeng.commonsdk.proguard.af */
/* loaded from: classes.dex */
public final class TMessage {

    /* renamed from: a */
    public final String f4253a;

    /* renamed from: b */
    public final byte f4254b;

    /* renamed from: c */
    public final int f4255c;

    public TMessage() {
        this("", (byte) 0, 0);
    }

    /* renamed from: a */
    public boolean m10751a(TMessage afVar) {
        return this.f4253a.equals(afVar.f4253a) && this.f4254b == afVar.f4254b && this.f4255c == afVar.f4255c;
    }

    public boolean equals(Object obj) {
        if (obj instanceof TMessage) {
            return m10751a((TMessage) obj);
        }
        return false;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("<TMessage name:'");
        T.append(this.f4253a);
        T.append("' type: ");
        T.append((int) this.f4254b);
        T.append(" seqid:");
        return outline.m3656J(T, this.f4255c, ">");
    }

    public TMessage(String str, byte b, int i) {
        this.f4253a = str;
        this.f4254b = b;
        this.f4255c = i;
    }
}
