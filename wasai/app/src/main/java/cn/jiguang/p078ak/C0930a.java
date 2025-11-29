package cn.jiguang.p078ak;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p125o.C1232d;

/* renamed from: cn.jiguang.ak.a */
/* loaded from: classes.dex */
public class C0930a implements IInterface {

    /* renamed from: a */
    private IBinder f5244a;

    /* renamed from: b */
    private String f5245b = C1232d.m19086h("NZZdxIY39aBpJdeuRJ0VLp5xPlLZJqfiSSPak26ACVv4Y6EB33Z8c96zLnz4UMIR2tR6ldXn18NaPke3N1cdFQ==");

    public C0930a(IBinder iBinder) {
        this.f5244a = iBinder;
    }

    /* renamed from: a */
    public String m20824a(Context context) {
        if (context == null) {
            return "";
        }
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        String str = "";
        try {
            obtain.writeInterfaceToken(this.f5245b);
            this.f5244a.transact(1, obtain, obtain2, 0);
            obtain2.readException();
            str = obtain2.readString();
        } catch (Throwable th) {
            try {
                C0972a.m20675e("SumsungAdvertisingInterface", "get Ids-o error: " + th.getMessage());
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
