package com.navigationhybrid.navigator;

import android.app.Activity;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.app.DialogFragment;
import com.facebook.common.logging.FLog;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableMap;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.navigationhybrid.Constants;
import com.navigationhybrid.HybridFragment;
import com.navigationhybrid.ReactAppCompatActivity;
import com.navigationhybrid.ReactBridgeManager;
import com.navigationhybrid.ReactNavigationFragment;
import com.navigationhybrid.navigator.Navigator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import me.listenzz.navigation.AwesomeFragment;
import me.listenzz.navigation.FragmentHelper;

public class ScreenNavigator implements Navigator {
    static final String TAG = "ReactNative";
    private List<String> supportActions = Arrays.asList(Navigator.MODE_PRESENT, "presentLayout", "dismiss", "showModal", "showModalLayout", "hideModal");

    @Override // com.navigationhybrid.navigator.Navigator
    @NonNull
    public String name() {
        return "screen";
    }

    @Override // com.navigationhybrid.navigator.Navigator
    @NonNull
    public List<String> supportActions() {
        return this.supportActions;
    }

    @Override // com.navigationhybrid.navigator.Navigator
    @Nullable
    public AwesomeFragment createFragment(@NonNull ReadableMap readableMap) {
        Bundle bundle = null;
        if (!readableMap.hasKey(name())) {
            return null;
        }
        ReadableMap map = readableMap.getMap(name());
        if (map != null) {
            String string = map.getString("moduleName");
            if (string != null) {
                Bundle bundle2 = map.hasKey(Constants.ARG_PROPS) ? Arguments.toBundle(map.getMap(Constants.ARG_PROPS)) : null;
                if (map.hasKey(Constants.ARG_OPTIONS)) {
                    bundle = Arguments.toBundle(map.getMap(Constants.ARG_OPTIONS));
                }
                return getReactBridgeManager().createFragment(string, bundle2, bundle);
            }
            throw new IllegalArgumentException("moduleName is required.");
        }
        throw new IllegalArgumentException("screen should be an object.");
    }

    @Override // com.navigationhybrid.navigator.Navigator
    public boolean buildRouteGraph(@NonNull AwesomeFragment awesomeFragment, @NonNull ArrayList<Bundle> arrayList, @NonNull ArrayList<Bundle> arrayList2) {
        if (!(awesomeFragment instanceof HybridFragment) || !awesomeFragment.isAdded()) {
            return false;
        }
        HybridFragment hybridFragment = (HybridFragment) awesomeFragment;
        Bundle bundle = new Bundle();
        bundle.putString(TtmlNode.TAG_LAYOUT, name());
        bundle.putString(Constants.ARG_SCENE_ID, hybridFragment.getSceneId());
        bundle.putString("moduleName", hybridFragment.getModuleName());
        bundle.putString("mode", Navigator.Util.getMode(awesomeFragment));
        arrayList.add(bundle);
        return true;
    }

    @Override // com.navigationhybrid.navigator.Navigator
    public HybridFragment primaryFragment(@NonNull AwesomeFragment awesomeFragment) {
        if (!(awesomeFragment instanceof HybridFragment) || !awesomeFragment.isAdded()) {
            return null;
        }
        AwesomeFragment latterFragment = FragmentHelper.getLatterFragment(awesomeFragment.requireFragmentManager(), awesomeFragment);
        if (latterFragment != null) {
            return (HybridFragment) latterFragment;
        }
        return (HybridFragment) awesomeFragment;
    }

