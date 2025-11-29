package com.google.android.exoplayer2.util;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.KeyEvent;

/* loaded from: classes3.dex */
public interface Oooo000 extends IInterface {

    /* loaded from: classes3.dex */
    public static abstract class OooO00o extends Binder implements Oooo000 {

        /* renamed from: com.google.android.exoplayer2.util.Oooo000$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        public static class C3009OooO00o implements Oooo000 {
            public IBinder OooO0Oo;

            public C3009OooO00o(IBinder iBinder) {
                this.OooO0Oo = iBinder;
            }

            @Override // com.google.android.exoplayer2.util.Oooo000
            public boolean OooO(KeyEvent keyEvent) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    boolean z = true;
                    if (keyEvent != null) {
                        obtain.writeInt(1);
                        keyEvent.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.OooO0Oo.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    if (obtain2.readInt() == 0) {
                        z = false;
                    }
                    return z;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.google.android.exoplayer2.util.Oooo000
            public void OooO0o0(OooOo oooOo) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    obtain.writeStrongBinder(oooOo != null ? oooOo.asBinder() : null);
                    this.OooO0Oo.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.OooO0Oo;
            }
        }

        public static Oooo000 OooOOoo(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
            if (queryLocalInterface == null || !(queryLocalInterface instanceof Oooo000)) {
                return new C3009OooO00o(iBinder);
            }
            return (Oooo000) queryLocalInterface;
        }
    }

    boolean OooO(KeyEvent keyEvent) throws RemoteException;

    void OooO0o0(OooOo oooOo) throws RemoteException;
}
