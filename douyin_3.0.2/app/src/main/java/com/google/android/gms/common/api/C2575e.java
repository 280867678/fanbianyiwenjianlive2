package com.google.android.gms.common.api;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.internal.ShowFirstParty;

@KeepForSdk
/* renamed from: com.google.android.gms.common.api.e */
/* loaded from: classes.dex */
public class C2575e implements AbstractC2736p {

    /* renamed from: a */
    private final Status f18842a;

    /* renamed from: b */
    private final boolean f18843b;

    @ShowFirstParty
    @KeepForSdk
    public C2575e(Status status, boolean z) {
        this.f18842a = (Status) C2793aa.m19049a(status, "Status must not be null");
        this.f18843b = z;
    }

    @Override // com.google.android.gms.common.api.AbstractC2736p
    @KeepForSdk
    /* renamed from: a */
    public Status mo15624a() {
        return this.f18842a;
    }

    @KeepForSdk
    /* renamed from: b */
    public boolean m19820b() {
        return this.f18843b;
    }

    @KeepForSdk
    public final int hashCode() {
        return ((this.f18842a.hashCode() + 527) * 31) + (this.f18843b ? 1 : 0);
    }

    @KeepForSdk
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2575e)) {
            return false;
        }
        C2575e eVar = (C2575e) obj;
        return this.f18842a.equals(eVar.f18842a) && this.f18843b == eVar.f18843b;
    }
}
