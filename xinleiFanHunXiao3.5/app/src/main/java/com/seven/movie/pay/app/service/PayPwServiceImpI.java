package com.seven.movie.pay.app.service;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.integration.AppManager;
import com.seven.movie.common.Transformer;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.utils.SetCacheDataManager;
import com.seven.movie.commonres.utils.data.MoneyDataHelper;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonres.widget.dialog.PasswordKeyboardDialog;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.HBizService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.pay.listener.PayPwListener;
import com.seven.movie.commonservice.pay.service.PayPwService;
import com.seven.movie.commonservice.wallet.bean.FindMyWalletp;
import com.seven.movie.commonservice.wallet.service.WalletModelService;
import com.seven.movie.pay.mvp.presenter.ModifyPayPasswordPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(name = "交易密码", path = RouterHub.MODULE_PAY.PAY_PW_SERVICE)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0016\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0016\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u001e\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0016\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u001b"}, m104d2 = {"Lcom/seven/movie/pay/app/service/PayPwServiceImpI;", "Lcom/seven/movie/commonservice/common/HBizService;", "Lcom/seven/movie/commonservice/pay/service/PayPwService;", "()V", "walletModelService", "Lcom/seven/movie/commonservice/wallet/service/WalletModelService;", "getWalletModelService", "()Lcom/seven/movie/commonservice/wallet/service/WalletModelService;", "walletModelService$delegate", "Lkotlin/Lazy;", "lfPayTipsDialog", "", "activity", "Landroid/app/Activity;", "payPwListener", "Lcom/seven/movie/commonservice/pay/listener/PayPwListener;", "onPwLFOnClick", "onPwOnClick", "payTipsDialog", "registerDialog", "setPassword", "password", "", "pDialog", "Lcom/seven/movie/commonres/widget/dialog/PasswordKeyboardDialog;", "setPwDialog", "showPasswordKeyboard", "module_pay_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes2.dex */
public final class PayPwServiceImpI extends HBizService implements PayPwService {
    private final Lazy walletModelService$delegate;

    private final WalletModelService getWalletModelService() {
        return (WalletModelService) this.walletModelService$delegate.getValue();
    }

    public PayPwServiceImpI() {
        Lazy lazy;
        lazy = LazyKt__LazyJVMKt.lazy(PayPwServiceImpI$walletModelService$2.INSTANCE);
        this.walletModelService$delegate = lazy;
    }

    @Override // com.seven.movie.commonservice.pay.service.PayPwService
    public void onPwOnClick(@NotNull PayPwListener payPwListener) {
        Intrinsics.checkNotNullParameter(payPwListener, "payPwListener");
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        SessionBrand sessionBrand = sessionManager.getSessionBrand();
        if (sessionBrand == null || sessionBrand.isWalletPasswordSwitch()) {
            boolean isSetPassword = SetCacheDataManager.INSTANCE.getIsSetPassword();
            SessionManager sessionManager2 = SessionManager.getDefault();
            Intrinsics.checkNotNullExpressionValue(sessionManager2, "MMKVSessionManager.getDefault()");
            if (sessionManager2.isTouristUser()) {
                AppManager appManager = AppManager.getAppManager();
                Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
                Activity it2 = appManager.getTopActivity();
                if (it2 == null) {
                    return;
                }
                if (isSetPassword) {
                    payPwListener.pay();
                    return;
                }
                Intrinsics.checkNotNullExpressionValue(it2, "it");
                registerDialog(it2, payPwListener);
                return;
            }
            SessionManager sessionManager3 = SessionManager.getDefault();
            Intrinsics.checkNotNullExpressionValue(sessionManager3, "MMKVSessionManager.getDefault()");
            SessionUser sessionUser = sessionManager3.getSessionUser();
            if (sessionUser == null || sessionUser.isWithdrawPwd()) {
                AppManager appManager2 = AppManager.getAppManager();
                Intrinsics.checkNotNullExpressionValue(appManager2, "AppManager.getAppManager()");
                Activity it3 = appManager2.getTopActivity();
                if (it3 == null) {
                    return;
                }
                if (isSetPassword) {
                    payPwListener.pay();
                    return;
                }
                Intrinsics.checkNotNullExpressionValue(it3, "it");
                payTipsDialog(it3, payPwListener);
                return;
            }
            AppManager appManager3 = AppManager.getAppManager();
            Intrinsics.checkNotNullExpressionValue(appManager3, "AppManager.getAppManager()");
            Activity it4 = appManager3.getTopActivity();
            if (it4 != null) {
                Intrinsics.checkNotNullExpressionValue(it4, "it");
                setPwDialog(it4);
                return;
            }
            return;
        }
        payPwListener.pay();
    }

