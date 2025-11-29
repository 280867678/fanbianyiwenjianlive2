package com.flurry.sdk;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class dh {

    /* renamed from: a  reason: collision with root package name */
    public final String f1881a;

    /* renamed from: b  reason: collision with root package name */
    public final String f1882b;

    /* renamed from: c  reason: collision with root package name */
    public final String f1883c;

    /* renamed from: d  reason: collision with root package name */
    public final long f1884d = System.nanoTime();

    /* renamed from: e  reason: collision with root package name */
    public final Map<String, String> f1885e = new HashMap();

    /* renamed from: f  reason: collision with root package name */
    public boolean f1886f = false;

    /* renamed from: g  reason: collision with root package name */
    public long f1887g = 0;

    /* renamed from: h  reason: collision with root package name */
    public long f1888h = 0;

    public dh(@NonNull String str, @Nullable String str2) {
        this.f1881a = "Flurry.ScreenTime: ".concat(String.valueOf(str));
        this.f1882b = str;
        this.f1883c = str2;
    }
}
