package com.seven.movie.lvideo.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.seven.movie.lvideo.mvp.model.IPageLVideoView;

/* loaded from: classes13.dex */
public interface LVideoSingleVideoContract {

    /* loaded from: classes14.dex */
    public interface Model extends IModel {
    }

    /* loaded from: classes14.dex */
    public interface View extends IPageLVideoView {
        @Override // com.seven.movie.lvideo.mvp.model.IPageLVideoView
        void selectPos(int i);
    }
}
