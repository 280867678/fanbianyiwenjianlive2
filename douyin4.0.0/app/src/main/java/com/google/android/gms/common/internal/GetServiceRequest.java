package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.C3135e;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.AbstractC3242p;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C3253a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@KeepForSdk
@SafeParcelable.Class(creator = "GetServiceRequestCreator")
@SafeParcelable.Reserved({9})
/* loaded from: classes.dex */
public class GetServiceRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<GetServiceRequest> CREATOR = new C3183ay();
    @SafeParcelable.Field(m21352id = 4)

    /* renamed from: a */
    String f21427a;
    @SafeParcelable.Field(m21352id = 5)

    /* renamed from: b */
    IBinder f21428b;
    @SafeParcelable.Field(m21352id = 6)

    /* renamed from: c */
    Scope[] f21429c;
    @SafeParcelable.Field(m21352id = 7)

    /* renamed from: d */
    Bundle f21430d;
    @SafeParcelable.Field(m21352id = 8)

    /* renamed from: e */
    Account f21431e;
    @SafeParcelable.Field(m21352id = 10)

    /* renamed from: f */
    Feature[] f21432f;
    @SafeParcelable.Field(m21352id = 11)

    /* renamed from: g */
    Feature[] f21433g;
    @SafeParcelable.VersionField(m21350id = 1)

    /* renamed from: h */
    private final int f21434h;
    @SafeParcelable.Field(m21352id = 2)

    /* renamed from: i */
    private final int f21435i;
    @SafeParcelable.Field(m21352id = 3)

    /* renamed from: j */
    private int f21436j;
    @SafeParcelable.Field(m21352id = 12)

    /* renamed from: k */
    private boolean f21437k;

    public GetServiceRequest(int i) {
        this.f21434h = 4;
        this.f21436j = C3135e.f21344c;
        this.f21435i = i;
        this.f21437k = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public GetServiceRequest(@SafeParcelable.Param(m21351id = 1) int i, @SafeParcelable.Param(m21351id = 2) int i2, @SafeParcelable.Param(m21351id = 3) int i3, @SafeParcelable.Param(m21351id = 4) String str, @SafeParcelable.Param(m21351id = 5) IBinder iBinder, @SafeParcelable.Param(m21351id = 6) Scope[] scopeArr, @SafeParcelable.Param(m21351id = 7) Bundle bundle, @SafeParcelable.Param(m21351id = 8) Account account, @SafeParcelable.Param(m21351id = 10) Feature[] featureArr, @SafeParcelable.Param(m21351id = 11) Feature[] featureArr2, @SafeParcelable.Param(m21351id = 12) boolean z) {
        this.f21434h = i;
        this.f21435i = i2;
        this.f21436j = i3;
        if ("com.google.android.gms".equals(str)) {
            this.f21427a = "com.google.android.gms";
        } else {
            this.f21427a = str;
        }
        if (i < 2) {
            this.f21431e = iBinder != null ? BinderC3154a.m21643a(AbstractC3242p.AbstractBinderC3243a.m21422a(iBinder)) : null;
        } else {
            this.f21428b = iBinder;
            this.f21431e = account;
        }
        this.f21429c = scopeArr;
        this.f21430d = bundle;
        this.f21432f = featureArr;
        this.f21433g = featureArr2;
        this.f21437k = z;
    }

    @KeepForSdk
    /* renamed from: a */
    public Bundle m21660a() {
        return this.f21430d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = C3253a.m21349a(parcel);
        C3253a.m21343a(parcel, 1, this.f21434h);
        C3253a.m21343a(parcel, 2, this.f21435i);
        C3253a.m21343a(parcel, 3, this.f21436j);
        C3253a.m21328a(parcel, 4, this.f21427a, false);
        C3253a.m21340a(parcel, 5, this.f21428b, false);
        C3253a.m21314a(parcel, 6, (Parcelable[]) this.f21429c, i, false);
        C3253a.m21341a(parcel, 7, this.f21430d, false);
        C3253a.m21338a(parcel, 8, (Parcelable) this.f21431e, i, false);
        C3253a.m21314a(parcel, 10, (Parcelable[]) this.f21432f, i, false);
        C3253a.m21314a(parcel, 11, (Parcelable[]) this.f21433g, i, false);
        C3253a.m21323a(parcel, 12, this.f21437k);
        C3253a.m21348a(parcel, a);
    }
}
