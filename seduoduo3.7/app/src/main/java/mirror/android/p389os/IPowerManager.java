package mirror.android.p389os;

import android.os.IBinder;
import android.os.IInterface;
import mirror.MethodParams;
import mirror.RefClass;
import mirror.RefStaticMethod;

/* renamed from: mirror.android.os.IPowerManager */
/* loaded from: classes.dex */
public class IPowerManager {
    public static Class<?> TYPE = RefClass.load(IPowerManager.class, "android.os.IPowerManager");

    /* renamed from: mirror.android.os.IPowerManager$Stub */
    /* loaded from: classes.dex */
    public static class Stub {
        public static Class<?> TYPE = RefClass.load(Stub.class, "android.os.IPowerManager$Stub");
        @MethodParams({IBinder.class})
        public static RefStaticMethod<IInterface> asInterface;
    }
}
