package com.seven.movie.content.mvp.presenter;

import com.seven.movie.common.helper.HEditHelper$IOnItemClick;
import com.seven.movie.content.mvp.contract.VideoCollectContract$View;

class VideoCollectPresenter$3 implements HEditHelper$IOnItemClick {
    final /* synthetic */ VideoCollectPresenter this$0;

    VideoCollectPresenter$3(VideoCollectPresenter videoCollectPresenter) {
        this.this$0 = videoCollectPresenter;
    }

    public void onItemClick() {
        ((VideoCollectContract$View) VideoCollectPresenter.access$700(this.this$0)).showItemSelectState();
    }
}
