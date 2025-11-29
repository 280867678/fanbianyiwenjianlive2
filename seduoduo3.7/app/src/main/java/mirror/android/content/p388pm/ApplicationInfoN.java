package mirror.android.content.p388pm;

import android.content.pm.ApplicationInfo;
import mirror.RefClass;
import mirror.RefObject;

/* renamed from: mirror.android.content.pm.ApplicationInfoN */
/* loaded from: classes.dex */
public class ApplicationInfoN {
    public static Class<?> TYPE = ApplicationInfo.class;
    public static RefObject<String> credentialEncryptedDataDir;
    public static RefObject<String> credentialProtectedDataDir;
    public static RefObject<String> deviceEncryptedDataDir;
    public static RefObject<String> deviceProtectedDataDir;

    static {
        RefClass.load(ApplicationInfoN.class, ApplicationInfo.class);
    }
}
