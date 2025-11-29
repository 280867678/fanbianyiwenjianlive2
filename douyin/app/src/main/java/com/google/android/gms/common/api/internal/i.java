package com.google.android.gms.common.api.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.base.b;
import com.google.android.gms.internal.base.c;

/* loaded from: classes.dex */
public interface i extends IInterface {
    void a(Status status) throws RemoteException;

    /* loaded from: classes.dex */
    public static abstract class a extends b implements i {

        /* renamed from: com.google.android.gms.common.api.internal.i$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0217a extends com.google.android.gms.internal.base.a implements i {
            C0217a(IBinder iBinder) {
                super(iBinder, "com.google.android.gms.common.api.internal.IStatusCallback");
            }

            @Override // com.google.android.gms.common.api.internal.i
            public final void a(Status status) throws RemoteException {
                Parcel v = v();
                c.a(v, status);
                c(1, v);
            }
        }

        public a() {
            super("com.google.android.gms.common.api.internal.IStatusCallback");
        }

        public static i a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.api.internal.IStatusCallback");
            if (queryLocalInterface instanceof i) {
                return (i) queryLocalInterface;
            }
            return new C0217a(iBinder);
        }

        @Override // com.google.android.gms.internal.base.b
        protected boolean a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i != 1) {
                return false;
            }
            a((Status) c.a(parcel, Status.CREATOR));
            return true;
        }
    }
}
