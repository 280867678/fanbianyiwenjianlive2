package com.seven.movie.home.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.content.bean.VideoDataBean;
import java.util.List;

/* loaded from: classes11.dex */
public interface VideoInfoContract {

    /* loaded from: classes12.dex */
    public interface Model extends IModel {
    }

    /* loaded from: classes12.dex */
    public interface View extends IView {
        int getOnly();

        void initLikeDataError(String str);

        void initLikeDataSuccess(List<VideoDataBean> list);

        void setAvNumberSelect(boolean z);

        void showAttentionFail(int i);

        void showAttentionUp();
    }
}
