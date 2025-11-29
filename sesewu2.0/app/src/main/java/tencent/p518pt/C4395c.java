package tencent.p518pt;

import tencent.p363kt.C3002e;
import tencent.p704vt.ByteString;

/* compiled from: Header.java */
/* renamed from: tencent.pt.c */
/* loaded from: classes.dex */
public final class C4395c {

    /* renamed from: d */
    public static final ByteString f17391d = ByteString.m2106i(":");

    /* renamed from: e */
    public static final ByteString f17392e = ByteString.m2106i(":status");

    /* renamed from: f */
    public static final ByteString f17393f = ByteString.m2106i(":method");

    /* renamed from: g */
    public static final ByteString f17394g = ByteString.m2106i(":path");

    /* renamed from: h */
    public static final ByteString f17395h = ByteString.m2106i(":scheme");

    /* renamed from: i */
    public static final ByteString f17396i = ByteString.m2106i(":authority");

    /* renamed from: a */
    public final ByteString f17397a;

    /* renamed from: b */
    public final ByteString f17398b;

    /* renamed from: c */
    public final int f17399c;

    public C4395c(String str, String str2) {
        this(ByteString.m2106i(str), ByteString.m2106i(str2));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C4395c)) {
            return false;
        }
        C4395c cVar = (C4395c) obj;
        return this.f17397a.equals(cVar.f17397a) && this.f17398b.equals(cVar.f17398b);
    }

    public int hashCode() {
        return this.f17398b.hashCode() + ((this.f17397a.hashCode() + 527) * 31);
    }

    public String toString() {
        return C3002e.m7296l("%s: %s", this.f17397a.mo2047s(), this.f17398b.mo2047s());
    }

    public C4395c(ByteString iVar, String str) {
        this(iVar, ByteString.m2106i(str));
    }

    public C4395c(ByteString iVar, ByteString iVar2) {
        this.f17397a = iVar;
        this.f17398b = iVar2;
        this.f17399c = iVar2.mo2051o() + iVar.mo2051o() + 32;
    }
}
