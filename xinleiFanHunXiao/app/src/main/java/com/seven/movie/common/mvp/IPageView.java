package com.seven.movie.common.mvp;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.mvp.IView;

/* loaded from: classes.dex */
public interface IPageView extends IView {
    void finishPullToRefresh(int i);

    void setAdapter(BaseQuickAdapter baseQuickAdapter);
}
