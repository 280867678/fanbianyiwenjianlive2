package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;
import com.common.use.util.StringUtils;
import com.common.use.util.TimerHandler;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.ActivityScope;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.user.bean.SendCodeq;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.mvp.contract.ForgetPasswordContract;
import com.seven.movie.user.mvp.model.entity.req.PasswordForgetq;
import com.seven.movie.user.mvp.p113ui.activity.ForgetPasswordActivity;
import com.seven.movie.user.mvp.presenter.ForgetPasswordPresenter;
import javax.inject.Inject;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;
import org.simple.eventbus.Subscriber;

@ActivityScope
/* loaded from: classes.dex */
public class ForgetPasswordPresenter extends HLWBasePresenter<ForgetPasswordContract.Model, ForgetPasswordContract.View> {
    public static final String TYPE = "type";
    @Inject
    AppManager mAppManager;
    @Inject
    Application mApplication;
    @Inject
    RxErrorHandler mErrorHandler;
    @Inject
    ImageLoader mImageLoader;
    private JumpDialog mJumpDialog;
    private TimerHandler oneMinuteTimerHandler;
    private int type;
    private String mMobileNum = "";
    private String contryCode = "86";
    private Handler handler = new Handler();
    Runnable closeActivityRunable = new Runnable() { // from class: com.seven.movie.user.mvp.presenter.-$$Lambda$ForgetPasswordPresenter$UNV6gxgIhp9ibmFSGUZ0KUPR-is
        @Override // java.lang.Runnable
        public final void run() {
            ForgetPasswordPresenter.this.lambda$new$0$ForgetPasswordPresenter();
        }
    };

    @Inject
    public ForgetPasswordPresenter(ForgetPasswordContract.Model model, ForgetPasswordContract.View view) {
        super(model, view);
    }

    public static void startActivity(Context context) {
        context.startActivity(new Intent(context, ForgetPasswordActivity.class));
    }

    public static void startActivity(Context context, Bundle bundle) {
        Intent intent = new Intent(context, ForgetPasswordActivity.class);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Intent intent) {
        super.init(intent);
        Bundle extras = intent.getExtras();
        this.mMobileNum = extras.getString(ApiConstant.MOBILE_NUM);
        this.contryCode = extras.getString(ApiConstant.CONTRY_CODE);
        this.type = extras.getInt("type");
        ((ForgetPasswordContract.View) this.mRootView).setMobileCountryNum(this.mMobileNum, this.contryCode);
        initTimer();
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void onDestroy() {
        Runnable runnable;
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
        if (handler != null && (runnable = this.closeActivityRunable) != null) {
            handler.removeCallbacks(runnable);
        }
    }

    public void passwordForget(String str, String str2) {
        PasswordForgetq passwordForgetq = new PasswordForgetq();
        passwordForgetq.setAccount(this.mMobileNum);
        passwordForgetq.setCountry(this.contryCode);
        passwordForgetq.setCaptcha(str);
        passwordForgetq.setPassword(str2);
        if (passwordForgetq.getPassword().length() < 6) {
            ((ForgetPasswordContract.View) this.mRootView).showMessage("密码格式不正确");
        } else if (passwordForgetq.getCaptcha() == null || passwordForgetq.getCaptcha().length() == 4) {
            ((ForgetPasswordContract.Model) this.mModel).passwordForget(passwordForgetq).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new C58971(this.mApplication));
        } else {
            ((ForgetPasswordContract.View) this.mRootView).showMessage("验证码格式不对");
        }
    }

    /* renamed from: com.seven.movie.user.mvp.presenter.ForgetPasswordPresenter$1 */
    /* loaded from: classes6.dex */
    class C58971 extends ResultHandleSubscriber {
        C58971(Context context) {
            super(context);
        }

