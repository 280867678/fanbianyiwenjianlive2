package com.seven.movie.lvideo.mvp.presenter;

import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.seven.movie.commonres.utils.CopyUtils;
import com.seven.movie.commonres.utils.ShareUtils;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.wallet.bean.Sharep;

class BaseLVideoPresenter$14 implements NetModelCallback<Sharep> {
    final /* synthetic */ BaseLVideoPresenter this$0;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    BaseLVideoPresenter$14(BaseLVideoPresenter baseLVideoPresenter) {
        this.this$0 = baseLVideoPresenter;
    }

    public void onSuccess(Sharep sharep) {
        CopyUtils.copyText(BaseLVideoPresenter.access$1100(this.this$0).getBaseContext(), ShareUtils.getResultShareContent(StringUtils.emptyString(this.this$0.curLVideoPage.getTitle()), StringUtils.emptyString(sharep.getShortAddr())), "复制成功");
        this.this$0.mLoadingDialog.hiddenDialog();
    }

    public void onFail(String str) {
        ToastUtils.showShort(str);
        this.this$0.mLoadingDialog.hiddenDialog();
    }
}
