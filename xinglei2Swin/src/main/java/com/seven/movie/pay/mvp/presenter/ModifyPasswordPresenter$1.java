package com.seven.movie.pay.mvp.presenter;

import android.content.Context;
import android.text.TextUtils;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.pay.mvp.contract.ModifyPasswordContract.View;
import org.simple.eventbus.EventBus;

class ModifyPasswordPresenter$1 extends ResultHandleSubscriber {
    final /* synthetic */ ModifyPasswordPresenter this$0;

    ModifyPasswordPresenter$1(ModifyPasswordPresenter modifyPasswordPresenter, Context context) {
        this.this$0 = modifyPasswordPresenter;
        super(context);
    }

    public void onSuccessHandler(Object obj) throws Exception {
        obj = EventBus.getDefault();
        Boolean valueOf = Boolean.valueOf(true);
        obj.post(valueOf, EventBusHub.CLOSE_PASSWORD);
        EventBus.getDefault().post(Integer.valueOf(1), EventBusHub.REFRESH_USERINFO);
        ((View) ModifyPasswordPresenter.access$000(this.this$0)).showMessage("设置交易密码成功");
        if (TextUtils.isEmpty(this.this$0.getInvationCode()) == null) {
            EventBus.getDefault().post(valueOf, "close_modify_password");
        }
        ((View) ModifyPasswordPresenter.access$100(this.this$0)).killMyself();
    }
}
