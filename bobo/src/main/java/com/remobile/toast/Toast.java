package com.remobile.toast;

import com.facebook.common.logging.FLog;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.uimanager.ViewProps;
import com.google.android.exoplayer2.text.ttml.TtmlNode;

public class Toast extends ReactContextBaseJavaModule implements LifecycleEventListener {
    private boolean isPaused;
    private android.widget.Toast mostRecentToast;

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RCTToast";
    }

    public Toast(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @ReactMethod
    public void show(ReadableMap readableMap) throws Exception {
        if (!this.isPaused) {
            final String string = readableMap.getString("message");
            final String string2 = readableMap.getString("duration");
            final String string3 = readableMap.getString(ViewProps.POSITION);
            final int i = readableMap.hasKey("addPixelsY") ? readableMap.getInt("addPixelsY") : 0;
            UiThreadUtil.runOnUiThread(new Runnable() {
                /* class com.remobile.toast.Toast.AnonymousClass1 */

                public void run() {
                    android.widget.Toast makeText = android.widget.Toast.makeText(Toast.this.getReactApplicationContext(), string, !"short".equals(string2) ? 1 : 0);
                    if (ViewProps.TOP.equals(string3)) {
                        makeText.setGravity(49, 0, i + 20);
                    } else if (ViewProps.BOTTOM.equals(string3)) {
                        makeText.setGravity(81, 0, 20 - i);
                    } else if (TtmlNode.CENTER.equals(string3)) {
                        makeText.setGravity(17, 0, i);
                    } else {
                        FLog.e("RCTToast", "invalid position. valid options are 'top', 'center' and 'bottom'");
                        return;
                    }
                    makeText.show();
                    Toast.this.mostRecentToast = makeText;
                }
            });
        }
    }

    @ReactMethod
    public void hide() throws Exception {
        android.widget.Toast toast = this.mostRecentToast;
        if (toast != null) {
            toast.cancel();
        }
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void initialize() {
        getReactApplicationContext().addLifecycleEventListener(this);
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
        android.widget.Toast toast = this.mostRecentToast;
        if (toast != null) {
            toast.cancel();
        }
        this.isPaused = true;
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
        this.isPaused = false;
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        this.isPaused = true;
    }
}
