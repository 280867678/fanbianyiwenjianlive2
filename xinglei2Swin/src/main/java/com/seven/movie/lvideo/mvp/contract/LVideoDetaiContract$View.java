package com.seven.movie.lvideo.mvp.contract;

import com.seven.movie.lvideo.mvp.model.IPageLVideoView;

public interface LVideoDetaiContract$View extends IPageLVideoView {
    void onBack();

    void selectPos(int i);
}
