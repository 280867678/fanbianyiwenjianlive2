package com.google.android.gms.common.api.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.base.BinderC3038b;
import com.google.android.gms.internal.base.C3037a;
import com.google.android.gms.internal.base.C3039c;

/* renamed from: com.google.android.gms.common.api.internal.i */
/* loaded from: classes.dex */
public interface AbstractC2700i extends IInterface {

    /* renamed from: com.google.android.gms.common.api.internal.i$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC2701a extends BinderC3038b implements AbstractC2700i {
        public AbstractBinderC2701a() {
            super("com.google.android.gms.common.api.internal.IStatusCallback");
        }

        /* renamed from: com.google.android.gms.common.api.internal.i$a$a */
        /* loaded from: classes.dex */
        public static class C2702a extends C3037a implements AbstractC2700i {
            C2702a(IBinder iBinder) {
                super(iBinder, "com.google.android.gms.common.api.internal.IStatusCallback");
            }

            @Override // com.google.android.gms.common.api.internal.AbstractC2700i
            /* renamed from: a */
            public final void mo19374a(Status status) throws RemoteException {
                Parcel a = m18253a();
                C3039c.m18247a(a, status);
                m18250c(1, a);
            }
        }

        /* renamed from: a */
        public static AbstractC2700i m19411a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.api.internal.IStatusCallback");
            if (queryLocalInterface instanceof AbstractC2700i) {
                return (AbstractC2700i) queryLocalInterface;
            }
            return new C2702a(iBinder);
        }

        @Override // com.google.android.gms.internal.base.BinderC3038b
        /* renamed from: a */
        protected boolean mo15628a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i != 1) {
                return false;
            }
            mo19374a((Status) C3039c.m18248a(parcel, Status.CREATOR));
            return true;
        }
    }

    /* renamed from: a */
    void mo19374a(Status status) throws RemoteException;
}
