package com.vector.update_app.utils;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.ActivityManager.RunningAppProcessInfo;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.graphics.Bitmap;
import android.graphics.Bitmap.Config;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.net.Uri;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import androidx.annotation.NonNull;
import androidx.core.content.FileProvider;
import androidx.fragment.app.Fragment;
import com.vector.update_app.UpdateAppBean;
import com.vector.update_app.listener.ExceptionHandlerHelper;
import java.io.File;
import java.util.List;

public class AppUpdateUtils {
    public static final String IGNORE_VERSION = "ignore_version";
    private static final String PREFS_FILE = "update_app_config.xml";
    public static final int REQ_CODE_INSTALL_APP = 99;

    public static boolean isWifi(Context context) {
        context = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        if (context == null || context.getType() != 1) {
            return false;
        }
        return true;
    }

    public static File getAppFile(UpdateAppBean updateAppBean) {
        String apkName = getApkName(updateAppBean);
        String targetPath = updateAppBean.getTargetPath();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(File.separator);
        stringBuilder.append(updateAppBean.getNewVersion());
        updateAppBean = targetPath.concat(stringBuilder.toString());
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(File.separator);
        stringBuilder2.append(apkName);
        return new File(updateAppBean.concat(stringBuilder2.toString()));
    }

    @NonNull
    public static String getApkName(UpdateAppBean updateAppBean) {
        updateAppBean = updateAppBean.getApkFileUrl();
        updateAppBean = updateAppBean.substring(updateAppBean.lastIndexOf("/") + 1, updateAppBean.length());
        return !updateAppBean.endsWith(".apk") ? "temp.apk" : updateAppBean;
    }

    public static boolean appIsDownloaded(UpdateAppBean updateAppBean) {
        File appFile = getAppFile(updateAppBean);
        return (TextUtils.isEmpty(updateAppBean.getNewMd5()) || !appFile.exists() || Md5Util.getFileMD5(appFile).equalsIgnoreCase(updateAppBean.getNewMd5()) == null) ? null : true;
    }

    public static boolean installApp(Context context, File file) {
        try {
            file = getInstallAppIntent(context, file);
            if (file != null) {
                context.startActivity(file);
                return true;
            }
        } catch (Context context2) {
            file = ExceptionHandlerHelper.getInstance();
            if (file != null) {
                file.onException(context2);
            }
        }
        return null;
    }

    public static boolean installApp(Activity activity, File file) {
        try {
            file = getInstallAppIntent(activity, file);
            if (activity.getPackageManager().queryIntentActivities(file, 0).size() > 0) {
                activity.startActivityForResult(file, 99);
            }
            return true;
        } catch (Activity activity2) {
            file = ExceptionHandlerHelper.getInstance();
            if (file != null) {
                file.onException(activity2);
            }
            return false;
        }
    }

    public static boolean installApp(Fragment fragment, File file) {
        return installApp(fragment.getActivity(), file);
    }

    public static Intent getInstallAppIntent(Context context, File file) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.addFlags(268435456);
            String str = "application/vnd.android.package-archive";
            if (VERSION.SDK_INT >= 24) {
                intent.addFlags(1);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(context.getApplicationContext().getPackageName());
                stringBuilder.append(".fileProvider");
                intent.setDataAndType(FileProvider.getUriForFile(context, stringBuilder.toString(), file), str);
            } else {
                intent.setDataAndType(Uri.fromFile(file), str);
            }
            return intent;
        } catch (Context context2) {
            file = ExceptionHandlerHelper.getInstance();
            if (file != null) {
                file.onException(context2);
            }
            return null;
        }
    }

    public static String getVersionName(Context context) {
        context = getPackageInfo(context);
        return context != null ? context.versionName : "";
    }

    public static int getVersionCode(Context context) {
        context = getPackageInfo(context);
        return context != null ? context.versionCode : null;
    }

    public static PackageInfo getPackageInfo(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (Context context2) {
            context2.printStackTrace();
            return null;
        }
    }

    public static boolean isAppOnForeground(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        context = context.getPackageName();
        List<RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return false;
        }
        for (RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.processName.equals(context) && runningAppProcessInfo.importance == 100) {
                return true;
            }
        }
        return false;
    }

    public static String getAppName(Context context) {
        PackageInfo packageInfo = getPackageInfo(context);
        return packageInfo != null ? packageInfo.applicationInfo.loadLabel(context.getPackageManager()).toString() : "";
    }

    public static Drawable getAppIcon(Context context) {
        try {
            return context.getPackageManager().getApplicationIcon(context.getPackageName());
        } catch (Context context2) {
            context2.printStackTrace();
            return null;
        }
    }

    public static Bitmap drawableToBitmap(Drawable drawable) {
        Bitmap createBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), drawable.getOpacity() != -1 ? Config.ARGB_8888 : Config.RGB_565);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        drawable.draw(canvas);
        return createBitmap;
    }

    public static int dip2px(int i, Context context) {
        return (int) ((((float) i) * getDensity(context)) + 1056964608);
    }

    public static float getDensity(Context context) {
        return getDisplayMetrics(context).density;
    }

    public static DisplayMetrics getDisplayMetrics(Context context) {
        return context.getResources().getDisplayMetrics();
    }

    public static String getManifestString(Context context, String str) {
        try {
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getString(str);
        } catch (Context context2) {
            context2.printStackTrace();
            return null;
        }
    }

    private static SharedPreferences getSP(Context context) {
        return context.getSharedPreferences(PREFS_FILE, 0);
    }

    public static void saveIgnoreVersion(Context context, String str) {
        getSP(context).edit().putString(IGNORE_VERSION, str).apply();
    }

    public static boolean isNeedIgnore(Context context, String str) {
        return getSP(context).getString(IGNORE_VERSION, "").equals(str);
    }
}
