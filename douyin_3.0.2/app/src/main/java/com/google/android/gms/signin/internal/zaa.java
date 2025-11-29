package com.google.android.gms.signin.internal;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.AbstractC2736p;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C2890a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class(creator = "AuthAccountResultCreator")
/* loaded from: classes.dex */
public final class zaa extends AbstractSafeParcelable implements AbstractC2736p {
    public static final Parcelable.Creator<zaa> CREATOR = new C3790b();
    @SafeParcelable.VersionField(m18765id = 1)

    /* renamed from: a */
    private final int f21584a;
    @SafeParcelable.Field(getter = "getConnectionResultCode", m18767id = 2)

    /* renamed from: b */
    private int f21585b;
    @SafeParcelable.Field(getter = "getRawAuthResolutionIntent", m18767id = 3)

    /* renamed from: c */
    private Intent f21586c;

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public zaa(@SafeParcelable.Param(m18766id = 1) int i, @SafeParcelable.Param(m18766id = 2) int i2, @SafeParcelable.Param(m18766id = 3) Intent intent) {
        this.f21584a = i;
        this.f21585b = i2;
        this.f21586c = intent;
    }

    public zaa() {
        this(0, null);
    }

    private zaa(int i, Intent intent) {
        this(2, 0, null);
    }

    @Override // com.google.android.gms.common.api.AbstractC2736p
    /* renamed from: a */
    public final Status mo15624a() {
        if (this.f21585b == 0) {
            return Status.f18813a;
        }
        return Status.f18817e;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = C2890a.m18764a(parcel);
        C2890a.m18758a(parcel, 1, this.f21584a);
        C2890a.m18758a(parcel, 2, this.f21585b);
        C2890a.m18753a(parcel, 3, (Parcelable) this.f21586c, i, false);
        C2890a.m18763a(parcel, a);
    }
}
