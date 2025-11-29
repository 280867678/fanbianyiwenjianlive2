package org.wonday.orientation;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.provider.Settings;
import android.support.media.ExifInterface;
import android.view.OrientationEventListener;
import android.view.WindowManager;
import com.facebook.common.logging.FLog;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nullable;

public class OrientationModule extends ReactContextBaseJavaModule implements LifecycleEventListener {
    final ReactApplicationContext ctx;
    private boolean isLocked = false;
    private String lastDeviceOrientationValue = "";
    private String lastOrientationValue = "";
    final OrientationEventListener mOrientationListener;
    final BroadcastReceiver mReceiver;

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return ExifInterface.TAG_ORIENTATION;
    }

    public OrientationModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.ctx = reactApplicationContext;
        this.mOrientationListener = new OrientationEventListener(reactApplicationContext, 2) {
            /* class org.wonday.orientation.OrientationModule.AnonymousClass1 */

            public void onOrientationChanged(int i) {
                FLog.d("ReactNative", "DeviceOrientation changed to " + i);
                String str = OrientationModule.this.lastDeviceOrientationValue;
                if (i > 355 || i < 5) {
                    str = "PORTRAIT";
                } else if (i > 85 && i < 95) {
                    str = "LANDSCAPE-RIGHT";
                } else if (i > 175 && i < 185) {
                    str = "PORTRAIT-UPSIDEDOWN";
                } else if (i > 265 && i < 275) {
                    str = "LANDSCAPE-LEFT";
                }
                if (!OrientationModule.this.lastDeviceOrientationValue.equals(str)) {
                    OrientationModule.this.lastDeviceOrientationValue = str;
                    WritableMap createMap = Arguments.createMap();
                    createMap.putString("deviceOrientation", str);
                    if (OrientationModule.this.ctx.hasActiveCatalystInstance()) {
                        ((DeviceEventManagerModule.RCTDeviceEventEmitter) OrientationModule.this.ctx.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("deviceOrientationDidChange", createMap);
                    }
                }
            }
        };
        if (this.mOrientationListener.canDetectOrientation()) {
            FLog.d("ReactNative", "orientation detect enabled.");
            this.mOrientationListener.enable();
        } else {
            FLog.d("ReactNative", "orientation detect disabled.");
            this.mOrientationListener.disable();
        }
        this.mReceiver = new BroadcastReceiver() {
            /* class org.wonday.orientation.OrientationModule.AnonymousClass2 */

            public void onReceive(Context context, Intent intent) {
                String currentOrientation = OrientationModule.this.getCurrentOrientation();
                OrientationModule.this.lastOrientationValue = currentOrientation;
                FLog.d("ReactNative", "Orientation changed to " + currentOrientation);
                WritableMap createMap = Arguments.createMap();
                createMap.putString("orientation", currentOrientation);
                if (OrientationModule.this.ctx.hasActiveCatalystInstance()) {
                    ((DeviceEventManagerModule.RCTDeviceEventEmitter) OrientationModule.this.ctx.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("orientationDidChange", createMap);
                }
            }
        };
        this.ctx.addLifecycleEventListener(this);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private String getCurrentOrientation() {
        int rotation = ((WindowManager) getReactApplicationContext().getSystemService("window")).getDefaultDisplay().getRotation();
        if (rotation == 0) {
            return "PORTRAIT";
        }
        if (rotation == 1) {
            return "LANDSCAPE-LEFT";
        }
        if (rotation != 2) {
            return rotation != 3 ? "UNKNOWN" : "LANDSCAPE-RIGHT";
        }
        return "PORTRAIT-UPSIDEDOWN";
    }

    @ReactMethod
    public void getOrientation(Callback callback) {
        callback.invoke(getCurrentOrientation());
    }

    @ReactMethod
    public void getDeviceOrientation(Callback callback) {
        callback.invoke(this.lastDeviceOrientationValue);
    }

    @ReactMethod
    public void lockToPortrait() {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity != null) {
            currentActivity.setRequestedOrientation(1);
            this.isLocked = true;
            this.lastOrientationValue = "PORTRAIT";
            WritableMap createMap = Arguments.createMap();
            createMap.putString("orientation", this.lastOrientationValue);
            if (this.ctx.hasActiveCatalystInstance()) {
                ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.ctx.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("orientationDidChange", createMap);
            }
            WritableMap createMap2 = Arguments.createMap();
            createMap2.putString("orientation", this.lastOrientationValue);
            if (this.ctx.hasActiveCatalystInstance()) {
                ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.ctx.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("lockDidChange", createMap2);
            }
        }
    }

    @ReactMethod
    public void lockToPortraitUpsideDown() {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity != null) {
            currentActivity.setRequestedOrientation(9);
            this.isLocked = true;
            this.lastOrientationValue = "PORTRAIT-UPSIDEDOWN";
            WritableMap createMap = Arguments.createMap();
            createMap.putString("orientation", this.lastOrientationValue);
            if (this.ctx.hasActiveCatalystInstance()) {
                ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.ctx.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("orientationDidChange", createMap);
            }
            WritableMap createMap2 = Arguments.createMap();
            createMap2.putString("orientation", this.lastOrientationValue);
            if (this.ctx.hasActiveCatalystInstance()) {
                ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.ctx.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("lockDidChange", createMap2);
            }
        }
    }

    @ReactMethod
    public void lockToLandscape() {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity != null) {
            currentActivity.setRequestedOrientation(6);
            this.isLocked = true;
            this.lastOrientationValue = "LANDSCAPE-LEFT";
            WritableMap createMap = Arguments.createMap();
            createMap.putString("orientation", this.lastOrientationValue);
            if (this.ctx.hasActiveCatalystInstance()) {
                ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.ctx.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("orientationDidChange", createMap);
            }
            WritableMap createMap2 = Arguments.createMap();
            createMap2.putString("orientation", this.lastOrientationValue);
            if (this.ctx.hasActiveCatalystInstance()) {
                ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.ctx.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("lockDidChange", createMap2);
            }
        }
    }

    @ReactMethod
    public void lockToLandscapeLeft() {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity != null) {
            currentActivity.setRequestedOrientation(0);
            this.isLocked = true;
            this.lastOrientationValue = "LANDSCAPE-LEFT";
            WritableMap createMap = Arguments.createMap();
            createMap.putString("orientation", this.lastOrientationValue);
            if (this.ctx.hasActiveCatalystInstance()) {
                ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.ctx.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("orientationDidChange", createMap);
            }
            WritableMap createMap2 = Arguments.createMap();
            createMap2.putString("orientation", this.lastOrientationValue);
            if (this.ctx.hasActiveCatalystInstance()) {
                ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.ctx.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("lockDidChange", createMap2);
            }
        }
    }

    @ReactMethod
    public void lockToLandscapeRight() {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity != null) {
            currentActivity.setRequestedOrientation(8);
            this.isLocked = true;
            this.lastOrientationValue = "LANDSCAPE-RIGHT";
            WritableMap createMap = Arguments.createMap();
            createMap.putString("orientation", this.lastOrientationValue);
            if (this.ctx.hasActiveCatalystInstance()) {
                ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.ctx.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("orientationDidChange", createMap);
            }
            WritableMap createMap2 = Arguments.createMap();
            createMap2.putString("orientation", this.lastOrientationValue);
            if (this.ctx.hasActiveCatalystInstance()) {
                ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.ctx.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("lockDidChange", createMap2);
            }
        }
    }

    @ReactMethod
    public void unlockAllOrientations() {
        Activity currentActivity;
        if (this.isLocked && (currentActivity = getCurrentActivity()) != null) {
            currentActivity.setRequestedOrientation(-1);
            this.isLocked = false;
            this.lastOrientationValue = this.lastDeviceOrientationValue;
            WritableMap createMap = Arguments.createMap();
            createMap.putString("orientation", this.lastOrientationValue);
            if (this.ctx.hasActiveCatalystInstance()) {
                ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.ctx.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("orientationDidChange", createMap);
            }
            WritableMap createMap2 = Arguments.createMap();
            createMap2.putString("orientation", "UNKNOWN");
            if (this.ctx.hasActiveCatalystInstance()) {
                ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.ctx.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("lockDidChange", createMap2);
            }
        }
    }

    @ReactMethod
    public void getAutoRotateState(Callback callback) {
        callback.invoke(Boolean.valueOf(Settings.System.getInt(this.ctx.getContentResolver(), "accelerometer_rotation", 0) == 1));
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    @Nullable
    public Map<String, Object> getConstants() {
        HashMap hashMap = new HashMap();
        hashMap.put("initialOrientation", getCurrentOrientation());
        return hashMap;
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
        FLog.i("ReactNative", "orientation detect enabled.");
        this.mOrientationListener.enable();
        Activity currentActivity = getCurrentActivity();
        if (currentActivity != null) {
            currentActivity.registerReceiver(this.mReceiver, new IntentFilter("onConfigurationChanged"));
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
        FLog.d("ReactNative", "orientation detect disabled.");
        this.mOrientationListener.disable();
        Activity currentActivity = getCurrentActivity();
        if (currentActivity != null) {
            try {
                currentActivity.unregisterReceiver(this.mReceiver);
            } catch (IllegalArgumentException e) {
                FLog.w("ReactNative", "Receiver already unregistered", e);
            }
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        FLog.d("ReactNative", "orientation detect disabled.");
        this.mOrientationListener.disable();
        Activity currentActivity = getCurrentActivity();
        if (currentActivity != null) {
            try {
                currentActivity.unregisterReceiver(this.mReceiver);
            } catch (IllegalArgumentException e) {
                FLog.w("ReactNative", "Receiver already unregistered", e);
            }
        }
    }
}
