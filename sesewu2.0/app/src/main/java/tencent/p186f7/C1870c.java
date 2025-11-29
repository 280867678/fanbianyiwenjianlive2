package tencent.p186f7;

import android.os.Parcel;
import android.os.Parcelable;
import tencent.p217g7.AbstractC2140a;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.f7.c */
/* loaded from: classes.dex */
public class C1870c extends AbstractC2140a {
    public static final Parcelable.Creator<C1870c> CREATOR = new C1863a0();

    /* renamed from: a */
    public final C1885j f8966a;

    /* renamed from: b */
    public final boolean f8967b;

    /* renamed from: c */
    public final boolean f8968c;

    /* renamed from: d */
    public final int[] f8969d;

    /* renamed from: e */
    public final int f8970e;

    /* renamed from: f */
    public final int[] f8971f;

    public C1870c(C1885j jVar, boolean z, boolean z2, int[] iArr, int i, int[] iArr2) {
        this.f8966a = jVar;
        this.f8967b = z;
        this.f8968c = z2;
        this.f8969d = iArr;
        this.f8970e = i;
        this.f8971f = iArr2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r0 = C5817h0.m2425r0(parcel, 20293);
        C5817h0.m2435n0(parcel, 1, this.f8966a, i, false);
        boolean z = this.f8967b;
        parcel.writeInt(262146);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.f8968c;
        parcel.writeInt(262147);
        parcel.writeInt(z2 ? 1 : 0);
        int[] iArr = this.f8969d;
        if (iArr != null) {
            int r02 = C5817h0.m2425r0(parcel, 4);
            parcel.writeIntArray(iArr);
            C5817h0.m2508J0(parcel, r02);
        }
        int i2 = this.f8970e;
        parcel.writeInt(262149);
        parcel.writeInt(i2);
        int[] iArr2 = this.f8971f;
        if (iArr2 != null) {
            int r03 = C5817h0.m2425r0(parcel, 6);
            parcel.writeIntArray(iArr2);
            C5817h0.m2508J0(parcel, r03);
        }
        C5817h0.m2508J0(parcel, r0);
    }
}
