package com.seven.movie.user.mvp.presenter;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;
import com.common.use.util.StringUtils;
import com.common.use.util.TimerHandler;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonres.entity.Loginp;
import com.seven.movie.commonres.utils.CommonUtils;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.CacheManager;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.cache.entity.SessionToken;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.net.transfer.ServiceTransfer;
import com.seven.movie.commonservice.operation.RecordConstant;
import com.seven.movie.commonservice.operation.RecordOperation;
import com.seven.movie.commonservice.operation.aspect.OperationAspect;
import com.seven.movie.commonservice.p069ad.service.NoticeBizService;
import com.seven.movie.commonservice.systemsetting.service.SystemSettingModelService;
import com.seven.movie.commonservice.update.service.UpdateService;
import com.seven.movie.commonservice.user.bean.PhoneCheckq;
import com.seven.movie.commonservice.user.bean.SendCodeq;
import com.seven.movie.commonservice.user.service.UserModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.mvp.contract.LoginRegisterContract;
import com.seven.movie.user.mvp.model.entity.rep.PhoneCheckp;
import com.seven.movie.user.mvp.model.entity.req.FastLoginq;
import com.seven.movie.user.mvp.model.entity.req.Loginq;
import com.seven.movie.user.mvp.model.entity.req.Registerq;
import com.seven.movie.user.mvp.p113ui.activity.LoginRegisterActivity;
import com.tencent.smtt.sdk.TbsListener;
import java.lang.annotation.Annotation;
import java.util.List;
import javax.inject.Inject;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.runtime.internal.AroundClosure;
import org.aspectj.runtime.reflect.Factory;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

@ActivityScope
/* loaded from: classes.dex */
public class LoginRegisterPresenter extends HLWBasePresenter<LoginRegisterContract.Model, LoginRegisterContract.View> {
    public static final int CHINA_MOBILE_NUM = 11;
    private boolean isUniversalPromotion;
    private JumpDialog mJumpDialog;
    private TimerHandler oneMinuteTimerHandler;
    private PhoneCheckp phoneCheckp;
    private int type;
    private int activity = 0;
    private Handler handler = new Handler();
    Runnable loginToRegisterRunable = new Runnable() { // from class: com.seven.movie.user.mvp.presenter.-$$Lambda$LoginRegisterPresenter$TvxpRthU5-cq-o7Pfc9NL34uW4M
        @Override // java.lang.Runnable
        public final void run() {
            LoginRegisterPresenter.this.lambda$new$1$LoginRegisterPresenter();
        }
    };
    Runnable registerToLoginRunable = new Runnable() { // from class: com.seven.movie.user.mvp.presenter.-$$Lambda$LoginRegisterPresenter$m8wHV_VNURtiMELFB3-gi91s38o
        @Override // java.lang.Runnable
        public final void run() {
            LoginRegisterPresenter.this.lambda$new$2$LoginRegisterPresenter();
        }
    };
    Runnable registerToVerficationRunable = new Runnable() { // from class: com.seven.movie.user.mvp.presenter.-$$Lambda$LoginRegisterPresenter$9sQi1nVksb9ArHD6bVNA3knlJjc
        @Override // java.lang.Runnable
        public final void run() {
            LoginRegisterPresenter.this.lambda$new$3$LoginRegisterPresenter();
        }
    };
    Runnable verficationToRegisterRunable = new Runnable() { // from class: com.seven.movie.user.mvp.presenter.-$$Lambda$LoginRegisterPresenter$rE1_yPMV7PPszU1OB2O7HDbaWiU
        @Override // java.lang.Runnable
        public final void run() {
            LoginRegisterPresenter.this.lambda$new$4$LoginRegisterPresenter();
        }
    };
    Runnable closeActivityRunable = new Runnable() { // from class: com.seven.movie.user.mvp.presenter.-$$Lambda$LoginRegisterPresenter$7yWTA-w5Hk5Xlk0Pd5TkwndHNzU
        @Override // java.lang.Runnable
        public final void run() {
            LoginRegisterPresenter.this.lambda$new$5$LoginRegisterPresenter();
        }
    };
    UserModelService userModelService = (UserModelService) ARouterUtils.convertServiceForUri(RouterHub.USER_MODEL_SERVICE);
    UpdateService updateService = (UpdateService) ARouterUtils.convertServiceForUri(RouterHub.UpdateComponent.UPDATE_SERVICE);
    SystemSettingModelService mSystemSettingModelService = (SystemSettingModelService) ARouterUtils.convertServiceForUri(RouterHub.SystemSettingComponent.SYSTEM_SETTING_MODEL_SERVICE);
    LVideoModelService mLVideoModelService = (LVideoModelService) ARouterUtils.convertServiceForUri(RouterHub.LittleVideoComponent.LVIDEO_MODEL_SERVICE);

