package com.navigationhybrid;

import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.UiThread;
import android.support.v4.app.FragmentManager;
import android.util.Log;
import com.facebook.react.ReactInstanceManager;
import com.facebook.react.ReactNativeHost;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.navigationhybrid.navigator.DrawerNavigator;
import com.navigationhybrid.navigator.Navigator;
import com.navigationhybrid.navigator.ScreenNavigator;
import com.navigationhybrid.navigator.StackNavigator;
import com.navigationhybrid.navigator.TabNavigator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import me.listenzz.navigation.AwesomeFragment;
import me.listenzz.navigation.FragmentHelper;
import me.listenzz.navigation.TabBarItem;

@UiThread
public class ReactBridgeManager {
    private static final String TAG = "ReactNative";
    private static final ReactBridgeManager instance = new ReactBridgeManager();
    private MemoryWatcher memoryWatcher = null;
    private final HashMap<String, Class<? extends HybridFragment>> nativeModules = new HashMap<>();
    private final List<Navigator> navigators = new ArrayList();
    private ReadableMap pendingLayout;
    private boolean reactModuleRegisterCompleted = false;
    private final CopyOnWriteArrayList<ReactModuleRegisterListener> reactModuleRegisterListeners = new CopyOnWriteArrayList<>();
    private final HashMap<String, ReadableMap> reactModules = new HashMap<>();
    private ReactNativeHost reactNativeHost;
    private ReadableMap rootLayout;
    private ReadableMap stickyLayout;

    public interface MemoryWatcher {
        void watch(Object obj);
    }

    public interface ReactModuleRegisterListener {
        void onReactModuleRegisterCompleted();
    }

    public static ReactBridgeManager get() {
        return instance;
    }

    private ReactBridgeManager() {
        registerNavigator(new ScreenNavigator());
        registerNavigator(new StackNavigator());
        registerNavigator(new TabNavigator());
        registerNavigator(new DrawerNavigator());
    }

    public void install(@NonNull ReactNativeHost reactNativeHost2) {
        this.reactNativeHost = reactNativeHost2;
        setup();
    }

    private void setup() {
        ReactInstanceManager reactInstanceManager = getReactInstanceManager();
        reactInstanceManager.addReactInstanceEventListener(new ReactInstanceManager.ReactInstanceEventListener() {
            /* class com.navigationhybrid.ReactBridgeManager.AnonymousClass1 */

            @Override // com.facebook.react.ReactInstanceManager.ReactInstanceEventListener
            public void onReactContextInitialized(ReactContext reactContext) {
                Log.i("ReactNative", "react instance context initialized.");
                ReactBridgeManager.this.rootLayout = null;
                ReactBridgeManager.this.stickyLayout = null;
                ReactBridgeManager.this.pendingLayout = null;
            }
        });
        if (!reactInstanceManager.hasStartedCreatingInitialContext()) {
            Log.i("ReactNative", "create react context");
            reactInstanceManager.createReactContextInBackground();
        }
    }

    @NonNull
    public ReactNativeHost getReactNativeHost() {
        checkReactNativeHost();
        return this.reactNativeHost;
    }

    @NonNull
    public ReactInstanceManager getReactInstanceManager() {
        checkReactNativeHost();
        return this.reactNativeHost.getReactInstanceManager();
    }

    @Nullable
    public ReactContext getReactContext() {
        return getReactInstanceManager().getCurrentReactContext();
    }

    private void checkReactNativeHost() {
        if (this.reactNativeHost == null) {
            throw new IllegalStateException("must call ReactBridgeManager#install first");
        }
    }

    public void registerNativeModule(@NonNull String str, @NonNull Class<? extends HybridFragment> cls) {
        this.nativeModules.put(str, cls);
    }

    public boolean hasNativeModule(@NonNull String str) {
        return this.nativeModules.containsKey(str);
    }

    @Nullable
    public Class<? extends HybridFragment> nativeModuleClassForName(@NonNull String str) {
        return this.nativeModules.get(str);
    }

    public void registerReactModule(@NonNull String str, @Nullable ReadableMap readableMap) {
        this.reactModules.put(str, readableMap);
    }

    public boolean hasReactModule(@NonNull String str) {
        return this.reactModules.containsKey(str);
    }

    @Nullable
    public ReadableMap reactModuleOptionsForKey(@NonNull String str) {
        return this.reactModules.get(str);
    }

