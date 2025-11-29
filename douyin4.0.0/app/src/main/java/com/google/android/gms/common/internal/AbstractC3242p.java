package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.p217b.BinderC3394b;
import com.google.android.gms.internal.p217b.C3393a;
import com.google.android.gms.internal.p217b.C3395c;

/* renamed from: com.google.android.gms.common.internal.p */
/* loaded from: classes.dex */
public interface AbstractC3242p extends IInterface {

    /* renamed from: com.google.android.gms.common.internal.p$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC3243a extends BinderC3394b implements AbstractC3242p {
        public AbstractBinderC3243a() {
            super("com.google.android.gms.common.internal.IAccountAccessor");
        }

        /* renamed from: com.google.android.gms.common.internal.p$a$a */
        /* loaded from: classes.dex */
        public static class C3244a extends C3393a implements AbstractC3242p {
            C3244a(IBinder iBinder) {
                super(iBinder, "com.google.android.gms.common.internal.IAccountAccessor");
            }

            @Override // com.google.android.gms.common.internal.AbstractC3242p
            /* renamed from: a */
            public final Account mo21421a() throws RemoteException {
                Parcel a = m20851a(2, m20848s());
                Account account = (Account) C3395c.m20844a(a, Account.CREATOR);
                a.recycle();
                return account;
            }
        }

        /* renamed from: a */
        public static AbstractC3242p m21422a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            if (queryLocalInterface instanceof AbstractC3242p) {
                return (AbstractC3242p) queryLocalInterface;
            }
            return new C3244a(iBinder);
        }

        @Override // com.google.android.gms.internal.p217b.BinderC3394b
        /* renamed from: a */
        protected final boolean mo20847a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i != 2) {
                return false;
            }
            Account a = mo21421a();
            parcel2.writeNoException();
            C3395c.m20841b(parcel2, a);
            return true;
        }
    }

    /* renamed from: a */
    Account mo21421a() throws RemoteException;
}
