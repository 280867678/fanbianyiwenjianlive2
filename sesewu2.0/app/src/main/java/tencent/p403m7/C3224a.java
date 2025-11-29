package tencent.p403m7;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: com.google.android.gms:play-services-ads-identifier@@17.1.0 */
/* renamed from: tencent.m7.a */
/* loaded from: classes.dex */
public class C3224a implements IInterface {

    /* renamed from: a */
    public final IBinder f13712a;

    public C3224a(IBinder iBinder) {
        this.f13712a = iBinder;
    }

    /* renamed from: A */
    public final Parcel m7062A() {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
        return obtain;
    }

    /* renamed from: B */
    public final Parcel m7061B(int i, Parcel parcel) {
        parcel = Parcel.obtain();
        try {
            this.f13712a.transact(i, parcel, parcel, 0);
            parcel.readException();
            return parcel;
        } catch (RuntimeException e) {
            throw e;
        } finally {
            parcel.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f13712a;
    }
}
