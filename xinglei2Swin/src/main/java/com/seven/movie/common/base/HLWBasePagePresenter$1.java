package com.seven.movie.common.base;

import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonservice.api.ResultCode;

class HLWBasePagePresenter$1 extends ResultHandleSubscriber<P> {
    final /* synthetic */ HLWBasePagePresenter this$0;
    final /* synthetic */ int val$requestDataType;

    HLWBasePagePresenter$1(HLWBasePagePresenter hLWBasePagePresenter, int i) {
        this.this$0 = hLWBasePagePresenter;
        this.val$requestDataType = i;
    }

    public void onSuccessHandler(P p) throws Exception {
        this.this$0.mPageEngine.onSaveState();
        this.this$0.mPageEngine.setTotalCount(this.mBaseResponse.getTotalCount());
        this.this$0.mPageEngine.setTotalPage(this.mBaseResponse.getTotalPage());
        this.this$0.handlerResponse(this.val$requestDataType, p);
        this.this$0.showDelayEnd();
    }

    public void onErrorHandlerMsg(String str) {
        if (!str.contains(ResultCode.NET_WORK_IS_BAD)) {
            super.onErrorHandlerMsg(str);
        }
    }

    protected void onPageHandler(int i) {
        this.this$0.mCurrentPage = i;
    }

    protected void onNextPage(boolean z) {
        super.onNextPage(z);
        this.this$0.netHasNextPage = z;
    }

    public void onErrorHandlerCode(String str) {
        super.onErrorHandlerCode(str);
        this.this$0.showErrorView(this.val$requestDataType);
        this.this$0.handlerError(str);
        str = this.this$0.mPageEngine.onRestoreState();
        if (str != null) {
            this.this$0.mPageEngine = str;
        }
    }

    public void onErrorHandlerCodeMsg(String str, String str2) {
        super.onErrorHandlerCodeMsg(str, str2);
        this.this$0.handlerError(str, str2);
    }
}
