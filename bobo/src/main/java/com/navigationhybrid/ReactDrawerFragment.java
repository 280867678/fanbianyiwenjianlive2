package com.navigationhybrid;

import android.support.annotation.NonNull;
import me.listenzz.navigation.DrawerFragment;

public class ReactDrawerFragment extends DrawerFragment {
    private final ReactBridgeManager bridgeManager = ReactBridgeManager.get();

    @NonNull
    public ReactBridgeManager getReactBridgeManager() {
        return this.bridgeManager;
    }

    @Override // me.listenzz.navigation.AwesomeFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.bridgeManager.watchMemory(this);
    }
}