        @Override // com.seven.movie.common.net.ResultHandleSubscriber
        public void onSuccessHandler(Object obj) {
            ((ForgetPasswordContract.View) ((BasePresenter) ForgetPasswordPresenter.this).mRootView).showMessage(ArmsUtils.getString(ForgetPasswordPresenter.this.mApplication, C5753R.string.modify_password_success));
            if (ForgetPasswordPresenter.this.type == 2) {
                ((ForgetPasswordContract.View) ((BasePresenter) ForgetPasswordPresenter.this).mRootView).modifySuccess();
            }
            ((ForgetPasswordContract.View) ((BasePresenter) ForgetPasswordPresenter.this).mRootView).killMyself();
        }

        @Override // com.seven.movie.common.net.ResultHandleSubscriber
        public void onErrorHandlerCode(String str) {
            if (str.equals(ApiConstant.CODE.NO_REGISTER)) {
                ForgetPasswordPresenter forgetPasswordPresenter = ForgetPasswordPresenter.this;
                forgetPasswordPresenter.mJumpDialog = new JumpDialog(((ForgetPasswordContract.View) ((BasePresenter) forgetPasswordPresenter).mRootView).getHActivity());
                ForgetPasswordPresenter.this.mJumpDialog.show();
                ForgetPasswordPresenter.this.mJumpDialog.setStatus(1);
                ForgetPasswordPresenter.this.mJumpDialog.setOnlyContent("此手机号未注册");
                ForgetPasswordPresenter.this.mJumpDialog.setOneBtnText("去注册");
                ForgetPasswordPresenter.this.mJumpDialog.onOneCliclistener(new View.OnClickListener() { // from class: com.seven.movie.user.mvp.presenter.-$$Lambda$ForgetPasswordPresenter$1$x8L0i_a6lHEa6xPeKc-oCH2S_rg
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ForgetPasswordPresenter.C58971.this.lambda$onErrorHandlerCode$0$ForgetPasswordPresenter$1(view);
                    }
                });
                return;
            }
            ForgetPasswordPresenter.this.errorMsg(this.mBaseResponse, str);
        }

        public /* synthetic */ void lambda$onErrorHandlerCode$0$ForgetPasswordPresenter$1(View view) {
            ForgetPasswordPresenter.this.mJumpDialog.dismiss();
            StartActivityUtils.register();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.seven.movie.user.mvp.presenter.ForgetPasswordPresenter$2 */
    /* loaded from: classes6.dex */
    public class C58982 extends ResultHandleSubscriber {
        C58982(Context context) {
            super(context);
        }

        @Override // com.seven.movie.common.net.ResultHandleSubscriber
        public void onSuccessHandler(Object obj) {
            ForgetPasswordPresenter.this.oneMinuteTimerHandler.startTime();
            ((ForgetPasswordContract.View) ((BasePresenter) ForgetPasswordPresenter.this).mRootView).showMessage(ArmsUtils.getString(ForgetPasswordPresenter.this.mApplication, C5753R.string.sended_code));
        }

        @Override // com.seven.movie.common.net.ResultHandleSubscriber
        public void onErrorHandlerCode(String str) {
            if (str.equals(ApiConstant.CODE.NO_REGISTER)) {
                ForgetPasswordPresenter forgetPasswordPresenter = ForgetPasswordPresenter.this;
                forgetPasswordPresenter.mJumpDialog = new JumpDialog(((ForgetPasswordContract.View) ((BasePresenter) forgetPasswordPresenter).mRootView).getHActivity());
                ForgetPasswordPresenter.this.mJumpDialog.show();
                ForgetPasswordPresenter.this.mJumpDialog.setStatus(1);
                ForgetPasswordPresenter.this.mJumpDialog.setOnlyContent("此手机号未注册");
                ForgetPasswordPresenter.this.mJumpDialog.setOneBtnText("去注册");
                ForgetPasswordPresenter.this.mJumpDialog.onOneCliclistener(new View.OnClickListener() { // from class: com.seven.movie.user.mvp.presenter.-$$Lambda$ForgetPasswordPresenter$2$EBcxkJhosZ6UR8HZDSiXH4W76J8
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ForgetPasswordPresenter.C58982.this.lambda$onErrorHandlerCode$0$ForgetPasswordPresenter$2(view);
                    }
                });
                return;
            }
            ForgetPasswordPresenter.this.errorMsg(this.mBaseResponse, str);
        }

        public /* synthetic */ void lambda$onErrorHandlerCode$0$ForgetPasswordPresenter$2(View view) {
            ForgetPasswordPresenter.this.mJumpDialog.dismiss();
            StartActivityUtils.register();
        }
    }

