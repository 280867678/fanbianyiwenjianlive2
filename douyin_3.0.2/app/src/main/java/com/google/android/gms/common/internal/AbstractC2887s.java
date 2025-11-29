package com.google.android.gms.common.internal;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.annotation.KeepForSdk;

/* renamed from: com.google.android.gms.common.internal.s */
/* loaded from: classes.dex */
public interface AbstractC2887s extends IInterface {
    @KeepForSdk
    /* renamed from: a */
    void mo18830a(AbstractC2885r rVar, GetServiceRequest getServiceRequest) throws RemoteException;

    /* renamed from: com.google.android.gms.common.internal.s$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC2888a extends Binder implements AbstractC2887s {
        public AbstractBinderC2888a() {
            attachInterface(this, "com.google.android.gms.common.internal.IGmsServiceBroker");
        }

        @Override // android.os.IInterface
        @KeepForSdk
        public IBinder asBinder() {
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: com.google.android.gms.common.internal.s$a$a */
        /* loaded from: classes.dex */
        public static class C2889a implements AbstractC2887s {

            /* renamed from: a */
            private final IBinder f19587a;

            /* JADX INFO: Access modifiers changed from: package-private */
            public C2889a(IBinder iBinder) {
                this.f19587a = iBinder;
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f19587a;
            }

            @Override // com.google.android.gms.common.internal.AbstractC2887s
            /* renamed from: a */
            public final void mo18830a(AbstractC2885r rVar, GetServiceRequest getServiceRequest) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
                    obtain.writeStrongBinder(rVar != null ? rVar.asBinder() : null);
                    if (getServiceRequest != null) {
                        obtain.writeInt(1);
                        getServiceRequest.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.f19587a.transact(46, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:63:0x00ed  */
        @Override // android.os.Binder
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean onTransact(int r4, android.os.Parcel r5, android.os.Parcel r6, int r7) throws android.os.RemoteException {
            /*
                Method dump skipped, instructions count: 300
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.internal.AbstractC2887s.AbstractBinderC2888a.onTransact(int, android.os.Parcel, android.os.Parcel, int):boolean");
        }
    }
}
