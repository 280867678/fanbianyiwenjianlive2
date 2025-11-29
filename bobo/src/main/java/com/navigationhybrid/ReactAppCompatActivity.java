package com.navigationhybrid;

import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.util.Log;
import android.view.KeyEvent;
import com.facebook.react.ReactInstanceManager;
import com.facebook.react.ReactNativeHost;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.modules.core.DefaultHardwareBackBtnHandler;
import com.facebook.react.modules.core.PermissionAwareActivity;
import com.facebook.react.modules.core.PermissionListener;
import com.navigationhybrid.ReactBridgeManager;
import me.listenzz.navigation.AwesomeActivity;
import me.listenzz.navigation.AwesomeFragment;
import me.listenzz.navigation.FragmentHelper;
import me.listenzz.navigation.Style;

public class ReactAppCompatActivity extends AwesomeActivity implements DefaultHardwareBackBtnHandler, PermissionAwareActivity, ReactBridgeManager.ReactModuleRegisterListener {
    protected static final String TAG = "ReactNative";
    private final ReactAppCompatActivityDelegate activityDelegate = createReactActivityDelegate();

    /* access modifiers changed from: protected */
    public String getMainComponentName() {
        return null;
    }

    protected ReactAppCompatActivity() {
    }

    /* access modifiers changed from: protected */
    public ReactAppCompatActivityDelegate createReactActivityDelegate() {
        return new ReactAppCompatActivityDelegate(this, ReactBridgeManager.get());
    }

