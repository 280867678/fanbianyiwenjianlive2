package com.seven.movie.actress.mvp.presenter;

import android.content.Context;
import com.seven.movie.actress.mvp.contract.ActressDetailContract$View;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonservice.actress.bean.PActress;

class ActressDetailPresenter$3 extends ResultHandleSubscriber<PActress> {
    final /* synthetic */ ActressDetailPresenter this$0;

    ActressDetailPresenter$3(ActressDetailPresenter actressDetailPresenter, Context context) {
        this.this$0 = actressDetailPresenter;
        super(context);
    }

    public void onSuccessHandler(PActress pActress) throws Exception {
        pActress.setModuleType(ActressDetailPresenter.access$000(this.this$0).getModuleType());
        ActressDetailPresenter.access$002(this.this$0, pActress);
        ((ActressDetailContract$View) ActressDetailPresenter.access$100(this.this$0)).showAVIntro(pActress);
    }
}
