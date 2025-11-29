package com.google.android.gms.signin.internal;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.AbstractC3099p;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C3253a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class(creator = "AuthAccountResultCreator")
/* loaded from: classes.dex */
public final class zaa extends AbstractSafeParcelable implements AbstractC3099p {
    public static final Parcelable.Creator<zaa> CREATOR = new C4153b();
    @SafeParcelable.VersionField(m21350id = 1)

    /* renamed from: a */
    private final int f23610a;
    @SafeParcelable.Field(getter = "getConnectionResultCode", m21352id = 2)

    /* renamed from: b */
    private int f23611b;
    @SafeParcelable.Field(getter = "getRawAuthResolutionIntent", m21352id = 3)

    /* renamed from: c */
    private Intent f23612c;

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public zaa(@SafeParcelable.Param(m21351id = 1) int i, @SafeParcelable.Param(m21351id = 2) int i2, @SafeParcelable.Param(m21351id = 3) Intent intent) {
        this.f23610a = i;
        this.f23611b = i2;
        this.f23612c = intent;
    }

    public zaa() {
        this(0, null);
    }

    private zaa(int i, Intent intent) {
        this(2, 0, null);
    }

    @Override // com.google.android.gms.common.api.AbstractC3099p
    /* renamed from: a */
    public final Status mo18209a() {
        if (this.f23611b == 0) {
            return Status.f20839a;
        }
        return Status.f20843e;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = C3253a.m21349a(parcel);
        C3253a.m21343a(parcel, 1, this.f23610a);
        C3253a.m21343a(parcel, 2, this.f23611b);
        C3253a.m21338a(parcel, 3, (Parcelable) this.f23612c, i, false);
        C3253a.m21348a(parcel, a);
    }
}