    @Inject
    public LoginRegisterPresenter(LoginRegisterContract.Model model, LoginRegisterContract.View view) {
        super(model, view);
    }

    public static void startActivity(Context context, Bundle bundle) {
        Intent intent = new Intent(context, LoginRegisterActivity.class);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Intent intent) {
        super.init(intent);
        Bundle extras = intent.getExtras();
        this.type = extras.getInt("type");
        this.activity = extras.getInt(ApiConstant.DATA);
        this.isUniversalPromotion = extras.getBoolean(ApiConstant.UNIVERSAL_PROMOTION);
        IRepositoryManager iRepositoryManager = this.mRepositoryManager;
        if (iRepositoryManager != null) {
            this.userModelService.initModelService(iRepositoryManager);
        }
        initData();
    }

    public void initData() {
        int i = this.type;
        if (i == 1) {
            destroyTimer();
            oneMinuteTimerHandler();
            ((LoginRegisterContract.View) this.mRootView).initLoginView();
            ((LoginRegisterContract.View) this.mRootView).showLoginView();
        } else if (i == 2) {
            ((LoginRegisterContract.View) this.mRootView).initRegisterView();
            ((LoginRegisterContract.View) this.mRootView).showRegisterView();
        } else if (i == 0) {
            destroyTimer();
            oneMinuteTimerHandler();
            ((LoginRegisterContract.View) this.mRootView).initVerficationView();
            ((LoginRegisterContract.View) this.mRootView).showVerficaitonView();
        } else if (i == 3) {
            ((LoginRegisterContract.View) this.mRootView).initRegisterView();
            ((LoginRegisterContract.View) this.mRootView).showRegisterView();
            ((LoginRegisterContract.View) this.mRootView).hideTitleRightText();
        }
    }

    public void setType(int i) {
        this.type = i;
    }

