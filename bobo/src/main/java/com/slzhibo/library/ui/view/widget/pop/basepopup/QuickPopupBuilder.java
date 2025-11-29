package com.slzhibo.library.ui.view.widget.pop.basepopup;

import android.app.Activity;
import android.app.Dialog;
import android.arch.lifecycle.Lifecycle;
import android.arch.lifecycle.LifecycleObserver;
import android.arch.lifecycle.LifecycleOwner;
import android.arch.lifecycle.OnLifecycleEvent;
import android.content.Context;
import android.support.v4.app.Fragment;
import android.view.View;
import com.slzhibo.library.ui.view.widget.pop.widget.QuickPopup;
import java.lang.ref.WeakReference;

public class QuickPopupBuilder implements LifecycleObserver {
    private int height = 0;
    private QuickPopupConfig mConfig;
    private WeakReference<Object> ownerAnchorParent;
    private int width = 0;

    /* access modifiers changed from: package-private */
    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        this.ownerAnchorParent = null;
    }

    private QuickPopupBuilder(Object obj) {
        this.ownerAnchorParent = new WeakReference<>(obj);
        this.mConfig = QuickPopupConfig.generateDefault();
        Activity findActivity = BasePopupHelper.findActivity(obj, false);
        if (findActivity instanceof LifecycleOwner) {
            ((LifecycleOwner) findActivity).getLifecycle().addObserver(this);
        } else if (findActivity != null) {
            findActivity.getWindow().getDecorView().addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() {
                /* class com.slzhibo.library.ui.view.widget.pop.basepopup.QuickPopupBuilder.AnonymousClass1 */

                public void onViewAttachedToWindow(View view) {
                }

                public void onViewDetachedFromWindow(View view) {
                    view.removeOnAttachStateChangeListener(this);
                    QuickPopupBuilder.this.onDestroy();
                }
            });
        }
    }

    public static QuickPopupBuilder with(Context context) {
        return new QuickPopupBuilder(context);
    }

    public static QuickPopupBuilder with(Fragment fragment) {
        return new QuickPopupBuilder(fragment);
    }

    public static QuickPopupBuilder with(Dialog dialog) {
        return new QuickPopupBuilder(dialog);
    }

    public QuickPopupBuilder contentView(int i) {
        this.mConfig.contentViewLayoutid(i);
        return this;
    }

    public QuickPopupBuilder width(int i) {
        this.width = i;
        return this;
    }

    public QuickPopupBuilder height(int i) {
        this.height = i;
        return this;
    }

    @Deprecated
    public QuickPopupBuilder wrapContentMode() {
        return width(-2).height(-2);
    }

    public final QuickPopupConfig getConfig() {
        return this.mConfig;
    }

    public QuickPopupBuilder config(QuickPopupConfig quickPopupConfig) {
        if (quickPopupConfig == null) {
            return this;
        }
        QuickPopupConfig quickPopupConfig2 = this.mConfig;
        if (quickPopupConfig != quickPopupConfig2) {
            quickPopupConfig.contentViewLayoutid(quickPopupConfig2.contentViewLayoutid);
        }
        this.mConfig = quickPopupConfig;
        return this;
    }

    public QuickPopup build() {
        WeakReference<Object> weakReference = this.ownerAnchorParent;
        Object obj = weakReference == null ? null : weakReference.get();
        if (obj instanceof Context) {
            return new QuickPopup((Context) obj, this.width, this.height, this.mConfig);
        }
        if (obj instanceof Fragment) {
            return new QuickPopup((Fragment) obj, this.width, this.height, this.mConfig);
        }
        if (obj instanceof Dialog) {
            return new QuickPopup((Dialog) obj, this.width, this.height, this.mConfig);
        }
        throw new NullPointerException("宿主已经被销毁");
    }

    public QuickPopup show() {
        return show((View) null);
    }

    @Deprecated
    public QuickPopup show(int i) {
        QuickPopup build = build();
        build.showPopupWindow(i);
        return build;
    }

    public QuickPopup show(View view) {
        QuickPopup build = build();
        build.showPopupWindow(view);
        return build;
    }

    public QuickPopup show(int i, int i2) {
        QuickPopup build = build();
        build.showPopupWindow(i, i2);
        return build;
    }
}
