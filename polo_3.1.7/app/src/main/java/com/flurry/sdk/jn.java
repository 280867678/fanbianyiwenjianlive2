package com.flurry.sdk;

import android.os.SystemClock;
import org.json.JSONException;

/* loaded from: classes.dex */
public abstract class jn implements jq {

    /* renamed from: c  reason: collision with root package name */
    public jp f2285c;

    /* renamed from: a  reason: collision with root package name */
    public long f2283a = System.currentTimeMillis();

    /* renamed from: b  reason: collision with root package name */
    public long f2284b = SystemClock.elapsedRealtime();

    /* renamed from: d  reason: collision with root package name */
    public boolean f2286d = true;

    public jn(jp jpVar) {
        this.f2285c = jpVar;
    }

    @Override // com.flurry.sdk.jq
    public final long c() {
        return this.f2283a;
    }

    @Override // com.flurry.sdk.jq
    public final long d() {
        return this.f2284b;
    }

    @Override // com.flurry.sdk.jq
    public final String e() {
        try {
            return this.f2285c.a().toString();
        } catch (JSONException e2) {
            e2.printStackTrace();
            return "";
        }
    }

    @Override // com.flurry.sdk.jq
    public final jp f() {
        return this.f2285c;
    }

    @Override // com.flurry.sdk.jq
    public final byte g() {
        return (byte) ((!this.f2286d ? 1 : 0) | 128);
    }

    @Override // com.flurry.sdk.jq
    public final boolean h() {
        return this.f2286d;
    }
}
