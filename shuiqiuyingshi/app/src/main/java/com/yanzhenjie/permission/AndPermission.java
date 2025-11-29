package com.yanzhenjie.permission;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.app.AppOpsManagerCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.yanzhenjie.permission.target.AppActivityTarget;
import com.yanzhenjie.permission.target.AppFragmentTarget;
import com.yanzhenjie.permission.target.ContextTarget;
import com.yanzhenjie.permission.target.SupportFragmentTarget;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes6.dex */
public class AndPermission {
    public static boolean hasPermission(Context context, String... strArr) {
        return hasPermission(context, Arrays.asList(strArr));
    }

    public static boolean hasPermission(Context context, List<String> list) {
        if (Build.VERSION.SDK_INT < 23) {
            return true;
        }
        for (String str : list) {
            String permissionToOp = AppOpsManagerCompat.permissionToOp(str);
            if (!TextUtils.isEmpty(permissionToOp) && (AppOpsManagerCompat.noteProxyOp(context, permissionToOp, context.getPackageName()) == 1 || ContextCompat.checkSelfPermission(context, str) != 0)) {
                return false;
            }
        }
        return true;
    }

    public static boolean hasAlwaysDeniedPermission(Activity activity, List<String> list) {
        if (Build.VERSION.SDK_INT >= 23 && list.size() != 0) {
            for (String str : list) {
                if (!activity.shouldShowRequestPermissionRationale(str)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public static boolean hasAlwaysDeniedPermission(Fragment fragment, List<String> list) {
        if (Build.VERSION.SDK_INT >= 23 && list.size() != 0) {
            for (String str : list) {
                if (!fragment.shouldShowRequestPermissionRationale(str)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public static boolean hasAlwaysDeniedPermission(android.app.Fragment fragment, List<String> list) {
        if (Build.VERSION.SDK_INT >= 23 && list.size() != 0) {
            for (String str : list) {
                if (!fragment.shouldShowRequestPermissionRationale(str)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public static boolean hasAlwaysDeniedPermission(Context context, List<String> list) {
        if (Build.VERSION.SDK_INT >= 23 && list.size() != 0 && (context instanceof Activity)) {
            for (String str : list) {
                if (!((Activity) context).shouldShowRequestPermissionRationale(str)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public static RationaleDialog rationaleDialog(Context context, Rationale rationale) {
        return new RationaleDialog(context, rationale);
    }

    public static SettingDialog defaultSettingDialog(Activity activity, int i) {
        return new SettingDialog(activity, new SettingExecutor(new AppActivityTarget(activity), i));
    }

    public static SettingDialog defaultSettingDialog(Fragment fragment, int i) {
        return new SettingDialog(fragment.getActivity(), new SettingExecutor(new SupportFragmentTarget(fragment), i));
    }

    public static SettingDialog defaultSettingDialog(android.app.Fragment fragment, int i) {
        return new SettingDialog(fragment.getActivity(), new SettingExecutor(new AppFragmentTarget(fragment), i));
    }

    public static SettingDialog defaultSettingDialog(Context context) {
        return new SettingDialog(context, new SettingExecutor(new ContextTarget(context), 0));
    }

    public static SettingService defineSettingDialog(Activity activity, int i) {
        return new SettingExecutor(new AppActivityTarget(activity), i);
    }

    public static SettingService defineSettingDialog(Fragment fragment, int i) {
        return new SettingExecutor(new SupportFragmentTarget(fragment), i);
    }

    public static SettingService defineSettingDialog(android.app.Fragment fragment, int i) {
        return new SettingExecutor(new AppFragmentTarget(fragment), i);
    }

    public static SettingService defineSettingDialog(Context context) {
        return new SettingExecutor(new ContextTarget(context), 0);
    }

    public static Request with(Activity activity) {
        return new DefaultRequest(new AppActivityTarget(activity));
    }

    public static Request with(Fragment fragment) {
        return new DefaultRequest(new SupportFragmentTarget(fragment));
    }

    public static Request with(android.app.Fragment fragment) {
        return new DefaultRequest(new AppFragmentTarget(fragment));
    }

    public static Request with(Context context) {
        return new DefaultRequest(new ContextTarget(context));
    }

    private AndPermission() {
    }
}
