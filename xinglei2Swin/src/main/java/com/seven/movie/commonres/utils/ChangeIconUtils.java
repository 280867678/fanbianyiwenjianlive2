package com.seven.movie.commonres.utils;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonres.R$array;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.entity.ISessionSysConfig;
import com.seven.movie.commonservice.cache.session.SessionManager;
import timber.log.Timber;

public class ChangeIconUtils {
    public static final String START_LAUNCHER = "start_launcher";

    public static void disableComponent(Activity activity, ComponentName componentName) {
        activity = activity.getPackageManager();
        if (2 == activity.getComponentEnabledSetting(componentName)) {
            activity = Timber.tag("kkk");
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("disableComponent = ");
            stringBuilder.append(componentName.getClassName());
            stringBuilder.append("");
            activity.e(stringBuilder.toString(), new Object[0]);
            return;
        }
        activity.setComponentEnabledSetting(componentName, 2, 1);
    }

    public static void enableComponent(Activity activity, ComponentName componentName) {
        PackageManager packageManager = activity.getPackageManager();
        if (1 == packageManager.getComponentEnabledSetting(componentName)) {
            activity = Timber.tag("kkk");
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("enableComponent = ");
            stringBuilder.append(componentName.getClassName());
            stringBuilder.append("");
            activity.e(stringBuilder.toString(), new Object[0]);
            return;
        }
        if (RomUtils.isSmartisan() || BrandUtils.isSmartisan()) {
            activity.startActivity(new Intent("android.settings.SETTINGS"));
        }
        packageManager.setComponentEnabledSetting(componentName, 1, 0);
    }

    public static void setIcon(Activity activity, int i) {
        if (i == getSetIconPosition()) {
            AppManager.getAppManager().appExit();
            return;
        }
        ISessionSysConfig iSessionSysConfig = SessionManager.getDefault();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(i);
        stringBuilder.append("");
        iSessionSysConfig.putCommonCache(ApiConstant.SET_ICON, stringBuilder.toString());
        String[] stringArray = activity.getResources().getStringArray(R$array.set_icon_list);
        for (int i2 = 0; i2 < stringArray.length; i2++) {
            if (i2 != i) {
                disableComponent(activity, new ComponentName(activity, stringArray[i2]));
            }
        }
        SessionManager.getDefault().putCommonCache(START_LAUNCHER, stringArray[i]);
        enableComponent(activity, new ComponentName(activity, stringArray[i]));
    }

    public static int getSetIconPosition() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = com.seven.movie.commonservice.cache.session.SessionManager.getDefault();	 Catch:{ Exception -> 0x0013 }
        r1 = "set_icon";	 Catch:{ Exception -> 0x0013 }
        r0 = r0.getCommonCache(r1);	 Catch:{ Exception -> 0x0013 }
        r0 = java.lang.Integer.valueOf(r0);	 Catch:{ Exception -> 0x0013 }
        r0 = r0.intValue();	 Catch:{ Exception -> 0x0013 }
        return r0;
    L_0x0013:
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.commonres.utils.ChangeIconUtils.getSetIconPosition():int");
    }

    public static String getLauncherClass() {
        String commonCache = SessionManager.getDefault().getCommonCache(START_LAUNCHER);
        return TextUtils.isEmpty(commonCache) ? AppManager.getAppManager().getTopActivity().getResources().getStringArray(R$array.set_icon_list)[0] : commonCache;
    }

    public static boolean isjoinChangeIcon() {
        return TextUtils.isEmpty(SessionManager.getDefault().getCommonCache(ApiConstant.JOIN_ICON));
    }
}
