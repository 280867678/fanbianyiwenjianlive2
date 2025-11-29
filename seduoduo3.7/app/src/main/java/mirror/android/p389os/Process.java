package mirror.android.p389os;

import mirror.MethodParams;
import mirror.RefClass;
import mirror.RefStaticMethod;

/* renamed from: mirror.android.os.Process */
/* loaded from: classes.dex */
public class Process {
    public static Class<?> TYPE = android.os.Process.class;
    @MethodParams({String.class})
    public static RefStaticMethod<Void> setArgV0;

    static {
        RefClass.load(Process.class, android.os.Process.class);
    }
}
