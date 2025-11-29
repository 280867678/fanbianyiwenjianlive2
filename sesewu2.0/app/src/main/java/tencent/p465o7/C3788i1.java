package tencent.p465o7;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import tencent.p217g7.AbstractC2140a;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.i1 */
/* loaded from: classes.dex */
public final class C3788i1 extends AbstractC2140a {
    public static final Parcelable.Creator<C3788i1> CREATOR = new C3803j1();

    /* renamed from: a */
    public final long f15697a;

    /* renamed from: b */
    public final long f15698b;

    /* renamed from: c */
    public final boolean f15699c;

    /* renamed from: d */
    public final String f15700d;

    /* renamed from: e */
    public final String f15701e;

    /* renamed from: f */
    public final String f15702f;

    /* renamed from: g */
    public final Bundle f15703g;

    /* renamed from: h */
    public final String f15704h;

    public C3788i1(long j, long j2, boolean z, String str, String str2, String str3, Bundle bundle, String str4) {
        this.f15697a = j;
        this.f15698b = j2;
        this.f15699c = z;
        this.f15700d = str;
        this.f15701e = str2;
        this.f15702f = str3;
        this.f15703g = bundle;
        this.f15704h = str4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r0 = C5817h0.m2425r0(parcel, 20293);
        long j = this.f15697a;
        parcel.writeInt(524289);
        parcel.writeLong(j);
        long j2 = this.f15698b;
        parcel.writeInt(524290);
        parcel.writeLong(j2);
        boolean z = this.f15699c;
        parcel.writeInt(262147);
        parcel.writeInt(z ? 1 : 0);
        C5817h0.m2432o0(parcel, 4, this.f15700d, false);
        C5817h0.m2432o0(parcel, 5, this.f15701e, false);
        C5817h0.m2432o0(parcel, 6, this.f15702f, false);
        C5817h0.m2441l0(parcel, 7, this.f15703g, false);
        C5817h0.m2432o0(parcel, 8, this.f15704h, false);
        C5817h0.m2508J0(parcel, r0);
    }
}
