package com.seven.movie.pay.mvp.presenter;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.common.use.util.TimerHandler;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.pay.C5080R;
import com.seven.movie.pay.mvp.contract.ModifyPayPasswordContract;
import com.seven.movie.pay.mvp.model.entity.req.SendCodeq;
import com.seven.movie.pay.mvp.p097ui.activity.ModifyPayPasswordActivity;
import javax.inject.Inject;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

@ActivityScope
/* loaded from: classes.dex */
public class ModifyPayPasswordPresenter extends HLWBasePresenter<ModifyPayPasswordContract.Model, ModifyPayPasswordContract.View> {
    private boolean isFirst = false;
    private TimerHandler oneMinuteTimerHandler;

    @Inject
    public ModifyPayPasswordPresenter(ModifyPayPasswordContract.Model model, ModifyPayPasswordContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Intent intent) {
        super.init(intent);
        Bundle extras = intent.getExtras();
        if (extras != null) {
            this.isFirst = extras.getBoolean("type");
            if (this.isFirst) {
                ((ModifyPayPasswordContract.View) this.mRootView).setTitle("设置交易密码");
            }
        }
        initTimer();
    }

    public static void startActivity(Context context, Bundle bundle) {
        Intent intent = new Intent(context, ModifyPayPasswordActivity.class);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    public static void startActivity(Context context) {
        context.startActivity(new Intent(context, ModifyPayPasswordActivity.class));
    }

    public void sendCode(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            ((ModifyPayPasswordContract.View) this.mRootView).showMessage("手机号码不能为空");
            return;
        }
        SendCodeq sendCodeq = new SendCodeq();
        sendCodeq.setAccount(str);
        sendCodeq.setCountry(str2);
        sendCodeq.setType(7);
        ((ModifyPayPasswordContract.Model) this.mModel).getSendCode(sendCodeq).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber(this.mApplication) { // from class: com.seven.movie.pay.mvp.presenter.ModifyPayPasswordPresenter.1
            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onSuccessHandler(Object obj) throws Exception {
                ModifyPayPasswordPresenter.this.oneMinuteTimerHandler.startTime();
                ((ModifyPayPasswordContract.View) ((BasePresenter) ModifyPayPasswordPresenter.this).mRootView).showMessage(((HLWBasePresenter) ModifyPayPasswordPresenter.this).mApplication.getString(C5080R.string.sended_code));
            }
        });
    }

    public void checkSmsCaptcha(String str, String str2, String str3) {
        SendCodeq sendCodeq = new SendCodeq();
        sendCodeq.setAccount(str);
        sendCodeq.setCountry(str2);
        sendCodeq.setCaptcha(str3);
        sendCodeq.setType(7);
        ((ModifyPayPasswordContract.Model) this.mModel).checkSmsCaptcha(sendCodeq).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber(this.mApplication) { // from class: com.seven.movie.pay.mvp.presenter.ModifyPayPasswordPresenter.2
            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onSuccessHandler(Object obj) throws Exception {
                ((ModifyPayPasswordContract.View) ((BasePresenter) ModifyPayPasswordPresenter.this).mRootView).setSuccess();
            }
        });
    }

    @Subscriber(tag = EventBusHub.CLOSE_PASSWORD)
    public void closeActivity(boolean z) {
        EventBus.getDefault().post(true, "close_modify_password");
        ((ModifyPayPasswordContract.View) this.mRootView).killMyself();
    }

    public void setTitle() {
        if (!SessionManager.getDefault().getSessionUser().isWithdrawPwd()) {
            ((ModifyPayPasswordContract.View) this.mRootView).setTitleText(C5080R.string.set_pay_password);
        } else {
            ((ModifyPayPasswordContract.View) this.mRootView).setTitleText(C5080R.string.modify_pay_password);
        }
    }

    public void initTimer() {
        oneMinuteTimerHandler();
    }

    public void oneMinuteTimerHandler() {
        this.oneMinuteTimerHandler = new TimerHandler(60, 1000L);
        this.oneMinuteTimerHandler.setExecTimerListener(new TimerHandler.ExecTimerListener() { // from class: com.seven.movie.pay.mvp.presenter.ModifyPayPasswordPresenter.3
            @Override // com.common.use.util.TimerHandler.ExecTimerListener
            public void execInterval(int i) {
                if (!((ModifyPayPasswordContract.View) ((BasePresenter) ModifyPayPasswordPresenter.this).mRootView).isUserVerficationViewNull()) {
                    ((ModifyPayPasswordContract.View) ((BasePresenter) ModifyPayPasswordPresenter.this).mRootView).setUserVerificationText((60 - i) + "秒");
                    ((ModifyPayPasswordContract.View) ((BasePresenter) ModifyPayPasswordPresenter.this).mRootView).setUserVerificationBackground(C5080R.C5084drawable.btn_verification_nomal);
                    ((ModifyPayPasswordContract.View) ((BasePresenter) ModifyPayPasswordPresenter.this).mRootView).setUserVerificationEnable(false);
                }
            }

            @Override // com.common.use.util.TimerHandler.ExecTimerListener
            public void autoFinish() {
                if (!((ModifyPayPasswordContract.View) ((BasePresenter) ModifyPayPasswordPresenter.this).mRootView).isUserVerficationViewNull()) {
                    ((ModifyPayPasswordContract.View) ((BasePresenter) ModifyPayPasswordPresenter.this).mRootView).setUserVerificationText("重新发送");
                    ((ModifyPayPasswordContract.View) ((BasePresenter) ModifyPayPasswordPresenter.this).mRootView).setUserVerificationBackground(C5080R.C5084drawable.btn_white_nomal);
                    ((ModifyPayPasswordContract.View) ((BasePresenter) ModifyPayPasswordPresenter.this).mRootView).setUserVerificationEnable(true);
                }
            }
        });
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void onDestroy() {
        super.onDestroy();
        TimerHandler timerHandler = this.oneMinuteTimerHandler;
        if (timerHandler != null) {
            timerHandler.cancelTime();
        }
    }
}
