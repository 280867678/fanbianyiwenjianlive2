package p054c.p055a.p060e;

import p054c.p055a.Util;
import p462d.ByteString;

/* renamed from: c.a.e.c */
/* loaded from: classes.dex */
public final class Header {

    /* renamed from: a */
    public static final ByteString f4589a = ByteString.m274a(":");

    /* renamed from: b */
    public static final ByteString f4590b = ByteString.m274a(":status");

    /* renamed from: c */
    public static final ByteString f4591c = ByteString.m274a(":method");

    /* renamed from: d */
    public static final ByteString f4592d = ByteString.m274a(":path");

    /* renamed from: e */
    public static final ByteString f4593e = ByteString.m274a(":scheme");

    /* renamed from: f */
    public static final ByteString f4594f = ByteString.m274a(":authority");

    /* renamed from: g */
    public final ByteString f4595g;

    /* renamed from: h */
    public final ByteString f4596h;

    /* renamed from: i */
    final int f4597i;

    public Header(String str, String str2) {
        this(ByteString.m274a(str), ByteString.m274a(str2));
    }

    public Header(ByteString fVar, String str) {
        this(fVar, ByteString.m274a(str));
    }

    public Header(ByteString fVar, ByteString fVar2) {
        this.f4595g = fVar;
        this.f4596h = fVar2;
        this.f4597i = fVar.mo187g() + 32 + fVar2.mo187g();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Header)) {
            return false;
        }
        Header cVar = (Header) obj;
        return this.f4595g.equals(cVar.f4595g) && this.f4596h.equals(cVar.f4596h);
    }

    public int hashCode() {
        return ((527 + this.f4595g.hashCode()) * 31) + this.f4596h.hashCode();
    }

    public String toString() {
        return Util.m21471a("%s: %s", this.f4595g.mo199a(), this.f4596h.mo199a());
    }
}
