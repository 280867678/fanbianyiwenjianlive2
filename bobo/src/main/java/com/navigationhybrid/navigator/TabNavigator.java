package com.navigationhybrid.navigator;

import android.os.Bundle;
import android.os.Parcelable;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.navigationhybrid.Constants;
import com.navigationhybrid.HybridFragment;
import com.navigationhybrid.ReactBridgeManager;
import com.navigationhybrid.ReactTabBarFragment;
import com.navigationhybrid.ReactTabBarProvider;
import com.navigationhybrid.navigator.Navigator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import me.listenzz.navigation.AwesomeFragment;
import me.listenzz.navigation.NavigationFragment;
import me.listenzz.navigation.TabBarFragment;

public class TabNavigator implements Navigator {
    private List<String> supportActions = Collections.singletonList("switchTab");

    @Override // com.navigationhybrid.navigator.Navigator
    @NonNull
    public String name() {
        return "tabs";
    }

    @Override // com.navigationhybrid.navigator.Navigator
    @NonNull
    public List<String> supportActions() {
        return this.supportActions;
    }

    @Override // com.navigationhybrid.navigator.Navigator
    @Nullable
    public AwesomeFragment createFragment(@NonNull ReadableMap readableMap) {
        if (!readableMap.hasKey(name())) {
            return null;
        }
        ReadableMap map = readableMap.getMap(name());
        if (map != null) {
            ReadableArray array = map.getArray("children");
            if (array != null) {
                ArrayList arrayList = new ArrayList();
                int size = array.size();
                for (int i = 0; i < size; i++) {
                    AwesomeFragment createFragment = getReactBridgeManager().createFragment(array.getMap(i));
                    if (createFragment != null) {
                        arrayList.add(createFragment);
                    }
                }
                if (arrayList.size() > 0) {
                    ReactTabBarFragment reactTabBarFragment = new ReactTabBarFragment();
                    reactTabBarFragment.setChildFragments(arrayList);
                    Bundle bundle = new Bundle();
                    if (map.hasKey(Constants.ARG_OPTIONS)) {
                        ReadableMap map2 = map.getMap(Constants.ARG_OPTIONS);
                        if (map2 != null) {
                            if (map2.hasKey("selectedIndex")) {
                                int i2 = map2.getInt("selectedIndex");
                                reactTabBarFragment.setSelectedIndex(i2);
                                bundle.putInt("selectedIndex", i2);
                            }
                            if (map2.hasKey("tabBarModuleName")) {
                                bundle.putString("tabBarModuleName", map2.getString("tabBarModuleName"));
                                reactTabBarFragment.setTabBarProvider(new ReactTabBarProvider());
                            }
                            if (map2.hasKey("sizeIndeterminate")) {
                                bundle.putBoolean("sizeIndeterminate", map2.getBoolean("sizeIndeterminate"));
                            }
                        } else {
                            throw new IllegalArgumentException("options should be an object");
                        }
                    }
                    reactTabBarFragment.setOptions(bundle);
                    return reactTabBarFragment;
                }
                throw new IllegalArgumentException("tabs layout should has a child at least");
            }
            throw new IllegalArgumentException("children is required and it is an array");
        }
        throw new IllegalArgumentException("tabs should be an object");
    }

    @Override // com.navigationhybrid.navigator.Navigator
    public boolean buildRouteGraph(@NonNull AwesomeFragment awesomeFragment, @NonNull ArrayList<Bundle> arrayList, @NonNull ArrayList<Bundle> arrayList2) {
        if (!(awesomeFragment instanceof TabBarFragment) || !awesomeFragment.isAdded()) {
            return false;
        }
        TabBarFragment tabBarFragment = (TabBarFragment) awesomeFragment;
        ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>();
        List<AwesomeFragment> childFragments = tabBarFragment.getChildFragments();
        for (int i = 0; i < childFragments.size(); i++) {
            getReactBridgeManager().buildRouteGraph(childFragments.get(i), arrayList3, arrayList2);
        }
        Bundle bundle = new Bundle();
        bundle.putString(TtmlNode.TAG_LAYOUT, name());
        bundle.putString(Constants.ARG_SCENE_ID, awesomeFragment.getSceneId());
        bundle.putParcelableArrayList("children", arrayList3);
        bundle.putString("mode", Navigator.Util.getMode(awesomeFragment));
        bundle.putInt("selectedIndex", tabBarFragment.getSelectedIndex());
        arrayList.add(bundle);
        return true;
    }

    @Override // com.navigationhybrid.navigator.Navigator
    public HybridFragment primaryFragment(@NonNull AwesomeFragment awesomeFragment) {
        if (!(awesomeFragment instanceof TabBarFragment) || !awesomeFragment.isAdded()) {
            return null;
        }
        return getReactBridgeManager().primaryFragment(((TabBarFragment) awesomeFragment).getSelectedFragment());
    }

    @Override // com.navigationhybrid.navigator.Navigator
    public void handleNavigation(@NonNull AwesomeFragment awesomeFragment, @NonNull String str, @NonNull ReadableMap readableMap) {
        TabBarFragment tabBarFragment;
        NavigationFragment navigationFragment;
        if (((str.hashCode() == 1651364801 && str.equals("switchTab")) ? (char) 0 : 65535) == 0 && (tabBarFragment = awesomeFragment.getTabBarFragment()) != null) {
            AwesomeFragment presentedFragment = tabBarFragment.getPresentedFragment();
            if (presentedFragment != null) {
                presentedFragment.dismissFragment();
            }
            int i = readableMap.getInt("index");
            if (!(!(readableMap.hasKey("popToRoot") && readableMap.getBoolean("popToRoot")) || i == tabBarFragment.getSelectedIndex() || (navigationFragment = awesomeFragment.getNavigationFragment()) == null)) {
                navigationFragment.popToRootFragment(false);
            }
            if (tabBarFragment instanceof ReactTabBarFragment) {
                ReactTabBarFragment reactTabBarFragment = (ReactTabBarFragment) tabBarFragment;
                reactTabBarFragment.setIntercepted(false);
                tabBarFragment.setSelectedIndex(i);
                reactTabBarFragment.setIntercepted(true);
                return;
            }
            tabBarFragment.setSelectedIndex(i);
        }
    }

    private ReactBridgeManager getReactBridgeManager() {
        return ReactBridgeManager.get();
    }
}
