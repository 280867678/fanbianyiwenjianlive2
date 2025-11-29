package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.common.zzb;
import com.google.android.gms.internal.common.zzc;

/* loaded from: classes.dex */
public interface IAccountAccessor extends IInterface {
    /* renamed from: q */
    Account mo24869q() throws RemoteException;

    /* loaded from: classes.dex */
    public static abstract class Stub extends zzb implements IAccountAccessor {

        /* loaded from: classes.dex */
        public static class zza extends com.google.android.gms.internal.common.zza implements IAccountAccessor {
            public zza(IBinder iBinder) {
                super(iBinder, "com.google.android.gms.common.internal.IAccountAccessor");
            }

            @Override // com.google.android.gms.common.internal.IAccountAccessor
            /* renamed from: q */
            public final Account mo24869q() throws RemoteException {
                Parcel a = m24638a(2, m24637b());
                Account account = (Account) zzc.m24633a(a, Account.CREATOR);
                a.recycle();
                return account;
            }
        }

        public Stub() {
            super("com.google.android.gms.common.internal.IAccountAccessor");
        }

        /* renamed from: a */
        public static IAccountAccessor m24870a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            if (queryLocalInterface instanceof IAccountAccessor) {
                return (IAccountAccessor) queryLocalInterface;
            }
            return new zza(iBinder);
        }

        @Override // com.google.android.gms.internal.common.zzb
        /* renamed from: a */
        public final boolean mo24636a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i != 2) {
                return false;
            }
            Account q = mo24869q();
            parcel2.writeNoException();
            zzc.m24630b(parcel2, q);
            return true;
        }
    }
}
