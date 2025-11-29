package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.C2772e;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.AbstractC2879p;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C2890a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@KeepForSdk
@SafeParcelable.Class(creator = "GetServiceRequestCreator")
@SafeParcelable.Reserved({9})
/* loaded from: classes.dex */
public class GetServiceRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<GetServiceRequest> CREATOR = new C2820ay();
    @SafeParcelable.Field(m18767id = 4)

    /* renamed from: a */
    String f19401a;
    @SafeParcelable.Field(m18767id = 5)

    /* renamed from: b */
    IBinder f19402b;
    @SafeParcelable.Field(m18767id = 6)

    /* renamed from: c */
    Scope[] f19403c;
    @SafeParcelable.Field(m18767id = 7)

    /* renamed from: d */
    Bundle f19404d;
    @SafeParcelable.Field(m18767id = 8)

    /* renamed from: e */
    Account f19405e;
    @SafeParcelable.Field(m18767id = 10)

    /* renamed from: f */
    Feature[] f19406f;
    @SafeParcelable.Field(m18767id = 11)

    /* renamed from: g */
    Feature[] f19407g;
    @SafeParcelable.VersionField(m18765id = 1)

    /* renamed from: h */
    private final int f19408h;
    @SafeParcelable.Field(m18767id = 2)

    /* renamed from: i */
    private final int f19409i;
    @SafeParcelable.Field(m18767id = 3)

    /* renamed from: j */
    private int f19410j;
    @SafeParcelable.Field(m18767id = 12)

    /* renamed from: k */
    private boolean f19411k;

    public GetServiceRequest(int i) {
        this.f19408h = 4;
        this.f19410j = C2772e.f19318c;
        this.f19409i = i;
        this.f19411k = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public GetServiceRequest(@SafeParcelable.Param(m18766id = 1) int i, @SafeParcelable.Param(m18766id = 2) int i2, @SafeParcelable.Param(m18766id = 3) int i3, @SafeParcelable.Param(m18766id = 4) String str, @SafeParcelable.Param(m18766id = 5) IBinder iBinder, @SafeParcelable.Param(m18766id = 6) Scope[] scopeArr, @SafeParcelable.Param(m18766id = 7) Bundle bundle, @SafeParcelable.Param(m18766id = 8) Account account, @SafeParcelable.Param(m18766id = 10) Feature[] featureArr, @SafeParcelable.Param(m18766id = 11) Feature[] featureArr2, @SafeParcelable.Param(m18766id = 12) boolean z) {
        this.f19408h = i;
        this.f19409i = i2;
        this.f19410j = i3;
        if ("com.google.android.gms".equals(str)) {
            this.f19401a = "com.google.android.gms";
        } else {
            this.f19401a = str;
        }
        if (i < 2) {
            this.f19405e = iBinder != null ? BinderC2791a.m19058a(AbstractC2879p.AbstractBinderC2880a.m18837a(iBinder)) : null;
        } else {
            this.f19402b = iBinder;
            this.f19405e = account;
        }
        this.f19403c = scopeArr;
        this.f19404d = bundle;
        this.f19406f = featureArr;
        this.f19407g = featureArr2;
        this.f19411k = z;
    }

    @KeepForSdk
    /* renamed from: a */
    public Bundle m19075a() {
        return this.f19404d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = C2890a.m18764a(parcel);
        C2890a.m18758a(parcel, 1, this.f19408h);
        C2890a.m18758a(parcel, 2, this.f19409i);
        C2890a.m18758a(parcel, 3, this.f19410j);
        C2890a.m18743a(parcel, 4, this.f19401a, false);
        C2890a.m18755a(parcel, 5, this.f19402b, false);
        C2890a.m18729a(parcel, 6, (Parcelable[]) this.f19403c, i, false);
        C2890a.m18756a(parcel, 7, this.f19404d, false);
        C2890a.m18753a(parcel, 8, (Parcelable) this.f19405e, i, false);
        C2890a.m18729a(parcel, 10, (Parcelable[]) this.f19406f, i, false);
        C2890a.m18729a(parcel, 11, (Parcelable[]) this.f19407g, i, false);
        C2890a.m18738a(parcel, 12, this.f19411k);
        C2890a.m18763a(parcel, a);
    }
}
