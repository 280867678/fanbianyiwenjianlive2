package tencent.p434n7;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.n7.a */
/* loaded from: classes.dex */
public class C3411a implements IInterface {

    /* renamed from: a */
    public final IBinder f14668a;

    /* renamed from: b */
    public final String f14669b;

    public C3411a(IBinder iBinder, String str) {
        this.f14668a = iBinder;
        this.f14669b = str;
    }

    /* renamed from: A */
    public final Parcel m6826A(int i, Parcel parcel) {
        parcel = Parcel.obtain();
        try {
            this.f14668a.transact(i, parcel, parcel, 0);
            parcel.readException();
            return parcel;
        } catch (RuntimeException e) {
            throw e;
        } finally {
            parcel.recycle();
        }
    }

    /* renamed from: B */
    public final Parcel m6825B() {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.f14669b);
        return obtain;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f14668a;
    }
}