    @Override // com.navigationhybrid.navigator.Navigator
    public void handleNavigation(@NonNull AwesomeFragment awesomeFragment, @NonNull String str, @NonNull ReadableMap readableMap) {
        AwesomeFragment createFragment;
        AwesomeFragment createFragment2;
        String string;
        AwesomeFragment awesomeFragment2 = null;
        Bundle bundle = null;
        awesomeFragment2 = null;
        if (readableMap.hasKey("moduleName") && (string = readableMap.getString("moduleName")) != null) {
            Bundle bundle2 = readableMap.hasKey(Constants.ARG_PROPS) ? Arguments.toBundle(readableMap.getMap(Constants.ARG_PROPS)) : null;
            if (readableMap.hasKey(Constants.ARG_OPTIONS)) {
                bundle = Arguments.toBundle(readableMap.getMap(Constants.ARG_OPTIONS));
            }
            awesomeFragment2 = getReactBridgeManager().createFragment(string, bundle2, bundle);
        }
        char c = 65535;
        switch (str.hashCode()) {
            case -1920105040:
                if (str.equals("showModal")) {
                    c = 2;
                    break;
                }
                break;
            case -486889531:
                if (str.equals("presentLayout")) {
                    c = 4;
                    break;
                }
                break;
            case -318277445:
                if (str.equals(Navigator.MODE_PRESENT)) {
                    c = 0;
                    break;
                }
                break;
            case -232888070:
                if (str.equals("showModalLayout")) {
                    c = 5;
                    break;
                }
                break;
            case 836904587:
                if (str.equals("hideModal")) {
                    c = 3;
                    break;
                }
                break;
            case 1671672458:
                if (str.equals("dismiss")) {
                    c = 1;
                    break;
                }
                break;
        }
        if (c != 0) {
            if (c == 1) {
                AwesomeFragment presentingFragment = awesomeFragment.getPresentingFragment();
                if (presentingFragment != null) {
                    presentingFragment.dismissFragment();
                } else {
                    awesomeFragment.dismissFragment();
                }
            } else if (c != 2) {
                if (c == 3) {
                    awesomeFragment.dismissDialog();
                } else if (c != 4) {
                    if (c == 5 && canShowModal(awesomeFragment) && (createFragment2 = getReactBridgeManager().createFragment(readableMap.getMap(TtmlNode.TAG_LAYOUT))) != null) {
                        awesomeFragment.showDialog(createFragment2, readableMap.getInt("requestCode"));
                    }
                } else if (canPresentFragment(awesomeFragment) && (createFragment = getReactBridgeManager().createFragment(readableMap.getMap(TtmlNode.TAG_LAYOUT))) != null) {
                    awesomeFragment.presentFragment(createFragment, readableMap.getInt("requestCode"));
                }
            } else if (awesomeFragment2 != null && canShowModal(awesomeFragment)) {
                awesomeFragment.showDialog(awesomeFragment2, readableMap.getInt("requestCode"));
            }
        } else if (awesomeFragment2 != null && canPresentFragment(awesomeFragment)) {
            int i = readableMap.getInt("requestCode");
            ReactNavigationFragment reactNavigationFragment = new ReactNavigationFragment();
            reactNavigationFragment.setRootFragment(awesomeFragment2);
            awesomeFragment.presentFragment(reactNavigationFragment, i);
        }
    }

    private boolean canPresentFragment(@NonNull AwesomeFragment awesomeFragment) {
        if (awesomeFragment.getPresentedFragment() != null) {
            FLog.w("ReactNative", "can not present since the scene had present another scene already.");
            return false;
        }
        ReactContext reactContext = getReactBridgeManager().getReactContext();
        if (reactContext == null) {
            return true;
        }
        Activity currentActivity = reactContext.getCurrentActivity();
        if (!(currentActivity instanceof ReactAppCompatActivity) || FragmentHelper.getDialogFragment(((ReactAppCompatActivity) currentActivity).getSupportFragmentManager()) == null) {
            return true;
        }
        FLog.w("ReactNative", "can not present a scene over a modal.");
        return false;
    }

    private boolean canShowModal(@NonNull AwesomeFragment awesomeFragment) {
        DialogFragment dialogFragment;
        if (awesomeFragment.getPresentedFragment() != null) {
            FLog.w("ReactNative", "can not show modal since the scene had present another scene already.");
            return false;
        }
        ReactContext reactContext = getReactBridgeManager().getReactContext();
        if (reactContext == null) {
            return true;
        }
        Activity currentActivity = reactContext.getCurrentActivity();
        if (!(currentActivity instanceof ReactAppCompatActivity) || (dialogFragment = FragmentHelper.getDialogFragment(((ReactAppCompatActivity) currentActivity).getSupportFragmentManager())) == null || dialogFragment == awesomeFragment) {
            return true;
        }
        FLog.w("ReactNative", "can not show modal since the scene had show another modal already.");
        return false;
    }

    private ReactBridgeManager getReactBridgeManager() {
        return ReactBridgeManager.get();
    }
}
