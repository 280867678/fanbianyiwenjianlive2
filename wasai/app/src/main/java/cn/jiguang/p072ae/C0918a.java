package cn.jiguang.p072ae;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p125o.C1232d;

/* renamed from: cn.jiguang.ae.a */
/* loaded from: classes.dex */
public class C0918a implements IInterface {

    /* renamed from: a */
    private IBinder f5213a;

    /* renamed from: b */
    private String f5214b = C1232d.m19086h("axDZqud6H+CDQBXA/yBXOryhAsxzPh1PgN4N991nACfTSsXdCfZsE70k+cjPDPVB6dhHsO0zfFF8mVkwxeVKdQ==");

    public C0918a(IBinder iBinder) {
        this.f5213a = iBinder;
    }

    /* renamed from: a */
    public String m20854a() {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        String str = "";
        try {
            try {
                obtain.writeInterfaceToken(this.f5214b);
                this.f5213a.transact(1, obtain, obtain2, 0);
                obtain2.readException();
                str = obtain2.readString();
            } catch (Exception e) {
                C0972a.m20675e("HuaweiAdvertisingInterface", "getIds error: " + e.getMessage());
            }
            return str;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return null;
    }
}