    @Override // com.seven.movie.commonservice.pay.service.PayPwService
    public void onPwLFOnClick(@NotNull PayPwListener payPwListener) {
        Intrinsics.checkNotNullParameter(payPwListener, "payPwListener");
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        SessionBrand sessionBrand = sessionManager.getSessionBrand();
        if (sessionBrand == null || sessionBrand.isWalletPasswordSwitch()) {
            SessionManager sessionManager2 = SessionManager.getDefault();
            Intrinsics.checkNotNullExpressionValue(sessionManager2, "MMKVSessionManager.getDefault()");
            SessionUser sessionUser = sessionManager2.getSessionUser();
            FindMyWalletp findMyWalletInfo = MoneyDataHelper.getFindMyWalletInfo();
            Intrinsics.checkNotNullExpressionValue(findMyWalletInfo, "MoneyDataHelper.getFindMyWalletInfo()");
            double balance = findMyWalletInfo.getBalance();
            boolean isSetPassword = SetCacheDataManager.INSTANCE.getIsSetPassword();
            if ((sessionUser != null ? sessionUser.getUserType() : 0) <= 0 || balance <= 0 || isSetPassword) {
                if ((sessionUser != null ? sessionUser.getUserType() : 0) != 0 || balance <= 0 || isSetPassword) {
                    payPwListener.pay();
                    return;
                }
                AppManager appManager = AppManager.getAppManager();
                Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
                Activity it2 = appManager.getTopActivity();
                if (it2 != null) {
                    Intrinsics.checkNotNullExpressionValue(it2, "it");
                    registerDialog(it2, payPwListener);
                }
            } else if (sessionUser == null || sessionUser.isWithdrawPwd()) {
                AppManager appManager2 = AppManager.getAppManager();
                Intrinsics.checkNotNullExpressionValue(appManager2, "AppManager.getAppManager()");
                Activity it3 = appManager2.getTopActivity();
                if (it3 != null) {
                    Intrinsics.checkNotNullExpressionValue(it3, "it");
                    lfPayTipsDialog(it3, payPwListener);
                }
            } else {
                AppManager appManager3 = AppManager.getAppManager();
                Intrinsics.checkNotNullExpressionValue(appManager3, "AppManager.getAppManager()");
                Activity it4 = appManager3.getTopActivity();
                if (it4 != null) {
                    Intrinsics.checkNotNullExpressionValue(it4, "it");
                    setPwDialog(it4);
                }
            }
        } else {
            payPwListener.pay();
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, com.seven.movie.commonres.widget.dialog.JumpDialog] */
    public final void lfPayTipsDialog(@NotNull final Activity activity, @NotNull final PayPwListener payPwListener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(payPwListener, "payPwListener");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new JumpDialog(activity);
        ((JumpDialog) objectRef.element).setTtitle("交易提示");
        ((JumpDialog) objectRef.element).setContent("您将前往第三方功能\n为保障您的资金安全\n建议您进行交易密码验证");
        ((JumpDialog) objectRef.element).setLeftText("略过");
        ((JumpDialog) objectRef.element).setRightText("密码验证");
        ((JumpDialog) objectRef.element).onCancelClickListener(new View.OnClickListener() { // from class: com.seven.movie.pay.app.service.PayPwServiceImpI$lfPayTipsDialog$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ((JumpDialog) Ref.ObjectRef.this.element).dismiss();
                payPwListener.pay();
            }
        });
        ((JumpDialog) objectRef.element).onConfirmClickListener(new View.OnClickListener() { // from class: com.seven.movie.pay.app.service.PayPwServiceImpI$lfPayTipsDialog$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ((JumpDialog) objectRef.element).dismiss();
                PayPwServiceImpI.this.showPasswordKeyboard(activity, payPwListener);
            }
        });
        ((JumpDialog) objectRef.element).show();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, com.seven.movie.commonres.widget.dialog.JumpDialog] */
    public final void registerDialog(@NotNull Activity activity, @NotNull final PayPwListener payPwListener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(payPwListener, "payPwListener");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new JumpDialog(activity);
        ((JumpDialog) objectRef.element).setTtitle("交易提示");
        ((JumpDialog) objectRef.element).setContent("提醒您尽快注册会员，以确保帐号安全");
        ((JumpDialog) objectRef.element).setLeftText("略过");
        ((JumpDialog) objectRef.element).setRightText("注册");
        ((JumpDialog) objectRef.element).onCancelClickListener(new View.OnClickListener() { // from class: com.seven.movie.pay.app.service.PayPwServiceImpI$registerDialog$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SetCacheDataManager.INSTANCE.saveSetPassword(true);
                ((JumpDialog) Ref.ObjectRef.this.element).dismiss();
                payPwListener.pay();
            }
        });
        ((JumpDialog) objectRef.element).onConfirmClickListener(new View.OnClickListener() { // from class: com.seven.movie.pay.app.service.PayPwServiceImpI$registerDialog$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ((JumpDialog) Ref.ObjectRef.this.element).dismiss();
                StartActivityUtils.register();
            }
        });
        ((JumpDialog) objectRef.element).show();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, com.seven.movie.commonres.widget.dialog.JumpDialog] */
    public final void payTipsDialog(@NotNull final Activity activity, @NotNull final PayPwListener payPwListener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(payPwListener, "payPwListener");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new JumpDialog(activity);
        ((JumpDialog) objectRef.element).setTtitle("交易提示");
        ((JumpDialog) objectRef.element).setContent("为了您的资金安全，需验证您的交易密码");
        ((JumpDialog) objectRef.element).setLeftText("忘记密码");
        ((JumpDialog) objectRef.element).setRightText("验证密码");
        ((JumpDialog) objectRef.element).onCancelClickListener(new View.OnClickListener() { // from class: com.seven.movie.pay.app.service.PayPwServiceImpI$payTipsDialog$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ((JumpDialog) Ref.ObjectRef.this.element).dismiss();
                SessionManager.getDefault().setModifyPayPasswordStatus(11);
                ModifyPayPasswordPresenter.startActivity(activity);
            }
        });
        ((JumpDialog) objectRef.element).onConfirmClickListener(new View.OnClickListener() { // from class: com.seven.movie.pay.app.service.PayPwServiceImpI$payTipsDialog$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ((JumpDialog) objectRef.element).dismiss();
                PayPwServiceImpI.this.showPasswordKeyboard(activity, payPwListener);
            }
        });
        ((JumpDialog) objectRef.element).show();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, com.seven.movie.commonres.widget.dialog.JumpDialog] */
    public final void setPwDialog(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new JumpDialog(activity);
        ((JumpDialog) objectRef.element).setTtitle("未设置交易密码");
        ((JumpDialog) objectRef.element).setContent("为了您的资金安全，需要设置交易密码");
        ((JumpDialog) objectRef.element).setOneBtnText("确定");
        ((JumpDialog) objectRef.element).setStatus(1);
        ((JumpDialog) objectRef.element).onOneCliclistener(new View.OnClickListener() { // from class: com.seven.movie.pay.app.service.PayPwServiceImpI$setPwDialog$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ((JumpDialog) Ref.ObjectRef.this.element).dismiss();
                SessionManager.getDefault().setModifyPayPasswordStatus(12);
                Bundle bundle = new Bundle();
                bundle.putBoolean("type", true);
                AppManager appManager = AppManager.getAppManager();
                Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
                Utils.navigation(appManager.getTopActivity(), RouterHub.PAY_MODIF_YPAY_PASSWORD, bundle);
            }
        });
        ((JumpDialog) objectRef.element).show();
    }

    public final void showPasswordKeyboard(@NotNull Activity activity, @NotNull final PayPwListener payPwListener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(payPwListener, "payPwListener");
        final PasswordKeyboardDialog passwordKeyboardDialog = new PasswordKeyboardDialog(activity);
        passwordKeyboardDialog.setPasswordKeyBoardListener(new PasswordKeyboardDialog.PasswordKeyBoardListener() { // from class: com.seven.movie.pay.app.service.PayPwServiceImpI$showPasswordKeyboard$1
            @Override // com.seven.movie.commonres.widget.dialog.PasswordKeyboardDialog.PasswordKeyBoardListener
            public void inputFinish() {
                PayPwServiceImpI payPwServiceImpI = PayPwServiceImpI.this;
                String password = passwordKeyboardDialog.getPassword();
                Intrinsics.checkNotNullExpressionValue(password, "pDialog.password");
                payPwServiceImpI.setPassword(password, passwordKeyboardDialog, payPwListener);
            }

            @Override // com.seven.movie.commonres.widget.dialog.PasswordKeyboardDialog.PasswordKeyBoardListener
            public void forgetPassword() {
                passwordKeyboardDialog.dismiss();
                Bundle bundle = new Bundle();
                bundle.putBoolean("type", true);
                SessionManager.getDefault().setModifyPayPasswordStatus(12);
                AppManager appManager = AppManager.getAppManager();
                Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
                Utils.navigation(appManager.getTopActivity(), RouterHub.PAY_MODIF_YPAY_PASSWORD, bundle);
            }
        });
        passwordKeyboardDialog.show();
    }

    public final void setPassword(@NotNull String password, @NotNull final PasswordKeyboardDialog pDialog, @NotNull final PayPwListener payPwListener) {
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(pDialog, "pDialog");
        Intrinsics.checkNotNullParameter(payPwListener, "payPwListener");
        if (StringUtils.isEmpty(password) || password.length() < 6) {
            ToastUtils.showShort("密码输入失败, 请重试");
            pDialog.dismiss();
            return;
        }
        getWalletModelService().walletPasswordMatch(Transformer.getInstance().composeNoLoading(), new NetModelCallback<Object>() { // from class: com.seven.movie.pay.app.service.PayPwServiceImpI$setPassword$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onSuccess(@Nullable Object obj) {
                SetCacheDataManager.INSTANCE.saveSetPassword(true);
                PayPwListener.this.pay();
                pDialog.dismiss();
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str) {
                pDialog.dismiss();
            }
        }, password);
    }
}