    public void sendCode(SendCodeq sendCodeq) {
        ((ForgetPasswordContract.Model) this.mModel).getSendCode(sendCodeq).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new C58982(this.mApplication));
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
        this.oneMinuteTimerHandler = new TimerHandler(60, 1000L);
        this.oneMinuteTimerHandler.setExecTimerListener(new TimerHandler.ExecTimerListener() { // from class: com.seven.movie.user.mvp.presenter.ForgetPasswordPresenter.3
            @Override // com.common.use.util.TimerHandler.ExecTimerListener
            public void execInterval(int i) {
                if (((BasePresenter) ForgetPasswordPresenter.this).mRootView != null && !((ForgetPasswordContract.View) ((BasePresenter) ForgetPasswordPresenter.this).mRootView).isUserVerficationViewNull()) {
                    ((ForgetPasswordContract.View) ((BasePresenter) ForgetPasswordPresenter.this).mRootView).setUserVerificationText((60 - i) + "秒");
                    ((ForgetPasswordContract.View) ((BasePresenter) ForgetPasswordPresenter.this).mRootView).setUserVerificationBackground(C5753R.C5757drawable.btn_verification_nomal);
                    ((ForgetPasswordContract.View) ((BasePresenter) ForgetPasswordPresenter.this).mRootView).setUserVerificationEnable(false);
                }
            }

            @Override // com.common.use.util.TimerHandler.ExecTimerListener
            public void autoFinish() {
                if (!((ForgetPasswordContract.View) ((BasePresenter) ForgetPasswordPresenter.this).mRootView).isUserVerficationViewNull()) {
                    ((ForgetPasswordContract.View) ((BasePresenter) ForgetPasswordPresenter.this).mRootView).setUserVerificationText("重新发送");
                    ((ForgetPasswordContract.View) ((BasePresenter) ForgetPasswordPresenter.this).mRootView).setUserVerificationBackground(C5753R.C5757drawable.btn_white_nomal);
                    ((ForgetPasswordContract.View) ((BasePresenter) ForgetPasswordPresenter.this).mRootView).setUserVerificationEnable(true);
                }
            }
        });
    }

    public void errorMsg(BaseRep baseRep, String str) {
        String str2;
        if (baseRep == null || TextUtils.isEmpty(baseRep.getDescription())) {
            str2 = str.contains(ResultHandleSubscriber.ERROR_CODE_BAD_NET) ? "网络连接错误" : str;
        } else {
            str2 = baseRep.getDescription() + " 错误码：" + str;
        }
        if (StringUtils.emptyString(str).contains("1301") || StringUtils.emptyString(str).contains("1302") || StringUtils.emptyString(str).contains("1302") || StringUtils.emptyString(str).contains("1303")) {
            str2 = "用户信息错误，请删除旧版本后重启app";
        }
        Toast.makeText(((ForgetPasswordContract.View) this.mRootView).getHActivity(), str2, 0).show();
    }

    @Subscriber(tag = EventBusHub.CLOSE_LOGIN)
    public void closeActivity(boolean z) {
        this.handler.postDelayed(this.closeActivityRunable, 50L);
    }

    public /* synthetic */ void lambda$new$0$ForgetPasswordPresenter() {
        ((ForgetPasswordContract.View) this.mRootView).killMyself();
    }
}
