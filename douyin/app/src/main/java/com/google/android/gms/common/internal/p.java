package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import c.c.a.a.d.b.b;
import c.c.a.a.d.b.c;

/* loaded from: classes.dex */
public interface p extends IInterface {
    Account f() throws RemoteException;

    /* loaded from: classes.dex */
    public static abstract class a extends b implements p {

        /* renamed from: com.google.android.gms.common.internal.p$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0219a extends c.c.a.a.d.b.a implements p {
            C0219a(IBinder iBinder) {
                super(iBinder, "com.google.android.gms.common.internal.IAccountAccessor");
            }

            @Override // com.google.android.gms.common.internal.p
            public final Account f() throws RemoteException {
                Parcel a2 = a(2, zza());
                Account account = (Account) c.a(a2, Account.CREATOR);
                a2.recycle();
                return account;
            }
        }

        public a() {
            super("com.google.android.gms.common.internal.IAccountAccessor");
        }

        public static p a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            if (queryLocalInterface instanceof p) {
                return (p) queryLocalInterface;
            }
            return new C0219a(iBinder);
        }

        @Override // c.c.a.a.d.b.b
        protected final boolean a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i != 2) {
                return false;
            }
            Account f = f();
            parcel2.writeNoException();
            c.b(parcel2, f);
            return true;
        }
    }
}
