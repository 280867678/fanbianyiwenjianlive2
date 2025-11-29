package com.google.android.gms.dynamic;

import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.internal.p197b.BinderC3031b;
import com.google.android.gms.internal.p197b.C3030a;

/* renamed from: com.google.android.gms.dynamic.d */
/* loaded from: classes.dex */
public interface AbstractC2989d extends IInterface {

    /* renamed from: com.google.android.gms.dynamic.d$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC2990a extends BinderC3031b implements AbstractC2989d {

        /* renamed from: com.google.android.gms.dynamic.d$a$a */
        /* loaded from: classes.dex */
        public static class C2991a extends C3030a implements AbstractC2989d {
            C2991a(IBinder iBinder) {
                super(iBinder, "com.google.android.gms.dynamic.IObjectWrapper");
            }
        }

        public AbstractBinderC2990a() {
            super("com.google.android.gms.dynamic.IObjectWrapper");
        }

        /* renamed from: a */
        public static AbstractC2989d m18350a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamic.IObjectWrapper");
            if (queryLocalInterface instanceof AbstractC2989d) {
                return (AbstractC2989d) queryLocalInterface;
            }
            return new C2991a(iBinder);
        }
    }
}
