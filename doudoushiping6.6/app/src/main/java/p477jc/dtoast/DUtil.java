package p477jc.dtoast;

import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;

/* renamed from: jc.dtoast.DUtil */
/* loaded from: classes3.dex */
public class DUtil {
    private static final String KEY_MIUI_INTERNAL_STORAGE = "ro.miui.internal.storage";
    private static final String KEY_MIUI_VERSION_CODE = "ro.miui.ui.version.code";
    private static final String KEY_MIUI_VERSION_NAME = "ro.miui.ui.version.name";
    private static int OS_MIUI = -1;
    protected static boolean enableLog;

    public static void log(String str) {
        if (enableLog && !TextUtils.isEmpty(str)) {
            Log.d("DToast", str);
        }
    }

    public static boolean isWhiteList() {
        return isMIUI() || is1707A01();
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0036, code lost:
        if (android.text.TextUtils.isEmpty(getSystemProperty(p477jc.dtoast.DUtil.KEY_MIUI_INTERNAL_STORAGE, "")) == false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0068, code lost:
        if (r0.getProperty(p477jc.dtoast.DUtil.KEY_MIUI_INTERNAL_STORAGE, null) == null) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean isMIUI() {
        /*
            java.lang.String r0 = ""
            int r1 = p477jc.dtoast.DUtil.OS_MIUI
            r2 = 1
            r3 = 0
            r4 = -1
            if (r1 == r4) goto Le
            if (r1 != r2) goto Lc
            goto Ld
        Lc:
            r2 = 0
        Ld:
            return r2
        Le:
            int r1 = android.os.Build.VERSION.SDK_INT
            r4 = 25
            java.lang.String r5 = "ro.miui.internal.storage"
            java.lang.String r6 = "ro.miui.ui.version.name"
            java.lang.String r7 = "ro.miui.ui.version.code"
            if (r1 <= r4) goto L3f
            java.lang.String r1 = getSystemProperty(r7, r0)     // Catch: java.lang.Exception -> L3a
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Exception -> L3a
            if (r1 == 0) goto L38
            java.lang.String r1 = getSystemProperty(r6, r0)     // Catch: java.lang.Exception -> L3a
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Exception -> L3a
            if (r1 == 0) goto L38
            java.lang.String r0 = getSystemProperty(r5, r0)     // Catch: java.lang.Exception -> L3a
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Exception -> L3a
            if (r0 != 0) goto L6b
        L38:
            r3 = 1
            goto L6b
        L3a:
            r0 = move-exception
            r0.printStackTrace()
            goto L6b
        L3f:
            java.util.Properties r0 = new java.util.Properties
            r0.<init>()
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch: java.io.IOException -> L6e
            java.io.File r4 = new java.io.File     // Catch: java.io.IOException -> L6e
            java.io.File r8 = android.os.Environment.getRootDirectory()     // Catch: java.io.IOException -> L6e
            java.lang.String r9 = "build.prop"
            r4.<init>(r8, r9)     // Catch: java.io.IOException -> L6e
            r1.<init>(r4)     // Catch: java.io.IOException -> L6e
            r0.load(r1)     // Catch: java.io.IOException -> L6e
            r1 = 0
            java.lang.String r4 = r0.getProperty(r7, r1)
            if (r4 != 0) goto L38
            java.lang.String r4 = r0.getProperty(r6, r1)
            if (r4 != 0) goto L38
            java.lang.String r0 = r0.getProperty(r5, r1)
            if (r0 == 0) goto L6b
            goto L38
        L6b:
            p477jc.dtoast.DUtil.OS_MIUI = r3
            return r3
        L6e:
            r0 = move-exception
            r0.printStackTrace()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p477jc.dtoast.DUtil.isMIUI():boolean");
    }

    private static String getSystemProperty(String str, String str2) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, str2);
        } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | NoSuchMethodException | InvocationTargetException unused) {
            return str2;
        }
    }

    private static boolean is360() {
        String upperCase = Build.MANUFACTURER.toUpperCase();
        return "360".equals(upperCase) || "QIKU".equals(upperCase);
    }

    private static boolean is1707A01() {
        return is360() && "1707-A01".equals(Build.MODEL.toUpperCase());
    }
}
