package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.internal.p197b.BinderC3031b;
import com.google.android.gms.internal.p197b.C3030a;

/* renamed from: com.google.android.gms.common.internal.q */
/* loaded from: classes.dex */
public interface AbstractC2882q extends IInterface {

    /* renamed from: com.google.android.gms.common.internal.q$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC2883a extends BinderC3031b implements AbstractC2882q {
        public AbstractBinderC2883a() {
            super("com.google.android.gms.common.internal.ICancelToken");
        }

        /* renamed from: com.google.android.gms.common.internal.q$a$a */
        /* loaded from: classes.dex */
        public static class C2884a extends C3030a implements AbstractC2882q {
            C2884a(IBinder iBinder) {
                super(iBinder, "com.google.android.gms.common.internal.ICancelToken");
            }

            @Override // com.google.android.gms.common.internal.AbstractC2882q
            /* renamed from: a */
            public final void mo18834a() throws RemoteException {
                m18264c(2, m18263s());
            }
        }

        /* renamed from: a */
        public static AbstractC2882q m18835a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.ICancelToken");
            if (queryLocalInterface instanceof AbstractC2882q) {
                return (AbstractC2882q) queryLocalInterface;
            }
            return new C2884a(iBinder);
        }
    }

    /* renamed from: a */
    void mo18834a() throws RemoteException;
}
