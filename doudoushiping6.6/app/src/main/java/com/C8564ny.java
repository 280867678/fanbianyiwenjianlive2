package com;

import com.xiaomi.mipush.sdk.C16737c;
import okhttp3.internal.http2.C20077a;

/* compiled from: ۖۢۢۢۖۢۢۢۢۢۢۖۖۢۖۖۖۖۖۢۖۢۢۢۖۢۢۢۢۖ */
/* renamed from: com.ny */
/* loaded from: classes6.dex */
public final class C8564ny {

    /* renamed from: d */
    public static final C3492bg f27622d = C3492bg.encodeUtf8(C16737c.f52579I);

    /* renamed from: e */
    public static final C3492bg f27623e = C3492bg.encodeUtf8(C20077a.f61870b);

    /* renamed from: f */
    public static final C3492bg f27624f = C3492bg.encodeUtf8(C20077a.f61871c);

    /* renamed from: g */
    public static final C3492bg f27625g = C3492bg.encodeUtf8(C20077a.f61872d);

    /* renamed from: h */
    public static final C3492bg f27626h = C3492bg.encodeUtf8(C20077a.f61873e);

    /* renamed from: i */
    public static final C3492bg f27627i = C3492bg.encodeUtf8(C20077a.f61874f);

    /* renamed from: a */
    public final C3492bg f27628a;

    /* renamed from: b */
    public final C3492bg f27629b;

    /* renamed from: c */
    public final int f27630c;

    public C8564ny(C3492bg bgVar, C3492bg bgVar2) {
        this.f27628a = bgVar;
        this.f27629b = bgVar2;
        this.f27630c = bgVar2.size() + bgVar.size() + 32;
    }

    public C8564ny(C3492bg bgVar, String str) {
        this(bgVar, C3492bg.encodeUtf8(str));
    }

    public C8564ny(String str, String str2) {
        this(C3492bg.encodeUtf8(str), C3492bg.encodeUtf8(str2));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C8564ny)) {
            return false;
        }
        C8564ny nyVar = (C8564ny) obj;
        return this.f27628a.equals(nyVar.f27628a) && this.f27629b.equals(nyVar.f27629b);
    }

    public int hashCode() {
        return this.f27629b.hashCode() + ((this.f27628a.hashCode() + 527) * 31);
    }

    public String toString() {
        return C8600oh.m42072a("%s: %s", this.f27628a.utf8(), this.f27629b.utf8());
    }
}
