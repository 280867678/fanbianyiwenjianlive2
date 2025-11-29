package tencent.p186f7;

import android.os.Parcel;
import android.os.Parcelable;
import tencent.p217g7.AbstractC2140a;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.f7.j */
/* loaded from: classes.dex */
public class C1885j extends AbstractC2140a {
    public static final Parcelable.Creator<C1885j> CREATOR = new C1894r();

    /* renamed from: a */
    public final int f9011a;

    /* renamed from: b */
    public final boolean f9012b;

    /* renamed from: c */
    public final boolean f9013c;

    /* renamed from: d */
    public final int f9014d;

    /* renamed from: e */
    public final int f9015e;

    public C1885j(int i, boolean z, boolean z2, int i2, int i3) {
        this.f9011a = i;
        this.f9012b = z;
        this.f9013c = z2;
        this.f9014d = i2;
        this.f9015e = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r0 = C5817h0.m2425r0(parcel, 20293);
        int i2 = this.f9011a;
        parcel.writeInt(262145);
        parcel.writeInt(i2);
        boolean z = this.f9012b;
        parcel.writeInt(262146);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.f9013c;
        parcel.writeInt(262147);
        parcel.writeInt(z2 ? 1 : 0);
        int i3 = this.f9014d;
        parcel.writeInt(262148);
        parcel.writeInt(i3);
        int i4 = this.f9015e;
        parcel.writeInt(262149);
        parcel.writeInt(i4);
        C5817h0.m2508J0(parcel, r0);
    }
}
