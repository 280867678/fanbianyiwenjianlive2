package com.navigationhybrid;

import android.os.Bundle;
import android.support.annotation.CallSuper;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.View;
import me.listenzz.navigation.AwesomeFragment;
import me.listenzz.navigation.AwesomeToolbar;
import me.listenzz.navigation.BarStyle;
import me.listenzz.navigation.FragmentHelper;
import me.listenzz.navigation.Style;

public class HybridFragment extends AwesomeFragment {
    private static final String SAVED_OPTIONS = "hybrid_options";
    private static final String SAVED_PROPS = "hybrid_props";
    private final ReactBridgeManager bridgeManager = ReactBridgeManager.get();
    private Garden garden;
    private Bundle options;
    private Bundle props;

    @Override // me.listenzz.navigation.AwesomeFragment, android.support.v4.app.Fragment, android.support.v4.app.DialogFragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.options = bundle.getBundle(SAVED_OPTIONS);
            this.props = bundle.getBundle(SAVED_PROPS);
        }
    }

    @Override // me.listenzz.navigation.AwesomeFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.bridgeManager.watchMemory(this);
    }

    @Override // me.listenzz.navigation.AwesomeFragment, android.support.v4.app.Fragment, android.support.v4.app.DialogFragment
    public void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBundle(SAVED_OPTIONS, this.options);
        bundle.putBundle(SAVED_PROPS, this.props);
    }

    /* access modifiers changed from: protected */
    @Override // me.listenzz.navigation.AwesomeFragment
    public void onCustomStyle(@NonNull Style style) {
        super.onCustomStyle(style);
        this.garden = new Garden(this, style);
    }

    @Override // me.listenzz.navigation.AwesomeFragment, android.support.v4.app.Fragment, android.support.v4.app.DialogFragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        this.garden.configureToolbar();
    }

    public Garden getGarden() {
        return this.garden;
    }

    /* access modifiers changed from: protected */
    @Override // me.listenzz.navigation.AwesomeFragment
    public boolean shouldHideBackButton() {
        return this.garden.backButtonHidden;
    }

    /* access modifiers changed from: protected */
    @Override // me.listenzz.navigation.AwesomeFragment
    public boolean isBackInteractive() {
        return this.garden.backInteractive;
    }

    /* access modifiers changed from: protected */
    @Override // me.listenzz.navigation.AwesomeFragment
    public boolean isSwipeBackEnabled() {
        return this.garden.swipeBackEnabled;
    }

    /* access modifiers changed from: protected */
    @Override // me.listenzz.navigation.AwesomeFragment
    public boolean hidesBottomBarWhenPushed() {
        return this.garden.hidesBottomBarWhenPushed;
    }

    /* access modifiers changed from: protected */
    @Override // me.listenzz.navigation.AwesomeFragment
    @NonNull
    public BarStyle preferredStatusBarStyle() {
        if (this.garden.statusBarStyle != null) {
            return this.garden.statusBarStyle;
        }
        return super.preferredStatusBarStyle();
    }

    /* access modifiers changed from: protected */
    @Override // me.listenzz.navigation.AwesomeFragment
    public int preferredStatusBarColor() {
        if (!this.garden.toolbarHidden || super.preferredStatusBarColor() != preferredToolbarColor()) {
            return super.preferredStatusBarColor();
        }
        return 0;
    }

    /* access modifiers changed from: protected */
    @Override // me.listenzz.navigation.AwesomeFragment
    public AwesomeToolbar onCreateAwesomeToolbar(View view) {
        if (this.garden.toolbarHidden) {
            return null;
        }
        return super.onCreateAwesomeToolbar(view);
    }

    @NonNull
    public ReactBridgeManager getReactBridgeManager() {
        return this.bridgeManager;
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

    @NonNull
    public Bundle getProps() {
        if (this.props == null) {
            this.props = FragmentHelper.getArguments(this).getBundle(Constants.ARG_PROPS);
            if (this.props == null) {
                this.props = new Bundle();
            }
            this.props.putString(Constants.ARG_SCENE_ID, getSceneId());
        }
        return this.props;
    }

    @CallSuper
    public void setAppProperties(@NonNull Bundle bundle) {
        if (isAdded()) {
            bundle.putString(Constants.ARG_SCENE_ID, getSceneId());
            this.props = bundle;
            return;
        }
        FragmentHelper.getArguments(this).putBundle(Constants.ARG_PROPS, bundle);
    }

    public String getModuleName() {
        return FragmentHelper.getArguments(this).getString("module_name");
    }
}
