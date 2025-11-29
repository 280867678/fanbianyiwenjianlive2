package com.jess.arms.utils;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import com.jess.arms.integration.AppManager;
import com.yanzhenjie.permission.Action;
import com.yanzhenjie.permission.AndPermission;
import com.yanzhenjie.permission.runtime.Permission;
import java.util.List;

/* loaded from: classes7.dex */
public class PermissionUtil {
    public static final String TAG = "Permission";
    public static final String[] EXTERNAL_GROUP = {Permission.READ_EXTERNAL_STORAGE, Permission.WRITE_EXTERNAL_STORAGE};
    public static final String[] CAMERA = {Permission.READ_EXTERNAL_STORAGE, Permission.WRITE_EXTERNAL_STORAGE, Permission.CAMERA};
    public static final String[] SPLASH_PERMISSION = {Permission.READ_PHONE_STATE};
    public static final String[] SMALL_PERMISSION = {Permission.WRITE_EXTERNAL_STORAGE};
    public static final String[] PHONE_PERMISSION = {Permission.READ_CALL_LOG, Permission.READ_CONTACTS, Permission.READ_SMS, Permission.READ_EXTERNAL_STORAGE, Permission.WRITE_EXTERNAL_STORAGE};

    /* loaded from: classes7.dex */
    public interface RequestPermission {
        void onRequestPermissionFailure(List<String> list);

        void onRequestPermissionSuccess();
    }

    private PermissionUtil() {
        throw new IllegalStateException("you can't instantiate me!");
    }

    public static void requestPermission(Context context, final RequestPermission requestPermission, String... strArr) {
        AndPermission.with(context).runtime().permission(strArr).onGranted(new Action<List<String>>() { // from class: com.jess.arms.utils.PermissionUtil.2
            public void onAction(List<String> list) {
                RequestPermission.this.onRequestPermissionSuccess();
            }
        }).onDenied(new Action<List<String>>() { // from class: com.jess.arms.utils.PermissionUtil.1
            public void onAction(@NonNull List<String> list) {
                RequestPermission.this.onRequestPermissionFailure(list);
            }
        }).start();
    }

    public static void launchCamera(Context context, RequestPermission requestPermission) {
        requestPermission(context, requestPermission, CAMERA);
    }

    public static void externalStorage(Context context, RequestPermission requestPermission) {
        requestPermission(context, requestPermission, EXTERNAL_GROUP);
    }

    public static void sendSms(Context context, RequestPermission requestPermission) {
        requestPermission(context, requestPermission, Permission.SEND_SMS);
    }

    public static void callPhone(Context context, RequestPermission requestPermission) {
        requestPermission(context, requestPermission, Permission.CALL_PHONE);
    }

    public static void readPhonestate(Context context, RequestPermission requestPermission) {
        requestPermission(context, requestPermission, Permission.READ_PHONE_STATE);
    }

    public static void splashPermission(Context context, RequestPermission requestPermission) {
        requestPermission(context, requestPermission, SPLASH_PERMISSION);
    }

    public static void smallPermission(Context context, RequestPermission requestPermission) {
        requestPermission(context, requestPermission, SMALL_PERMISSION);
    }

    public static void checkPhonePermission(Context context, RequestPermission requestPermission) {
        requestPermission(context, requestPermission, PHONE_PERMISSION);
    }

    public static boolean hasPermission(Context context, String str) {
        return ContextCompat.checkSelfPermission(context, str) == 0;
    }

    public static void showPmsExternalStorage(final Activity activity) {
        new AlertDialog.Builder(AppManager.getAppManager().getTopActivity()).setTitle("提醒").setMessage("权限缺失可能导致此功能无法正常使用。\n请前往\"设置\"-\"权限管理\"-请求外部存储的权限。").setPositiveButton("设置", new DialogInterface.OnClickListener() { // from class: com.jess.arms.utils.PermissionUtil.4
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                DeviceUtils.startAppSetting(activity, 0);
            }
        }).setNegativeButton("退出", new DialogInterface.OnClickListener() { // from class: com.jess.arms.utils.PermissionUtil.3
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
            }
        }).show();
    }

    public static void showPmsInfo(final Activity activity, String str, final DialogInterface.OnClickListener onClickListener) {
        AlertDialog.Builder title = new AlertDialog.Builder(AppManager.getAppManager().getTopActivity()).setTitle("提醒");
        title.setMessage("权限缺失可能导致此功能无法正常使用。\n请前往\"设置\"-\"权限管理\"-请求" + str + "。").setPositiveButton("设置", new DialogInterface.OnClickListener() { // from class: com.jess.arms.utils.PermissionUtil.6
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                DeviceUtils.startAppSetting(activity, 0);
            }
        }).setNegativeButton("退出", new DialogInterface.OnClickListener() { // from class: com.jess.arms.utils.PermissionUtil.5
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                onClickListener.onClick(dialogInterface, i);
            }
        }).show();
    }
}
