package com.seven.movie.player.mvp.presenter;

import android.content.Context;
import com.common.use.util.ToastUtils;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonservice.ad.bean.PVideoAddr;
import com.seven.movie.commonservice.api.ResultCode;
import com.seven.movie.player.mvp.contract.HPlayerContract$View;

class HPlayerPresenter$3 extends ResultHandleSubscriber<PVideoAddr> {
    final /* synthetic */ HPlayerPresenter this$0;
    final /* synthetic */ int val$clarity;

    HPlayerPresenter$3(HPlayerPresenter hPlayerPresenter, Context context, int i) {
        this.this$0 = hPlayerPresenter;
        this.val$clarity = i;
        super(context);
    }

    public void onSuccessHandler(PVideoAddr pVideoAddr) {
        if (pVideoAddr == null) {
            ToastUtils.showShort("地址请求失败");
            return;
        }
        this.this$0.doDownload(this.val$clarity, pVideoAddr);
        pVideoAddr = this.this$0;
        pVideoAddr.isQueryDownAddress = false;
        pVideoAddr.getUserInfo();
    }

    public void onErrorHandlerCode(String str) {
        if (str.contains(ResultCode.VOD_VIDEO_NO_WATCH)) {
            ((HPlayerContract$View) HPlayerPresenter.access$800(this.this$0)).getDownloadFail();
        } else {
            super.onErrorHandlerCode(str);
        }
        this.this$0.isQueryDownAddress = false;
    }
}
