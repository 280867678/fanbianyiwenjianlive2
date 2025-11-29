package com.seven.movie.user.mvp.presenter;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import com.common.use.util.StringUtils;
import com.common.use.util.TimerHandler;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonsdk.core.EventBusHub.MAIN;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.core.RouterHub.LittleVideoComponent;
import com.seven.movie.commonsdk.core.RouterHub.SystemSettingComponent;
import com.seven.movie.commonsdk.core.RouterHub.UpdateComponent;
import com.seven.movie.commonservice.CacheManager;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.systemsetting.service.SystemSettingModelService;
import com.seven.movie.commonservice.update.service.UpdateService;
import com.seven.movie.commonservice.user.bean.PhoneCheckq;
import com.seven.movie.commonservice.user.bean.SendCodeq;
import com.seven.movie.commonservice.user.service.UserModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.user.mvp.contract.LoginRegisterContract$Model;
import com.seven.movie.user.mvp.contract.LoginRegisterContract$View;
import com.seven.movie.user.mvp.model.entity.rep.PhoneCheckp;
import com.seven.movie.user.mvp.model.entity.req.FastLoginq;
import com.seven.movie.user.mvp.model.entity.req.Loginq;
import com.seven.movie.user.mvp.model.entity.req.Registerq;
import com.seven.movie.user.mvp.ui.activity.LoginRegisterActivity;
import javax.inject.Inject;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

@ActivityScope
public class LoginRegisterPresenter extends HLWBasePresenter<LoginRegisterContract$Model, LoginRegisterContract$View> {
    public static final int CHINA_MOBILE_NUM = 11;
    private int activity = null;
    Runnable closeActivityRunable = new -$$Lambda$LoginRegisterPresenter$7yWTA-w5Hk5Xlk0Pd5TkwndHNzU(this);
    private Handler handler = new Handler();
    private boolean isUniversalPromotion;
    Runnable loginToRegisterRunable = new -$$Lambda$LoginRegisterPresenter$TvxpRthU5-cq-o7Pfc9NL34uW4M(this);
    private JumpDialog mJumpDialog;
    LVideoModelService mLVideoModelService = ((LVideoModelService) ARouterUtils.convertServiceForUri(LittleVideoComponent.LVIDEO_MODEL_SERVICE));
    SystemSettingModelService mSystemSettingModelService = ((SystemSettingModelService) ARouterUtils.convertServiceForUri(SystemSettingComponent.SYSTEM_SETTING_MODEL_SERVICE));
    private TimerHandler oneMinuteTimerHandler;
    private PhoneCheckp phoneCheckp;
    Runnable registerToLoginRunable = new -$$Lambda$LoginRegisterPresenter$m8wHV_VNURtiMELFB3-gi91s38o(this);
    Runnable registerToVerficationRunable = new -$$Lambda$LoginRegisterPresenter$9sQi1nVksb9ArHD6bVNA3knlJjc(this);
    private int type;
    UpdateService updateService = ((UpdateService) ARouterUtils.convertServiceForUri(UpdateComponent.UPDATE_SERVICE));
    UserModelService userModelService = ((UserModelService) ARouterUtils.convertServiceForUri(RouterHub.USER_MODEL_SERVICE));
    Runnable verficationToRegisterRunable = new -$$Lambda$LoginRegisterPresenter$rE1_yPMV7PPszU1OB2O7HDbaWiU(this);

    @Inject
    public LoginRegisterPresenter(LoginRegisterContract$Model loginRegisterContract$Model, LoginRegisterContract$View loginRegisterContract$View) {
        super(loginRegisterContract$Model, loginRegisterContract$View);
    }

