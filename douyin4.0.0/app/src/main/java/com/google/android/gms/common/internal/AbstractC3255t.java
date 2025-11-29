package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.base.BinderC3401b;
import com.google.android.gms.internal.base.C3400a;
import com.google.android.gms.internal.base.C3402c;

/* renamed from: com.google.android.gms.common.internal.t */
/* loaded from: classes.dex */
public interface AbstractC3255t extends IInterface {

    /* renamed from: com.google.android.gms.common.internal.t$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC3256a extends BinderC3401b implements AbstractC3255t {
        public AbstractBinderC3256a() {
            super("com.google.android.gms.common.internal.IResolveAccountCallbacks");
        }

        /* renamed from: com.google.android.gms.common.internal.t$a$a */
        /* loaded from: classes.dex */
        public static class C3257a extends C3400a implements AbstractC3255t {
            C3257a(IBinder iBinder) {
                super(iBinder, "com.google.android.gms.common.internal.IResolveAccountCallbacks");
            }

            @Override // com.google.android.gms.common.internal.AbstractC3255t
            /* renamed from: a */
            public void mo21278a(ResolveAccountResponse resolveAccountResponse) throws RemoteException {
                Parcel a = m20838a();
                C3402c.m20832a(a, resolveAccountResponse);
                m20836b(2, a);
            }
        }

        /* renamed from: a */
        public static AbstractC3255t m21279a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IResolveAccountCallbacks");
            if (queryLocalInterface instanceof AbstractC3255t) {
                return (AbstractC3255t) queryLocalInterface;
            }
            return new C3257a(iBinder);
        }

        @Override // com.google.android.gms.internal.base.BinderC3401b
        /* renamed from: a */
        protected boolean mo18213a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i != 2) {
                return false;
            }
            mo21278a((ResolveAccountResponse) C3402c.m20833a(parcel, ResolveAccountResponse.CREATOR));
            parcel2.writeNoException();
            return true;
        }
    }

    /* renamed from: a */
    void mo21278a(ResolveAccountResponse resolveAccountResponse) throws RemoteException;
}
