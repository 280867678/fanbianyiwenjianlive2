package com.niming.weipa.p274ui.main;

import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.lili.dwalulu.R;
import com.niming.weipa.widget.ControlViewPager;

/* renamed from: com.niming.weipa.ui.main.MainActivity_ViewBinding */
/* loaded from: classes2.dex */
public class MainActivity_ViewBinding implements Unbinder {

    /* renamed from: b */
    private MainActivity f28155b;

    @UiThread
    public MainActivity_ViewBinding(MainActivity mainActivity) {
        this(mainActivity, mainActivity.getWindow().getDecorView());
    }

    @UiThread
    public MainActivity_ViewBinding(MainActivity mainActivity, View view) {
        this.f28155b = mainActivity;
        mainActivity.viewPager = (ControlViewPager) Utils.m30443b(view, R.id.ban_view_pager, "field 'viewPager'", ControlViewPager.class);
        mainActivity.mainRootView = (FrameLayout) Utils.m30443b(view, R.id.mainRootView, "field 'mainRootView'", FrameLayout.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        MainActivity mainActivity = this.f28155b;
        if (mainActivity != null) {
            this.f28155b = null;
            mainActivity.viewPager = null;
            mainActivity.mainRootView = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
