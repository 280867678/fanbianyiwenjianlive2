package com.seven.movie.home.mvp.contract;

import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.content.bean.VideoDataBean;
import java.util.List;

public interface VideoInfoContract$View extends IView {
    int getOnly();

    void initLikeDataError(String str);

    void initLikeDataSuccess(List<VideoDataBean> list);

    void setAvNumberSelect(boolean z);

    void showAttentionFail(int i);

    void showAttentionUp();
}
