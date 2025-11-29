package com.seven.movie.pay.mvp.presenter;

import android.content.Context;
import com.seven.movie.common.net.ResultHandleSubscriber;

class ModifyPasswordPresenter$2 extends ResultHandleSubscriber {
    final /* synthetic */ ModifyPasswordPresenter this$0;

    ModifyPasswordPresenter$2(ModifyPasswordPresenter modifyPasswordPresenter, Context context) {
        this.this$0 = modifyPasswordPresenter;
        super(context);
    }

    public void onSuccessHandler(Object obj) throws Exception {
        this.this$0.setTwoStep();
    }
}
