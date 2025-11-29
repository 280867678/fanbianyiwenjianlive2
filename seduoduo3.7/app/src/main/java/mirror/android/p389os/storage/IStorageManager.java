package mirror.android.p389os.storage;

import android.os.IBinder;
import android.os.IInterface;
import mirror.MethodParams;
import mirror.RefClass;
import mirror.RefStaticMethod;

/* renamed from: mirror.android.os.storage.IStorageManager */
/* loaded from: classes.dex */
public class IStorageManager {
    public static Class<?> Class = RefClass.load(IStorageManager.class, "android.os.storage.IStorageManager");

    /* renamed from: mirror.android.os.storage.IStorageManager$Stub */
    /* loaded from: classes.dex */
    public static class Stub {
        public static Class<?> Class = RefClass.load(Stub.class, "android.os.storage.IStorageManager$Stub");
        @MethodParams({IBinder.class})
        public static RefStaticMethod<IInterface> asInterface;
    }
}
