package com.seven.movie.cachemovie.mvp.p065ui.activity;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.viewpager.widget.ViewPager;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.seven.movie.cachemovie.C3861R;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;

/* renamed from: com.seven.movie.cachemovie.mvp.ui.activity.MyCacheActivity_ViewBinding */
/* loaded from: classes9.dex */
public class MyCacheActivity_ViewBinding implements Unbinder {
    private MyCacheActivity target;

    @UiThread
    public MyCacheActivity_ViewBinding(MyCacheActivity myCacheActivity) {
        this(myCacheActivity, myCacheActivity.getWindow().getDecorView());
    }

    @UiThread
    public MyCacheActivity_ViewBinding(MyCacheActivity myCacheActivity, View view) {
        this.target = myCacheActivity;
        myCacheActivity.slUserCache = (SmartTabLayout) Utils.findRequiredViewAsType(view, C3861R.C3866id.st_user_cache, "field 'slUserCache'", SmartTabLayout.class);
        myCacheActivity.vpUserCache = (ViewPager) Utils.findRequiredViewAsType(view, C3861R.C3866id.vp_user_cache, "field 'vpUserCache'", ViewPager.class);
        myCacheActivity.tvSpaceText = (TextView) Utils.findRequiredViewAsType(view, C3861R.C3866id.tv_space_text, "field 'tvSpaceText'", TextView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        MyCacheActivity myCacheActivity = this.target;
        if (myCacheActivity != null) {
            this.target = null;
            myCacheActivity.slUserCache = null;
            myCacheActivity.vpUserCache = null;
            myCacheActivity.tvSpaceText = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
