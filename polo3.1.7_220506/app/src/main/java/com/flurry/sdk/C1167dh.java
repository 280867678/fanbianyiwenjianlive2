package com.flurry.sdk;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.flurry.sdk.dh */
/* loaded from: classes.dex */
public final class C1167dh {

    /* renamed from: a */
    public final String f2679a;

    /* renamed from: b */
    public final String f2680b;

    /* renamed from: c */
    public final String f2681c;

    /* renamed from: d */
    public final long f2682d = System.nanoTime();

    /* renamed from: e */
    public final Map<String, String> f2683e = new HashMap();

    /* renamed from: f */
    public boolean f2684f = false;

    /* renamed from: g */
    public long f2685g = 0;

    /* renamed from: h */
    public long f2686h = 0;

    public C1167dh(@NonNull String str, @Nullable String str2) {
        this.f2679a = "Flurry.ScreenTime: ".concat(String.valueOf(str));
        this.f2680b = str;
        this.f2681c = str2;
    }
}
