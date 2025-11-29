package com.yanzhenjie.permission.bridge;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yanzhenjie.permission.overlay.setting.LSettingPage;
import com.yanzhenjie.permission.overlay.setting.MSettingPage;
import com.yanzhenjie.permission.source.ActivitySource;
import com.yanzhenjie.permission.source.Source;

/* loaded from: classes10.dex */
public final class BridgeActivity extends Activity {
    private static final String KEY_ACTION_SUFFIX = "KEY_ACTION_SUFFIX";
    private static final String KEY_PERMISSIONS = "KEY_PERMISSIONS";
    private static final String KEY_TYPE = "KEY_TYPE";
    private String mActionSuffix;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void requestAppDetails(Source source, String str) {
        Intent intent = new Intent(source.getContext(), BridgeActivity.class);
        intent.putExtra(KEY_TYPE, 1);
        intent.putExtra(KEY_ACTION_SUFFIX, str);
        source.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void requestPermission(Source source, String str, String[] strArr) {
        Intent intent = new Intent(source.getContext(), BridgeActivity.class);
        intent.putExtra(KEY_TYPE, 2);
        intent.putExtra(KEY_PERMISSIONS, strArr);
        intent.putExtra(KEY_ACTION_SUFFIX, str);
        source.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void requestInstall(Source source, String str) {
        Intent intent = new Intent(source.getContext(), BridgeActivity.class);
        intent.putExtra(KEY_TYPE, 3);
        intent.putExtra(KEY_ACTION_SUFFIX, str);
        source.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void requestOverlay(Source source, String str) {
        Intent intent = new Intent(source.getContext(), BridgeActivity.class);
        intent.putExtra(KEY_TYPE, 4);
        intent.putExtra(KEY_ACTION_SUFFIX, str);
        source.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void requestAlertWindow(Source source, String str) {
        Intent intent = new Intent(source.getContext(), BridgeActivity.class);
        intent.putExtra(KEY_TYPE, 5);
        intent.putExtra(KEY_ACTION_SUFFIX, str);
        source.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void requestNotify(Source source, String str) {
        Intent intent = new Intent(source.getContext(), BridgeActivity.class);
        intent.putExtra(KEY_TYPE, 6);
        intent.putExtra(KEY_ACTION_SUFFIX, str);
        source.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void requestNotificationListener(Source source, String str) {
        Intent intent = new Intent(source.getContext(), BridgeActivity.class);
        intent.putExtra(KEY_TYPE, 7);
        intent.putExtra(KEY_ACTION_SUFFIX, str);
        source.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void requestWriteSetting(Source source, String str) {
        Intent intent = new Intent(source.getContext(), BridgeActivity.class);
        intent.putExtra(KEY_TYPE, 8);
        intent.putExtra(KEY_ACTION_SUFFIX, str);
        source.startActivity(intent);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            Intent intent = getIntent();
            int intExtra = intent.getIntExtra(KEY_TYPE, -1);
            this.mActionSuffix = intent.getStringExtra(KEY_ACTION_SUFFIX);
            switch (intExtra) {
                case 1:
                    Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent2.setData(Uri.fromParts("package", getPackageName(), null));
                    startActivityForResult(intent2, 1);
                    return;
                case 2:
                    requestPermissions(intent.getStringArrayExtra(KEY_PERMISSIONS), 2);
                    return;
                case 3:
                    Intent intent3 = new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES");
                    intent3.setData(Uri.fromParts("package", getPackageName(), null));
                    startActivityForResult(intent3, 3);
                    return;
                case 4:
                    new MSettingPage(new ActivitySource(this)).start(4);
                    return;
                case 5:
                    new LSettingPage(new ActivitySource(this)).start(5);
                    return;
                case 6:
                    Intent intent4 = new Intent("android.settings.APP_NOTIFICATION_SETTINGS");
                    intent4.putExtra("android.provider.extra.APP_PACKAGE", getPackageName());
                    intent4.setData(Uri.fromParts("package", getPackageName(), null));
                    startActivityForResult(intent4, 6);
                    return;
                case 7:
                    Intent intent5 = new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS");
                    intent5.setData(Uri.fromParts("package", getPackageName(), null));
                    startActivityForResult(intent5, 7);
                    return;
                case 8:
                    Intent intent6 = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
                    intent6.setData(Uri.fromParts("package", getPackageName(), null));
                    startActivityForResult(intent6, 8);
                    return;
                default:
                    return;
            }
        }
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        Messenger.send(this, this.mActionSuffix);
        finish();
    }

    @Override // android.app.Activity
    public void startActivityForResult(Intent intent, int i) {
        super.startActivityForResult(intent, i);
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        Messenger.send(this, this.mActionSuffix);
        finish();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }
}
