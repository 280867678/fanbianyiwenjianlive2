package cn.jiguang.p070ac;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p125o.C1232d;

/* renamed from: cn.jiguang.ac.a */
/* loaded from: classes.dex */
public class C0914a implements IInterface {

    /* renamed from: a */
    private IBinder f5206a;

    /* renamed from: b */
    private String f5207b;

    public C0914a(IBinder iBinder) {
        this.f5207b = "";
        this.f5206a = iBinder;
        this.f5207b = C1232d.m19086h("8lAhWp7NB89J3VIJU4lIGfGqvEuhZG7tBjI4IuOrU/y3j/vpb/c+G/Rylr/l3ZwQ");
    }

    /* renamed from: a */
    public String m20856a() {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(this.f5207b);
            this.f5206a.transact(3, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readString();
        } catch (Throwable th) {
            try {
                C0972a.m20675e("AsusAdvertisingInterface", "get ids-o e: " + th.getMessage());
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
        return this.f5206a;
    }
}
