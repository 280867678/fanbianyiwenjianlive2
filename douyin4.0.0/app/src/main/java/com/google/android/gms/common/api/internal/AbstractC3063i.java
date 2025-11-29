package com.google.android.gms.common.api.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.base.BinderC3401b;
import com.google.android.gms.internal.base.C3400a;
import com.google.android.gms.internal.base.C3402c;

/* renamed from: com.google.android.gms.common.api.internal.i */
/* loaded from: classes.dex */
public interface AbstractC3063i extends IInterface {

    /* renamed from: com.google.android.gms.common.api.internal.i$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC3064a extends BinderC3401b implements AbstractC3063i {
        public AbstractBinderC3064a() {
            super("com.google.android.gms.common.api.internal.IStatusCallback");
        }

        /* renamed from: com.google.android.gms.common.api.internal.i$a$a */
        /* loaded from: classes.dex */
        public static class C3065a extends C3400a implements AbstractC3063i {
            C3065a(IBinder iBinder) {
                super(iBinder, "com.google.android.gms.common.api.internal.IStatusCallback");
            }

            @Override // com.google.android.gms.common.api.internal.AbstractC3063i
            /* renamed from: a */
            public final void mo21959a(Status status) throws RemoteException {
                Parcel a = m20838a();
                C3402c.m20832a(a, status);
                m20835c(1, a);
            }
        }

        /* renamed from: a */
        public static AbstractC3063i m21996a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.api.internal.IStatusCallback");
            if (queryLocalInterface instanceof AbstractC3063i) {
                return (AbstractC3063i) queryLocalInterface;
            }
            return new C3065a(iBinder);
        }

        @Override // com.google.android.gms.internal.base.BinderC3401b
        /* renamed from: a */
        protected boolean mo18213a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i != 1) {
                return false;
            }
            mo21959a((Status) C3402c.m20833a(parcel, Status.CREATOR));
            return true;
        }
    }

    /* renamed from: a */
    void mo21959a(Status status) throws RemoteException;
}
