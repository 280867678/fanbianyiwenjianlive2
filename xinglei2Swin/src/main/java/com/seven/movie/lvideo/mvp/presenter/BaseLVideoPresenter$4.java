package com.seven.movie.lvideo.mvp.presenter;

import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.content.bean.LVideoAddr;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.lvideo.mvp.ui.widget.LVideoPageView;

class BaseLVideoPresenter$4 implements NetModelCallback<LVideoAddr> {
    final /* synthetic */ BaseLVideoPresenter this$0;
    final /* synthetic */ int val$cacheState;
    final /* synthetic */ LVideoPage val$lVideoPage;
    final /* synthetic */ String val$videoName;
    final /* synthetic */ LVideoPageView val$videoPageView;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    BaseLVideoPresenter$4(BaseLVideoPresenter baseLVideoPresenter, LVideoPage lVideoPage, LVideoPageView lVideoPageView, int i, String str) {
        this.this$0 = baseLVideoPresenter;
        this.val$lVideoPage = lVideoPage;
        this.val$videoPageView = lVideoPageView;
        this.val$cacheState = i;
        this.val$videoName = str;
    }

    public void onSuccess(LVideoAddr lVideoAddr) {
        this.this$0.showShareView(this.val$lVideoPage, this.val$videoPageView, lVideoAddr, this.val$cacheState, this.val$videoName, "");
        this.this$0.mLoadingDialog.hiddenDialog();
    }

    public void onFail(String str) {
        this.this$0.showShareView(this.val$lVideoPage, this.val$videoPageView, null, this.val$cacheState, this.val$videoName, str);
        this.this$0.mLoadingDialog.hiddenDialog();
    }
}
