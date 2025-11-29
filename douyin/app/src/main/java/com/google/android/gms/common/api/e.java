package com.google.android.gms.common.api;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.a0;

@KeepForSdk
/* loaded from: classes.dex */
public class e implements p {
    private final Status o0;
    private final boolean p0;

    @ShowFirstParty
    @KeepForSdk
    public e(Status status, boolean z) {
        this.o0 = (Status) a0.a(status, "Status must not be null");
        this.p0 = z;
    }

    @Override // com.google.android.gms.common.api.p
    @KeepForSdk
    public Status U() {
        return this.o0;
    }

    @KeepForSdk
    public boolean a() {
        return this.p0;
    }

    @KeepForSdk
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.o0.equals(eVar.o0) && this.p0 == eVar.p0;
    }

    @KeepForSdk
    public final int hashCode() {
        return ((this.o0.hashCode() + 527) * 31) + (this.p0 ? 1 : 0);
    }
}