    public boolean isReactModuleRegisterCompleted() {
        return this.reactModuleRegisterCompleted;
    }

    public void setReactModuleRegisterCompleted(boolean z) {
        this.reactModuleRegisterCompleted = z;
    }

    public void startRegisterReactModule() {
        this.reactModules.clear();
        this.reactModuleRegisterCompleted = false;
    }

    public void endRegisterReactModule() {
        this.reactModuleRegisterCompleted = true;
        Log.i("ReactNative", "react module registry completed");
        Iterator<ReactModuleRegisterListener> it2 = this.reactModuleRegisterListeners.iterator();
        while (it2.hasNext()) {
            it2.next().onReactModuleRegisterCompleted();
        }
    }

    public void addReactModuleRegisterListener(@NonNull ReactModuleRegisterListener reactModuleRegisterListener) {
        this.reactModuleRegisterListeners.add(reactModuleRegisterListener);
    }

    public void removeReactModuleRegisterListener(@NonNull ReactModuleRegisterListener reactModuleRegisterListener) {
        this.reactModuleRegisterListeners.remove(reactModuleRegisterListener);
    }

    public void setRootLayout(@NonNull ReadableMap readableMap, boolean z) {
        if (z && !hasStickyLayout()) {
            this.stickyLayout = readableMap;
        }
        this.rootLayout = readableMap;
    }

    @Nullable
    public ReadableMap getRootLayout() {
        return this.rootLayout;
    }

    public boolean hasRootLayout() {
        return this.rootLayout != null;
    }

    @Nullable
    public ReadableMap getStickyLayout() {
        return this.stickyLayout;
    }

    public boolean hasStickyLayout() {
        return this.stickyLayout != null;
    }

    public void setPendingLayout(@Nullable ReadableMap readableMap) {
        this.pendingLayout = readableMap;
    }

    @Nullable
    public ReadableMap getPendingLayout() {
        return this.pendingLayout;
    }

