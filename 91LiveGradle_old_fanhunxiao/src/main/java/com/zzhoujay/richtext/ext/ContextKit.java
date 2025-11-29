package com.zzhoujay.richtext.ext;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;

public class ContextKit {
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0018 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0015  */
    public static Activity getActivity(Context context) {
        boolean z;
        if (context == null) {
            return null;
        }
        while (true) {
            z = context instanceof Activity;
            if (!z && (context instanceof ContextWrapper)) {
                context = ((ContextWrapper) context).getBaseContext();
            } else if (!z) {
                return (Activity) context;
            } else {
                return null;
            }
        }
        if (!z) {
        }
    }

    public static boolean activityIsAlive(Context context) {
        Activity activity = getActivity(context);
        if (activity == null || activity.isFinishing()) {
            return false;
        }
        if (Build.VERSION.SDK_INT < 17 || !activity.isDestroyed()) {
            return true;
        }
        return false;
    }
}
