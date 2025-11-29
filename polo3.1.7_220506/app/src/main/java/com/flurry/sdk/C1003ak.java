package com.flurry.sdk;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.flurry.sdk.ak */
/* loaded from: classes.dex */
public final class C1003ak {

    /* renamed from: a */
    public Map<EnumC1004al, String> f2231a;

    /* renamed from: b */
    public boolean f2232b;

    public C1003ak() {
        this.f2231a = new HashMap();
    }

    /* renamed from: a */
    public final void m19866a(EnumC1004al alVar, String str) {
        this.f2231a.put(alVar, str);
    }

    /* renamed from: b */
    public final C1003ak m19865b() {
        return new C1003ak(Collections.unmodifiableMap(this.f2231a), this.f2232b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f2231a);
        sb.append(this.f2232b);
        return sb.toString();
    }

    /* renamed from: a */
    public final Map<EnumC1004al, String> m19867a() {
        return this.f2231a;
    }

    public C1003ak(Map<EnumC1004al, String> map, boolean z) {
        this.f2231a = map;
        this.f2232b = z;
    }
}
