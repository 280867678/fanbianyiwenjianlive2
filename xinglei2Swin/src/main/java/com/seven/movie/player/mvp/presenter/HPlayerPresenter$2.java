package com.seven.movie.player.mvp.presenter;

import android.content.Context;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonservice.ad.bean.PVideoAddr;
import com.seven.movie.commonservice.api.ResultCode;
import com.seven.movie.player.mvp.contract.HPlayerContract$View;

class HPlayerPresenter$2 extends ResultHandleSubscriber<PVideoAddr> {
    final /* synthetic */ HPlayerPresenter this$0;
    final /* synthetic */ int val$pos;

    HPlayerPresenter$2(HPlayerPresenter hPlayerPresenter, Context context, int i) {
        this.this$0 = hPlayerPresenter;
        this.val$pos = i;
        super(context);
    }

    public void onSuccessHandler(PVideoAddr pVideoAddr) {
        HPlayerPresenter.access$400(this.this$0, pVideoAddr, this.val$pos);
    }

    public void onErrorHandlerMsg(String str) {
        if (str.contains(ResultCode.VOD_VIDEO_NO_WATCH)) {
            ((HPlayerContract$View) HPlayerPresenter.access$500(this.this$0)).getPlayAddressFail(str);
        } else {
            ((HPlayerContract$View) HPlayerPresenter.access$600(this.this$0)).onPlayerError(str);
        }
        str = this.this$0;
        str.isVip = false;
        str.isCanPlay = false;
    }

    public void onError(Throwable th) {
        ((HPlayerContract$View) HPlayerPresenter.access$700(this.this$0)).onPlayerError(null);
    }
}
