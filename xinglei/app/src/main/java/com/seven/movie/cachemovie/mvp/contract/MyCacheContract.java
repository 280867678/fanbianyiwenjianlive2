package com.seven.movie.cachemovie.mvp.contract;

import androidx.viewpager.widget.ViewPager;
import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonres.widget.TitleTheme;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;

/* loaded from: classes8.dex */
public interface MyCacheContract {

    /* loaded from: classes9.dex */
    public interface Model extends IModel {
    }

    /* loaded from: classes.dex */
    public interface View extends IView {
        SmartTabLayout getTabLayout();

        TitleTheme getTitleBar();

        ViewPager getViewPager();

        void initCacheView(boolean z);

        void setCurrentPage(int i);

        void showSDCardSpace(String str, String str2);
    }
}
