package tencent.p090c7;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import javax.annotation.Nullable;
import tencent.p186f7.AbstractC1886j0;
import tencent.p186f7.C1884i0;
import tencent.p217g7.AbstractC2140a;
import tencent.p341k7.AbstractC2846a;
import tencent.p341k7.BinderC2848b;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.c7.x */
/* loaded from: classes.dex */
public final class C1277x extends AbstractC2140a {
    public static final Parcelable.Creator<C1277x> CREATOR = new C1278y();

    /* renamed from: a */
    public final String f6632a;
    @Nullable

    /* renamed from: b */
    public final AbstractBinderC1268o f6633b;

    /* renamed from: c */
    public final boolean f6634c;

    /* renamed from: d */
    public final boolean f6635d;

    public C1277x(String str, @Nullable IBinder iBinder, boolean z, boolean z2) {
        this.f6632a = str;
        BinderC1269p pVar = null;
        if (iBinder != null) {
            try {
                int i = AbstractBinderC1268o.f6613b;
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.ICertData");
                AbstractC2846a f = (queryLocalInterface instanceof AbstractC1886j0 ? (AbstractC1886j0) queryLocalInterface : new C1884i0(iBinder)).mo8666f();
                byte[] bArr = f == null ? null : (byte[]) BinderC2848b.m7446C(f);
                if (bArr != null) {
                    pVar = new BinderC1269p(bArr);
                } else {
                    Log.e("GoogleCertificatesQuery", "Could not unwrap certificate");
                }
            } catch (RemoteException e) {
                Log.e("GoogleCertificatesQuery", "Could not unwrap certificate", e);
            }
        }
        this.f6633b = pVar;
        this.f6634c = z;
        this.f6635d = z2;
    }

    public C1277x(String str, @Nullable AbstractBinderC1268o oVar, boolean z, boolean z2) {
        this.f6632a = str;
        this.f6633b = oVar;
        this.f6634c = z;
        this.f6635d = z2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r0 = C5817h0.m2425r0(parcel, 20293);
        C5817h0.m2432o0(parcel, 1, this.f6632a, false);
        AbstractBinderC1268o oVar = this.f6633b;
        if (oVar == null) {
            Log.w("GoogleCertificatesQuery", "certificate binder is null");
            oVar = null;
        }
        C5817h0.m2438m0(parcel, 2, oVar, false);
        boolean z = this.f6634c;
        parcel.writeInt(262147);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.f6635d;
        parcel.writeInt(262148);
        parcel.writeInt(z2 ? 1 : 0);
        C5817h0.m2508J0(parcel, r0);
    }
}
