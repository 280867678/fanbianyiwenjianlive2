package com.seven.movie.lvideo.mvp.p093ui.activity;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.viewpager.widget.ViewPager;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.lvideo.C4721R;

/* renamed from: com.seven.movie.lvideo.mvp.ui.activity.TitleLVideoActivity_ViewBinding */
/* loaded from: classes14.dex */
public class TitleLVideoActivity_ViewBinding implements Unbinder {
    private TitleLVideoActivity target;

    @UiThread
    public TitleLVideoActivity_ViewBinding(TitleLVideoActivity titleLVideoActivity) {
        this(titleLVideoActivity, titleLVideoActivity.getWindow().getDecorView());
    }

    @UiThread
    public TitleLVideoActivity_ViewBinding(TitleLVideoActivity titleLVideoActivity, View view) {
        this.target = titleLVideoActivity;
        titleLVideoActivity.stKind = (SmartTabLayout) Utils.findRequiredViewAsType(view, C4721R.C4726id.st_kind, "field 'stKind'", SmartTabLayout.class);
        titleLVideoActivity.vpList = (ViewPager) Utils.findRequiredViewAsType(view, C4721R.C4726id.vp_list, "field 'vpList'", ViewPager.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        TitleLVideoActivity titleLVideoActivity = this.target;
        if (titleLVideoActivity != null) {
            this.target = null;
            titleLVideoActivity.stKind = null;
            titleLVideoActivity.vpList = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
