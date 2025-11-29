package com.seven.movie.share.mvp.presenter;

import android.content.Context;
import com.common.use.util.StringUtils;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonservice.wallet.bean.Sharep;
import com.seven.movie.share.mvp.contract.ShareWebviewContract.View;

class ShareWebviewPresenter$1 extends ResultHandleSubscriber<Sharep> {
    final /* synthetic */ ShareWebviewPresenter this$0;

    ShareWebviewPresenter$1(ShareWebviewPresenter shareWebviewPresenter, Context context) {
        this.this$0 = shareWebviewPresenter;
        super(context);
    }

    public void onSuccessHandler(Sharep sharep) throws Exception {
        if (sharep != null) {
            ((View) ShareWebviewPresenter.access$000(this.this$0)).shareUrl(StringUtils.emptyString(sharep.getShortAddr()));
        } else {
            ((View) ShareWebviewPresenter.access$100(this.this$0)).showMessage("分享失败");
        }
    }
}
