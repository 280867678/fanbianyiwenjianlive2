package com.seven.movie.lvideo.mvp.presenter;

import android.content.Context;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonservice.api.ResultCode;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.lvideo.mvp.contract.UpInfoFragmentContract$View;

class UpInfoFragmentPresenter$1 extends ResultHandleSubscriber<ShortAuthorRep> {
    final /* synthetic */ UpInfoFragmentPresenter this$0;

    UpInfoFragmentPresenter$1(UpInfoFragmentPresenter upInfoFragmentPresenter, Context context) {
        this.this$0 = upInfoFragmentPresenter;
        super(context);
    }

    public void onSuccessHandler(ShortAuthorRep shortAuthorRep) throws Exception {
        UpInfoFragmentPresenter upInfoFragmentPresenter = this.this$0;
        upInfoFragmentPresenter.author = shortAuthorRep;
        ((UpInfoFragmentContract$View) UpInfoFragmentPresenter.access$000(upInfoFragmentPresenter)).updateUpinfo(this.this$0.author);
        shortAuthorRep = this.this$0;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.this$0.author.getUpUid());
        stringBuilder.append("");
        shortAuthorRep.getLiveInfo(stringBuilder.toString());
    }

    public void onErrorHandlerCode(String str) {
        if (ResultCode.VOD_UP_NOT_EXIST.equals(str)) {
            ((UpInfoFragmentContract$View) UpInfoFragmentPresenter.access$100(this.this$0)).killMyself();
            ((UpInfoFragmentContract$View) UpInfoFragmentPresenter.access$200(this.this$0)).showMessage("UP主不存在 错误码:3141");
            return;
        }
        super.onErrorHandlerCode(str);
    }
}
