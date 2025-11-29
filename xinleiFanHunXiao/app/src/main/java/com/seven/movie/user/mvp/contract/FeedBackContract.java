package com.seven.movie.user.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.user.bean.FeedBackMessageInfo;
import java.util.List;

/* loaded from: classes5.dex */
public interface FeedBackContract {

    /* loaded from: classes6.dex */
    public interface Model extends IModel {
    }

    /* loaded from: classes6.dex */
    public interface View extends IView {
        void refreshData();

        void setData(List<FeedBackMessageInfo> list);

        void setMoreData(List<FeedBackMessageInfo> list);

        void showError();
    }
}