    public static void startActivity(Context context, Bundle bundle) {
        Intent intent = new Intent(context, LoginRegisterActivity.class);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    public void init(Intent intent) {
        super.init(intent);
        intent = intent.getExtras();
        this.type = intent.getInt("type");
        this.activity = intent.getInt(ApiConstant.DATA);
        this.isUniversalPromotion = intent.getBoolean(ApiConstant.UNIVERSAL_PROMOTION);
        intent = this.mRepositoryManager;
        if (intent != null) {
            this.userModelService.initModelService(intent);
        }
        initData();
    }

    public void initData() {
        int i = this.type;
        if (i == 1) {
            destroyTimer();
            oneMinuteTimerHandler();
            ((LoginRegisterContract$View) this.mRootView).initLoginView();
            ((LoginRegisterContract$View) this.mRootView).showLoginView();
        } else if (i == 2) {
            ((LoginRegisterContract$View) this.mRootView).initRegisterView();
            ((LoginRegisterContract$View) this.mRootView).showRegisterView();
        } else if (i == 0) {
            destroyTimer();
            oneMinuteTimerHandler();
            ((LoginRegisterContract$View) this.mRootView).initVerficationView();
            ((LoginRegisterContract$View) this.mRootView).showVerficaitonView();
        } else if (i == 3) {
            ((LoginRegisterContract$View) this.mRootView).initRegisterView();
            ((LoginRegisterContract$View) this.mRootView).showRegisterView();
            ((LoginRegisterContract$View) this.mRootView).hideTitleRightText();
        }
    }

    public void setType(int i) {
        this.type = i;
    }

    public void isPhoneNum() {
        if (!((LoginRegisterContract$View) this.mRootView).getContryCode().equals("86") || ((LoginRegisterContract$View) this.mRootView).getMobileNum().length() == 11) {
            PhoneCheckq phoneCheckq = new PhoneCheckq();
            phoneCheckq.setAccount(((LoginRegisterContract$View) this.mRootView).getMobileNum());
            if (!TextUtils.isEmpty(((LoginRegisterContract$View) this.mRootView).getInvitationCode())) {
                phoneCheckq.setCode(((LoginRegisterContract$View) this.mRootView).getInvitationCode());
            }
            phoneCheckq.setCountry(((LoginRegisterContract$View) this.mRootView).getContryCode());
            ((LoginRegisterContract$Model) this.mModel).isPhoneNum(phoneCheckq).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new LoginRegisterPresenter$1(this, this.mApplication));
            return;
        }
        ((LoginRegisterContract$View) this.mRootView).showMessage("手机号码格式不对");
    }

    public void startTimer() {
        this.oneMinuteTimerHandler.startTime();
    }

    public void oneMinuteTimerHandler() {
        this.oneMinuteTimerHandler = new TimerHandler(60, 1000);
        this.oneMinuteTimerHandler.setExecTimerListener(new LoginRegisterPresenter$2(this));
    }

    public void checkBeforeSignUp(String str, String str2) {
        Registerq registerq = new Registerq();
        registerq.setAccount(((LoginRegisterContract$View) this.mRootView).getMobileNum());
        registerq.setCaptcha(str);
        registerq.setPassword(str2);
        registerq.setCountry(((LoginRegisterContract$View) this.mRootView).getVerficationCountryCode());
        str = this.phoneCheckp;
        if (str != null) {
            if (str.isInvitationSwitch() == null) {
                str = this.phoneCheckp;
                str = (str != null && TextUtils.isEmpty(str.getExInvitationCode()) == null && StringUtils.emptyString(SessionManager.getDefault().getSessionUser().getInvitationCode()).equals(this.phoneCheckp.getExInvitationCode()) == null) ? this.phoneCheckp.getExInvitationCode() : "";
                registerq.setCode(str);
            } else {
                registerq.setCode(((LoginRegisterContract$View) this.mRootView).getAppInvitationCode());
            }
        }
        registerPhone(registerq);
    }

    public void registerPhone(Registerq registerq) {
        ((LoginRegisterContract$View) this.mRootView).showLoadingView();
        ((LoginRegisterContract$Model) this.mModel).registerPhone(registerq).compose(composeHasLoading(this.mApplication, this.mRootView, false)).subscribe(new LoginRegisterPresenter$3(this, this.mApplication));
    }

    public void reEnterApp() {
        CacheManager.INSTANCE.cleanUserCache();
        EventBus.getDefault().post(Integer.valueOf(getLoginType()), MAIN.RELOAD_PAGE_DATA);
        this.mLVideoModelService.clearSVideoData();
        new Handler().postDelayed(new LoginRegisterPresenter$4(this), 1000);
    }

    public int getLoginType() {
        int i = this.type;
        if (i == 0) {
            return 3;
        }
        return i == 1 ? 1 : 1;
    }

