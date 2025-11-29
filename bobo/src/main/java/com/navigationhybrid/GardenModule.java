package com.navigationhybrid;

import android.app.Activity;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.Log;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableMap;
import java.util.HashMap;
import java.util.Map;
import me.listenzz.navigation.AwesomeFragment;
import me.listenzz.navigation.DrawerFragment;
import me.listenzz.navigation.FragmentHelper;
import me.listenzz.navigation.TabBarFragment;

public class GardenModule extends ReactContextBaseJavaModule {
    private static final String TAG = "ReactNative";

    @Override // com.facebook.react.bridge.NativeModule
    @NonNull
    public String getName() {
        return "GardenHybrid";
    }

    @NonNull
    static Bundle mergeOptions(@NonNull Bundle bundle, @NonNull String str, @NonNull ReadableMap readableMap) {
        Bundle bundle2 = bundle.getBundle(str);
        if (bundle2 == null) {
            bundle2 = new Bundle();
        }
        WritableMap createMap = Arguments.createMap();
        createMap.merge(Arguments.fromBundle(bundle2));
        createMap.merge(readableMap);
        Bundle bundle3 = Arguments.toBundle(createMap);
        if (bundle3 != null) {
            return bundle3;
        }
        throw new NullPointerException("merge fail.");
    }

    public GardenModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    @Nullable
    public Map<String, Object> getConstants() {
        HashMap hashMap = new HashMap();
        hashMap.put("DARK_CONTENT", Constants.TOP_BAR_STYLE_DARK_CONTENT);
        hashMap.put("LIGHT_CONTENT", Constants.TOP_BAR_STYLE_LIGHT_CONTENT);
        hashMap.put("TOOLBAR_HEIGHT", Integer.valueOf(Build.VERSION.SDK_INT >= 21 ? 56 : 48));
        return hashMap;
    }

    @ReactMethod
    public void setStyle(final ReadableMap readableMap) {
        UiThreadUtil.runOnUiThread(new Runnable() {
            /* class com.navigationhybrid.GardenModule.AnonymousClass1 */

            public void run() {
                if (GardenModule.this.getReactApplicationContext() != null) {
                    Garden.createGlobalStyle(Arguments.toBundle(readableMap));
                    ReactAppCompatActivity reactAppCompatActivity = (ReactAppCompatActivity) GardenModule.this.getCurrentActivity();
                    if (reactAppCompatActivity != null && !reactAppCompatActivity.isFinishing() && ReactBridgeManager.get().isReactModuleRegisterCompleted()) {
                        reactAppCompatActivity.inflateStyle();
                    }
                }
            }
        });
    }

    @ReactMethod
    public void setPassThroughTouches(final String str, final ReadableMap readableMap) {
        Log.i("ReactNative", "setPassThroughTouches:" + readableMap);
        UiThreadUtil.runOnUiThread(new Runnable() {
            /* class com.navigationhybrid.GardenModule.AnonymousClass2 */

            public void run() {
                HybridFragment findHybridFragmentBySceneId = GardenModule.this.findHybridFragmentBySceneId(str);
                if (findHybridFragmentBySceneId != null && findHybridFragmentBySceneId.getView() != null) {
                    Bundle options = findHybridFragmentBySceneId.getOptions();
                    if (readableMap.hasKey("passThroughTouches")) {
                        boolean z = readableMap.getBoolean("passThroughTouches");
                        options.putBoolean("passThroughTouches", z);
                        findHybridFragmentBySceneId.getGarden().setPassThroughTouches(z);
                    }
                }
            }
        });
    }

    @ReactMethod
    public void setLeftBarButtonItem(final String str, final ReadableMap readableMap) {
        UiThreadUtil.runOnUiThread(new Runnable() {
            /* class com.navigationhybrid.GardenModule.AnonymousClass3 */

            public void run() {
                HybridFragment findHybridFragmentBySceneId = GardenModule.this.findHybridFragmentBySceneId(str);
                if (findHybridFragmentBySceneId != null && findHybridFragmentBySceneId.getView() != null) {
                    Bundle options = findHybridFragmentBySceneId.getOptions();
                    Bundle mergeOptions = GardenModule.mergeOptions(options, "leftBarButtonItem", readableMap);
                    options.putBundle("leftBarButtonItem", mergeOptions);
                    findHybridFragmentBySceneId.setOptions(options);
                    findHybridFragmentBySceneId.getGarden().setLeftBarButtonItem(mergeOptions);
                }
            }
        });
    }

