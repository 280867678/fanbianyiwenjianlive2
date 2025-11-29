package mirror.android.p389os;

import mirror.RefClass;
import mirror.RefStaticObject;

/* renamed from: mirror.android.os.Build */
/* loaded from: classes.dex */
public class Build {
    public static RefStaticObject<String> DEVICE;
    public static RefStaticObject<String> SERIAL;
    public static RefStaticObject<String[]> SUPPORTED_ABIS;
    public static Class<?> TYPE = android.os.Build.class;

    static {
        RefClass.load(Build.class, android.os.Build.class);
    }
}