    /* access modifiers changed from: protected */
    @Override // android.support.v4.app.SupportActivity, me.listenzz.navigation.AwesomeActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.activityDelegate.onCreate(bundle);
        setStatusBarTranslucent(true);
        getWindow().setSoftInputMode(16);
        getReactBridgeManager().addReactModuleRegisterListener(this);
        if (bundle == null) {
            if (isReactModuleRegisterCompleted()) {
                createMainComponent();
            }
        } else if (!isReactModuleRegisterCompleted()) {
            clearFragments();
            FragmentHelper.executePendingTransactionsSafe(getSupportFragmentManager());
        }
    }

    /* access modifiers changed from: protected */
    @Override // me.listenzz.navigation.AwesomeActivity
    public void onCustomStyle(@NonNull Style style) {
        GlobalStyle globalStyle;
        if (isReactModuleRegisterCompleted() && (globalStyle = Garden.getGlobalStyle()) != null) {
            globalStyle.inflateStyle(this, style);
        }
    }

    public void inflateStyle() {
        onCustomStyle(getStyle());
    }

    /* access modifiers changed from: protected */
    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity
    public void onDestroy() {
        getReactBridgeManager().removeReactModuleRegisterListener(this);
        super.onDestroy();
        this.activityDelegate.onDestroy();
    }

    @Override // com.navigationhybrid.ReactBridgeManager.ReactModuleRegisterListener
    public void onReactModuleRegisterCompleted() {
        onCustomStyle(getStyle());
        createMainComponent();
    }

    @Override // me.listenzz.navigation.PresentableActivity, me.listenzz.navigation.AwesomeActivity
    public void setActivityRootFragment(@NonNull AwesomeFragment awesomeFragment) {
        super.setActivityRootFragment(awesomeFragment);
        if (getReactBridgeManager().hasRootLayout()) {
            HBDEventEmitter.sendEvent(HBDEventEmitter.EVENT_SET_ROOT_COMPLETED, Arguments.createMap());
        }
    }

    private void createMainComponent() {
        onCreateMainComponent();
    }

    /* access modifiers changed from: protected */
    public void onCreateMainComponent() {
        ReactBridgeManager reactBridgeManager = getReactBridgeManager();
        if (getMainComponentName() != null) {
            HybridFragment createFragment = reactBridgeManager.createFragment(getMainComponentName());
            ReactNavigationFragment reactNavigationFragment = new ReactNavigationFragment();
            reactNavigationFragment.setRootFragment(createFragment);
            setActivityRootFragment(reactNavigationFragment);
        } else if (reactBridgeManager.hasPendingLayout()) {
            Log.i("ReactNative", "set root from pending layout when create main component");
            AwesomeFragment createFragment2 = reactBridgeManager.createFragment(reactBridgeManager.getRootLayout());
            reactBridgeManager.setPendingLayout(null);
            if (createFragment2 != null) {
                setActivityRootFragment(createFragment2);
            }
        } else if (reactBridgeManager.hasStickyLayout()) {
            Log.i("ReactNative", "set root from sticky layout when create main component");
            AwesomeFragment createFragment3 = reactBridgeManager.createFragment(reactBridgeManager.getStickyLayout());
            if (createFragment3 != null) {
                setActivityRootFragment(createFragment3);
            }
        } else if (reactBridgeManager.hasRootLayout()) {
            Log.i("ReactNative", "set root from last root layout when create main component");
            AwesomeFragment createFragment4 = reactBridgeManager.createFragment(reactBridgeManager.getRootLayout());
            if (createFragment4 != null) {
                setActivityRootFragment(createFragment4);
            }
        } else {
            Log.w("ReactNative", "no layout to set when create main component");
        }
    }

    /* access modifiers changed from: protected */
    @Override // android.support.v4.app.FragmentActivity
    public void onPause() {
        super.onPause();
        this.activityDelegate.onPause();
    }

    /* access modifiers changed from: protected */
    @Override // android.support.v4.app.FragmentActivity
    public void onResume() {
        super.onResume();
        this.activityDelegate.onResume();
        if (getReactBridgeManager().hasPendingLayout()) {
            Log.i("ReactNative", "set root from pending layout when resume");
            ReactBridgeManager reactBridgeManager = getReactBridgeManager();
            AwesomeFragment createFragment = reactBridgeManager.createFragment(reactBridgeManager.getPendingLayout());
            reactBridgeManager.setPendingLayout(null);
            if (createFragment != null) {
                setActivityRootFragment(createFragment);
            }
        }
    }

    @Override // android.support.v4.app.FragmentActivity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.activityDelegate.onActivityResult(i, i2, intent);
    }

    @Override // android.support.v7.app.AppCompatActivity
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return this.activityDelegate.onKeyDown(i, keyEvent) || super.onKeyDown(i, keyEvent);
    }

    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        return this.activityDelegate.onKeyUp(i, keyEvent) || super.onKeyUp(i, keyEvent);
    }

    public boolean onKeyLongPress(int i, KeyEvent keyEvent) {
        return this.activityDelegate.onKeyLongPress(i, keyEvent) || super.onKeyLongPress(i, keyEvent);
    }

    @Override // me.listenzz.navigation.AwesomeActivity, android.support.v4.app.FragmentActivity
    public void onBackPressed() {
        if (!this.activityDelegate.onBackPressed()) {
            super.onBackPressed();
        }
    }

    @Override // com.facebook.react.modules.core.DefaultHardwareBackBtnHandler
    public void invokeDefaultOnBackPressed() {
        super.onBackPressed();
    }

    @Override // android.support.v4.app.FragmentActivity
    public void onNewIntent(Intent intent) {
        if (!this.activityDelegate.onNewIntent(intent)) {
            super.onNewIntent(intent);
        }
    }

    @Override // com.facebook.react.modules.core.PermissionAwareActivity
    public void requestPermissions(String[] strArr, int i, PermissionListener permissionListener) {
        this.activityDelegate.requestPermissions(strArr, i, permissionListener);
    }

    @Override // android.support.v4.app.ActivityCompat.OnRequestPermissionsResultCallback, android.support.v4.app.FragmentActivity
    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        this.activityDelegate.onRequestPermissionsResult(i, strArr, iArr);
    }

    /* access modifiers changed from: protected */
    public final ReactNativeHost getReactNativeHost() {
        return this.activityDelegate.getReactNativeHost();
    }

    /* access modifiers changed from: protected */
    public final ReactInstanceManager getReactInstanceManager() {
        return this.activityDelegate.getReactInstanceManager();
    }

    @NonNull
    public ReactBridgeManager getReactBridgeManager() {
        return this.activityDelegate.getReactBridgeManager();
    }

    public boolean isReactModuleRegisterCompleted() {
        return getReactBridgeManager().isReactModuleRegisterCompleted();
    }
}
