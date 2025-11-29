package com.yanzhenjie.permission;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import com.yanzhenjie.permission.overlay.setting.AlertWindowSettingPage;
import com.yanzhenjie.permission.overlay.setting.OverlaySettingPage;
import com.yanzhenjie.permission.runtime.setting.RuntimeSettingPage;
import com.yanzhenjie.permission.source.ContextSource;

public final class PermissionActivity extends Activity {
    private static final String KEY_INPUT_OPERATION = "KEY_INPUT_OPERATION";
    private static final String KEY_INPUT_PERMISSIONS = "KEY_INPUT_PERMISSIONS";
    private static final int VALUE_INPUT_ALERT_WINDOW = 5;
    private static final int VALUE_INPUT_INSTALL = 3;
    private static final int VALUE_INPUT_OVERLAY = 4;
    private static final int VALUE_INPUT_PERMISSION = 1;
    private static final int VALUE_INPUT_PERMISSION_SETTING = 2;
    private static RequestListener sRequestListener;

    public interface RequestListener {
        void onRequestCallback();
    }

    public static void requestPermission(Context context, String[] strArr, RequestListener requestListener) {
        sRequestListener = requestListener;
        requestListener = new Intent(context, PermissionActivity.class);
        requestListener.putExtra(KEY_INPUT_OPERATION, 1);
        requestListener.putExtra(KEY_INPUT_PERMISSIONS, strArr);
        requestListener.setFlags(268435456);
        context.startActivity(requestListener);
    }

    public static void permissionSetting(Context context, RequestListener requestListener) {
        sRequestListener = requestListener;
        requestListener = new Intent(context, PermissionActivity.class);
        requestListener.putExtra(KEY_INPUT_OPERATION, 2);
        requestListener.setFlags(268435456);
        context.startActivity(requestListener);
    }

    public static void requestInstall(Context context, RequestListener requestListener) {
        sRequestListener = requestListener;
        requestListener = new Intent(context, PermissionActivity.class);
        requestListener.putExtra(KEY_INPUT_OPERATION, 3);
        requestListener.setFlags(268435456);
        context.startActivity(requestListener);
    }

    public static void requestOverlay(Context context, RequestListener requestListener) {
        sRequestListener = requestListener;
        requestListener = new Intent(context, PermissionActivity.class);
        requestListener.putExtra(KEY_INPUT_OPERATION, 4);
        requestListener.setFlags(268435456);
        context.startActivity(requestListener);
    }

    public static void requestAlertWindow(Context context, RequestListener requestListener) {
        sRequestListener = requestListener;
        requestListener = new Intent(context, PermissionActivity.class);
        requestListener.putExtra(KEY_INPUT_OPERATION, 5);
        requestListener.setFlags(268435456);
        context.startActivity(requestListener);
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        bundle = getIntent();
        int intExtra = bundle.getIntExtra(KEY_INPUT_OPERATION, 0);
        if (intExtra == 1) {
            bundle = bundle.getStringArrayExtra(KEY_INPUT_PERMISSIONS);
            if (bundle == null || sRequestListener == null) {
                finish();
            } else {
                requestPermissions(bundle, 1);
            }
        } else if (intExtra != 2) {
            if (intExtra != 3) {
                if (intExtra != 4) {
                    if (intExtra != 5) {
                        throw new AssertionError("This should not be the case.");
                    } else if (sRequestListener != null) {
                        new AlertWindowSettingPage(new ContextSource(this)).start(5);
                    } else {
                        finish();
                    }
                } else if (sRequestListener != null) {
                    new OverlaySettingPage(new ContextSource(this)).start(4);
                } else {
                    finish();
                }
            } else if (sRequestListener != null) {
                Intent intent = new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES");
                intent.setData(Uri.fromParts("package", getPackageName(), null));
                startActivityForResult(intent, 3);
            } else {
                finish();
            }
        } else if (sRequestListener != null) {
            new RuntimeSettingPage(new ContextSource(this)).start(2);
        } else {
            finish();
        }
    }

    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        i = sRequestListener;
        if (i != 0) {
            i.onRequestCallback();
        }
        finish();
    }

    protected void onActivityResult(int i, int i2, Intent intent) {
        i = sRequestListener;
        if (i != 0) {
            i.onRequestCallback();
        }
        finish();
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return i == 4 ? true : super.onKeyDown(i, keyEvent);
    }

    public void finish() {
        sRequestListener = null;
        super.finish();
    }
}
