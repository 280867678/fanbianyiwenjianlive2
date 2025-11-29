package com.navigationhybrid;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.content.LocalBroadcastManager;
import android.util.Pair;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.List;
import me.listenzz.navigation.AwesomeFragment;
import me.listenzz.navigation.NavigationFragment;
import me.listenzz.navigation.Style;
import me.listenzz.navigation.TabBarFragment;
import me.listenzz.navigation.TabBarItem;
import me.listenzz.navigation.TabBarProvider;

public class ReactTabBarProvider implements TabBarProvider {
    private static final String TAG = "ReactNative";
    private final ReactBridgeManager bridgeManager = ReactBridgeManager.get();
    BroadcastReceiver jsBundleReloadBroadcastReceiver = null;
    private ReactView reactView;
    private ReactTabBar tabBar;
    private ReactTabBarFragment tabBarFragment;

    @Override // me.listenzz.navigation.TabBarProvider
    public void onSaveInstanceState(@NonNull Bundle bundle) {
    }

    @Override // me.listenzz.navigation.TabBarProvider
    public View onCreateTabBar(@NonNull List<TabBarItem> list, @NonNull TabBarFragment tabBarFragment2, @Nullable Bundle bundle) {
        if (tabBarFragment2 instanceof ReactTabBarFragment) {
            ReactTabBarFragment reactTabBarFragment = (ReactTabBarFragment) tabBarFragment2;
            Bundle options = reactTabBarFragment.getOptions();
            Context requireContext = reactTabBarFragment.requireContext();
            List<AwesomeFragment> childFragments = tabBarFragment2.getChildFragments();
            if (options.getParcelableArrayList("tabs") == null) {
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    TabBarItem tabBarItem = list.get(i);
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt("index", i);
                    bundle2.putString(Constants.ARG_ICON, Utils.getIconUri(requireContext, tabBarItem.iconUri));
                    bundle2.putString("selectedIcon", Utils.getIconUri(requireContext, tabBarItem.selectedIconUri));
                    bundle2.putString("title", tabBarItem.title);
                    Pair<String, String> extractSceneIdAndModuleName = extractSceneIdAndModuleName(childFragments.get(i));
                    bundle2.putString(Constants.ARG_SCENE_ID, (String) extractSceneIdAndModuleName.first);
                    bundle2.putString("moduleName", (String) extractSceneIdAndModuleName.second);
                    arrayList.add(i, bundle2);
                }
                options.putParcelableArrayList("tabs", arrayList);
            }
            String string = options.getString("tabBarModuleName");
            if (string != null) {
                this.reactView = new ReactView(tabBarFragment2.requireContext());
                boolean z = options.getBoolean("sizeIndeterminate");
                if (z) {
                    this.reactView.setLayoutParams(new FrameLayout.LayoutParams(-1, -2, 80));
                    this.reactView.setShouldConsumeTouchEvent(false);
                } else {
                    this.reactView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1, 80));
                }
                ReactTabBar reactTabBar = new ReactTabBar(tabBarFragment2.requireContext(), z);
                reactTabBar.setRootView(this.reactView);
                Bundle props = getProps(reactTabBarFragment);
                props.putInt("selectedIndex", options.getInt("selectedIndex"));
                this.reactView.startReactApplication(getReactBridgeManager().getReactInstanceManager(), string, props);
                this.jsBundleReloadBroadcastReceiver = new BroadcastReceiver() {
                    /* class com.navigationhybrid.ReactTabBarProvider.AnonymousClass1 */

                    public void onReceive(Context context, Intent intent) {
                        LocalBroadcastManager.getInstance(context).unregisterReceiver(this);
                        ReactTabBarProvider reactTabBarProvider = ReactTabBarProvider.this;
                        reactTabBarProvider.jsBundleReloadBroadcastReceiver = null;
                        if (reactTabBarProvider.reactView != null) {
                            ReactTabBarProvider.this.reactView.unmountReactApplication();
                            ReactTabBarProvider.this.reactView = null;
                        }
                    }
                };
                LocalBroadcastManager.getInstance(tabBarFragment2.requireContext()).registerReceiver(this.jsBundleReloadBroadcastReceiver, new IntentFilter(Constants.INTENT_RELOAD_JS_BUNDLE));
                configureTabBar(reactTabBar, reactTabBarFragment.getStyle());
                this.tabBarFragment = reactTabBarFragment;
                this.tabBar = reactTabBar;
                return reactTabBar;
            }
            throw new IllegalStateException("tabBarModuleName 不能为 null");
        }
        throw new IllegalStateException("必须和 ReactTabBarFragment 一起使用");
    }

    private Pair<String, String> extractSceneIdAndModuleName(AwesomeFragment awesomeFragment) {
        if (awesomeFragment instanceof NavigationFragment) {
            awesomeFragment = ((NavigationFragment) awesomeFragment).getRootFragment();
        }
        if (!(awesomeFragment instanceof HybridFragment)) {
            return null;
        }
        HybridFragment hybridFragment = (HybridFragment) awesomeFragment;
        return new Pair<>(hybridFragment.getSceneId(), hybridFragment.getModuleName());
    }

    private void configureTabBar(ReactTabBar reactTabBar, Style style) {
        reactTabBar.setTabBarBackground(new ColorDrawable(Color.parseColor(style.getTabBarBackgroundColor())));
        reactTabBar.setShadow(style.getTabBarShadow());
    }

    @NonNull
    private Bundle getProps(@NonNull ReactTabBarFragment reactTabBarFragment) {
        Bundle options = reactTabBarFragment.getOptions();
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("tabs", options.getParcelableArrayList("tabs"));
        bundle.putString(Constants.ARG_SCENE_ID, reactTabBarFragment.getSceneId());
        bundle.putInt("selectedIndex", reactTabBarFragment.getSelectedIndex());
        String string = options.getString("tabBarItemColor");
        String string2 = options.getString("tabBarSelectedItemColor");
        String string3 = options.getString("tabBarUnselectedItemColor");
        if (string != null) {
            bundle.putString("itemColor", string);
            if (string2 != null) {
                bundle.putString("selectedItemColor", string2);
            }
            if (string3 != null) {
                bundle.putString("itemColor", string3);
                bundle.putString("selectedItemColor", string);
            }
        }
        bundle.putString("badgeColor", options.getString("badgeColor"));
        return bundle;
    }

    @Override // me.listenzz.navigation.TabBarProvider
    public void onDestroyTabBar() {
        if (this.jsBundleReloadBroadcastReceiver != null) {
            LocalBroadcastManager.getInstance(this.tabBarFragment.requireContext()).unregisterReceiver(this.jsBundleReloadBroadcastReceiver);
            this.jsBundleReloadBroadcastReceiver = null;
        }
        ReactView reactView2 = this.reactView;
        if (reactView2 != null) {
            reactView2.unmountReactApplication();
            this.reactView = null;
        }
        this.tabBarFragment = null;
    }

    @Override // me.listenzz.navigation.TabBarProvider
    public void setSelectedIndex(int i) {
        ReactTabBarFragment reactTabBarFragment = this.tabBarFragment;
        if (reactTabBarFragment != null) {
            Bundle props = getProps(reactTabBarFragment);
            props.putInt("selectedIndex", i);
            this.reactView.setAppProperties(props);
        }
    }

    @Override // me.listenzz.navigation.TabBarProvider
    public void updateTabBar(@NonNull Bundle bundle) {
        String string = bundle.getString("action");
        if (string != null) {
            char c = 65535;
            switch (string.hashCode()) {
                case -1434729338:
                    if (string.equals(Constants.ACTION_SET_BADGE_TEXT)) {
                        c = 0;
                        break;
                    }
                    break;
                case -938498464:
                    if (string.equals(Constants.ACTION_SET_TAB_ICON)) {
                        c = 2;
                        break;
                    }
                    break;
                case -633951565:
                    if (string.equals(Constants.ACTION_UPDATE_TAB_BAR)) {
                        c = 3;
                        break;
                    }
                    break;
                case 454390885:
                    if (string.equals(Constants.ACTION_SET_RED_POINT)) {
                        c = 1;
                        break;
                    }
                    break;
            }
            if (c == 0) {
                setBadge(bundle.getInt("index"), bundle.getString(Constants.ARG_BADGE_TEXT));
            } else if (c == 1) {
                setRedPoint(bundle.getInt("index"), bundle.getBoolean("visible"));
            } else if (c == 2) {
                setTabIcon(bundle.getInt("index"), bundle.getBundle(Constants.ARG_ICON), bundle.getBundle(Constants.ARG_ICON_SELECTED));
            } else if (c == 3) {
                updateTabBarAppearance(bundle.getBundle(Constants.ARG_OPTIONS));
            }
        }
    }

    private void setBadge(int i, String str) {
        ArrayList parcelableArrayList = this.tabBarFragment.getOptions().getParcelableArrayList("tabs");
        if (parcelableArrayList != null) {
            ((Bundle) parcelableArrayList.get(i)).putString("badgeText", str);
            this.reactView.setAppProperties(getProps(this.tabBarFragment));
            return;
        }
        throw new IllegalStateException("现在还不能执行设置 badge 的操作");
    }

    private void setRedPoint(int i, boolean z) {
        ArrayList parcelableArrayList = this.tabBarFragment.getOptions().getParcelableArrayList("tabs");
        if (parcelableArrayList != null) {
            ((Bundle) parcelableArrayList.get(i)).putBoolean("remind", z);
            this.reactView.setAppProperties(getProps(this.tabBarFragment));
            return;
        }
        throw new IllegalStateException("现在还不能执行设置 badge 的操作");
    }

    private void setTabIcon(int i, @Nullable Bundle bundle, @Nullable Bundle bundle2) {
        if (bundle != null) {
            ArrayList parcelableArrayList = this.tabBarFragment.getOptions().getParcelableArrayList("tabs");
            if (parcelableArrayList != null) {
                Bundle bundle3 = (Bundle) parcelableArrayList.get(i);
                Context requireContext = this.tabBarFragment.requireContext();
                bundle3.putString(Constants.ARG_ICON, Utils.getIconUri(requireContext, bundle.getString("uri")));
                if (bundle2 != null) {
                    bundle3.putString("selectedIcon", Utils.getIconUri(requireContext, bundle2.getString("uri")));
                }
                this.reactView.setAppProperties(getProps(this.tabBarFragment));
                return;
            }
            throw new IllegalStateException("现在还不能执行设置 badge 的操作");
        }
    }

    private void updateTabBarAppearance(@Nullable Bundle bundle) {
        if (bundle != null) {
            Style style = this.tabBarFragment.getStyle();
            Bundle options = this.tabBarFragment.getOptions();
            ReactTabBar reactTabBar = this.tabBar;
            String string = bundle.getString("tabBarColor");
            if (string != null) {
                options.putString("tabBarColor", string);
                style.setTabBarBackgroundColor(string);
                reactTabBar.setTabBarBackground(new ColorDrawable(Color.parseColor(string)));
                this.tabBarFragment.setNeedsNavigationBarAppearanceUpdate();
            }
            Bundle bundle2 = bundle.getBundle("tabBarShadowImage");
            if (bundle2 != null) {
                options.putBundle("tabBarShadowImage", bundle2);
                reactTabBar.setShadow(Utils.createTabBarShadow(this.tabBarFragment.requireContext(), bundle2));
            }
            String string2 = bundle.getString("tabBarItemColor");
            String string3 = bundle.getString("tabBarUnselectedItemColor");
            if (string2 != null && string3 != null) {
                options.putString("tabBarItemColor", string2);
                options.putString("tabBarUnselectedItemColor", string3);
                this.reactView.setAppProperties(getProps(this.tabBarFragment));
            }
        }
    }

    @NonNull
    public ReactBridgeManager getReactBridgeManager() {
        return this.bridgeManager;
    }
}
