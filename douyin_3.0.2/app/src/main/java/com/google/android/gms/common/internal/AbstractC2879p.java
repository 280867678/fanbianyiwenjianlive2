package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.p197b.BinderC3031b;
import com.google.android.gms.internal.p197b.C3030a;
import com.google.android.gms.internal.p197b.C3032c;

/* renamed from: com.google.android.gms.common.internal.p */
/* loaded from: classes.dex */
public interface AbstractC2879p extends IInterface {

    /* renamed from: com.google.android.gms.common.internal.p$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC2880a extends BinderC3031b implements AbstractC2879p {
        public AbstractBinderC2880a() {
            super("com.google.android.gms.common.internal.IAccountAccessor");
        }

        /* renamed from: com.google.android.gms.common.internal.p$a$a */
        /* loaded from: classes.dex */
        public static class C2881a extends C3030a implements AbstractC2879p {
            C2881a(IBinder iBinder) {
                super(iBinder, "com.google.android.gms.common.internal.IAccountAccessor");
            }

            @Override // com.google.android.gms.common.internal.AbstractC2879p
            /* renamed from: a */
            public final Account mo18836a() throws RemoteException {
                Parcel a = m18266a(2, m18263s());
                Account account = (Account) C3032c.m18259a(a, Account.CREATOR);
                a.recycle();
                return account;
            }
        }

        /* renamed from: a */
        public static AbstractC2879p m18837a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            if (queryLocalInterface instanceof AbstractC2879p) {
                return (AbstractC2879p) queryLocalInterface;
            }
            return new C2881a(iBinder);
        }

        @Override // com.google.android.gms.internal.p197b.BinderC3031b
        /* renamed from: a */
        protected final boolean mo18262a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i != 2) {
                return false;
            }
            Account a = mo18836a();
            parcel2.writeNoException();
            C3032c.m18256b(parcel2, a);
            return true;
        }
    }

    /* renamed from: a */
    Account mo18836a() throws RemoteException;
}
