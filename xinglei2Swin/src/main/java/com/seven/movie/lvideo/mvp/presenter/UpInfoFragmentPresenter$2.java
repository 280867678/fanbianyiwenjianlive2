package com.seven.movie.lvideo.mvp.presenter;

import android.content.Context;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonservice.lvideo.bean.UpUserStat;
import com.seven.movie.lvideo.mvp.contract.UpInfoFragmentContract$View;

class UpInfoFragmentPresenter$2 extends ResultHandleSubscriber<UpUserStat> {
    final /* synthetic */ UpInfoFragmentPresenter this$0;

    UpInfoFragmentPresenter$2(UpInfoFragmentPresenter upInfoFragmentPresenter, Context context) {
        this.this$0 = upInfoFragmentPresenter;
        super(context);
    }

    public void onSuccessHandler(UpUserStat upUserStat) throws Exception {
        UpInfoFragmentPresenter upInfoFragmentPresenter = this.this$0;
        upInfoFragmentPresenter.userStat = upUserStat;
        ((UpInfoFragmentContract$View) UpInfoFragmentPresenter.access$300(upInfoFragmentPresenter)).UpdateUpUserStat(upUserStat, false);
    }

    public void onErrorHandlerCode(String str) {
        super.onErrorHandlerCode(str);
    }
}
