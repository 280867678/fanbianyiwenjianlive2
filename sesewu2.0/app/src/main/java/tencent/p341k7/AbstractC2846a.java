package tencent.p341k7;

import android.os.IBinder;
import android.os.IInterface;
import tencent.p434n7.BinderC3412b;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.k7.a */
/* loaded from: classes.dex */
public interface AbstractC2846a extends IInterface {

    /* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
    /* renamed from: tencent.k7.a$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC2847a extends BinderC3412b implements AbstractC2846a {
        public AbstractBinderC2847a() {
            super("com.google.android.gms.dynamic.IObjectWrapper");
        }

        /* renamed from: B */
        public static AbstractC2846a m7447B(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamic.IObjectWrapper");
            return queryLocalInterface instanceof AbstractC2846a ? (AbstractC2846a) queryLocalInterface : new C2849c(iBinder);
        }
    }
}
