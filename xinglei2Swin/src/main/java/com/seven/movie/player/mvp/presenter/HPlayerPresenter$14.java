package com.seven.movie.player.mvp.presenter;

import com.seven.movie.commonres.helper.CommonInterface.TabClickCallBack;
import com.seven.movie.commonservice.content.bean.VideoListBean;
import java.util.List;

class HPlayerPresenter$14 implements TabClickCallBack {
    final /* synthetic */ HPlayerPresenter this$0;
    final /* synthetic */ int val$pageIndex;

    HPlayerPresenter$14(HPlayerPresenter hPlayerPresenter, int i) {
        this.this$0 = hPlayerPresenter;
        this.val$pageIndex = i;
    }

    public void success(List<VideoListBean> list) {
        this.this$0.changeVideoId((VideoListBean) list.get(0), this.val$pageIndex);
    }
}
