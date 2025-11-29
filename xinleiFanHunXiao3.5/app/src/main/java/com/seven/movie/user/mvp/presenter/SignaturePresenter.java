package com.seven.movie.user.mvp.presenter;

import android.content.Intent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.user.service.UserModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.user.mvp.contract.SignatureContract;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u000e\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0012R\u001a\u0010\u0007\u001a\u00020\bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0013"}, m104d2 = {"Lcom/seven/movie/user/mvp/presenter/SignaturePresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/user/mvp/contract/SignatureContract$Model;", "Lcom/seven/movie/user/mvp/contract/SignatureContract$View;", "model", "rootView", "(Lcom/seven/movie/user/mvp/contract/SignatureContract$Model;Lcom/seven/movie/user/mvp/contract/SignatureContract$View;)V", "userModelService", "Lcom/seven/movie/commonservice/user/service/UserModelService;", "getUserModelService", "()Lcom/seven/movie/commonservice/user/service/UserModelService;", "setUserModelService", "(Lcom/seven/movie/commonservice/user/service/UserModelService;)V", "init", "", "dataIntent", "Landroid/content/Intent;", "signature", "", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
@ActivityScope
/* loaded from: classes6.dex */
public final class SignaturePresenter extends HLWBasePresenter<SignatureContract.Model, SignatureContract.View> {
    @NotNull
    public UserModelService userModelService;

    public static final /* synthetic */ SignatureContract.View access$getMRootView$p(SignaturePresenter signaturePresenter) {
        return (SignatureContract.View) signaturePresenter.mRootView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public SignaturePresenter(@NotNull SignatureContract.Model model, @NotNull SignatureContract.View rootView) {
        super(model, rootView);
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    @NotNull
    public final UserModelService getUserModelService() {
        UserModelService userModelService = this.userModelService;
        if (userModelService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userModelService");
        }
        return userModelService;
    }

    public final void setUserModelService(@NotNull UserModelService userModelService) {
        Intrinsics.checkNotNullParameter(userModelService, "<set-?>");
        this.userModelService = userModelService;
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(@Nullable Intent intent) {
        super.init(intent);
        Object convertServiceForUri = ARouterUtils.convertServiceForUri(RouterHub.USER_MODEL_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri, "ARouterUtils.convertServ…erHub.USER_MODEL_SERVICE)");
        this.userModelService = (UserModelService) convertServiceForUri;
    }

    public final void signature(@NotNull final String signature) {
        Intrinsics.checkNotNullParameter(signature, "signature");
        UserModelService userModelService = this.userModelService;
        if (userModelService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userModelService");
        }
        userModelService.signature(composeNoLoading(), new NetModelCallback<Object>() { // from class: com.seven.movie.user.mvp.presenter.SignaturePresenter$signature$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str) {
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onSuccess(@Nullable Object obj) {
                SessionManager sessionManager = SessionManager.getDefault();
                Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
                SessionUser sessionUser = sessionManager.getSessionUser();
                if (sessionUser != null) {
                    sessionUser.setSignature(signature);
                }
                SessionManager sessionManager2 = SessionManager.getDefault();
                Intrinsics.checkNotNullExpressionValue(sessionManager2, "MMKVSessionManager.getDefault()");
                sessionManager2.setSessionUser(sessionUser);
                SignaturePresenter.access$getMRootView$p(SignaturePresenter.this).showMessage("个性签名修改成功");
                SignaturePresenter.access$getMRootView$p(SignaturePresenter.this).killMyself();
            }
        }, signature);
    }
}
