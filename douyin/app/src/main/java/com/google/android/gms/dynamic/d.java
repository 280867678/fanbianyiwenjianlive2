package com.google.android.gms.dynamic;

import android.os.IBinder;
import android.os.IInterface;
import c.c.a.a.d.b.b;

/* loaded from: classes.dex */
public interface d extends IInterface {

    /* loaded from: classes.dex */
    public static abstract class a extends b implements d {

        /* renamed from: com.google.android.gms.dynamic.d$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0227a extends c.c.a.a.d.b.a implements d {
            C0227a(IBinder iBinder) {
                super(iBinder, "com.google.android.gms.dynamic.IObjectWrapper");
            }
        }

        public a() {
            super("com.google.android.gms.dynamic.IObjectWrapper");
        }

        public static d a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamic.IObjectWrapper");
            if (queryLocalInterface instanceof d) {
                return (d) queryLocalInterface;
            }
            return new C0227a(iBinder);
        }
    }
}
