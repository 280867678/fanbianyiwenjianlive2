package tencent.p090c7;

import android.os.Parcel;
import android.os.Parcelable;
import javax.annotation.Nullable;
import tencent.p217g7.AbstractC2140a;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.c7.v */
/* loaded from: classes.dex */
public final class C1275v extends AbstractC2140a {
    public static final Parcelable.Creator<C1275v> CREATOR = new C1276w();

    /* renamed from: a */
    public final boolean f6629a;
    @Nullable

    /* renamed from: b */
    public final String f6630b;

    /* renamed from: c */
    public final int f6631c;

    public C1275v(boolean z, String str, int i) {
        this.f6629a = z;
        this.f6630b = str;
        this.f6631c = C5817h0.m2520D0(i) - 1;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r0 = C5817h0.m2425r0(parcel, 20293);
        boolean z = this.f6629a;
        parcel.writeInt(262145);
        parcel.writeInt(z ? 1 : 0);
        C5817h0.m2432o0(parcel, 2, this.f6630b, false);
        int i2 = this.f6631c;
        parcel.writeInt(262147);
        parcel.writeInt(i2);
        C5817h0.m2508J0(parcel, r0);
    }
}