    public void login(String str, String str2, String str3) {
        Loginq loginq = new Loginq();
        loginq.setAccount(str);
        loginq.setCountry(str3);
        loginq.setPassword(str2);
        if (loginq.getAccount() == null) {
            ((LoginRegisterContract$View) this.mRootView).showMessage("手机号码不能为空");
        } else if (loginq.getPassword() == null) {
            ((LoginRegisterContract$View) this.mRootView).showMessage("密码不能为空");
        } else if (loginq.getPassword().length() < 6) {
            ((LoginRegisterContract$View) this.mRootView).showMessage("密码不能小于6位数");
        } else {
            ((LoginRegisterContract$View) this.mRootView).showLoadingView();
            ((LoginRegisterContract$Model) this.mModel).login(loginq).compose(composeHasLoading(this.mApplication, this.mRootView, false)).subscribe(new LoginRegisterPresenter$5(this, this.mApplication));
        }
    }

    public void fastLogin(String str, String str2, String str3) {
        FastLoginq fastLoginq = new FastLoginq();
        fastLoginq.setPhone(str);
        fastLoginq.setCountry(str3);
        fastLoginq.setCaptcha(str2);
        if (fastLoginq.getPhone() == null) {
            ((LoginRegisterContract$View) this.mRootView).showMessage("手机号码不能为空");
        } else if (fastLoginq.getCaptcha() == null) {
            ((LoginRegisterContract$View) this.mRootView).showMessage("验证码不能为空");
        } else if (fastLoginq.getCaptcha().length() < 4) {
            ((LoginRegisterContract$View) this.mRootView).showMessage("验证码位数不对");
        } else {
            ((LoginRegisterContract$View) this.mRootView).showLoadingView();
            ((LoginRegisterContract$Model) this.mModel).faseLogin(fastLoginq).compose(composeHasLoading(this.mApplication, this.mRootView, false)).subscribe(new LoginRegisterPresenter$6(this, this.mApplication));
        }
    }

