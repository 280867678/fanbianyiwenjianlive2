package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.IAccountAccessor;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@KeepForSdk
/* loaded from: classes.dex */
public class GetServiceRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<GetServiceRequest> CREATOR = new zzd();

    /* renamed from: a */
    public final int f19985a;

    /* renamed from: b */
    public final int f19986b;

    /* renamed from: c */
    public int f19987c;

    /* renamed from: d */
    public String f19988d;

    /* renamed from: e */
    public IBinder f19989e;

    /* renamed from: f */
    public Scope[] f19990f;

    /* renamed from: g */
    public Bundle f19991g;

    /* renamed from: h */
    public Account f19992h;

    /* renamed from: i */
    public Feature[] f19993i;

    /* renamed from: j */
    public Feature[] f19994j;

    /* renamed from: k */
    public boolean f19995k;

    public GetServiceRequest(int i) {
        this.f19985a = 4;
        this.f19987c = GoogleApiAvailabilityLight.f19881a;
        this.f19986b = i;
        this.f19995k = true;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = SafeParcelWriter.m24824a(parcel);
        SafeParcelWriter.m24821a(parcel, 1, this.f19985a);
        SafeParcelWriter.m24821a(parcel, 2, this.f19986b);
        SafeParcelWriter.m24821a(parcel, 3, this.f19987c);
        SafeParcelWriter.m24812a(parcel, 4, this.f19988d, false);
        SafeParcelWriter.m24818a(parcel, 5, this.f19989e, false);
        SafeParcelWriter.m24809a(parcel, 6, (Parcelable[]) this.f19990f, i, false);
        SafeParcelWriter.m24819a(parcel, 7, this.f19991g, false);
        SafeParcelWriter.m24817a(parcel, 8, (Parcelable) this.f19992h, i, false);
        SafeParcelWriter.m24809a(parcel, 10, (Parcelable[]) this.f19993i, i, false);
        SafeParcelWriter.m24809a(parcel, 11, (Parcelable[]) this.f19994j, i, false);
        SafeParcelWriter.m24810a(parcel, 12, this.f19995k);
        SafeParcelWriter.m24823a(parcel, a);
    }

    @SafeParcelable.Constructor
    public GetServiceRequest(@SafeParcelable.Param(id = 1) int i, @SafeParcelable.Param(id = 2) int i2, @SafeParcelable.Param(id = 3) int i3, @SafeParcelable.Param(id = 4) String str, @SafeParcelable.Param(id = 5) IBinder iBinder, @SafeParcelable.Param(id = 6) Scope[] scopeArr, @SafeParcelable.Param(id = 7) Bundle bundle, @SafeParcelable.Param(id = 8) Account account, @SafeParcelable.Param(id = 10) Feature[] featureArr, @SafeParcelable.Param(id = 11) Feature[] featureArr2, @SafeParcelable.Param(id = 12) boolean z) {
        this.f19985a = i;
        this.f19986b = i2;
        this.f19987c = i3;
        if ("com.google.android.gms".equals(str)) {
            this.f19988d = "com.google.android.gms";
        } else {
            this.f19988d = str;
        }
        if (i < 2) {
            this.f19992h = iBinder != null ? AccountAccessor.m24934a(IAccountAccessor.Stub.m24870a(iBinder)) : null;
        } else {
            this.f19989e = iBinder;
            this.f19992h = account;
        }
        this.f19990f = scopeArr;
        this.f19991g = bundle;
        this.f19993i = featureArr;
        this.f19994j = featureArr2;
        this.f19995k = z;
    }
}
