package tencent.p186f7;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import tencent.p090c7.C1256c;
import tencent.p217g7.AbstractC2140a;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.f7.y */
/* loaded from: classes.dex */
public final class C1901y extends AbstractC2140a {
    public static final Parcelable.Creator<C1901y> CREATOR = new C1902z();

    /* renamed from: a */
    public Bundle f9035a;

    /* renamed from: b */
    public C1256c[] f9036b;

    /* renamed from: c */
    public int f9037c;

    /* renamed from: d */
    public C1870c f9038d;

    public C1901y() {
    }

    public C1901y(Bundle bundle, C1256c[] cVarArr, int i, C1870c cVar) {
        this.f9035a = bundle;
        this.f9036b = cVarArr;
        this.f9037c = i;
        this.f9038d = cVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r0 = C5817h0.m2425r0(parcel, 20293);
        C5817h0.m2441l0(parcel, 1, this.f9035a, false);
        C5817h0.m2429p0(parcel, 2, this.f9036b, i, false);
        int i2 = this.f9037c;
        parcel.writeInt(262147);
        parcel.writeInt(i2);
        C5817h0.m2435n0(parcel, 4, this.f9038d, i, false);
        C5817h0.m2508J0(parcel, r0);
    }
}
