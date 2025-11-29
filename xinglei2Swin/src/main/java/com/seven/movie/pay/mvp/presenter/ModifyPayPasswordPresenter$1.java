package com.seven.movie.pay.mvp.presenter;

import android.content.Context;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.pay.R;
import com.seven.movie.pay.mvp.contract.ModifyPayPasswordContract.View;

class ModifyPayPasswordPresenter$1 extends ResultHandleSubscriber {
    final /* synthetic */ ModifyPayPasswordPresenter this$0;

    ModifyPayPasswordPresenter$1(ModifyPayPasswordPresenter modifyPayPasswordPresenter, Context context) {
        this.this$0 = modifyPayPasswordPresenter;
        super(context);
    }

    public void onSuccessHandler(Object obj) throws Exception {
        ModifyPayPasswordPresenter.access$000(this.this$0).startTime();
        ((View) ModifyPayPasswordPresenter.access$200(this.this$0)).showMessage(ModifyPayPasswordPresenter.access$100(this.this$0).getString(R.string.sended_code));
    }
}