    public void isRegisterMobileNum() {
        if (!((LoginRegisterContract$View) this.mRootView).getLoginCountryCode().equals("86") || ((LoginRegisterContract$View) this.mRootView).getLoginMobileNum().length() == 11) {
            PhoneCheckq phoneCheckq = new PhoneCheckq();
            phoneCheckq.setAccount(((LoginRegisterContract$View) this.mRootView).getLoginMobileNum());
            phoneCheckq.setCountry(((LoginRegisterContract$View) this.mRootView).getLoginCountryCode());
            ((LoginRegisterContract$Model) this.mModel).isPhoneNum(phoneCheckq).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new LoginRegisterPresenter$7(this, this.mApplication));
            return;
        }
        ((LoginRegisterContract$View) this.mRootView).showMessage("手机号码格式不对");
    }

    public void sendCode() {
        SendCodeq sendCodeq = new SendCodeq();
        int i = this.type;
        if (i == 0) {
            sendCodeq.setAccount(((LoginRegisterContract$View) this.mRootView).getMobileNum());
            sendCodeq.setCountry(((LoginRegisterContract$View) this.mRootView).getContryCode());
            sendCodeq.setType(0);
        } else if (i == 1) {
            if (TextUtils.isEmpty(((LoginRegisterContract$View) this.mRootView).getLoginMobileNum())) {
                ((LoginRegisterContract$View) this.mRootView).showMessage("手机号码不能为空");
                return;
            }
            sendCodeq.setAccount(((LoginRegisterContract$View) this.mRootView).getLoginMobileNum());
            sendCodeq.setCountry(((LoginRegisterContract$View) this.mRootView).getLoginCountryCode());
            sendCodeq.setType(1);
        }
        ((LoginRegisterContract$Model) this.mModel).getSendCode(sendCodeq).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new LoginRegisterPresenter$8(this, this.mApplication));
    }

    public void jumpLoginToRegister() {
        this.mJumpDialog = new JumpDialog(((LoginRegisterContract$View) this.mRootView).getHActivity());
        this.mJumpDialog.show();
        this.mJumpDialog.setStatus(1);
        this.mJumpDialog.setOnlyContent("此手机号未注册");
        this.mJumpDialog.setOneBtnText("去注册");
        this.mJumpDialog.onOneCliclistener(new -$$Lambda$LoginRegisterPresenter$57SEMn1nPaoMyVaXVUt3Cz2IdTA(this));
    }

    public /* synthetic */ void lambda$jumpLoginToRegister$0$LoginRegisterPresenter(View view) {
        this.mJumpDialog.dismiss();
        lunchLoginToRegister();
    }

    public void destroyTimer() {
        TimerHandler timerHandler = this.oneMinuteTimerHandler;
        if (timerHandler != null) {
            timerHandler.cancelTime();
            this.oneMinuteTimerHandler = null;
        }
    }

    public void onDestroy() {
        super.onDestroy();
        destroyTimer();
        Handler handler = this.handler;
        if (handler != null) {
            Runnable runnable = this.loginToRegisterRunable;
            if (runnable != null) {
                handler.removeCallbacks(runnable);
            }
            Runnable runnable2 = this.registerToLoginRunable;
            if (runnable2 != null) {
                this.handler.removeCallbacks(runnable2);
            }
            runnable2 = this.registerToVerficationRunable;
            if (runnable2 != null) {
                this.handler.removeCallbacks(runnable2);
            }
            runnable2 = this.verficationToRegisterRunable;
            if (runnable2 != null) {
                this.handler.removeCallbacks(runnable2);
            }
            runnable2 = this.closeActivityRunable;
            if (runnable2 != null) {
                this.handler.removeCallbacks(runnable2);
            }
        }
    }

    public int getType() {
        return this.type;
    }

    @Subscriber(tag = "close_login")
    public void closeActivity(boolean z) {
        this.handler.postDelayed(this.closeActivityRunable, 50);
    }

    @Subscriber(tag = "country_num")
    public void getCountryNum(String str) {
        str = str.split(",");
        int i = this.type;
        if (i == 1) {
            ((LoginRegisterContract$View) this.mRootView).setLoginCountry(str[1].toLowerCase());
            ((LoginRegisterContract$View) this.mRootView).setLoginCountryCode(str[0]);
        } else if (i == 2) {
            ((LoginRegisterContract$View) this.mRootView).setRegisterCountry(str[1].toLowerCase());
            ((LoginRegisterContract$View) this.mRootView).setRegisterCountryCode(str[0]);
        } else if (i == 3) {
            ((LoginRegisterContract$View) this.mRootView).setRegisterCountry(str[1].toLowerCase());
            ((LoginRegisterContract$View) this.mRootView).setRegisterCountryCode(str[0]);
        }
    }

    public /* synthetic */ void lambda$new$1$LoginRegisterPresenter() {
        setType(2);
        initData();
        ((LoginRegisterContract$View) this.mRootView).initNoticePop();
    }

    public /* synthetic */ void lambda$new$2$LoginRegisterPresenter() {
        setType(1);
        initData();
    }

    public /* synthetic */ void lambda$new$3$LoginRegisterPresenter() {
        setType(0);
        initData();
    }

    public /* synthetic */ void lambda$new$4$LoginRegisterPresenter() {
        setType(2);
        initData();
    }

    public /* synthetic */ void lambda$new$5$LoginRegisterPresenter() {
        ((LoginRegisterContract$View) this.mRootView).killMyself();
    }

    public void lunchLoginToRegister() {
        ((LoginRegisterContract$View) this.mRootView).lunchLoginToRegister();
        this.handler.postDelayed(this.loginToRegisterRunable, 450);
    }

    public void lunchRegisterToLogin() {
        ((LoginRegisterContract$View) this.mRootView).lunchRegisterToLogin();
        this.handler.postDelayed(this.registerToLoginRunable, 450);
    }

    public void lunchRegisterToVerfication() {
        ((LoginRegisterContract$View) this.mRootView).lunchRegisterToVerfication();
        this.handler.postDelayed(this.registerToVerficationRunable, 450);
    }

    public void lunchVerficationToRegister() {
        ((LoginRegisterContract$View) this.mRootView).lunchVerficationToRegister();
        this.handler.postDelayed(this.verficationToRegisterRunable, 450);
    }

    public boolean setKeyDownBack() {
        if (this.type != 0) {
            return false;
        }
        lunchVerficationToRegister();
        return true;
    }

    public boolean isRegister() {
        return this.type == 2;
    }
}
