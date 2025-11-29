package tencent.p090c7;

import android.content.Context;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import tencent.p217g7.AbstractC2140a;
import tencent.p341k7.AbstractC2846a;
import tencent.p341k7.BinderC2848b;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.c7.t */
/* loaded from: classes.dex */
public final class C1273t extends AbstractC2140a {
    public static final Parcelable.Creator<C1273t> CREATOR = new C1274u();

    /* renamed from: a */
    public final String f6624a;

    /* renamed from: b */
    public final boolean f6625b;

    /* renamed from: c */
    public final boolean f6626c;

    /* renamed from: d */
    public final Context f6627d;

    /* renamed from: e */
    public final boolean f6628e;

    public C1273t(String str, boolean z, boolean z2, IBinder iBinder, boolean z3) {
        this.f6624a = str;
        this.f6625b = z;
        this.f6626c = z2;
        this.f6627d = (Context) BinderC2848b.m7446C(AbstractC2846a.AbstractBinderC2847a.m7447B(iBinder));
        this.f6628e = z3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r0 = C5817h0.m2425r0(parcel, 20293);
        C5817h0.m2432o0(parcel, 1, this.f6624a, false);
        boolean z = this.f6625b;
        parcel.writeInt(262146);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.f6626c;
        parcel.writeInt(262147);
        parcel.writeInt(z2 ? 1 : 0);
        C5817h0.m2438m0(parcel, 4, new BinderC2848b(this.f6627d), false);
        boolean z3 = this.f6628e;
        parcel.writeInt(262149);
        parcel.writeInt(z3 ? 1 : 0);
        C5817h0.m2508J0(parcel, r0);
    }
}
