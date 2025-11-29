package com.taihua.hud;

import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;

public class HUDModule extends ReactContextBaseJavaModule {
    private static int hudKeyGenerator;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private SparseArray<HUD> hudSparseArray = new SparseArray<>();

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "HUD";
    }

    public HUDModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        reactApplicationContext.addLifecycleEventListener(new LifecycleEventListener() {
            /* class com.taihua.hud.HUDModule.AnonymousClass1 */

            @Override // com.facebook.react.bridge.LifecycleEventListener
            public void onHostPause() {
            }

            @Override // com.facebook.react.bridge.LifecycleEventListener
            public void onHostResume() {
            }

            @Override // com.facebook.react.bridge.LifecycleEventListener
            public void onHostDestroy() {
                HUDModule.this.handler.removeCallbacksAndMessages(null);
                int size = HUDModule.this.hudSparseArray.size();
                while (true) {
                    size--;
                    if (size > -1) {
                        HUDModule.this.hudSparseArray.removeAt(size);
                        ((HUD) HUDModule.this.hudSparseArray.valueAt(size)).onDestroy();
                    } else {
                        return;
                    }
                }
            }
        });
    }

    @ReactMethod
    public void create(final Promise promise) {
        this.handler.post(new Runnable() {
            /* class com.taihua.hud.HUDModule.AnonymousClass2 */

            public void run() {
                if (HUDModule.this.getCurrentActivity() != null) {
                    promise.resolve(Integer.valueOf(HUDModule.this.setupHud(new HUD(HUDModule.this.getCurrentActivity()))));
                    return;
                }
                promise.reject("404", "host is missing");
            }
        });
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private int setupHud(HUD hud) {
        final int i = hudKeyGenerator;
        hudKeyGenerator = i + 1;
        hud.setDismissListener(new DialogInterface.OnDismissListener() {
            /* class com.taihua.hud.HUDModule.AnonymousClass3 */

            public void onDismiss(DialogInterface dialogInterface) {
                HUDModule.this.hudSparseArray.remove(i);
                ReactApplicationContext reactApplicationContext = HUDModule.this.getReactApplicationContext();
                if (reactApplicationContext != null) {
                    WritableNativeMap writableNativeMap = new WritableNativeMap();
                    writableNativeMap.putInt("hudKey", i);
                    ((DeviceEventManagerModule.RCTDeviceEventEmitter) reactApplicationContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("ON_HUD_DISMISS", writableNativeMap);
                }
            }
        });
        this.hudSparseArray.put(i, hud);
        return i;
    }

    @ReactMethod
    public void spinner(final int i, final String str) {
        this.handler.post(new Runnable() {
            /* class com.taihua.hud.HUDModule.AnonymousClass4 */

            public void run() {
                HUD hud = (HUD) HUDModule.this.hudSparseArray.get(i);
                if (hud != null) {
                    String str = str;
                    if (str == null) {
                        str = HUDConfig.loadingText;
                    }
                    hud.spinner(str);
                }
            }
        });
    }

    @ReactMethod
    public void hide(final int i) {
        this.handler.post(new Runnable() {
            /* class com.taihua.hud.HUDModule.AnonymousClass5 */

            public void run() {
                HUD hud = (HUD) HUDModule.this.hudSparseArray.get(i);
                if (hud != null) {
                    hud.hide();
                }
            }
        });
    }

    @ReactMethod
    public void hideDelay(final int i, final int i2) {
        this.handler.post(new Runnable() {
            /* class com.taihua.hud.HUDModule.AnonymousClass6 */

            public void run() {
                HUD hud = (HUD) HUDModule.this.hudSparseArray.get(i);
                if (hud != null) {
                    hud.hideDelay(i2);
                }
            }
        });
    }

    @ReactMethod
    public void hideDelayDefault(final int i) {
        this.handler.post(new Runnable() {
            /* class com.taihua.hud.HUDModule.AnonymousClass7 */

            public void run() {
                HUD hud = (HUD) HUDModule.this.hudSparseArray.get(i);
                if (hud != null) {
                    hud.hideDelayDefault();
                }
            }
        });
    }

    @ReactMethod
    public void text(final int i, final String str) {
        this.handler.post(new Runnable() {
            /* class com.taihua.hud.HUDModule.AnonymousClass8 */

            public void run() {
                HUD hud = (HUD) HUDModule.this.hudSparseArray.get(i);
                if (hud != null) {
                    hud.text(str);
                }
            }
        });
    }

    @ReactMethod
    public void info(final int i, final String str) {
        this.handler.post(new Runnable() {
            /* class com.taihua.hud.HUDModule.AnonymousClass9 */

            public void run() {
                HUD hud = (HUD) HUDModule.this.hudSparseArray.get(i);
                if (hud != null) {
                    hud.info(str);
                }
            }
        });
    }

    @ReactMethod
    public void done(final int i, final String str) {
        this.handler.post(new Runnable() {
            /* class com.taihua.hud.HUDModule.AnonymousClass10 */

            public void run() {
                HUD hud = (HUD) HUDModule.this.hudSparseArray.get(i);
                if (hud != null) {
                    hud.done(str);
                }
            }
        });
    }

    @ReactMethod
    public void error(final int i, final String str) {
        this.handler.post(new Runnable() {
            /* class com.taihua.hud.HUDModule.AnonymousClass11 */

            public void run() {
                HUD hud = (HUD) HUDModule.this.hudSparseArray.get(i);
                if (hud != null) {
                    hud.error(str);
                }
            }
        });
    }

    @ReactMethod
    public void config(ReadableMap readableMap) {
        if (readableMap.hasKey("backgroundColor")) {
            HUDConfig.backgroundColor = Color.parseColor(readableMap.getString("backgroundColor"));
        } else {
            HUDConfig.backgroundColor = HUDConfig.DEFAULT_BACKGROUND_COLOR;
        }
        if (readableMap.hasKey("tintColor")) {
            HUDConfig.tintColor = Color.parseColor(readableMap.getString("tintColor"));
        } else {
            HUDConfig.tintColor = HUDConfig.DEFAULT_TINT_COLOR;
        }
        if (readableMap.hasKey("cornerRadius")) {
            HUDConfig.cornerRadius = (float) readableMap.getDouble("cornerRadius");
        } else {
            HUDConfig.cornerRadius = HUDConfig.DEFAULT_CORNER_RADIUS;
        }
        if (readableMap.hasKey("duration")) {
            HUDConfig.duration = readableMap.getInt("duration");
        } else {
            HUDConfig.duration = HUDConfig.DEFAULT_DURATION;
        }
        if (readableMap.hasKey("graceTime")) {
            HUDConfig.graceTime = readableMap.getInt("graceTime");
        } else {
            HUDConfig.graceTime = HUDConfig.DEFAULT_GRACE_TIME;
        }
        if (readableMap.hasKey("minShowTime")) {
            HUDConfig.minShowTime = readableMap.getInt("minShowTime");
        } else {
            HUDConfig.minShowTime = HUDConfig.DEFAULT_MIN_SHOW_TIME;
        }
        if (readableMap.hasKey("loadingText")) {
            HUDConfig.loadingText = readableMap.getString("loadingText");
        } else {
            HUDConfig.loadingText = HUDConfig.DEFAULT_LOADING_TEXT;
        }
    }
}
