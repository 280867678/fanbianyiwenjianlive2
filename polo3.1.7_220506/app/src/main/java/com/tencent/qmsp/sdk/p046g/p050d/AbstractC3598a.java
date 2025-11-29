package com.tencent.qmsp.sdk.p046g.p050d;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* renamed from: com.tencent.qmsp.sdk.g.d.a */
/* loaded from: classes2.dex */
public interface AbstractC3598a extends IInterface {

    /* renamed from: com.tencent.qmsp.sdk.g.d.a$a */
    /* loaded from: classes2.dex */
    public static abstract class AbstractBinderC3599a extends Binder implements AbstractC3598a {

        /* renamed from: com.tencent.qmsp.sdk.g.d.a$a$a */
        /* loaded from: classes2.dex */
        public static class C3600a implements AbstractC3598a {

            /* renamed from: a */
            public IBinder f10671a;

            public C3600a(IBinder iBinder) {
                this.f10671a = iBinder;
            }

            /* JADX WARN: Finally extract failed */
            @Override // com.tencent.qmsp.sdk.p046g.p050d.AbstractC3598a
            /* renamed from: a */
            public String mo12068a() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    try {
                        obtain.writeInterfaceToken("com.bun.lib.MsaIdInterface");
                        this.f10671a.transact(3, obtain, obtain2, 0);
                        obtain2.readException();
                        String readString = obtain2.readString();
                        obtain2.recycle();
                        obtain.recycle();
                        return readString;
                    } catch (RemoteException e) {
                        e.printStackTrace();
                        obtain2.recycle();
                        obtain.recycle();
                        return "";
                    }
                } catch (Throwable th) {
                    obtain2.recycle();
                    obtain.recycle();
                    throw th;
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f10671a;
            }

            /* JADX WARN: Finally extract failed */
            @Override // com.tencent.qmsp.sdk.p046g.p050d.AbstractC3598a
            /* renamed from: b */
            public String mo12067b() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    try {
                        obtain.writeInterfaceToken("com.bun.lib.MsaIdInterface");
                        this.f10671a.transact(5, obtain, obtain2, 0);
                        obtain2.readException();
                        String readString = obtain2.readString();
                        obtain2.recycle();
                        obtain.recycle();
                        return readString;
                    } catch (RemoteException e) {
                        e.printStackTrace();
                        obtain2.recycle();
                        obtain.recycle();
                        return "";
                    }
                } catch (Throwable th) {
                    obtain2.recycle();
                    obtain.recycle();
                    throw th;
                }
            }

            @Override // com.tencent.qmsp.sdk.p046g.p050d.AbstractC3598a
            /* renamed from: c */
            public boolean mo12066c() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                boolean z = false;
                try {
                    try {
                        obtain.writeInterfaceToken("com.bun.lib.MsaIdInterface");
                        this.f10671a.transact(2, obtain, obtain2, 0);
                        obtain2.readException();
                        if (obtain2.readInt() != 0) {
                            z = true;
                        }
                    } catch (RemoteException e) {
                        e.printStackTrace();
                    }
                    return z;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            /* JADX WARN: Code restructure failed: missing block: B:4:0x001b, code lost:
                if (r1.readInt() != 0) goto L_0x0025;
             */
            @Override // com.tencent.qmsp.sdk.p046g.p050d.AbstractC3598a
            /* renamed from: d */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public boolean mo12065d() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                boolean z = true;
                try {
                    try {
                        obtain.writeInterfaceToken("com.bun.lib.MsaIdInterface");
                        this.f10671a.transact(1, obtain, obtain2, 0);
                        obtain2.readException();
                    } catch (RemoteException e) {
                        e.printStackTrace();
                        z = false;
                        return z;
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.tencent.qmsp.sdk.p046g.p050d.AbstractC3598a
            /* renamed from: e */
            public void mo12064e() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    try {
                        obtain.writeInterfaceToken("com.bun.lib.MsaIdInterface");
                        this.f10671a.transact(6, obtain, obtain2, 0);
                        obtain2.readException();
                    } catch (RemoteException e) {
                        e.printStackTrace();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        /* renamed from: a */
        public static AbstractC3598a m12069a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.bun.lib.MsaIdInterface");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof AbstractC3598a)) ? new C3600a(iBinder) : (AbstractC3598a) queryLocalInterface;
        }
    }

    /* renamed from: a */
    String mo12068a();

    /* renamed from: b */
    String mo12067b();

    /* renamed from: c */
    boolean mo12066c();

    /* renamed from: d */
    boolean mo12065d();

    /* renamed from: e */
    void mo12064e();
}
