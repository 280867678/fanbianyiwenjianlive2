package com.flurry.sdk;

import android.os.SystemClock;
import org.json.JSONException;

/* renamed from: com.flurry.sdk.jn */
/* loaded from: classes.dex */
public abstract class AbstractC1394jn implements AbstractC1397jq {

    /* renamed from: c */
    public AbstractC1396jp f3113c;

    /* renamed from: a */
    public long f3111a = System.currentTimeMillis();

    /* renamed from: b */
    public long f3112b = SystemClock.elapsedRealtime();

    /* renamed from: d */
    public boolean f3114d = true;

    public AbstractC1394jn(AbstractC1396jp jpVar) {
        this.f3113c = jpVar;
    }

    @Override // com.flurry.sdk.AbstractC1397jq
    /* renamed from: c */
    public final long mo19324c() {
        return this.f3111a;
    }

    @Override // com.flurry.sdk.AbstractC1397jq
    /* renamed from: d */
    public final long mo19323d() {
        return this.f3112b;
    }

    @Override // com.flurry.sdk.AbstractC1397jq
    /* renamed from: e */
    public final String mo19322e() {
        try {
            return this.f3113c.mo19326a().toString();
        } catch (JSONException e) {
            e.printStackTrace();
            return "";
        }
    }

    @Override // com.flurry.sdk.AbstractC1397jq
    /* renamed from: f */
    public final AbstractC1396jp mo19321f() {
        return this.f3113c;
    }

    @Override // com.flurry.sdk.AbstractC1397jq
    /* renamed from: g */
    public final byte mo19320g() {
        return (byte) ((!this.f3114d ? 1 : 0) | 128);
    }

    @Override // com.flurry.sdk.AbstractC1397jq
    /* renamed from: h */
    public final boolean mo19319h() {
        return this.f3114d;
    }
}
