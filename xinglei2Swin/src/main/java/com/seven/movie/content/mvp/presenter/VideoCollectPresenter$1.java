package com.seven.movie.content.mvp.presenter;

import com.seven.movie.common.mvp.model.entity.HEditBean;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.content.mvp.contract.VideoCollectContract$View;

class VideoCollectPresenter$1 implements NetModelCallback<Boolean> {
    final /* synthetic */ VideoCollectPresenter this$0;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    public void onFail(String str) {
    }

    VideoCollectPresenter$1(VideoCollectPresenter videoCollectPresenter) {
        this.this$0 = videoCollectPresenter;
    }

    public void onSuccess(Boolean bool) {
        bool = null;
        while (bool < VideoCollectPresenter.access$000(this.this$0).getData().size()) {
            if (((HEditBean) VideoCollectPresenter.access$100(this.this$0).getData().get(bool)).isSelect()) {
                VideoCollectPresenter.access$200(this.this$0).getData().remove(bool);
                bool--;
            }
            bool++;
        }
        ((VideoCollectContract$View) VideoCollectPresenter.access$300(this.this$0)).showDeleteSuccess();
    }
}
