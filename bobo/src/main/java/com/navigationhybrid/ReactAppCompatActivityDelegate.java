package com.navigationhybrid;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v7.app.AppCompatActivity;
import android.util.Log;
import android.view.KeyEvent;
import android.widget.Toast;
import com.facebook.common.logging.FLog;
import com.facebook.infer.annotation.Assertions;
import com.facebook.react.ReactInstanceManager;
import com.facebook.react.ReactNativeHost;
import com.facebook.react.bridge.Callback;
import com.facebook.react.devsupport.DoubleTapReloadRecognizer;
import com.facebook.react.modules.core.DefaultHardwareBackBtnHandler;
import com.facebook.react.modules.core.PermissionListener;
import com.navigationhybrid.ReactBridgeManager;
import io.agora.rtc.internal.RtcEngineEvent;

public class ReactAppCompatActivityDelegate {
    private static final String REDBOX_PERMISSION_GRANTED_MESSAGE = "Overlay permissions have been granted.";
    private static final String REDBOX_PERMISSION_MESSAGE = "Overlay permissions needs to be granted in order for react native apps to run in dev mode";
    private static final String TAG = "ReactNative";
    private final int REQUEST_OVERLAY_PERMISSION_CODE = RtcEngineEvent.EvtType.EVT_UNPUBLISH_URL;
    private final AppCompatActivity mActivity;
    private final ReactBridgeManager mBridgeManager;
    @Nullable
    private DoubleTapReloadRecognizer mDoubleTapReloadRecognizer;
    @Nullable
    private PermissionListener mPermissionListener;
    @Nullable
    private Callback mPermissionsCallback;
    ReactBridgeManager.ReactModuleRegisterListener mReactModuleRegisterListener = new ReactBridgeManager.ReactModuleRegisterListener() {
        /* class com.navigationhybrid.ReactAppCompatActivityDelegate.AnonymousClass1 */

        @Override // com.navigationhybrid.ReactBridgeManager.ReactModuleRegisterListener
        public void onReactModuleRegisterCompleted() {
            ReactAppCompatActivityDelegate.this.askPermission();
        }
    };

    public ReactAppCompatActivityDelegate(@NonNull AppCompatActivity appCompatActivity, ReactBridgeManager reactBridgeManager) {
        this.mActivity = appCompatActivity;
        this.mBridgeManager = reactBridgeManager;
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void askPermission() {
        if (getReactNativeHost().getUseDeveloperSupport() && Build.VERSION.SDK_INT >= 23) {
            Log.i("ReactNative", "check overlay permission");
            if (!Settings.canDrawOverlays(getContext())) {
                Log.i("ReactNative", "request overlay permission");
                Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + getContext().getPackageName()));
                FLog.w("ReactNative", REDBOX_PERMISSION_MESSAGE);
                Toast.makeText(getContext(), REDBOX_PERMISSION_MESSAGE, 1).show();
                ((Activity) getContext()).startActivityForResult(intent, RtcEngineEvent.EvtType.EVT_UNPUBLISH_URL);
            }
        }
    }

    /* access modifiers changed from: protected */
    public ReactNativeHost getReactNativeHost() {
        return this.mBridgeManager.getReactNativeHost();
    }

    /* access modifiers changed from: protected */
    public ReactInstanceManager getReactInstanceManager() {
        return this.mBridgeManager.getReactInstanceManager();
    }

    /* access modifiers changed from: protected */
    public ReactBridgeManager getReactBridgeManager() {
        return this.mBridgeManager;
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        this.mDoubleTapReloadRecognizer = new DoubleTapReloadRecognizer();
        if (this.mBridgeManager.isReactModuleRegisterCompleted()) {
            askPermission();
        } else {
            this.mBridgeManager.addReactModuleRegisterListener(this.mReactModuleRegisterListener);
        }
    }

    /* access modifiers changed from: protected */
    public void onPause() {
        if (getReactNativeHost().hasInstance()) {
            getReactNativeHost().getReactInstanceManager().onHostPause(getPlainActivity());
        }
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        if (getReactNativeHost().hasInstance()) {
            getReactNativeHost().getReactInstanceManager().onHostResume(getPlainActivity(), (DefaultHardwareBackBtnHandler) getPlainActivity());
        }
        Callback callback = this.mPermissionsCallback;
        if (callback != null) {
            callback.invoke(new Object[0]);
            this.mPermissionsCallback = null;
        }
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        this.mBridgeManager.removeReactModuleRegisterListener(this.mReactModuleRegisterListener);
        if (getReactNativeHost().hasInstance()) {
            getReactNativeHost().getReactInstanceManager().onHostDestroy(getPlainActivity());
        }
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        if (getReactNativeHost().hasInstance()) {
            getReactNativeHost().getReactInstanceManager().onActivityResult(getPlainActivity(), i, i2, intent);
        } else if (i == 1111 && Build.VERSION.SDK_INT >= 23 && Settings.canDrawOverlays(getContext())) {
            Toast.makeText(getContext(), REDBOX_PERMISSION_GRANTED_MESSAGE, 1).show();
        }
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (!getReactNativeHost().hasInstance() || !getReactNativeHost().getUseDeveloperSupport() || i != 90) {
            return false;
        }
        keyEvent.startTracking();
        return true;
    }

    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (!getReactNativeHost().hasInstance() || !getReactNativeHost().getUseDeveloperSupport()) {
            return false;
        }
        if (i == 82) {
            getReactNativeHost().getReactInstanceManager().showDevOptionsDialog();
            return true;
        } else if (!((DoubleTapReloadRecognizer) Assertions.assertNotNull(this.mDoubleTapReloadRecognizer)).didDoubleTapR(i, getPlainActivity().getCurrentFocus())) {
            return false;
        } else {
            getReactNativeHost().getReactInstanceManager().getDevSupportManager().handleReloadJS();
            return true;
        }
    }

    public boolean onKeyLongPress(int i, KeyEvent keyEvent) {
        if (!getReactNativeHost().hasInstance() || !getReactNativeHost().getUseDeveloperSupport() || i != 90) {
            return false;
        }
        getReactNativeHost().getReactInstanceManager().showDevOptionsDialog();
        return true;
    }

    public boolean onBackPressed() {
        if (!getReactNativeHost().hasInstance()) {
            return false;
        }
        getReactNativeHost().getReactInstanceManager().onBackPressed();
        return true;
    }

    public boolean onNewIntent(Intent intent) {
        if (!getReactNativeHost().hasInstance()) {
            return false;
        }
        getReactNativeHost().getReactInstanceManager().onNewIntent(intent);
        return true;
    }

    @TargetApi(23)
    public void requestPermissions(String[] strArr, int i, PermissionListener permissionListener) {
        this.mPermissionListener = permissionListener;
        getPlainActivity().requestPermissions(strArr, i);
    }

    public void onRequestPermissionsResult(final int i, final String[] strArr, final int[] iArr) {
        this.mPermissionsCallback = new Callback() {
            /* class com.navigationhybrid.ReactAppCompatActivityDelegate.AnonymousClass2 */

            @Override // com.facebook.react.bridge.Callback
            public void invoke(Object... objArr) {
                if (ReactAppCompatActivityDelegate.this.mPermissionListener != null && ReactAppCompatActivityDelegate.this.mPermissionListener.onRequestPermissionsResult(i, strArr, iArr)) {
                    ReactAppCompatActivityDelegate.this.mPermissionListener = null;
                }
            }
        };
    }

    private Context getContext() {
        return (Context) Assertions.assertNotNull(this.mActivity);
    }

    private Activity getPlainActivity() {
        return (Activity) getContext();
    }
}