    @ReactMethod
    public void setRightBarButtonItem(final String str, final ReadableMap readableMap) {
        UiThreadUtil.runOnUiThread(new Runnable() {
            /* class com.navigationhybrid.GardenModule.AnonymousClass4 */

            public void run() {
                HybridFragment findHybridFragmentBySceneId = GardenModule.this.findHybridFragmentBySceneId(str);
                if (findHybridFragmentBySceneId != null && findHybridFragmentBySceneId.getView() != null) {
                    Bundle options = findHybridFragmentBySceneId.getOptions();
                    Bundle mergeOptions = GardenModule.mergeOptions(options, "rightBarButtonItem", readableMap);
                    options.putBundle("rightBarButtonItem", mergeOptions);
                    findHybridFragmentBySceneId.setOptions(options);
                    findHybridFragmentBySceneId.getGarden().setRightBarButtonItem(mergeOptions);
                }
            }
        });
    }

    @ReactMethod
    public void setTitleItem(final String str, final ReadableMap readableMap) {
        UiThreadUtil.runOnUiThread(new Runnable() {
            /* class com.navigationhybrid.GardenModule.AnonymousClass5 */

            public void run() {
                HybridFragment findHybridFragmentBySceneId = GardenModule.this.findHybridFragmentBySceneId(str);
                if (findHybridFragmentBySceneId != null && findHybridFragmentBySceneId.getView() != null) {
                    Bundle options = findHybridFragmentBySceneId.getOptions();
                    Bundle mergeOptions = GardenModule.mergeOptions(options, "titleItem", readableMap);
                    options.putBundle("titleItem", mergeOptions);
                    findHybridFragmentBySceneId.setOptions(options);
                    findHybridFragmentBySceneId.getGarden().setTitleItem(mergeOptions);
                }
            }
        });
    }

    @ReactMethod
    public void setStatusBarColor(final String str, final ReadableMap readableMap) {
        Log.i("ReactNative", "setStatusBarColor:" + readableMap);
        UiThreadUtil.runOnUiThread(new Runnable() {
            /* class com.navigationhybrid.GardenModule.AnonymousClass6 */

            public void run() {
                HybridFragment findHybridFragmentBySceneId = GardenModule.this.findHybridFragmentBySceneId(str);
                if (findHybridFragmentBySceneId != null && findHybridFragmentBySceneId.getView() != null) {
                    Bundle options = findHybridFragmentBySceneId.getOptions();
                    String str = null;
                    if (readableMap.hasKey("statusBarColorAndroid")) {
                        str = readableMap.getString("statusBarColorAndroid");
                    } else if (readableMap.hasKey("statusBarColor")) {
                        str = readableMap.getString("statusBarColor");
                    }
                    if (str != null) {
                        options.putString("statusBarColor", str);
                        findHybridFragmentBySceneId.getGarden().setStatusBarColor(Color.parseColor(str));
                    }
                }
            }
        });
    }

    @ReactMethod
    public void setStatusBarHidden(final String str, final ReadableMap readableMap) {
        Log.i("ReactNative", "setStatusBarHidden:" + readableMap);
        UiThreadUtil.runOnUiThread(new Runnable() {
            /* class com.navigationhybrid.GardenModule.AnonymousClass7 */

            public void run() {
                HybridFragment findHybridFragmentBySceneId = GardenModule.this.findHybridFragmentBySceneId(str);
                if (findHybridFragmentBySceneId != null && findHybridFragmentBySceneId.getView() != null) {
                    Bundle options = findHybridFragmentBySceneId.getOptions();
                    if (readableMap.hasKey("statusBarHidden")) {
                        boolean z = readableMap.getBoolean("statusBarHidden");
                        options.putBoolean("statusBarHidden", z);
                        findHybridFragmentBySceneId.getGarden().setStatusBarHidden(z);
                    }
                }
            }
        });
    }

    @ReactMethod
    public void updateTopBar(final String str, final ReadableMap readableMap) {
        Log.i("ReactNative", "updateTopBar:" + readableMap);
        UiThreadUtil.runOnUiThread(new Runnable() {
            /* class com.navigationhybrid.GardenModule.AnonymousClass8 */

            public void run() {
                HybridFragment findHybridFragmentBySceneId = GardenModule.this.findHybridFragmentBySceneId(str);
                if (findHybridFragmentBySceneId != null && findHybridFragmentBySceneId.getView() != null) {
                    findHybridFragmentBySceneId.getGarden().updateToolbar(readableMap);
                }
            }
        });
    }

    @ReactMethod
    public void updateTabBar(final String str, final ReadableMap readableMap) {
        Log.i("ReactNative", "updateTabBar:" + readableMap);
        UiThreadUtil.runOnUiThread(new Runnable() {
            /* class com.navigationhybrid.GardenModule.AnonymousClass9 */

            public void run() {
                TabBarFragment tabBarFragment;
                AwesomeFragment findFragmentBySceneId = GardenModule.this.findFragmentBySceneId(str);
                if (findFragmentBySceneId != null && findFragmentBySceneId.getView() != null && (tabBarFragment = findFragmentBySceneId.getTabBarFragment()) != null) {
                    Bundle bundle = new Bundle();
                    bundle.putString("action", Constants.ACTION_UPDATE_TAB_BAR);
                    bundle.putBundle(Constants.ARG_OPTIONS, Arguments.toBundle(readableMap));
                    tabBarFragment.updateTabBar(bundle);
                }
            }
        });
    }

