package com.navigationhybrid;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Color;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.content.LocalBroadcastManager;
import android.support.v7.widget.Toolbar;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.ReactRootView;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactContext;
import com.navigationhybrid.ReactRootViewHolder;
import me.listenzz.navigation.PresentAnimation;

public class ReactFragment extends HybridFragment implements ReactRootViewHolder.VisibilityObserver {
    protected static final String TAG = "ReactNative";
    private ViewGroup containerLayout;
    private boolean isAppeared;
    private BroadcastReceiver jsBundleReloadBroadcastReceiver;
    private ReactView reactRootView;
    private ReactRootViewHolder reactRootViewHolder;
    private ReactView reactTitleView;

    @Override // android.support.v4.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View view;
        if (Color.alpha(preferredToolbarColor()) < 255 || getGarden().extendedLayoutIncludesTopBar) {
            view = layoutInflater.inflate(R.layout.nav_fragment_react_translucent, viewGroup, false);
        } else {
            view = layoutInflater.inflate(R.layout.nav_fragment_react, viewGroup, false);
        }
        this.containerLayout = (ViewGroup) view.findViewById(R.id.react_content);
        ViewGroup viewGroup2 = this.containerLayout;
        if (viewGroup2 instanceof ReactRootViewHolder) {
            this.reactRootViewHolder = (ReactRootViewHolder) viewGroup2;
            this.reactRootViewHolder.setVisibilityObserver(this);
        }
        if (!isFragmentHidden() || !isOptimizationEnabled()) {
            if (getAnimation() != PresentAnimation.None) {
                postponeEnterTransition();
            }
            initReactNative();
        }
        return view;
    }

    @Override // com.navigationhybrid.ReactRootViewHolder.VisibilityObserver
    public void inspectVisibility(int i) {
        if (i == 0 && isResumed() && this.reactRootView == null) {
            initReactNative();
            initTitleViewIfNeeded();
        }
        ReactView reactView = this.reactRootView;
        if (reactView == null) {
            return;
        }
        if (i == 0) {
            reactView.addOnGlobalLayoutListener();
        } else {
            reactView.removeOnGlobalLayoutListener();
        }
    }

    @Override // me.listenzz.navigation.AwesomeFragment, android.support.v4.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (!z && isResumed() && this.reactRootView == null) {
            initReactNative();
            initTitleViewIfNeeded();
        }
        ReactView reactView = this.reactRootView;
        if (reactView == null) {
            return;
        }
        if (!z) {
            reactView.addOnGlobalLayoutListener();
        } else {
            reactView.removeOnGlobalLayoutListener();
        }
    }

    public boolean isOptimizationEnabled() {
        return getGarden().optimizationEnabled;
    }

    @Override // me.listenzz.navigation.AwesomeFragment, com.navigationhybrid.HybridFragment, android.support.v4.app.Fragment, android.support.v4.app.DialogFragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        if (!isFragmentHidden()) {
            initTitleViewIfNeeded();
        }
    }

    @Override // me.listenzz.navigation.AwesomeFragment, com.navigationhybrid.HybridFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        ReactRootViewHolder reactRootViewHolder2 = this.reactRootViewHolder;
        if (reactRootViewHolder2 != null) {
            reactRootViewHolder2.setVisibilityObserver(null);
        }
        if (this.jsBundleReloadBroadcastReceiver != null) {
            LocalBroadcastManager.getInstance(requireContext()).unregisterReceiver(this.jsBundleReloadBroadcastReceiver);
            this.jsBundleReloadBroadcastReceiver = null;
        }
        ReactView reactView = this.reactRootView;
        if (reactView != null) {
            reactView.unmountReactApplication();
        }
        ReactView reactView2 = this.reactTitleView;
        if (reactView2 != null) {
            reactView2.unmountReactApplication();
        }
        super.onDestroy();
    }

    /* access modifiers changed from: protected */
    @Override // me.listenzz.navigation.AwesomeFragment
    public void onViewAppear() {
        super.onViewAppear();
        sendViewAppearEvent(true);
    }

    /* access modifiers changed from: protected */
    @Override // me.listenzz.navigation.AwesomeFragment
    public void onViewDisappear() {
        super.onViewDisappear();
        sendViewAppearEvent(false);
    }

    private void sendViewAppearEvent(boolean z) {
        if ((isResumed() || isRemoving()) && getReactBridgeManager().isReactModuleRegisterCompleted() && this.isAppeared != z) {
            this.isAppeared = z;
            Bundle bundle = new Bundle();
            bundle.putString(HBDEventEmitter.KEY_SCENE_ID, getSceneId());
            bundle.putString("on", z ? HBDEventEmitter.ON_COMPONENT_APPEAR : HBDEventEmitter.ON_COMPONENT_DISAPPEAR);
            HBDEventEmitter.sendEvent(HBDEventEmitter.EVENT_NAVIGATION, Arguments.fromBundle(bundle));
        }
    }

    @Override // me.listenzz.navigation.AwesomeFragment
    public void onFragmentResult(int i, int i2, Bundle bundle) {
        super.onFragmentResult(i, i2, bundle);
        Bundle bundle2 = new Bundle();
        bundle2.putInt(HBDEventEmitter.KEY_REQUEST_CODE, i);
        bundle2.putInt("result_code", i2);
        bundle2.putBundle("data", bundle);
        bundle2.putString(HBDEventEmitter.KEY_SCENE_ID, getSceneId());
        bundle2.putString("on", HBDEventEmitter.ON_COMPONENT_RESULT);
        HBDEventEmitter.sendEvent(HBDEventEmitter.EVENT_NAVIGATION, Arguments.fromBundle(bundle2));
    }

    @Override // com.navigationhybrid.HybridFragment
    public void setAppProperties(@NonNull Bundle bundle) {
        super.setAppProperties(bundle);
        if (this.reactRootView != null && getReactBridgeManager().isReactModuleRegisterCompleted()) {
            this.reactRootView.setAppProperties(getProps());
        }
    }

    private void initReactNative() {
        if (this.reactRootView == null && getContext() != null) {
            if (getReactBridgeManager().isReactModuleRegisterCompleted()) {
                ReactView reactView = new ReactView(getContext());
                reactView.setShouldConsumeTouchEvent(!getOptions().getBoolean("passThroughTouches", false));
                this.reactRootView = reactView;
                this.containerLayout.addView(reactView, new ViewGroup.LayoutParams(-1, -1));
                reactView.startReactApplication(getReactBridgeManager().getReactInstanceManager(), getModuleName(), getProps());
                this.jsBundleReloadBroadcastReceiver = new BroadcastReceiver() {
                    /* class com.navigationhybrid.ReactFragment.AnonymousClass1 */

                    public void onReceive(Context context, Intent intent) {
                        LocalBroadcastManager.getInstance(context).unregisterReceiver(this);
                        ReactFragment.this.jsBundleReloadBroadcastReceiver = null;
                        if (ReactFragment.this.reactRootView != null) {
                            ReactFragment.this.reactRootView.unmountReactApplication();
                            ReactFragment.this.reactRootView = null;
                        }
                        if (ReactFragment.this.reactTitleView != null) {
                            ReactFragment.this.reactTitleView.unmountReactApplication();
                            ReactFragment.this.reactTitleView = null;
                        }
                    }
                };
                LocalBroadcastManager.getInstance(requireActivity()).registerReceiver(this.jsBundleReloadBroadcastReceiver, new IntentFilter(Constants.INTENT_RELOAD_JS_BUNDLE));
                return;
            }
            throw new IllegalStateException("must wait for react module register completed before create view.");
        }
    }

    private void initTitleViewIfNeeded() {
        String string;
        Toolbar.LayoutParams layoutParams;
        if (this.reactTitleView == null && getContext() != null) {
            if (getReactBridgeManager().isReactModuleRegisterCompleted()) {
                Bundle bundle = getOptions().getBundle("titleItem");
                if (bundle != null && (string = bundle.getString("moduleName")) != null) {
                    boolean equals = "expanded".equals(bundle.getString("layoutFitting"));
                    this.reactTitleView = new ReactView(getContext());
                    if (equals) {
                        layoutParams = new Toolbar.LayoutParams(-1, -1, 17);
                    } else {
                        layoutParams = new Toolbar.LayoutParams(-2, -2, 17);
                    }
                    getAwesomeToolbar().addView(this.reactTitleView, layoutParams);
                    this.reactTitleView.setEventListener(new ReactRootView.ReactRootViewEventListener() {
                        /* class com.navigationhybrid.ReactFragment.AnonymousClass2 */

                        @Override // com.facebook.react.ReactRootView.ReactRootViewEventListener
                        public void onAttachedToReactInstance(ReactRootView reactRootView) {
                            ReactFragment.this.reactTitleView.setEventListener(null);
                            ReactFragment.this.reactTitleView.removeOnGlobalLayoutListener();
                        }
                    });
                    this.reactTitleView.startReactApplication(getReactBridgeManager().getReactInstanceManager(), string, getProps());
                    return;
                }
                return;
            }
            throw new IllegalStateException("must wait for react module register completed before create view.");
        }
    }

    public void signalFirstRenderComplete() {
        Log.i("ReactNative", getModuleName() + " signalFirstRenderComplete");
        startPostponedEnterTransition();
    }

    @Override // android.support.v4.app.Fragment
    public void postponeEnterTransition() {
        super.postponeEnterTransition();
        Log.d("ReactNative", getModuleName() + " postponeEnterTransition");
        if (getActivity() != null) {
            getActivity().supportPostponeEnterTransition();
        }
    }

    @Override // android.support.v4.app.Fragment
    public void startPostponedEnterTransition() {
        super.startPostponedEnterTransition();
        Log.d("ReactNative", getModuleName() + " startPostponeEnterTransition");
        if (getActivity() != null) {
            getActivity().supportStartPostponedEnterTransition();
        }
    }

    /* access modifiers changed from: protected */
    @Override // me.listenzz.navigation.AwesomeFragment
    public void setupDialog() {
        super.setupDialog();
        getDialog().setOnKeyListener(new DialogInterface.OnKeyListener() {
            /* class com.navigationhybrid.ReactFragment.AnonymousClass3 */

            public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                Activity currentActivity;
                if (keyEvent.getAction() == 1 && i == 4) {
                    Bundle bundle = new Bundle();
                    bundle.putString(HBDEventEmitter.KEY_SCENE_ID, ReactFragment.this.getSceneId());
                    bundle.putString("on", HBDEventEmitter.ON_DIALOG_BACK_PRESSED);
                    HBDEventEmitter.sendEvent(HBDEventEmitter.EVENT_NAVIGATION, Arguments.fromBundle(bundle));
                    return true;
                }
                ReactContext currentReactContext = ReactFragment.this.getReactBridgeManager().getReactInstanceManager().getCurrentReactContext();
                if (currentReactContext == null || !ReactFragment.this.getReactBridgeManager().isReactModuleRegisterCompleted() || (currentActivity = currentReactContext.getCurrentActivity()) == null) {
                    return false;
                }
                if (1 == keyEvent.getAction()) {
                    currentActivity.onKeyUp(i, keyEvent);
                    return false;
                } else if (keyEvent.getAction() != 0) {
                    return false;
                } else {
                    currentActivity.onKeyDown(i, keyEvent);
                    return false;
                }
            }
        });
    }
}
