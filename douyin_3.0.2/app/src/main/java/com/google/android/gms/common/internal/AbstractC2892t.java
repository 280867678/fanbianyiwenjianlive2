package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.base.BinderC3038b;
import com.google.android.gms.internal.base.C3037a;
import com.google.android.gms.internal.base.C3039c;

/* renamed from: com.google.android.gms.common.internal.t */
/* loaded from: classes.dex */
public interface AbstractC2892t extends IInterface {

    /* renamed from: com.google.android.gms.common.internal.t$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC2893a extends BinderC3038b implements AbstractC2892t {
        public AbstractBinderC2893a() {
            super("com.google.android.gms.common.internal.IResolveAccountCallbacks");
        }

        /* renamed from: com.google.android.gms.common.internal.t$a$a */
        /* loaded from: classes.dex */
        public static class C2894a extends C3037a implements AbstractC2892t {
            C2894a(IBinder iBinder) {
                super(iBinder, "com.google.android.gms.common.internal.IResolveAccountCallbacks");
            }

            @Override // com.google.android.gms.common.internal.AbstractC2892t
            /* renamed from: a */
            public void mo18693a(ResolveAccountResponse resolveAccountResponse) throws RemoteException {
                Parcel a = m18253a();
                C3039c.m18247a(a, resolveAccountResponse);
                m18251b(2, a);
            }
        }

        /* renamed from: a */
        public static AbstractC2892t m18694a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IResolveAccountCallbacks");
            if (queryLocalInterface instanceof AbstractC2892t) {
                return (AbstractC2892t) queryLocalInterface;
            }
            return new C2894a(iBinder);
        }

        @Override // com.google.android.gms.internal.base.BinderC3038b
        /* renamed from: a */
        protected boolean mo15628a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i != 2) {
                return false;
            }
            mo18693a((ResolveAccountResponse) C3039c.m18248a(parcel, ResolveAccountResponse.CREATOR));
            parcel2.writeNoException();
            return true;
        }
    }

    /* renamed from: a */
    void mo18693a(ResolveAccountResponse resolveAccountResponse) throws RemoteException;
}
