package com.seven.movie.lvideo.mvp.p093ui.activity;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.viewpager.widget.ViewPager;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.lvideo.C4717R;

/* renamed from: com.seven.movie.lvideo.mvp.ui.activity.LVHotTopActivity_ViewBinding */
/* loaded from: classes14.dex */
public class LVHotTopActivity_ViewBinding implements Unbinder {
    private LVHotTopActivity target;

    @UiThread
    public LVHotTopActivity_ViewBinding(LVHotTopActivity lVHotTopActivity) {
        this(lVHotTopActivity, lVHotTopActivity.getWindow().getDecorView());
    }

    @UiThread
    public LVHotTopActivity_ViewBinding(LVHotTopActivity lVHotTopActivity, View view) {
        this.target = lVHotTopActivity;
        lVHotTopActivity.stKind = (SmartTabLayout) Utils.findRequiredViewAsType(view, C4717R.C4722id.st_kind, "field 'stKind'", SmartTabLayout.class);
        lVHotTopActivity.vpInfoList = (ViewPager) Utils.findRequiredViewAsType(view, C4717R.C4722id.vp_info_list, "field 'vpInfoList'", ViewPager.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        LVHotTopActivity lVHotTopActivity = this.target;
        if (lVHotTopActivity != null) {
            this.target = null;
            lVHotTopActivity.stKind = null;
            lVHotTopActivity.vpInfoList = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
