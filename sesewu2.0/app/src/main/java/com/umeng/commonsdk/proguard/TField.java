package com.umeng.commonsdk.proguard;

import tencent.p583s1.outline;

/* renamed from: com.umeng.commonsdk.proguard.ac */
/* loaded from: classes.dex */
public class TField {

    /* renamed from: a */
    public final String f4245a;

    /* renamed from: b */
    public final byte f4246b;

    /* renamed from: c */
    public final short f4247c;

    public TField() {
        this("", (byte) 0, (short) 0);
    }

    /* renamed from: a */
    public boolean m10752a(TField acVar) {
        return this.f4246b == acVar.f4246b && this.f4247c == acVar.f4247c;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("<TField name:'");
        T.append(this.f4245a);
        T.append("' type:");
        T.append((int) this.f4246b);
        T.append(" field-id:");
        return outline.m3656J(T, this.f4247c, ">");
    }

    public TField(String str, byte b, short s) {
        this.f4245a = str;
        this.f4246b = b;
        this.f4247c = s;
    }
}
