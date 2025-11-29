package com.seven.movie.pay.mvp.presenter;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.common.use.util.TimerHandler;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.pay.R;
import com.seven.movie.pay.mvp.contract.ModifyPayPasswordContract.Model;
import com.seven.movie.pay.mvp.contract.ModifyPayPasswordContract.View;
import com.seven.movie.pay.mvp.model.entity.req.SendCodeq;
import com.seven.movie.pay.mvp.ui.activity.ModifyPayPasswordActivity;
import javax.inject.Inject;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

@ActivityScope
public class ModifyPayPasswordPresenter extends HLWBasePresenter<Model, View> {
    private boolean isFirst = null;
    private TimerHandler oneMinuteTimerHandler;

    @Inject
    public ModifyPayPasswordPresenter(Model model, View view) {
        super(model, view);
    }

    public void init(Intent intent) {
        super.init(intent);
        intent = intent.getExtras();
        if (intent != null) {
            this.isFirst = intent.getBoolean("type");
            if (this.isFirst != null) {
                ((View) this.mRootView).setTitle("设置交易密码");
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
            ((View) this.mRootView).showMessage("手机号码不能为空");
            return;
        }
        SendCodeq sendCodeq = new SendCodeq();
        sendCodeq.setAccount(str);
        sendCodeq.setCountry(str2);
        sendCodeq.setType(7);
        ((Model) this.mModel).getSendCode(sendCodeq).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ModifyPayPasswordPresenter$1(this, this.mApplication));
    }

    public void checkSmsCaptcha(String str, String str2, String str3) {
        SendCodeq sendCodeq = new SendCodeq();
        sendCodeq.setAccount(str);
        sendCodeq.setCountry(str2);
        sendCodeq.setCaptcha(str3);
        sendCodeq.setType(7);
        ((Model) this.mModel).checkSmsCaptcha(sendCodeq).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ModifyPayPasswordPresenter$2(this, this.mApplication));
    }

    @Subscriber(tag = "close_password")
    public void closeActivity(boolean z) {
        EventBus.getDefault().post(Boolean.valueOf(true), "close_modify_password");
        ((View) this.mRootView).killMyself();
    }

    public void setTitle() {
        if (SessionManager.getDefault().getSessionUser().isWithdrawPwd()) {
            ((View) this.mRootView).setTitleText(R.string.modify_pay_password);
        } else {
            ((View) this.mRootView).setTitleText(R.string.set_pay_password);
        }
    }

    public void initTimer() {
        oneMinuteTimerHandler();
    }

    public void oneMinuteTimerHandler() {
        this.oneMinuteTimerHandler = new TimerHandler(60, 1000);
        this.oneMinuteTimerHandler.setExecTimerListener(new ModifyPayPasswordPresenter$3(this));
    }

    public void onDestroy() {
        super.onDestroy();
        TimerHandler timerHandler = this.oneMinuteTimerHandler;
        if (timerHandler != null) {
            timerHandler.cancelTime();
        }
    }
}
