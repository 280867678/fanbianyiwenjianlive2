package com.squareup.okhttp.internal.spdy;

import okhttp3.internal.http2.C20077a;
import okio.ByteString;

/* renamed from: com.squareup.okhttp.internal.spdy.c */
/* loaded from: classes5.dex */
public final class C11897c {

    /* renamed from: a */
    public static final ByteString f40408a = ByteString.encodeUtf8(C20077a.f61870b);

    /* renamed from: b */
    public static final ByteString f40409b = ByteString.encodeUtf8(C20077a.f61871c);

    /* renamed from: c */
    public static final ByteString f40410c = ByteString.encodeUtf8(C20077a.f61872d);

    /* renamed from: d */
    public static final ByteString f40411d = ByteString.encodeUtf8(C20077a.f61873e);

    /* renamed from: e */
    public static final ByteString f40412e = ByteString.encodeUtf8(C20077a.f61874f);

    /* renamed from: f */
    public static final ByteString f40413f = ByteString.encodeUtf8(":host");

    /* renamed from: g */
    public static final ByteString f40414g = ByteString.encodeUtf8(":version");

    /* renamed from: h */
    public final ByteString f40415h;

    /* renamed from: i */
    public final ByteString f40416i;

    /* renamed from: j */
    final int f40417j;

    public C11897c(String str, String str2) {
        this(ByteString.encodeUtf8(str), ByteString.encodeUtf8(str2));
    }

    public C11897c(ByteString byteString, String str) {
        this(byteString, ByteString.encodeUtf8(str));
    }

    public C11897c(ByteString byteString, ByteString byteString2) {
        this.f40415h = byteString;
        this.f40416i = byteString2;
        this.f40417j = byteString.size() + 32 + byteString2.size();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C11897c)) {
            return false;
        }
        C11897c cVar = (C11897c) obj;
        return this.f40415h.equals(cVar.f40415h) && this.f40416i.equals(cVar.f40416i);
    }

    public int hashCode() {
        return ((527 + this.f40415h.hashCode()) * 31) + this.f40416i.hashCode();
    }

    public String toString() {
        return String.format("%s: %s", this.f40415h.utf8(), this.f40416i.utf8());
    }
}
