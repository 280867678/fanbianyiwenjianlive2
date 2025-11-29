package com.seven.movie.user.mvp.presenter;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonres.entity.Loginp;
import com.seven.movie.commonres.entity.ResgisterShowq;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.entity.SessionSysConfig;
import com.seven.movie.commonservice.cache.entity.SessionToken;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.p069ad.service.NoticeBizService;
import com.seven.movie.commonservice.user.bean.UserInfop;
import com.seven.movie.commonservice.user.service.UserModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.user.mvp.contract.InvitationCodeContract;
import com.seven.movie.user.mvp.model.entity.req.Registerq;
import com.seven.movie.user.mvp.p113ui.activity.InvitationCodeActivity;
import java.util.ArrayList;
import javax.inject.Inject;
import org.simple.eventbus.EventBus;

@ActivityScope
/* loaded from: classes6.dex */
public class InvitationCodePresenter extends HLWBasePresenter<InvitationCodeContract.Model, InvitationCodeContract.View> {
    private boolean isUniversalPromotion;
    private Registerq registerq;
    UserModelService userModelService = (UserModelService) ARouterUtils.convertServiceForUri(RouterHub.USER_MODEL_SERVICE);

    public void initView() {
    }

    @Inject
    public InvitationCodePresenter(InvitationCodeContract.Model model, InvitationCodeContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Intent intent) {
        super.init(intent);
        Bundle extras = intent.getExtras();
        this.registerq = (Registerq) extras.getParcelable(ApiConstant.DATA);
        this.isUniversalPromotion = extras.getBoolean(ApiConstant.UNIVERSAL_PROMOTION);
        IRepositoryManager iRepositoryManager = this.mRepositoryManager;
        if (iRepositoryManager != null) {
            this.userModelService.initModelService(iRepositoryManager);
        }
        initView();
    }

    public static void startActivity(Context context) {
        context.startActivity(new Intent(context, InvitationCodeActivity.class));
    }

    public static void startActivity(Context context, Bundle bundle) {
        Intent intent = new Intent(context, InvitationCodeActivity.class);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    public void registerPhone(boolean z) {
        if (!z) {
            this.registerq.setCode(((InvitationCodeContract.View) this.mRootView).getCode());
            ((InvitationCodeContract.View) this.mRootView).setDialogText("邀请码验证中…");
        } else {
            this.registerq.setCode("");
            ((InvitationCodeContract.View) this.mRootView).setDialogText("注册中...");
        }
        ((InvitationCodeContract.Model) this.mModel).registerPhone(this.registerq).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<Loginp>(this.mApplication) { // from class: com.seven.movie.user.mvp.presenter.InvitationCodePresenter.1
            public void onSuccessHandler(Loginp loginp) throws Exception {
                SessionManager.getDefault().setUserId(loginp.getUid());
                if (!TextUtils.isEmpty(loginp.getAccessToken()) && !TextUtils.isEmpty(loginp.getRefreshToken())) {
                    SessionToken sessionToken = new SessionToken();
                    sessionToken.setAccessToken(loginp.getAccessToken());
                    sessionToken.setAccessTokenExpired(loginp.getAccessTokenExpired());
                    sessionToken.setRefreshToken(loginp.getRefreshToken());
                    sessionToken.setRefreshTokenExpired(loginp.getRefreshTokenExpired());
                    SessionManager.getDefault().setSessionToken(sessionToken);
                }
                if (loginp.getUserRegisterToastDTOList() != null) {
                    loginp.getUserRegisterToastDTOList().get(0).setUniversalPromotion(InvitationCodePresenter.this.isUniversalPromotion);
                }
                InvitationCodePresenter.this.getUserInfo(loginp.getUserRegisterToastDTOList() == null ? new ArrayList<>() : loginp.getUserRegisterToastDTOList());
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                ((InvitationCodeContract.View) ((BasePresenter) InvitationCodePresenter.this).mRootView).registerFailure();
            }
        });
    }

    public void getUserInfo(final ArrayList<ResgisterShowq> arrayList) {
        this.userModelService.getUserInfo(composeNoLoading(), new NetModelCallback<UserInfop>() { // from class: com.seven.movie.user.mvp.presenter.InvitationCodePresenter.2
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(UserInfop userInfop) {
                SessionSysConfig sessionSysConfig = SessionManager.getDefault().getSessionSysConfig();
                sessionSysConfig.setPromotionPlatformUrl("");
                SessionManager.getDefault().setSessionSysConfig(sessionSysConfig);
                SessionManager.getDefault().setPromotionToken("");
                InvitationCodePresenter.this.refreshInfo(arrayList);
                ((InvitationCodeContract.View) ((BasePresenter) InvitationCodePresenter.this).mRootView).setSuccess(arrayList);
                ((InvitationCodeContract.View) ((BasePresenter) InvitationCodePresenter.this).mRootView).showMessage("验证成功，正在跳转...");
            }
        });
    }

    public void setInvatationCodeFocusHint(boolean z) {
        if (z) {
            ((InvitationCodeContract.View) this.mRootView).setHint("");
        } else {
            ((InvitationCodeContract.View) this.mRootView).setHint("请输入朋友分享给您的6位数邀请码");
        }
    }

    public void refreshInfo(ArrayList<ResgisterShowq> arrayList) {
        EventBus.getDefault().post(true, EventBusHub.CLOSE_LOGIN);
        EventBus.getDefault().post(2, EventBusHub.REFRESH_USERINFO);
        ((NoticeBizService) ARouterUtils.convertServiceForUri(RouterHub.ADComponent.FETCH_NOTICE_SERVICE)).registerGuide(((InvitationCodeContract.View) this.mRootView).getHActivity());
    }
}
