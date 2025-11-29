package com.tencent.qmsp.sdk.p046g.p049c;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* renamed from: com.tencent.qmsp.sdk.g.c.a */
/* loaded from: classes2.dex */
public interface AbstractC3591a extends IInterface {

    /* renamed from: com.tencent.qmsp.sdk.g.c.a$a */
    /* loaded from: classes2.dex */
    public static abstract class AbstractBinderC3592a extends Binder implements AbstractC3591a {

        /* renamed from: com.tencent.qmsp.sdk.g.c.a$a$a */
        /* loaded from: classes2.dex */
        public static class C3593a implements AbstractC3591a {

            /* renamed from: a */
            public IBinder f10662a;

            public C3593a(IBinder iBinder) {
                this.f10662a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f10662a;
            }

            /* JADX WARN: Finally extract failed */
            @Override // com.tencent.qmsp.sdk.p046g.p049c.AbstractC3591a
            /* renamed from: b */
            public String mo12080b(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.zui.deviceidservice.IDeviceidInterface");
                    obtain.writeString(str);
                    this.f10662a.transact(5, obtain, obtain2, 0);
                    obtain2.readException();
                    String readString = obtain2.readString();
                    obtain2.recycle();
                    obtain.recycle();
                    return readString;
                } catch (RemoteException unused) {
                    obtain2.recycle();
                    obtain.recycle();
                    return null;
                } catch (Throwable th) {
                    obtain2.recycle();
                    obtain.recycle();
                    throw th;
                }
            }

            @Override // com.tencent.qmsp.sdk.p046g.p049c.AbstractC3591a
            /* renamed from: c */
            public boolean mo12079c() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                boolean z = false;
                try {
                    obtain.writeInterfaceToken("com.zui.deviceidservice.IDeviceidInterface");
                    this.f10662a.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        z = true;
                    }
                } catch (RemoteException unused) {
                } catch (Throwable th) {
                    obtain2.recycle();
                    obtain.recycle();
                    throw th;
                }
                obtain2.recycle();
                obtain.recycle();
                return z;
            }

            /* JADX WARN: Finally extract failed */
            @Override // com.tencent.qmsp.sdk.p046g.p049c.AbstractC3591a
            /* renamed from: g */
            public String mo12078g() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.zui.deviceidservice.IDeviceidInterface");
                    this.f10662a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    String readString = obtain2.readString();
                    obtain2.recycle();
                    obtain.recycle();
                    return readString;
                } catch (RemoteException unused) {
                    obtain2.recycle();
                    obtain.recycle();
                    return null;
                } catch (Throwable th) {
                    obtain2.recycle();
                    obtain.recycle();
                    throw th;
                }
            }
        }

        /* renamed from: a */
        public static AbstractC3591a m12081a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.zui.deviceidservice.IDeviceidInterface");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof AbstractC3591a)) ? new C3593a(iBinder) : (AbstractC3591a) queryLocalInterface;
        }
    }

    /* renamed from: b */
    String mo12080b(String str);

    /* renamed from: c */
    boolean mo12079c();

    /* renamed from: g */
    String mo12078g();
}
