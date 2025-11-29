package cn.jiguang.p071ad;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p125o.C1232d;

/* renamed from: cn.jiguang.ad.a */
/* loaded from: classes.dex */
public class C0916a implements IInterface {

    /* renamed from: a */
    private IBinder f5209a;

    /* renamed from: b */
    private String f5210b;

    public C0916a(IBinder iBinder) {
        this.f5210b = "";
        this.f5209a = iBinder;
        this.f5210b = C1232d.m19086h("+Fc+/S0DV5xukan0E/9N4RvXQpEI8h8+6y3k9NAvwjKewmlEeKVcapnVp59DHSw2ZuSa3pDDty/LQ1R0HbmN4Tu7alH/m3nVMfORBLpozB8=");
    }

    /* renamed from: a */
    public String m20855a() {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        String str = "";
        try {
            obtain.writeInterfaceToken(this.f5210b);
            this.f5209a.transact(1, obtain, obtain2, 0);
            obtain2.readException();
            str = obtain2.readString();
        } catch (Throwable th) {
            try {
                C0972a.m20675e("AdvertisingInterface", "getId error: " + th.getMessage());
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }
        return str;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return null;
    }
}
