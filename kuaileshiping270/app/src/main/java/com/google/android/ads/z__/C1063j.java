package com.google.android.ads.z__;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Intent;
import android.os.Build;
import android.view.View;
import androidx.appcompat.widget.ActivityChooserModel;
import androidx.exifinterface.media.ExifInterface;

/* renamed from: com.google.android.ads.z__.j */
/* loaded from: classes8.dex */
public class C1063j {
    /* renamed from: a */
    private static long m1004a(Activity activity) {
        for (ActivityManager.AppTask appTask : ((ActivityManager) activity.getSystemService(ActivityChooserModel.ATTRIBUTE_ACTIVITY)).getAppTasks()) {
            ActivityManager.RecentTaskInfo taskInfo = appTask.getTaskInfo();
            if (taskInfo.persistentId == activity.getTaskId()) {
                return taskInfo.numActivities;
            }
        }
        return -3L;
    }

    /* renamed from: a */
    public static Object[] m1003a(View view, Activity activity, boolean z) {
        if (activity == null) {
            activity = C1061h.m1008a(view);
        }
        if (activity == null) {
            return new Object[]{-2L, -2L, ExifInterface.LONGITUDE_EAST};
        }
        Intent intent = activity.getIntent();
        long flags = intent != null ? intent.getFlags() : -3L;
        long b = Build.VERSION.SDK_INT < 23 ? m1002b(activity) : m1004a(activity);
        String str = null;
        if (z) {
            str = activity.getClass().getSimpleName();
            if (str.length() > 32) {
                str = str.substring(str.length() - 32);
            }
        }
        return new Object[]{Long.valueOf(flags), Long.valueOf(b), str};
    }

    /* renamed from: b */
    private static long m1002b(Activity activity) {
        try {
            for (ActivityManager.RunningTaskInfo runningTaskInfo : ((ActivityManager) activity.getSystemService(ActivityChooserModel.ATTRIBUTE_ACTIVITY)).getRunningTasks(Integer.MAX_VALUE)) {
                if (runningTaskInfo.id == activity.getTaskId()) {
                    return runningTaskInfo.numActivities;
                }
            }
            return -3L;
        } catch (SecurityException e) {
            return -4L;
        }
    }
}