    @ReactMethod
    public void replaceTabIcon(final String str, final int i, final ReadableMap readableMap, final ReadableMap readableMap2) {
        UiThreadUtil.runOnUiThread(new Runnable() {
            /* class com.navigationhybrid.GardenModule.AnonymousClass10 */

            public void run() {
                TabBarFragment tabBarFragment;
                AwesomeFragment findFragmentBySceneId = GardenModule.this.findFragmentBySceneId(str);
                if (findFragmentBySceneId != null && findFragmentBySceneId.getView() != null && (tabBarFragment = findFragmentBySceneId.getTabBarFragment()) != null) {
                    Bundle bundle = new Bundle();
                    bundle.putString("action", Constants.ACTION_SET_TAB_ICON);
                    bundle.putInt("index", i);
                    bundle.putBundle(Constants.ARG_ICON, Arguments.toBundle(readableMap));
                    bundle.putBundle(Constants.ARG_ICON_SELECTED, Arguments.toBundle(readableMap2));
                    tabBarFragment.updateTabBar(bundle);
                }
            }
        });
    }

    @ReactMethod
    public void setTabBadgeText(final String str, final int i, final String str2) {
        UiThreadUtil.runOnUiThread(new Runnable() {
            /* class com.navigationhybrid.GardenModule.AnonymousClass11 */

            public void run() {
                TabBarFragment tabBarFragment;
                AwesomeFragment findFragmentBySceneId = GardenModule.this.findFragmentBySceneId(str);
                if (findFragmentBySceneId != null && (tabBarFragment = findFragmentBySceneId.getTabBarFragment()) != null) {
                    Bundle bundle = new Bundle();
                    bundle.putString("action", Constants.ACTION_SET_BADGE_TEXT);
                    bundle.putInt("index", i);
                    bundle.putString(Constants.ARG_BADGE_TEXT, str2);
                    tabBarFragment.updateTabBar(bundle);
                }
            }
        });
    }

    @ReactMethod
    public void showRedPointAtIndex(final int i, final String str) {
        UiThreadUtil.runOnUiThread(new Runnable() {
            /* class com.navigationhybrid.GardenModule.AnonymousClass12 */

            public void run() {
                TabBarFragment tabBarFragment;
                AwesomeFragment findFragmentBySceneId = GardenModule.this.findFragmentBySceneId(str);
                if (findFragmentBySceneId != null && (tabBarFragment = findFragmentBySceneId.getTabBarFragment()) != null) {
                    Bundle bundle = new Bundle();
                    bundle.putString("action", Constants.ACTION_SET_RED_POINT);
                    bundle.putInt("index", i);
                    bundle.putBoolean("visible", true);
                    tabBarFragment.updateTabBar(bundle);
                }
            }
        });
    }

    @ReactMethod
    public void hideRedPointAtIndex(final int i, final String str) {
        UiThreadUtil.runOnUiThread(new Runnable() {
            /* class com.navigationhybrid.GardenModule.AnonymousClass13 */

            public void run() {
                TabBarFragment tabBarFragment;
                AwesomeFragment findFragmentBySceneId = GardenModule.this.findFragmentBySceneId(str);
                if (findFragmentBySceneId != null && (tabBarFragment = findFragmentBySceneId.getTabBarFragment()) != null) {
                    Bundle bundle = new Bundle();
                    bundle.putString("action", Constants.ACTION_SET_RED_POINT);
                    bundle.putInt("index", i);
                    bundle.putBoolean("visible", false);
                    tabBarFragment.updateTabBar(bundle);
                }
            }
        });
    }

    @ReactMethod
    public void setMenuInteractive(final String str, final boolean z) {
        UiThreadUtil.runOnUiThread(new Runnable() {
            /* class com.navigationhybrid.GardenModule.AnonymousClass14 */

            public void run() {
                DrawerFragment drawerFragment;
                AwesomeFragment findFragmentBySceneId = GardenModule.this.findFragmentBySceneId(str);
                if (findFragmentBySceneId != null && (drawerFragment = findFragmentBySceneId.getDrawerFragment()) != null) {
                    drawerFragment.setDrawerLockMode(!z ? 1 : 0);
                }
            }
        });
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private AwesomeFragment findFragmentBySceneId(String str) {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity instanceof ReactAppCompatActivity) {
            return (AwesomeFragment) FragmentHelper.findDescendantFragment(((ReactAppCompatActivity) currentActivity).getSupportFragmentManager(), str);
        }
        return null;
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private HybridFragment findHybridFragmentBySceneId(String str) {
        AwesomeFragment findFragmentBySceneId = findFragmentBySceneId(str);
        if (findFragmentBySceneId instanceof HybridFragment) {
            return (HybridFragment) findFragmentBySceneId;
        }
        return null;
    }
}
