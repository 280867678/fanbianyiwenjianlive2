package com.seven.movie.actress.mvp.presenter;

import com.seven.movie.actress.mvp.contract.ActressDetailContract$View;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.content.bean.McnInfoDetailInfop;

class ActressDetailPresenter$4 implements NetModelCallback<McnInfoDetailInfop> {
    final /* synthetic */ ActressDetailPresenter this$0;
    final /* synthetic */ int val$type;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    public void onFail(String str) {
    }

    ActressDetailPresenter$4(ActressDetailPresenter actressDetailPresenter, int i) {
        this.this$0 = actressDetailPresenter;
        this.val$type = i;
    }

    public void onSuccess(McnInfoDetailInfop mcnInfoDetailInfop) {
        ActressDetailPresenter.access$202(this.this$0, mcnInfoDetailInfop);
        int i = this.val$type;
        if (i == 1) {
            ((ActressDetailContract$View) ActressDetailPresenter.access$300(this.this$0)).showMCNIntro(mcnInfoDetailInfop);
        } else if (i == 2) {
            ((ActressDetailContract$View) ActressDetailPresenter.access$400(this.this$0)).showUpIntro(mcnInfoDetailInfop);
        }
    }
}
