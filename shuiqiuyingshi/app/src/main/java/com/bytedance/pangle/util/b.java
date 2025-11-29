package com.bytedance.pangle.util;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.sdk.openadsdk.downloadnew.core.TTDownloadField;
import java.io.File;
import java.util.List;

/* loaded from: classes7.dex */
public final class b {

    /* renamed from: a */
    private static final char[] f1019a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: b */
    private static String f1020b;

    public static boolean a() {
        try {
            return (Zeus.getAppApplication().getApplicationInfo().flags & 2) != 0;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean a(Context context) {
        List<ActivityManager.RunningTaskInfo> runningTasks;
        ComponentName componentName;
        String packageName = context.getPackageName();
        return !TextUtils.isEmpty(packageName) && (runningTasks = ((ActivityManager) context.getSystemService(TTDownloadField.TT_ACTIVITY)).getRunningTasks(1)) != null && !runningTasks.isEmpty() && (componentName = runningTasks.get(0).topActivity) != null && packageName.equals(componentName.getPackageName());
    }

    public static String b(Context context) {
        if (f1020b == null) {
            File file = new File(context.getApplicationInfo().sourceDir);
            String[] a2 = com.bytedance.pangle.util.a.b.a(file);
            if (TextUtils.isEmpty(a2[0])) {
                a2 = com.bytedance.pangle.util.a.a.a(file);
            }
            String str = a2[0];
            f1020b = str;
            if (TextUtils.isEmpty(str)) {
                ZeusLogger.e(ZeusLogger.TAG_INIT, "getHostIdentity failed. Reason: " + a2[2]);
            }
        }
        return f1020b;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x000f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String b1648608942693dc(String str) {
        while (true) {
            char c = 'J';
            char c2 = '7';
            while (true) {
                switch (c) {
                    case 'H':
                        break;
                    case 'I':
                        switch (c2) {
                            case '^':
                                break;
                            case '_':
                            case '`':
                                break;
                            default:
                                switch (c2) {
                                }
                        }
                        c = 'I';
                        c2 = '`';
                        break;
                    case 'J':
                        switch (c2) {
                        }
                        c = 'I';
                        c2 = '`';
                        break;
                    default:
                        c = 'H';
                }
            }
        }
        char[] charArray = str.toCharArray();
        for (int i = 0; i < charArray.length; i++) {
            charArray[i] = (char) (charArray[i] ^ i);
        }
        return new String(charArray);
    }
}
