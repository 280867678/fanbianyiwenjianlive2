package com.seven.movie.commonres.utils;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import timber.log.Timber;

/* loaded from: classes10.dex */
public class ChangeIconUtils {
    public static final String START_LAUNCHER = "start_launcher";

    public static void disableComponent(Activity activity, ComponentName componentName) {
        PackageManager packageManager = activity.getPackageManager();
        if (2 == packageManager.getComponentEnabledSetting(componentName)) {
            Timber.Tree tag = Timber.tag("kkk");
            tag.mo21e("disableComponent = " + componentName.getClassName() + "", new Object[0]);
            return;
        }
        packageManager.setComponentEnabledSetting(componentName, 2, 1);
    }

    public static void enableComponent(Activity activity, ComponentName componentName) {
        PackageManager packageManager = activity.getPackageManager();
        if (1 == packageManager.getComponentEnabledSetting(componentName)) {
            Timber.Tree tag = Timber.tag("kkk");
            tag.mo21e("enableComponent = " + componentName.getClassName() + "", new Object[0]);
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
        SessionManager sessionManager = SessionManager.getDefault();
        sessionManager.putCommonCache(ApiConstant.SET_ICON, i + "");
        String[] stringArray = activity.getResources().getStringArray(C4053R.array.set_icon_list);
        for (int i2 = 0; i2 < stringArray.length; i2++) {
            if (i2 != i) {
                disableComponent(activity, new ComponentName(activity, stringArray[i2]));
            }
        }
        SessionManager.getDefault().putCommonCache(START_LAUNCHER, stringArray[i]);
        enableComponent(activity, new ComponentName(activity, stringArray[i]));
    }

    public static int getSetIconPosition() {
        try {
            return Integer.valueOf(SessionManager.getDefault().getCommonCache(ApiConstant.SET_ICON)).intValue();
        } catch (Exception unused) {
            return 0;
        }
    }

    public static String getLauncherClass() {
        String commonCache = SessionManager.getDefault().getCommonCache(START_LAUNCHER);
        return TextUtils.isEmpty(commonCache) ? AppManager.getAppManager().getTopActivity().getResources().getStringArray(C4053R.array.set_icon_list)[0] : commonCache;
    }

    public static boolean isjoinChangeIcon() {
        return TextUtils.isEmpty(SessionManager.getDefault().getCommonCache(ApiConstant.JOIN_ICON));
    }
}
