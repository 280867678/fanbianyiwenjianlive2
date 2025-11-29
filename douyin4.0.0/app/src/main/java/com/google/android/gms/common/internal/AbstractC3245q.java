package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.internal.p217b.BinderC3394b;
import com.google.android.gms.internal.p217b.C3393a;

/* renamed from: com.google.android.gms.common.internal.q */
/* loaded from: classes.dex */
public interface AbstractC3245q extends IInterface {

    /* renamed from: com.google.android.gms.common.internal.q$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC3246a extends BinderC3394b implements AbstractC3245q {
        public AbstractBinderC3246a() {
            super("com.google.android.gms.common.internal.ICancelToken");
        }

        /* renamed from: com.google.android.gms.common.internal.q$a$a */
        /* loaded from: classes.dex */
        public static class C3247a extends C3393a implements AbstractC3245q {
            C3247a(IBinder iBinder) {
                super(iBinder, "com.google.android.gms.common.internal.ICancelToken");
            }

            @Override // com.google.android.gms.common.internal.AbstractC3245q
            /* renamed from: a */
            public final void mo21419a() throws RemoteException {
                m20849c(2, m20848s());
            }
        }

        /* renamed from: a */
        public static AbstractC3245q m21420a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.ICancelToken");
            if (queryLocalInterface instanceof AbstractC3245q) {
                return (AbstractC3245q) queryLocalInterface;
            }
            return new C3247a(iBinder);
        }
    }

    /* renamed from: a */
    void mo21419a() throws RemoteException;
}
