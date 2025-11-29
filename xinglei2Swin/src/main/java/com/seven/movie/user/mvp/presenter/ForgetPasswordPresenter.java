package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import com.common.use.util.TimerHandler;
import com.jess.arms.di.scope.ActivityScope;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.user.bean.SendCodeq;
import com.seven.movie.user.mvp.contract.ForgetPasswordContract$Model;
import com.seven.movie.user.mvp.contract.ForgetPasswordContract$View;
import com.seven.movie.user.mvp.model.entity.req.PasswordForgetq;
import com.seven.movie.user.mvp.ui.activity.ForgetPasswordActivity;
import javax.inject.Inject;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;
import org.simple.eventbus.Subscriber;

@ActivityScope
public class ForgetPasswordPresenter extends HLWBasePresenter<ForgetPasswordContract$Model, ForgetPasswordContract$View> {
    public static final String TYPE = "type";
    Runnable closeActivityRunable = new -$$Lambda$ForgetPasswordPresenter$UNV6gxgIhp9ibmFSGUZ0KUPR-is(this);
    private String contryCode = "86";
    private Handler handler = new Handler();
    @Inject
    AppManager mAppManager;
    @Inject
    Application mApplication;
    @Inject
    RxErrorHandler mErrorHandler;
    @Inject
    ImageLoader mImageLoader;
    private JumpDialog mJumpDialog;
    private String mMobileNum = "";
    private TimerHandler oneMinuteTimerHandler;
    private int type;

    @Inject
    public ForgetPasswordPresenter(ForgetPasswordContract$Model forgetPasswordContract$Model, ForgetPasswordContract$View forgetPasswordContract$View) {
        super(forgetPasswordContract$Model, forgetPasswordContract$View);
    }

    public static void startActivity(Context context) {
        context.startActivity(new Intent(context, ForgetPasswordActivity.class));
    }

    public static void startActivity(Context context, Bundle bundle) {
        Intent intent = new Intent(context, ForgetPasswordActivity.class);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    public void init(Intent intent) {
        super.init(intent);
        intent = intent.getExtras();
        this.mMobileNum = intent.getString(ApiConstant.MOBILE_NUM);
        this.contryCode = intent.getString(ApiConstant.CONTRY_CODE);
        this.type = intent.getInt("type");
        ((ForgetPasswordContract$View) this.mRootView).setMobileCountryNum(this.mMobileNum, this.contryCode);
        initTimer();
    }

    public void onDestroy() {
        super.onDestroy();
        this.mErrorHandler = null;
        this.mAppManager = null;
        this.mImageLoader = null;
        this.mApplication = null;
        TimerHandler timerHandler = this.oneMinuteTimerHandler;
        if (timerHandler != null) {
            timerHandler.cancelTime();
        }
        Handler handler = this.handler;
        if (handler != null) {
            Runnable runnable = this.closeActivityRunable;
            if (runnable != null) {
                handler.removeCallbacks(runnable);
            }
        }
    }

    public void passwordForget(String str, String str2) {
        PasswordForgetq passwordForgetq = new PasswordForgetq();
        passwordForgetq.setAccount(this.mMobileNum);
        passwordForgetq.setCountry(this.contryCode);
        passwordForgetq.setCaptcha(str);
        passwordForgetq.setPassword(str2);
        if (passwordForgetq.getPassword().length() < 6) {
            ((ForgetPasswordContract$View) this.mRootView).showMessage("密码格式不正确");
        } else if (passwordForgetq.getCaptcha() == null || passwordForgetq.getCaptcha().length() == 4) {
            ((ForgetPasswordContract$Model) this.mModel).passwordForget(passwordForgetq).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ForgetPasswordPresenter$1(this, this.mApplication));
        } else {
            ((ForgetPasswordContract$View) this.mRootView).showMessage("验证码格式不对");
        }
    }

    public void sendCode(SendCodeq sendCodeq) {
        ((ForgetPasswordContract$Model) this.mModel).getSendCode(sendCodeq).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ForgetPasswordPresenter$2(this, this.mApplication));
    }

    public void initRequest() {
        SendCodeq sendCodeq = new SendCodeq();
        sendCodeq.setAccount(this.mMobileNum);
        sendCodeq.setCountry(this.contryCode);
        sendCodeq.setType(this.type);
        sendCode(sendCodeq);
    }

    public void initTimer() {
        oneMinuteTimerHandler();
    }

    public void oneMinuteTimerHandler() {
        this.oneMinuteTimerHandler = new TimerHandler(60, 1000);
        this.oneMinuteTimerHandler.setExecTimerListener(new ForgetPasswordPresenter$3(this));
    }

    @Subscriber(tag = "close_login")
    public void closeActivity(boolean z) {
        this.handler.postDelayed(this.closeActivityRunable, 50);
    }

    public /* synthetic */ void lambda$new$0$ForgetPasswordPresenter() {
        ((ForgetPasswordContract$View) this.mRootView).killMyself();
    }
}
