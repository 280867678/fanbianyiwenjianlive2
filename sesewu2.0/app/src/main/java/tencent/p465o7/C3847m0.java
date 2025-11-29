package tencent.p465o7;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.m0 */
/* loaded from: classes.dex */
public class C3847m0 implements IInterface {

    /* renamed from: a */
    public final IBinder f15875a;

    /* renamed from: b */
    public final String f15876b;

    public C3847m0(IBinder iBinder, String str) {
        this.f15875a = iBinder;
        this.f15876b = str;
    }

    /* renamed from: A */
    public final Parcel m5982A() {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.f15876b);
        return obtain;
    }

    /* renamed from: B */
    public final Parcel m5981B(int i, Parcel parcel) {
        parcel = Parcel.obtain();
        try {
            this.f15875a.transact(i, parcel, parcel, 0);
            parcel.readException();
            return parcel;
        } catch (RuntimeException e) {
            throw e;
        } finally {
            parcel.recycle();
        }
    }

    /* renamed from: C */
    public final void m5980C(int i, Parcel parcel) {
        Parcel obtain = Parcel.obtain();
        try {
            this.f15875a.transact(i, parcel, obtain, 0);
            obtain.readException();
        } finally {
            parcel.recycle();
            obtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f15875a;
    }
}
