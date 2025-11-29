package io.agora.rtc.utils;

import android.content.Context;
import android.os.Process;
import android.view.WindowManager;
import com.yanzhenjie.permission.Permission;
import io.agora.rtc.internal.RtcEngineImpl;

public class AgoraUtils {
    private static final String TAG = "AgoraUtils";

    public static boolean ensureNativeLibsInitialized() {
        return RtcEngineImpl.initializeNativeLibs();
    }

    public static int getFrameOrientation(int i, int i2, boolean z, boolean z2) {
        if (!z) {
            return ((i2 - i) + 360) % 360;
        }
        i2 = (i2 + i) % 360;
        if (z2) {
            return (360 - i2) % 360;
        }
        return i2;
    }

    public static int getDisplayRotation(Context context) {
        context = ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRotation();
        if (context == null) {
            return 0;
        }
        if (context == 1) {
            return 90;
        }
        if (context != 2) {
            return context != 3 ? 0 : 270;
        } else {
            return 180;
        }
    }

    public static String getAppStorageDir(Context context) {
        if (context == null) {
            return null;
        }
        if (context.checkPermission(Permission.READ_EXTERNAL_STORAGE, Process.myPid(), Process.myUid()) != 0) {
            return null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("/sdcard/");
        stringBuilder.append(context.getApplicationInfo().packageName);
        return stringBuilder.toString();
    }
}
