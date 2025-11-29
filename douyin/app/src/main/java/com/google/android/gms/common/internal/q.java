package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import c.c.a.a.d.b.b;

/* loaded from: classes.dex */
public interface q extends IInterface {

    /* loaded from: classes.dex */
    public static abstract class a extends b implements q {

        /* renamed from: com.google.android.gms.common.internal.q$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0220a extends c.c.a.a.d.b.a implements q {
            C0220a(IBinder iBinder) {
                super(iBinder, "com.google.android.gms.common.internal.ICancelToken");
            }

            @Override // com.google.android.gms.common.internal.q
            public final void cancel() throws RemoteException {
                c(2, zza());
            }
        }

        public a() {
            super("com.google.android.gms.common.internal.ICancelToken");
        }

        public static q a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.ICancelToken");
            if (queryLocalInterface instanceof q) {
                return (q) queryLocalInterface;
            }
            return new C0220a(iBinder);
        }
    }

    void cancel() throws RemoteException;
}
