package com.navigationhybrid;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.graphics.drawable.DrawableCompat;
import com.facebook.react.bridge.Arguments;
import me.listenzz.navigation.AwesomeFragment;
import me.listenzz.navigation.DefaultTabBarProvider;
import me.listenzz.navigation.DrawableUtils;
import me.listenzz.navigation.FragmentHelper;
import me.listenzz.navigation.NavigationFragment;
import me.listenzz.navigation.Style;
import me.listenzz.navigation.TabBar;
import me.listenzz.navigation.TabBarFragment;
import me.listenzz.navigation.TabBarItem;
import me.listenzz.navigation.TabBarProvider;

public class ReactTabBarFragment extends TabBarFragment {
    private static final String SAVED_OPTIONS = "hybrid_options";
    private final ReactBridgeManager bridgeManager = ReactBridgeManager.get();
    private boolean intercepted = true;
    private Bundle options;

    @NonNull
    public ReactBridgeManager getReactBridgeManager() {
        return this.bridgeManager;
    }

    @Override // me.listenzz.navigation.AwesomeFragment, android.support.v4.app.Fragment, android.support.v4.app.DialogFragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.options = bundle.getBundle(SAVED_OPTIONS);
        }
    }

    @Override // me.listenzz.navigation.AwesomeFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.bridgeManager.watchMemory(this);
    }

    @Override // me.listenzz.navigation.AwesomeFragment, android.support.v4.app.Fragment, android.support.v4.app.DialogFragment, me.listenzz.navigation.TabBarFragment
    public void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBundle(SAVED_OPTIONS, this.options);
    }

    /* access modifiers changed from: protected */
    @Override // me.listenzz.navigation.AwesomeFragment
    public void onCustomStyle(@NonNull Style style) {
        super.onCustomStyle(style);
        Bundle options2 = getOptions();
        String string = options2.getString("tabBarColor");
        if (string != null) {
            style.setTabBarBackgroundColor(string);
        }
        String string2 = options2.getString("tabBarItemColor");
        String string3 = options2.getString("tabBarUnselectedItemColor");
        if (string3 != null) {
            style.setTabBarItemColor(string3);
            style.setTabBarSelectedItemColor(string2);
        } else {
            options2.putString("tabBarItemColor", style.getTabBarItemColor());
            options2.putString("tabBarSelectedItemColor", style.getTabBarSelectedItemColor());
            options2.putString("badgeColor", style.getBadgeColor());
        }
        Bundle bundle = options2.getBundle("tabBarShadowImage");
        if (bundle != null) {
            style.setTabBarShadow(Utils.createTabBarShadow(requireContext(), bundle));
        }
    }

    @Override // me.listenzz.navigation.TabBarFragment
    public void updateTabBar(Bundle bundle) {
        String string;
        super.updateTabBar(bundle);
        if ((getTabBarProvider() instanceof DefaultTabBarProvider) && (string = bundle.getString("action")) != null) {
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
        ((TabBar) getTabBar()).setBadge(i, str);
    }

    private void setRedPoint(int i, boolean z) {
        ((TabBar) getTabBar()).setRedPoint(i, z);
    }

    private void setTabIcon(int i, Bundle bundle, Bundle bundle2) {
        TabBar tabBar = (TabBar) getTabBar();
        Drawable drawableFromReadableMap = drawableFromReadableMap(requireContext(), bundle);
        if (drawableFromReadableMap != null) {
            Drawable drawableFromReadableMap2 = drawableFromReadableMap(requireContext(), bundle2);
            AwesomeFragment awesomeFragment = getChildFragments().get(i);
            if (drawableFromReadableMap2 != null) {
                awesomeFragment.setTabBarItem(newTabBarItem(awesomeFragment, bundle.getString("uri"), bundle2.getString("uri")));
                tabBar.setTabIcon(i, drawableFromReadableMap2, drawableFromReadableMap);
                return;
            }
            awesomeFragment.setTabBarItem(newTabBarItem(awesomeFragment, bundle.getString("uri"), null));
            tabBar.setTabIcon(i, drawableFromReadableMap, null);
        }
    }

    private TabBarItem newTabBarItem(@NonNull AwesomeFragment awesomeFragment, @Nullable String str, @Nullable String str2) {
        TabBarItem tabBarItem = awesomeFragment.getTabBarItem();
        if (tabBarItem != null) {
            return new TabBarItem(str, str2, tabBarItem.title);
        }
        throw new IllegalArgumentException("the fragment must have a tabBarItem");
    }

    private void updateTabBarAppearance(@Nullable Bundle bundle) {
        if (bundle != null) {
            TabBar tabBar = (TabBar) getTabBar();
            String string = bundle.getString("tabBarColor");
            if (string != null) {
                this.style.setTabBarBackgroundColor(string);
                tabBar.setTabBarBackgroundColor(string);
                setNeedsNavigationBarAppearanceUpdate();
            }
            String string2 = bundle.getString("tabBarItemColor");
            String string3 = bundle.getString("tabBarUnselectedItemColor");
            if (!(string2 == null || string3 == null)) {
                tabBar.setTabItemColor(string2, string3);
            }
            Bundle bundle2 = bundle.getBundle("tabBarShadowImage");
            if (bundle2 != null) {
                tabBar.setShadow(Utils.createTabBarShadow(requireContext(), bundle2));
            }
            setOptions(Garden.mergeOptions(getOptions(), bundle));
        }
    }

    private Drawable drawableFromReadableMap(Context context, Bundle bundle) {
        String string;
        if (bundle == null || (string = bundle.getString("uri")) == null) {
            return null;
        }
        return DrawableCompat.wrap(DrawableUtils.fromUri(context, string));
    }

    @NonNull
    public Bundle getOptions() {
        if (this.options == null) {
            this.options = FragmentHelper.getArguments(this).getBundle(Constants.ARG_OPTIONS);
            if (this.options == null) {
                this.options = new Bundle();
            }
        }
        return this.options;
    }

    public void setOptions(@NonNull Bundle bundle) {
        this.options = bundle;
    }

    public void setIntercepted(boolean z) {
        this.intercepted = z;
    }

    @Override // me.listenzz.navigation.TabBarFragment
    public void setSelectedIndex(int i) {
        if (!isAdded()) {
            super.setSelectedIndex(i);
            return;
        }
        AwesomeFragment selectedFragment = getSelectedFragment();
        if (selectedFragment instanceof NavigationFragment) {
            selectedFragment = ((NavigationFragment) selectedFragment).getRootFragment();
        }
        ReactFragment reactFragment = null;
        ReactFragment reactFragment2 = selectedFragment instanceof ReactFragment ? (ReactFragment) selectedFragment : null;
        if (reactFragment2 == null || !this.intercepted) {
            super.setSelectedIndex(i);
            return;
        }
        TabBarProvider tabBarProvider = getTabBarProvider();
        if (tabBarProvider != null) {
            tabBarProvider.setSelectedIndex(getSelectedIndex());
        }
        AwesomeFragment awesomeFragment = getChildFragments().get(i);
        if (awesomeFragment instanceof NavigationFragment) {
            awesomeFragment = ((NavigationFragment) awesomeFragment).getRootFragment();
        }
        if (awesomeFragment instanceof ReactFragment) {
            reactFragment = (ReactFragment) awesomeFragment;
        }
        Bundle bundle = new Bundle();
        bundle.putString(HBDEventEmitter.KEY_SCENE_ID, reactFragment2.getSceneId());
        if (reactFragment != null) {
            bundle.putString("module_name", reactFragment.getModuleName());
        }
        bundle.putInt("index", i);
        HBDEventEmitter.sendEvent(HBDEventEmitter.EVENT_SWITCH_TAB, Arguments.fromBundle(bundle));
    }

    @Override // me.listenzz.navigation.AwesomeFragment
    public void onFragmentResult(int i, int i2, Bundle bundle) {
        super.onFragmentResult(i, i2, bundle);
        if (getOptions().getString("tabBarModuleName") != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putInt(HBDEventEmitter.KEY_REQUEST_CODE, i);
            bundle2.putInt("result_code", i2);
            bundle2.putBundle("data", bundle);
            bundle2.putString(HBDEventEmitter.KEY_SCENE_ID, getSceneId());
            bundle2.putString("on", HBDEventEmitter.ON_COMPONENT_RESULT);
            HBDEventEmitter.sendEvent(HBDEventEmitter.EVENT_NAVIGATION, Arguments.fromBundle(bundle2));
        }
    }

    public Style getStyle() {
        return this.style;
    }
}
