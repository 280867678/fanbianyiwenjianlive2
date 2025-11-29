package cn.jiguang.p081an;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p125o.C1232d;

/* renamed from: cn.jiguang.an.a */
/* loaded from: classes.dex */
public class C0937a implements IInterface {

    /* renamed from: a */
    private IBinder f5261a;

    /* renamed from: b */
    private String f5262b = C1232d.m19086h("Mpy0fkBSw1N+kug2cBPj2Z07jpK2SYpu9oSV4B2lEuO7ZdtoaGwNjuH9BjHR80mN");

    public C0937a(IBinder iBinder) {
        this.f5261a = iBinder;
    }

    /* renamed from: a */
    public String m20803a() {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(this.f5262b);
            this.f5261a.transact(1, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readString();
        } catch (Throwable th) {
            try {
                C0972a.m20675e("ZuiAdvertisingInterface", "get Ids-o error: " + th.getMessage());
                obtain2.recycle();
                obtain.recycle();
                return "";
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return null;
    }
}
