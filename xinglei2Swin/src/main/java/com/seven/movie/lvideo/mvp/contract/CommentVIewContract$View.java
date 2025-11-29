package com.seven.movie.lvideo.mvp.contract;

import android.content.Context;
import com.seven.movie.common.mvp.IPageView;

public interface CommentVIewContract$View extends IPageView {
    Context getMContext();

    void setCommentNum(int i);

    void submitUpdateComment(int i);
}
