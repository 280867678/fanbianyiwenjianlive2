package com.seven.movie.actress.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.seven.movie.common.mvp.IPageView;
import com.seven.movie.commonres.widget.filter.FilterLabelView;
import java.util.List;

/* loaded from: classes7.dex */
public interface ActressInfoNewContract {

    /* loaded from: classes8.dex */
    public interface Model extends IModel {
    }

    /* loaded from: classes8.dex */
    public interface View extends IPageView {
        void addHeader();

        FilterLabelView getFilterView();

        void refreshTabDataSuccess(List<List<String>> list);

        void setFilterText(String str);

        void setStartAlphaAnimation();

        void setStopAlphaAnimation();

        void setTitle(String str);

        void showFilterText(boolean z);
    }
}
