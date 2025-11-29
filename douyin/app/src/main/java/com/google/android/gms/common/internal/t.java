package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.base.b;
import com.google.android.gms.internal.base.c;

/* loaded from: classes.dex */
public interface t extends IInterface {
    void a(ResolveAccountResponse resolveAccountResponse) throws RemoteException;

    /* loaded from: classes.dex */
    public static abstract class a extends b implements t {

        /* renamed from: com.google.android.gms.common.internal.t$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0222a extends com.google.android.gms.internal.base.a implements t {
            C0222a(IBinder iBinder) {
                super(iBinder, "com.google.android.gms.common.internal.IResolveAccountCallbacks");
            }

            @Override // com.google.android.gms.common.internal.t
            public void a(ResolveAccountResponse resolveAccountResponse) throws RemoteException {
                Parcel v = v();
                c.a(v, resolveAccountResponse);
                b(2, v);
            }
        }

        public a() {
            super("com.google.android.gms.common.internal.IResolveAccountCallbacks");
        }

        public static t a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IResolveAccountCallbacks");
            if (queryLocalInterface instanceof t) {
                return (t) queryLocalInterface;
            }
            return new C0222a(iBinder);
        }

        @Override // com.google.android.gms.internal.base.b
        protected boolean a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i != 2) {
                return false;
            }
            a((ResolveAccountResponse) c.a(parcel, ResolveAccountResponse.CREATOR));
            parcel2.writeNoException();
            return true;
        }
    }
}
