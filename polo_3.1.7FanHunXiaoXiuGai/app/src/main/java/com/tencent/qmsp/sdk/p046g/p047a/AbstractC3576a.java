package com.tencent.qmsp.sdk.p046g.p047a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: com.tencent.qmsp.sdk.g.a.a */
/* loaded from: classes2.dex */
public interface AbstractC3576a extends IInterface {

    /* renamed from: com.tencent.qmsp.sdk.g.a.a$a */
    /* loaded from: classes2.dex */
    public static abstract class AbstractBinderC3577a extends Binder implements AbstractC3576a {

        /* renamed from: com.tencent.qmsp.sdk.g.a.a$a$a */
        /* loaded from: classes2.dex */
        public static class C3578a implements AbstractC3576a {

            /* renamed from: a */
            public IBinder f10639a;

            public C3578a(IBinder iBinder) {
                this.f10639a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f10639a;
            }

            @Override // com.tencent.qmsp.sdk.p046g.p047a.AbstractC3576a
            /* renamed from: c */
            public String mo12106c() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.asus.msa.SupplementaryDID.IDidAidlInterface");
                    this.f10639a.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                    String readString = obtain2.readString();
                    obtain2.recycle();
                    obtain.recycle();
                    return readString;
                } catch (Throwable unused) {
                    obtain2.recycle();
                    obtain.recycle();
                    return "";
                }
            }

            /* JADX WARN: Code restructure failed: missing block: B:4:0x001b, code lost:
                if (r1.readInt() == 0) goto L_0x0027;
             */
            @Override // com.tencent.qmsp.sdk.p046g.p047a.AbstractC3576a
            /* renamed from: g */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public boolean mo12105g() {
                /*
                    r5 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    android.os.Parcel r1 = android.os.Parcel.obtain()
                    java.lang.String r2 = "com.asus.msa.SupplementaryDID.IDidAidlInterface"
                    r3 = 0
                    r4 = 1
                    r0.writeInterfaceToken(r2)     // Catch: all -> 0x001e, Exception -> 0x0026
                    android.os.IBinder r2 = r5.f10639a     // Catch: all -> 0x001e, Exception -> 0x0026
                    r2.transact(r4, r0, r1, r3)     // Catch: all -> 0x001e, Exception -> 0x0026
                    r1.readException()     // Catch: all -> 0x001e, Exception -> 0x0026
                    int r2 = r1.readInt()     // Catch: all -> 0x001e, Exception -> 0x0026
                    if (r2 != 0) goto L_0x0026
                    goto L_0x0027
                L_0x001e:
                    r2 = move-exception
                    r1.recycle()
                    r0.recycle()
                    throw r2
                L_0x0026:
                    r3 = 1
                L_0x0027:
                    r1.recycle()
                    r0.recycle()
                    return r3
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.qmsp.sdk.p046g.p047a.AbstractC3576a.AbstractBinderC3577a.C3578a.mo12105g():boolean");
            }

            @Override // com.tencent.qmsp.sdk.p046g.p047a.AbstractC3576a
            /* renamed from: h */
            public String mo12104h() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.asus.msa.SupplementaryDID.IDidAidlInterface");
                    this.f10639a.transact(5, obtain, obtain2, 0);
                    obtain2.readException();
                    String readString = obtain2.readString();
                    obtain2.recycle();
                    obtain.recycle();
                    return readString;
                } catch (Throwable unused) {
                    obtain2.recycle();
                    obtain.recycle();
                    return "";
                }
            }
        }

        /* renamed from: a */
        public static AbstractC3576a m12107a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.asus.msa.SupplementaryDID.IDidAidlInterface");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof AbstractC3576a)) ? new C3578a(iBinder) : (AbstractC3576a) queryLocalInterface;
        }
    }

    /* renamed from: c */
    String mo12106c();

    /* renamed from: g */
    boolean mo12105g();

    /* renamed from: h */
    String mo12104h();
}