    public void isPhoneNum() {
        if (!((LoginRegisterContract.View) this.mRootView).getContryCode().equals("86") || ((LoginRegisterContract.View) this.mRootView).getMobileNum().length() == 11) {
            PhoneCheckq phoneCheckq = new PhoneCheckq();
            phoneCheckq.setAccount(((LoginRegisterContract.View) this.mRootView).getMobileNum());
            if (!TextUtils.isEmpty(((LoginRegisterContract.View) this.mRootView).getInvitationCode())) {
                phoneCheckq.setCode(((LoginRegisterContract.View) this.mRootView).getInvitationCode());
            }
            phoneCheckq.setCountry(((LoginRegisterContract.View) this.mRootView).getContryCode());
            ((LoginRegisterContract.Model) this.mModel).isPhoneNum(phoneCheckq).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<PhoneCheckp>(this.mApplication) { // from class: com.seven.movie.user.mvp.presenter.LoginRegisterPresenter.1
                public void onSuccessHandler(PhoneCheckp phoneCheckp) throws Exception {
                    LoginRegisterPresenter.this.phoneCheckp = phoneCheckp;
                    if (!TextUtils.isEmpty(phoneCheckp.getUnBindMsg())) {
                        ((LoginRegisterContract.View) ((BasePresenter) LoginRegisterPresenter.this).mRootView).showMessage(phoneCheckp.getUnBindMsg());
                    }
                    ((LoginRegisterContract.View) ((BasePresenter) LoginRegisterPresenter.this).mRootView).isPhoneSuccess(LoginRegisterPresenter.this.phoneCheckp);
                }

                @Override // com.seven.movie.common.net.ResultHandleSubscriber
                public void onErrorHandlerCode(String str) {
                    LoginRegisterPresenter.this.errorMsg(this.mBaseResponse, str);
                }
            });
            return;
        }
        ((LoginRegisterContract.View) this.mRootView).showMessage("手机号码格式不对");
    }

    public void startTimer() {
        this.oneMinuteTimerHandler.startTime();
    }

    public void oneMinuteTimerHandler() {
        this.oneMinuteTimerHandler = new TimerHandler(60, 1000L);
        this.oneMinuteTimerHandler.setExecTimerListener(new TimerHandler.ExecTimerListener() { // from class: com.seven.movie.user.mvp.presenter.LoginRegisterPresenter.2
            @Override // com.common.use.util.TimerHandler.ExecTimerListener
            public void execInterval(int i) {
                if (((BasePresenter) LoginRegisterPresenter.this).mRootView != null) {
                    if (LoginRegisterPresenter.this.type == 0) {
                        ((LoginRegisterContract.View) ((BasePresenter) LoginRegisterPresenter.this).mRootView).setVerficationCodeText((60 - i) + "秒");
                        ((LoginRegisterContract.View) ((BasePresenter) LoginRegisterPresenter.this).mRootView).isVerficationCodeEnable(false);
                    } else if (LoginRegisterPresenter.this.type == 1) {
                        ((LoginRegisterContract.View) ((BasePresenter) LoginRegisterPresenter.this).mRootView).setLoginVerficationCodeText((60 - i) + "秒");
                        ((LoginRegisterContract.View) ((BasePresenter) LoginRegisterPresenter.this).mRootView).isLoginVerficationCodeEnable(false);
                    }
                }
            }

            @Override // com.common.use.util.TimerHandler.ExecTimerListener
            public void autoFinish() {
                if (((BasePresenter) LoginRegisterPresenter.this).mRootView != null) {
                    if (LoginRegisterPresenter.this.type == 0) {
                        ((LoginRegisterContract.View) ((BasePresenter) LoginRegisterPresenter.this).mRootView).setVerficationCodeText("重新发送");
                        ((LoginRegisterContract.View) ((BasePresenter) LoginRegisterPresenter.this).mRootView).isVerficationCodeEnable(true);
                    } else if (LoginRegisterPresenter.this.type == 1) {
                        ((LoginRegisterContract.View) ((BasePresenter) LoginRegisterPresenter.this).mRootView).setLoginVerficationCodeText("重新发送");
                        ((LoginRegisterContract.View) ((BasePresenter) LoginRegisterPresenter.this).mRootView).isLoginVerficationCodeEnable(true);
                    }
                }
            }
        });
    }

    public void checkBeforeSignUp(String str, String str2) {
        Registerq registerq = new Registerq();
        registerq.setAccount(((LoginRegisterContract.View) this.mRootView).getMobileNum());
        registerq.setCaptcha(str);
        registerq.setPassword(str2);
        registerq.setCountry(((LoginRegisterContract.View) this.mRootView).getVerficationCountryCode());
        PhoneCheckp phoneCheckp = this.phoneCheckp;
        if (phoneCheckp != null) {
            if (!phoneCheckp.isInvitationSwitch()) {
                PhoneCheckp phoneCheckp2 = this.phoneCheckp;
                registerq.setCode((phoneCheckp2 == null || TextUtils.isEmpty(phoneCheckp2.getExInvitationCode()) || StringUtils.emptyString(SessionManager.getDefault().getSessionUser().getInvitationCode()).equals(this.phoneCheckp.getExInvitationCode())) ? "" : this.phoneCheckp.getExInvitationCode());
            } else {
                registerq.setCode(((LoginRegisterContract.View) this.mRootView).getAppInvitationCode());
            }
        }
        registerPhone(registerq);
    }

    public void registerPhone(Registerq registerq) {
        ((LoginRegisterContract.View) this.mRootView).showLoadingView();
        ((LoginRegisterContract.Model) this.mModel).registerPhone(registerq).compose(composeHasLoading((Context) this.mApplication, this.mRootView, false)).subscribe(new ResultHandleSubscriber<Loginp>(this.mApplication) { // from class: com.seven.movie.user.mvp.presenter.LoginRegisterPresenter.3
            private static /* synthetic */ Annotation ajc$anno$0;
            private static final /* synthetic */ JoinPoint.StaticPart ajc$tjp_0 = null;

            /* renamed from: com.seven.movie.user.mvp.presenter.LoginRegisterPresenter$3$AjcClosure1 */
            /* loaded from: classes6.dex */
            public class AjcClosure1 extends AroundClosure {
                public AjcClosure1(Object[] objArr) {
                    super(objArr);
                }

                @Override // org.aspectj.runtime.internal.AroundClosure
                public Object run(Object[] objArr) {
                    Object[] objArr2 = this.state;
                    C59073.onSuccessHandler_aroundBody0((C59073) objArr2[0], (Loginp) objArr2[1], (JoinPoint) objArr2[2]);
                    return null;
                }
            }

            static {
                ajc$preClinit();
            }

            private static /* synthetic */ void ajc$preClinit() {
                Factory factory = new Factory("LoginRegisterPresenter.java", C59073.class);
                ajc$tjp_0 = factory.makeSJP(JoinPoint.METHOD_EXECUTION, factory.makeMethodSig("1", "onSuccessHandler", "com.seven.movie.user.mvp.presenter.LoginRegisterPresenter$3", "com.seven.movie.commonres.entity.Loginp", "loginp", "java.lang.Exception", "void"), TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK);
            }

            static final /* synthetic */ void onSuccessHandler_aroundBody0(C59073 r2, Loginp loginp, JoinPoint joinPoint) {
                SessionManager.getDefault().setUserId(loginp.getUid());
                ServiceTransfer.getInstance().setPackageCode(loginp.getPackageCode());
                ServiceTransfer.getInstance().setChannel(loginp.getPackageId());
                if (!TextUtils.isEmpty(loginp.getAccessToken()) && !TextUtils.isEmpty(loginp.getRefreshToken())) {
                    SessionToken sessionToken = new SessionToken();
                    sessionToken.setAccessToken(loginp.getAccessToken());
                    sessionToken.setAccessTokenExpired(loginp.getAccessTokenExpired());
                    sessionToken.setRefreshToken(loginp.getRefreshToken());
                    sessionToken.setRefreshTokenExpired(loginp.getRefreshTokenExpired());
                    SessionManager.getDefault().setSessionToken(sessionToken);
                }
                if (loginp.getUserRegisterToastDTOList() != null) {
                    loginp.getUserRegisterToastDTOList().get(0).setUniversalPromotion(LoginRegisterPresenter.this.isUniversalPromotion);
                }
                ((NoticeBizService) ARouterUtils.convertServiceForUri(RouterHub.ADComponent.FETCH_NOTICE_SERVICE)).registerGuide(((LoginRegisterContract.View) ((BasePresenter) LoginRegisterPresenter.this).mRootView).getHActivity());
                LoginRegisterPresenter.this.reEnterApp();
            }

            @RecordOperation(RecordConstant.EFFECT_ID_SU_S)
            public void onSuccessHandler(Loginp loginp) throws Exception {
                JoinPoint makeJP = Factory.makeJP(ajc$tjp_0, this, this, loginp);
                OperationAspect aspectOf = OperationAspect.aspectOf();
                ProceedingJoinPoint linkClosureAndJoinPoint = new AjcClosure1(new Object[]{this, loginp, makeJP}).linkClosureAndJoinPoint(69648);
                Annotation annotation = ajc$anno$0;
                if (annotation == null) {
                    annotation = C59073.class.getDeclaredMethod("onSuccessHandler", Loginp.class).getAnnotation(RecordOperation.class);
                    ajc$anno$0 = annotation;
                }
                aspectOf.record(linkClosureAndJoinPoint, (RecordOperation) annotation);
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                ((LoginRegisterContract.View) ((BasePresenter) LoginRegisterPresenter.this).mRootView).hiddenLoading();
                LoginRegisterPresenter.this.errorMsg(this.mBaseResponse, str);
            }
        });
    }

    public void reEnterApp() {
        List<Activity> activityList = AppManager.getAppManager().getActivityList();
        if (activityList.size() >= 2) {
            for (int i = 0; i < activityList.size() - 1; i++) {
                Activity activity = activityList.get(i);
                String name = activity.getClass().getName();
                if (!name.endsWith("LoginRegisterActivity") && !name.endsWith("Main2Activity")) {
                    activity.finish();
                }
            }
        }
        CacheManager.INSTANCE.cleanUserCache();
        EventBus.getDefault().post(Integer.valueOf(getLoginType()), EventBusHub.MAIN.RELOAD_PAGE_DATA);
        this.mLVideoModelService.clearSVideoData();
        new Handler().postDelayed(new Runnable() { // from class: com.seven.movie.user.mvp.presenter.LoginRegisterPresenter.4
            @Override // java.lang.Runnable
            public void run() {
                if (((BasePresenter) LoginRegisterPresenter.this).mRootView != null) {
                    ((LoginRegisterContract.View) ((BasePresenter) LoginRegisterPresenter.this).mRootView).hiddenLoading();
                }
                ((LoginRegisterContract.View) ((BasePresenter) LoginRegisterPresenter.this).mRootView).getHActivity().finish();
            }
        }, 1000L);
    }

    public int getLoginType() {
        int i = this.type;
        if (i == 0) {
            return 3;
        }
        if (i == 1) {
        }
        return 1;
    }

    public void login(String str, String str2, String str3) {
        Loginq loginq = new Loginq();
        loginq.setAccount(str);
        loginq.setCountry(str3);
        loginq.setPassword(str2);
        if (loginq.getAccount() == null) {
            ((LoginRegisterContract.View) this.mRootView).showMessage("手机号码不能为空");
        } else if (loginq.getPassword() == null) {
            ((LoginRegisterContract.View) this.mRootView).showMessage("密码不能为空");
        } else if (loginq.getPassword().length() < 6) {
            ((LoginRegisterContract.View) this.mRootView).showMessage("密码不能小于6位数");
        } else {
            ((LoginRegisterContract.View) this.mRootView).showLoadingView();
            ((LoginRegisterContract.Model) this.mModel).login(loginq).compose(composeHasLoading((Context) this.mApplication, this.mRootView, false)).subscribe(new ResultHandleSubscriber<Loginp>(this.mApplication) { // from class: com.seven.movie.user.mvp.presenter.LoginRegisterPresenter.5
                private static /* synthetic */ Annotation ajc$anno$0;
                private static final /* synthetic */ JoinPoint.StaticPart ajc$tjp_0 = null;

                /* renamed from: com.seven.movie.user.mvp.presenter.LoginRegisterPresenter$5$AjcClosure1 */
                /* loaded from: classes6.dex */
                public class AjcClosure1 extends AroundClosure {
                    public AjcClosure1(Object[] objArr) {
                        super(objArr);
                    }

                    @Override // org.aspectj.runtime.internal.AroundClosure
                    public Object run(Object[] objArr) {
                        Object[] objArr2 = this.state;
                        C59095.onSuccessHandler_aroundBody0((C59095) objArr2[0], (Loginp) objArr2[1], (JoinPoint) objArr2[2]);
                        return null;
                    }
                }

                static {
                    ajc$preClinit();
                }

                private static /* synthetic */ void ajc$preClinit() {
                    Factory factory = new Factory("LoginRegisterPresenter.java", C59095.class);
                    ajc$tjp_0 = factory.makeSJP(JoinPoint.METHOD_EXECUTION, factory.makeMethodSig("1", "onSuccessHandler", "com.seven.movie.user.mvp.presenter.LoginRegisterPresenter$5", "com.seven.movie.commonres.entity.Loginp", "loginp", "", "void"), 410);
                }

                static final /* synthetic */ void onSuccessHandler_aroundBody0(C59095 r2, Loginp loginp, JoinPoint joinPoint) {
                    SessionManager.getDefault().setUserId(loginp.getUid());
                    ServiceTransfer.getInstance().setPackageCode(loginp.getPackageCode());
                    ServiceTransfer.getInstance().setChannel(loginp.getPackageId());
                    if (!TextUtils.isEmpty(loginp.getAccessToken()) && !TextUtils.isEmpty(loginp.getRefreshToken())) {
                        SessionToken sessionToken = new SessionToken();
                        sessionToken.setAccessToken(loginp.getAccessToken());
                        sessionToken.setAccessTokenExpired(loginp.getAccessTokenExpired());
                        sessionToken.setRefreshToken(loginp.getRefreshToken());
                        sessionToken.setRefreshTokenExpired(loginp.getRefreshTokenExpired());
                        SessionManager.getDefault().setSessionToken(sessionToken);
                    }
                    LoginRegisterPresenter.this.reEnterApp();
                }

                @RecordOperation(RecordConstant.EFFECT_ID_SI_S)
                public void onSuccessHandler(Loginp loginp) {
                    JoinPoint makeJP = Factory.makeJP(ajc$tjp_0, this, this, loginp);
                    OperationAspect aspectOf = OperationAspect.aspectOf();
                    ProceedingJoinPoint linkClosureAndJoinPoint = new AjcClosure1(new Object[]{this, loginp, makeJP}).linkClosureAndJoinPoint(69648);
                    Annotation annotation = ajc$anno$0;
                    if (annotation == null) {
                        annotation = C59095.class.getDeclaredMethod("onSuccessHandler", Loginp.class).getAnnotation(RecordOperation.class);
                        ajc$anno$0 = annotation;
                    }
                    aspectOf.record(linkClosureAndJoinPoint, (RecordOperation) annotation);
                }

                @Override // com.seven.movie.common.net.ResultHandleSubscriber
                public void onErrorHandlerCode(String str4) {
                    ((LoginRegisterContract.View) ((BasePresenter) LoginRegisterPresenter.this).mRootView).hiddenLoading();
                    LoginRegisterPresenter.this.errorMsg(this.mBaseResponse, str4);
                }
            });
        }
    }

    public void fastLogin(String str, String str2, String str3) {
        FastLoginq fastLoginq = new FastLoginq();
        fastLoginq.setPhone(str);
        fastLoginq.setCountry(str3);
        fastLoginq.setCaptcha(str2);
        if (fastLoginq.getPhone() == null) {
            ((LoginRegisterContract.View) this.mRootView).showMessage("手机号码不能为空");
        } else if (fastLoginq.getCaptcha() == null) {
            ((LoginRegisterContract.View) this.mRootView).showMessage("验证码不能为空");
        } else if (fastLoginq.getCaptcha().length() < 4) {
            ((LoginRegisterContract.View) this.mRootView).showMessage("验证码位数不对");
        } else {
            ((LoginRegisterContract.View) this.mRootView).showLoadingView();
            ((LoginRegisterContract.Model) this.mModel).faseLogin(fastLoginq).compose(composeHasLoading((Context) this.mApplication, this.mRootView, false)).subscribe(new ResultHandleSubscriber<Loginp>(this.mApplication) { // from class: com.seven.movie.user.mvp.presenter.LoginRegisterPresenter.6
                private static /* synthetic */ Annotation ajc$anno$0;
                private static final /* synthetic */ JoinPoint.StaticPart ajc$tjp_0 = null;

                /* renamed from: com.seven.movie.user.mvp.presenter.LoginRegisterPresenter$6$AjcClosure1 */
                /* loaded from: classes6.dex */
                public class AjcClosure1 extends AroundClosure {
                    public AjcClosure1(Object[] objArr) {
                        super(objArr);
                    }

                    @Override // org.aspectj.runtime.internal.AroundClosure
                    public Object run(Object[] objArr) {
                        Object[] objArr2 = this.state;
                        C59106.onSuccessHandler_aroundBody0((C59106) objArr2[0], (Loginp) objArr2[1], (JoinPoint) objArr2[2]);
                        return null;
                    }
                }

                static {
                    ajc$preClinit();
                }

                private static /* synthetic */ void ajc$preClinit() {
                    Factory factory = new Factory("LoginRegisterPresenter.java", C59106.class);
                    ajc$tjp_0 = factory.makeSJP(JoinPoint.METHOD_EXECUTION, factory.makeMethodSig("1", "onSuccessHandler", "com.seven.movie.user.mvp.presenter.LoginRegisterPresenter$6", "com.seven.movie.commonres.entity.Loginp", "loginp", "java.lang.Exception", "void"), 462);
                }

                static final /* synthetic */ void onSuccessHandler_aroundBody0(C59106 r2, Loginp loginp, JoinPoint joinPoint) {
                    SessionManager.getDefault().setUserId(loginp.getUid());
                    ServiceTransfer.getInstance().setPackageCode(loginp.getPackageCode());
                    ServiceTransfer.getInstance().setChannel(loginp.getPackageId());
                    if (!TextUtils.isEmpty(loginp.getAccessToken()) && !TextUtils.isEmpty(loginp.getRefreshToken())) {
                        SessionToken sessionToken = new SessionToken();
                        sessionToken.setAccessToken(loginp.getAccessToken());
                        sessionToken.setAccessTokenExpired(loginp.getAccessTokenExpired());
                        sessionToken.setRefreshToken(loginp.getRefreshToken());
                        sessionToken.setRefreshTokenExpired(loginp.getRefreshTokenExpired());
                        SessionManager.getDefault().setSessionToken(sessionToken);
                    }
                    LoginRegisterPresenter.this.reEnterApp();
                }

                @RecordOperation(RecordConstant.EFFECT_ID_SI_S)
                public void onSuccessHandler(Loginp loginp) throws Exception {
                    JoinPoint makeJP = Factory.makeJP(ajc$tjp_0, this, this, loginp);
                    OperationAspect aspectOf = OperationAspect.aspectOf();
                    ProceedingJoinPoint linkClosureAndJoinPoint = new AjcClosure1(new Object[]{this, loginp, makeJP}).linkClosureAndJoinPoint(69648);
                    Annotation annotation = ajc$anno$0;
                    if (annotation == null) {
                        annotation = C59106.class.getDeclaredMethod("onSuccessHandler", Loginp.class).getAnnotation(RecordOperation.class);
                        ajc$anno$0 = annotation;
                    }
                    aspectOf.record(linkClosureAndJoinPoint, (RecordOperation) annotation);
                }

                @Override // com.seven.movie.common.net.ResultHandleSubscriber
                public void onErrorHandlerCode(String str4) {
                    ((LoginRegisterContract.View) ((BasePresenter) LoginRegisterPresenter.this).mRootView).hiddenLoading();
                    if (str4.equals(ApiConstant.CODE.NO_REGISTER)) {
                        ((LoginRegisterContract.View) ((BasePresenter) LoginRegisterPresenter.this).mRootView).lunchActivity();
                    } else {
                        LoginRegisterPresenter.this.errorMsg(this.mBaseResponse, str4);
                    }
                }
            });
        }
    }

    public void isRegisterMobileNum() {
        if (!((LoginRegisterContract.View) this.mRootView).getLoginCountryCode().equals("86") || ((LoginRegisterContract.View) this.mRootView).getLoginMobileNum().length() == 11) {
            PhoneCheckq phoneCheckq = new PhoneCheckq();
            phoneCheckq.setAccount(((LoginRegisterContract.View) this.mRootView).getLoginMobileNum());
            phoneCheckq.setCountry(((LoginRegisterContract.View) this.mRootView).getLoginCountryCode());
            ((LoginRegisterContract.Model) this.mModel).isPhoneNum(phoneCheckq).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber(this.mApplication) { // from class: com.seven.movie.user.mvp.presenter.LoginRegisterPresenter.7
                @Override // com.seven.movie.common.net.ResultHandleSubscriber
                public void onSuccessHandler(Object obj) throws Exception {
                    LoginRegisterPresenter.this.jumpLoginToRegister();
                }

                @Override // com.seven.movie.common.net.ResultHandleSubscriber
                public void onErrorHandlerCode(String str) {
                    if (str.equals("2029")) {
                        ((LoginRegisterContract.View) ((BasePresenter) LoginRegisterPresenter.this).mRootView).isLoginPhoneRigster();
                    } else {
                        LoginRegisterPresenter.this.errorMsg(this.mBaseResponse, str);
                    }
                }
            });
            return;
        }
        ((LoginRegisterContract.View) this.mRootView).showMessage("手机号码格式不对");
    }

    public void sendCode() {
        SendCodeq sendCodeq = new SendCodeq();
        int i = this.type;
        if (i == 0) {
            sendCodeq.setAccount(((LoginRegisterContract.View) this.mRootView).getMobileNum());
            sendCodeq.setCountry(((LoginRegisterContract.View) this.mRootView).getContryCode());
            sendCodeq.setType(0);
        } else if (i == 1) {
            if (TextUtils.isEmpty(((LoginRegisterContract.View) this.mRootView).getLoginMobileNum())) {
                ((LoginRegisterContract.View) this.mRootView).showMessage("手机号码不能为空");
                return;
            }
            sendCodeq.setAccount(((LoginRegisterContract.View) this.mRootView).getLoginMobileNum());
            sendCodeq.setCountry(((LoginRegisterContract.View) this.mRootView).getLoginCountryCode());
            sendCodeq.setType(1);
        }
        ((LoginRegisterContract.Model) this.mModel).getSendCode(sendCodeq).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber(this.mApplication) { // from class: com.seven.movie.user.mvp.presenter.LoginRegisterPresenter.8
            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onSuccessHandler(Object obj) throws Exception {
                LoginRegisterPresenter.this.startTimer();
                ((LoginRegisterContract.View) ((BasePresenter) LoginRegisterPresenter.this).mRootView).showMessage(((HLWBasePresenter) LoginRegisterPresenter.this).mApplication.getString(C5753R.string.sended_code));
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                if (str.equals(ApiConstant.CODE.NO_REGISTER)) {
                    LoginRegisterPresenter.this.jumpLoginToRegister();
                } else {
                    LoginRegisterPresenter.this.errorMsg(this.mBaseResponse, str);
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
        if (str.contains("1301") || str.contains("1302") || str.contains("1302") || str.contains("1303")) {
            str2 = "用户信息错误，请删除旧版本后重启app";
        }
        Toast.makeText(((LoginRegisterContract.View) this.mRootView).getHActivity(), str2, 0).show();
    }

    public void jumpLoginToRegister() {
        this.mJumpDialog = new JumpDialog(((LoginRegisterContract.View) this.mRootView).getHActivity());
        this.mJumpDialog.show();
        this.mJumpDialog.setStatus(1);
        this.mJumpDialog.setOnlyContent("此手机号未注册");
        this.mJumpDialog.setOneBtnText("去注册");
        this.mJumpDialog.onOneCliclistener(new View.OnClickListener() { // from class: com.seven.movie.user.mvp.presenter.-$$Lambda$LoginRegisterPresenter$57SEMn1nPaoMyVaXVUt3Cz2IdTA
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginRegisterPresenter.this.lambda$jumpLoginToRegister$0$LoginRegisterPresenter(view);
            }
        });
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

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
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
            Runnable runnable3 = this.registerToVerficationRunable;
            if (runnable3 != null) {
                this.handler.removeCallbacks(runnable3);
            }
            Runnable runnable4 = this.verficationToRegisterRunable;
            if (runnable4 != null) {
                this.handler.removeCallbacks(runnable4);
            }
            Runnable runnable5 = this.closeActivityRunable;
            if (runnable5 != null) {
                this.handler.removeCallbacks(runnable5);
            }
        }
    }

    public int getType() {
        return this.type;
    }

    @Subscriber(tag = EventBusHub.CLOSE_LOGIN)
    public void closeActivity(boolean z) {
        this.handler.postDelayed(this.closeActivityRunable, 50L);
    }

    @Subscriber(tag = EventBusHub.COUNTRY_NUM)
    public void getCountryNum(String str) {
        String[] split = str.split(CommonUtils.COMMA_STR);
        int i = this.type;
        if (i == 1) {
            ((LoginRegisterContract.View) this.mRootView).setLoginCountry(split[1].toLowerCase());
            ((LoginRegisterContract.View) this.mRootView).setLoginCountryCode(split[0]);
        } else if (i == 2) {
            ((LoginRegisterContract.View) this.mRootView).setRegisterCountry(split[1].toLowerCase());
            ((LoginRegisterContract.View) this.mRootView).setRegisterCountryCode(split[0]);
        } else if (i == 3) {
            ((LoginRegisterContract.View) this.mRootView).setRegisterCountry(split[1].toLowerCase());
            ((LoginRegisterContract.View) this.mRootView).setRegisterCountryCode(split[0]);
        }
    }

    public /* synthetic */ void lambda$new$1$LoginRegisterPresenter() {
        setType(2);
        initData();
        ((LoginRegisterContract.View) this.mRootView).initNoticePop();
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
        ((LoginRegisterContract.View) this.mRootView).killMyself();
    }

    public void lunchLoginToRegister() {
        ((LoginRegisterContract.View) this.mRootView).lunchLoginToRegister();
        this.handler.postDelayed(this.loginToRegisterRunable, 450L);
    }

    public void lunchRegisterToLogin() {
        ((LoginRegisterContract.View) this.mRootView).lunchRegisterToLogin();
        this.handler.postDelayed(this.registerToLoginRunable, 450L);
    }

    public void lunchRegisterToVerification() {
        ((LoginRegisterContract.View) this.mRootView).lunchRegisterToVerfication();
        this.handler.postDelayed(this.registerToVerficationRunable, 450L);
    }

    public void lunchVerificationToRegister() {
        ((LoginRegisterContract.View) this.mRootView).lunchVerficationToRegister();
        this.handler.postDelayed(this.verficationToRegisterRunable, 450L);
    }

    public boolean setKeyDownBack() {
        if (this.type != 0) {
            return false;
        }
        lunchVerificationToRegister();
        return true;
    }

    public boolean isRegister() {
        return this.type == 2;
    }
}
