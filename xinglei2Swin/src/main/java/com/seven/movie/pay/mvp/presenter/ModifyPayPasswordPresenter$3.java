package com.seven.movie.pay.mvp.presenter;

import com.common.use.util.TimerHandler.ExecTimerListener;
import com.seven.movie.pay.R;
import com.seven.movie.pay.mvp.contract.ModifyPayPasswordContract.View;

class ModifyPayPasswordPresenter$3 implements ExecTimerListener {
    final /* synthetic */ ModifyPayPasswordPresenter this$0;

    ModifyPayPasswordPresenter$3(ModifyPayPasswordPresenter modifyPayPasswordPresenter) {
        this.this$0 = modifyPayPasswordPresenter;
    }

    public void execInterval(int i) {
        if (!((View) ModifyPayPasswordPresenter.access$400(this.this$0)).isUserVerficationViewNull()) {
            View view = (View) ModifyPayPasswordPresenter.access$500(this.this$0);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(60 - i);
            stringBuilder.append("秒");
            view.setUserVerificationText(stringBuilder.toString());
            ((View) ModifyPayPasswordPresenter.access$600(this.this$0)).setUserVerificationBackground(R.drawable.btn_verification_nomal);
            ((View) ModifyPayPasswordPresenter.access$700(this.this$0)).setUserVerificationEnable(false);
        }
    }

    public void autoFinish() {
        if (!((View) ModifyPayPasswordPresenter.access$800(this.this$0)).isUserVerficationViewNull()) {
            ((View) ModifyPayPasswordPresenter.access$900(this.this$0)).setUserVerificationText("重新发送");
            ((View) ModifyPayPasswordPresenter.access$1000(this.this$0)).setUserVerificationBackground(R.drawable.btn_white_nomal);
            ((View) ModifyPayPasswordPresenter.access$1100(this.this$0)).setUserVerificationEnable(true);
        }
    }
}
