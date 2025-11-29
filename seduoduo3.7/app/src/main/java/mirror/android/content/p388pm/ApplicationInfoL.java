package mirror.android.content.p388pm;

import android.content.pm.ApplicationInfo;
import mirror.RefClass;
import mirror.RefObject;

/* renamed from: mirror.android.content.pm.ApplicationInfoL */
/* loaded from: classes.dex */
public class ApplicationInfoL {
    public static Class<?> TYPE = ApplicationInfo.class;
    public static RefObject<String> primaryCpuAbi;
    public static RefObject<String> scanPublicSourceDir;
    public static RefObject<String> scanSourceDir;
    public static RefObject<String[]> splitPublicSourceDirs;
    public static RefObject<String[]> splitSourceDirs;

    static {
        RefClass.load(ApplicationInfoL.class, ApplicationInfo.class);
    }
}
