package com.google.android.gms.common.api;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.internal.ShowFirstParty;

@KeepForSdk
/* renamed from: com.google.android.gms.common.api.e */
/* loaded from: classes.dex */
public class C2938e implements AbstractC3099p {

    /* renamed from: a */
    private final Status f20868a;

    /* renamed from: b */
    private final boolean f20869b;

    @ShowFirstParty
    @KeepForSdk
    public C2938e(Status status, boolean z) {
        this.f20868a = (Status) C3156aa.m21634a(status, "Status must not be null");
        this.f20869b = z;
    }

    @Override // com.google.android.gms.common.api.AbstractC3099p
    @KeepForSdk
    /* renamed from: a */
    public Status mo18209a() {
        return this.f20868a;
    }

    @KeepForSdk
    /* renamed from: b */
    public boolean m22405b() {
        return this.f20869b;
    }

    @KeepForSdk
    public final int hashCode() {
        return ((this.f20868a.hashCode() + 527) * 31) + (this.f20869b ? 1 : 0);
    }

    @KeepForSdk
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2938e)) {
            return false;
        }
        C2938e eVar = (C2938e) obj;
        return this.f20868a.equals(eVar.f20868a) && this.f20869b == eVar.f20869b;
    }
}
