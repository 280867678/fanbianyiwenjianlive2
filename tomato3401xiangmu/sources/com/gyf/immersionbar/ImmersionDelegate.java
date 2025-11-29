package com.gyf.immersionbar;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Build;
import android.support.v4.app.DialogFragment;
import android.support.v4.app.Fragment;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class ImmersionDelegate {
    private ImmersionBar mImmersionBar;

    public ImmersionDelegate(Object obj) {
        if (obj instanceof Activity) {
            if (this.mImmersionBar == null) {
                this.mImmersionBar = new ImmersionBar((Activity) obj);
            }
        } else if (obj instanceof Fragment) {
            if (this.mImmersionBar != null) {
                return;
            }
            if (obj instanceof DialogFragment) {
                this.mImmersionBar = new ImmersionBar((DialogFragment) obj);
            } else {
                this.mImmersionBar = new ImmersionBar((Fragment) obj);
            }
        } else if ((obj instanceof android.app.Fragment) && this.mImmersionBar == null) {
            if (obj instanceof android.app.DialogFragment) {
                this.mImmersionBar = new ImmersionBar((android.app.DialogFragment) obj);
            } else {
                this.mImmersionBar = new ImmersionBar((android.app.Fragment) obj);
            }
        }
    }

    public ImmersionBar get() {
        return this.mImmersionBar;
    }

    public void onResume() {
        if (this.mImmersionBar != null && OSUtils.isEMUI3_x() && this.mImmersionBar.initialized() && !this.mImmersionBar.isFragment() && this.mImmersionBar.getBarParams().navigationBarWithEMUI3Enable) {
            this.mImmersionBar.init();
        }
    }

    public void onDestroy() {
        ImmersionBar immersionBar = this.mImmersionBar;
        if (immersionBar != null) {
            immersionBar.destroy();
            this.mImmersionBar = null;
        }
    }

    public void onConfigurationChanged(Configuration configuration) {
        if (this.mImmersionBar == null) {
            return;
        }
        if ((OSUtils.isEMUI3_x() || Build.VERSION.SDK_INT == 19) && this.mImmersionBar.initialized() && !this.mImmersionBar.isFragment() && this.mImmersionBar.getBarParams().navigationBarWithKitkatEnable) {
            this.mImmersionBar.init();
        }
    }
}
