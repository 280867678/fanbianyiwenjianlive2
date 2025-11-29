package com.seven.movie.player.mvp.presenter;

import android.content.Context;
import com.common.use.util.StringUtils;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonres.utils.ShareUtils;
import com.seven.movie.commonservice.wallet.bean.Sharep;
import com.seven.movie.player.mvp.contract.HPlayerContract$View;

class HPlayerPresenter$8 extends ResultHandleSubscriber<Sharep> {
    final /* synthetic */ HPlayerPresenter this$0;
    final /* synthetic */ String val$name;

    HPlayerPresenter$8(HPlayerPresenter hPlayerPresenter, Context context, String str) {
        this.this$0 = hPlayerPresenter;
        this.val$name = str;
        super(context);
    }

    public void onSuccessHandler(Sharep sharep) throws Exception {
        if (sharep != null) {
            ((HPlayerContract$View) HPlayerPresenter.access$1200(this.this$0)).shareUrl(ShareUtils.getResultShareContent(StringUtils.emptyString(this.val$name), StringUtils.emptyString(sharep.getShortAddr())));
        } else {
            ((HPlayerContract$View) HPlayerPresenter.access$1300(this.this$0)).showMessage("分享失败");
        }
    }
}
