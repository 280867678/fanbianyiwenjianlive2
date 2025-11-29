package com.seven.movie.actress.mvp.presenter;

import com.seven.movie.actress.mvp.contract.ActressCollectContract$View;
import com.seven.movie.common.mvp.model.entity.HEditBean;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;

class ActressCollectPresenter$1 implements NetModelCallback<Boolean> {
    final /* synthetic */ ActressCollectPresenter this$0;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    public void onFail(String str) {
    }

    ActressCollectPresenter$1(ActressCollectPresenter actressCollectPresenter) {
        this.this$0 = actressCollectPresenter;
    }

    public void onSuccess(Boolean bool) {
        bool = null;
        while (bool < ActressCollectPresenter.access$000(this.this$0).getData().size()) {
            if (((HEditBean) ActressCollectPresenter.access$100(this.this$0).getData().get(bool)).isSelect()) {
                ActressCollectPresenter.access$200(this.this$0).getData().remove(bool);
                bool--;
            }
            bool++;
        }
        ((ActressCollectContract$View) ActressCollectPresenter.access$300(this.this$0)).showDeleteSuccess();
    }
}
