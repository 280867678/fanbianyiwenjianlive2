package com.google.android.gms.dynamic;

import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.internal.p217b.BinderC3394b;
import com.google.android.gms.internal.p217b.C3393a;

/* renamed from: com.google.android.gms.dynamic.d */
/* loaded from: classes.dex */
public interface AbstractC3352d extends IInterface {

    /* renamed from: com.google.android.gms.dynamic.d$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC3353a extends BinderC3394b implements AbstractC3352d {

        /* renamed from: com.google.android.gms.dynamic.d$a$a */
        /* loaded from: classes.dex */
        public static class C3354a extends C3393a implements AbstractC3352d {
            C3354a(IBinder iBinder) {
                super(iBinder, "com.google.android.gms.dynamic.IObjectWrapper");
            }
        }

        public AbstractBinderC3353a() {
            super("com.google.android.gms.dynamic.IObjectWrapper");
        }

        /* renamed from: a */
        public static AbstractC3352d m20935a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamic.IObjectWrapper");
            if (queryLocalInterface instanceof AbstractC3352d) {
                return (AbstractC3352d) queryLocalInterface;
            }
            return new C3354a(iBinder);
        }
    }
}