    public boolean hasPendingLayout() {
        return this.pendingLayout != null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:6:0x0010  */
    @Nullable
    public AwesomeFragment createFragment(@Nullable ReadableMap readableMap) {
        AwesomeFragment awesomeFragment = null;
        if (readableMap == null) {
            return null;
        }
        Iterator<Navigator> it2 = this.navigators.iterator();
        while (it2.hasNext() && (awesomeFragment = it2.next().createFragment(readableMap)) == null) {
            while (it2.hasNext()) {
                while (it2.hasNext()) {
                }
            }
        }
        return awesomeFragment;
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0057  */
    public void buildRouteGraph(@Nullable AwesomeFragment awesomeFragment, @NonNull ArrayList<Bundle> arrayList, @NonNull ArrayList<Bundle> arrayList2) {
        FragmentManager fragmentManager;
        if (!(awesomeFragment == null || (fragmentManager = awesomeFragment.getFragmentManager()) == null || fragmentManager.isDestroyed())) {
            FragmentHelper.executePendingTransactionsSafe(fragmentManager);
            List<AwesomeFragment> childFragmentsAtAddedList = awesomeFragment.getChildFragmentsAtAddedList();
            if (childFragmentsAtAddedList.size() > 0) {
                for (int i = 0; i < childFragmentsAtAddedList.size(); i++) {
                    AwesomeFragment awesomeFragment2 = childFragmentsAtAddedList.get(i);
                    if (awesomeFragment2.getShowsDialog()) {
                        Iterator<Navigator> it2 = this.navigators.iterator();
                        while (it2.hasNext() && !it2.next().buildRouteGraph(awesomeFragment2, arrayList2, arrayList2)) {
                            while (it2.hasNext()) {
                                while (it2.hasNext()) {
                                }
                            }
                        }
                    }
                }
            }
            Iterator<Navigator> it3 = this.navigators.iterator();
            while (it3.hasNext() && !it3.next().buildRouteGraph(awesomeFragment, arrayList, arrayList2)) {
                while (it3.hasNext()) {
                    while (it3.hasNext()) {
                    }
                }
                return;
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x003d  */
    @Nullable
    public HybridFragment primaryFragment(@Nullable AwesomeFragment awesomeFragment) {
        HybridFragment hybridFragment = null;
        if (awesomeFragment == null) {
            return null;
        }
        FragmentManager fragmentManager = awesomeFragment.getFragmentManager();
        if (fragmentManager != null && !fragmentManager.isDestroyed()) {
            FragmentHelper.executePendingTransactionsSafe(fragmentManager);
            List<AwesomeFragment> childFragmentsAtAddedList = awesomeFragment.getChildFragmentsAtAddedList();
            if (childFragmentsAtAddedList.size() > 0) {
                AwesomeFragment awesomeFragment2 = childFragmentsAtAddedList.get(childFragmentsAtAddedList.size() - 1);
                if (awesomeFragment2.getShowsDialog()) {
                    awesomeFragment = awesomeFragment2;
                }
            }
            Iterator<Navigator> it2 = this.navigators.iterator();
            while (it2.hasNext() && (hybridFragment = it2.next().primaryFragment(awesomeFragment)) == null) {
                while (it2.hasNext()) {
                    while (it2.hasNext()) {
                    }
                }
            }
        }
        return hybridFragment;
    }

    public void handleNavigation(@NonNull AwesomeFragment awesomeFragment, @NonNull String str, @NonNull ReadableMap readableMap) {
        for (Navigator navigator : this.navigators) {
            if (navigator.supportActions().contains(str)) {
                navigator.handleNavigation(awesomeFragment, str, readableMap);
                return;
            }
        }
    }

    @NonNull
    public HybridFragment createFragment(@NonNull String str) {
        return createFragment(str, null, null);
    }

    @NonNull
    public HybridFragment createFragment(@NonNull String str, @Nullable Bundle bundle, @Nullable Bundle bundle2) {
        HybridFragment hybridFragment;
        Bundle bundle3;
        if (isReactModuleRegisterCompleted()) {
            String str2 = null;
            if (hasReactModule(str)) {
                hybridFragment = new ReactFragment();
            } else {
                Class<? extends HybridFragment> nativeModuleClassForName = nativeModuleClassForName(str);
                if (nativeModuleClassForName != null) {
                    try {
                        hybridFragment = (HybridFragment) nativeModuleClassForName.newInstance();
                    } catch (Exception unused) {
                        hybridFragment = null;
                    }
                } else {
                    throw new IllegalArgumentException("未能找到名为 " + str + " 的模块，你是否忘了注册？");
                }
            }
            if (hybridFragment != null) {
                if (bundle2 == null) {
                    bundle2 = new Bundle();
                }
                if (bundle == null) {
                    bundle = new Bundle();
                }
                if (hasReactModule(str)) {
                    ReadableMap reactModuleOptionsForKey = reactModuleOptionsForKey(str);
                    if (reactModuleOptionsForKey == null) {
                        reactModuleOptionsForKey = Arguments.createMap();
                    }
                    WritableMap createMap = Arguments.createMap();
                    createMap.merge(reactModuleOptionsForKey);
                    createMap.merge(Arguments.fromBundle(bundle2));
                    bundle2 = Arguments.toBundle(createMap);
                }
                if (!(bundle2 == null || (bundle3 = bundle2.getBundle("tabItem")) == null)) {
                    String string = bundle3.getString("title");
                    Bundle bundle4 = bundle3.getBundle(Constants.ARG_ICON);
                    String string2 = bundle4 != null ? bundle4.getString("uri") : null;
                    Bundle bundle5 = bundle3.getBundle("selectedIcon");
                    if (bundle5 != null) {
                        str2 = bundle5.getString("uri");
                    }
                    hybridFragment.setTabBarItem(new TabBarItem(string2, str2, string));
                }
                Bundle arguments = FragmentHelper.getArguments(hybridFragment);
                arguments.putBundle(Constants.ARG_PROPS, bundle);
                arguments.putBundle(Constants.ARG_OPTIONS, bundle2);
                arguments.putString("module_name", str);
                hybridFragment.setArguments(arguments);
                return hybridFragment;
            }
            throw new NullPointerException("无法创建名为 " + str + " 的模块。");
        }
        throw new IllegalStateException("模块还没有注册完，不能执行此操作");
    }

    public void registerNavigator(@NonNull Navigator navigator) {
        this.navigators.add(0, navigator);
    }

    public void setMemoryWatcher(MemoryWatcher memoryWatcher2) {
        this.memoryWatcher = memoryWatcher2;
    }

    public void watchMemory(Object obj) {
        MemoryWatcher memoryWatcher2 = this.memoryWatcher;
        if (memoryWatcher2 != null) {
            memoryWatcher2.watch(obj);
        }
    }
}
