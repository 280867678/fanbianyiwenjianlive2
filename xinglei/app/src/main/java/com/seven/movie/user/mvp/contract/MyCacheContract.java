package com.seven.movie.user.mvp.contract;

import androidx.viewpager.widget.ViewPager;
import com.flyco.tablayout.SlidingTabLayout;
import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonres.widget.TitleTheme;

/* loaded from: classes5.dex */
public interface MyCacheContract {

    /* loaded from: classes6.dex */
    public interface Model extends IModel {
    }

    /* loaded from: classes6.dex */
    public interface View extends IView {
        SlidingTabLayout getTabLayout();

        TitleTheme getTitleBar();

        ViewPager getViewPager();
    }
}
