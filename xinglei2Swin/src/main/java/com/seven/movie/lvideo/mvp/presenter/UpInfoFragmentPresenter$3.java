package com.seven.movie.lvideo.mvp.presenter;

import android.content.Context;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonsdk.core.EventBusHub.SVIDEO;
import com.seven.movie.lvideo.mvp.contract.UpInfoFragmentContract$View;
import org.simple.eventbus.EventBus;

class UpInfoFragmentPresenter$3 extends ResultHandleSubscriber<String> {
    final /* synthetic */ UpInfoFragmentPresenter this$0;

    UpInfoFragmentPresenter$3(UpInfoFragmentPresenter upInfoFragmentPresenter, Context context) {
        this.this$0 = upInfoFragmentPresenter;
        super(context);
    }

    public void onSuccessHandler(String str) throws Exception {
        if (this.this$0.author.getRelation() == 3) {
            this.this$0.author.setRelation(2);
        } else {
            this.this$0.author.setRelation(0);
        }
        str = this.this$0.userStat;
        str.setFansCount(str.getFansCount() - 1);
        ((UpInfoFragmentContract$View) UpInfoFragmentPresenter.access$400(this.this$0)).UpdateUpUserStat(this.this$0.userStat, true);
        ((UpInfoFragmentContract$View) UpInfoFragmentPresenter.access$500(this.this$0)).checkSubscribe();
        EventBus.getDefault().post(this.this$0.author, SVIDEO.ATTENTION_CHANGE);
    }

    public void onErrorHandlerCode(String str) {
        super.onErrorHandlerCode(str);
    }
}
