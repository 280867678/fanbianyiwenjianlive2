package com.seven.movie.user.mvp.presenter;

import android.content.DialogInterface;
import android.content.Intent;
import android.view.View;
import android.widget.Toast;
import com.alipay.sdk.util.l;
import com.common.use.util.ToastUtils;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.lvideo.service.SelectPicCallBack;
import com.seven.movie.commonservice.lvideo.service.SelectPicService;
import com.seven.movie.commonservice.user.listener.LoadDialogListener;
import com.seven.movie.commonservice.user.service.ScanBizService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.wallet.service.WalletModelService;
import com.seven.movie.user.mvp.contract.ScanLoginContract;
import com.seven.movie.user.mvp.utils.QRUtils;
import io.reactivex.Observable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\b\u0010\u0014\u001a\u00020\u0015H\u0002J \u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bJ\b\u0010\u001c\u001a\u00020\u0017H\u0002J\u000e\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u0013J\b\u0010\u001f\u001a\u00020\u0017H\u0002J\u000e\u0010 \u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u0013J\u0010\u0010!\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020\u001bH\u0014J\u000e\u0010#\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\bJ\b\u0010%\u001a\u00020\u0017H\u0002J\u0006\u0010&\u001a\u00020\u0017R\u0012\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\tR\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/seven/movie/user/mvp/presenter/ScanLoginPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/user/mvp/contract/ScanLoginContract$Model;", "Lcom/seven/movie/user/mvp/contract/ScanLoginContract$View;", "model", "rootView", "(Lcom/seven/movie/user/mvp/contract/ScanLoginContract$Model;Lcom/seven/movie/user/mvp/contract/ScanLoginContract$View;)V", "brand", "", "Ljava/lang/Integer;", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "mWalletModelService", "Lcom/seven/movie/commonservice/wallet/service/WalletModelService;", "scanBizService", "Lcom/seven/movie/commonservice/user/service/ScanBizService;", "selectPicService", "Lcom/seven/movie/commonservice/lvideo/service/SelectPicService;", "token", "", "checkBrand", "", "checkResult", "", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "checkUserInfo", "decodeResult", l.c, "goCharge", "handleResult", "initParameter", "dataBundle", "login", "action", "refreshUserInfoFromKd", "selectPic", "module_user_hlwRelease"}, k = 1, mv = {1, 4, 0})
@ActivityScope
/* loaded from: classes6.dex */
public final class ScanLoginPresenter extends HLWBasePresenter<ScanLoginContract.Model, ScanLoginContract.View> {
    private Integer brand = -1;
    private PopupWindowService mPopupWindowService;
    private WalletModelService mWalletModelService;
    private ScanBizService scanBizService;
    private SelectPicService selectPicService;
    private String token;

    public static final /* synthetic */ ScanLoginContract.View access$getMRootView$p(ScanLoginPresenter scanLoginPresenter) {
        return (ScanLoginContract.View) scanLoginPresenter.mRootView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public ScanLoginPresenter(@NotNull ScanLoginContract.Model model, @NotNull ScanLoginContract.View rootView) {
        super(model, rootView);
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePresenter
    public void initParameter(@NotNull Intent dataBundle) {
        Intrinsics.checkNotNullParameter(dataBundle, "dataBundle");
        this.mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);
        this.mWalletModelService = (WalletModelService) ARouterUtils.convertServiceForUri(RouterHub.AgentComponent.AGRENT_MODEL_SERVICE);
        Object convertServiceForUri = ARouterUtils.convertServiceForUri(RouterHub.USER_SCAN_MODEL_SERVICEIMPL);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri, "ARouterUtils.convertServ…R_SCAN_MODEL_SERVICEIMPL)");
        this.scanBizService = (ScanBizService) convertServiceForUri;
        Object convertServiceForUri2 = ARouterUtils.convertServiceForUri(RouterHub.UploadComponent.UPLOAD_SELECT_PIC_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri2, "ARouterUtils.convertServ…PLOAD_SELECT_PIC_SERVICE)");
        this.selectPicService = (SelectPicService) convertServiceForUri2;
    }

    public final void selectPic() {
        SelectPicService selectPicService = this.selectPicService;
        if (selectPicService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectPicService");
        }
        selectPicService.selectPic(new SelectPicCallBack() { // from class: com.seven.movie.user.mvp.presenter.ScanLoginPresenter$selectPic$1
            @Override // com.seven.movie.commonservice.lvideo.service.SelectPicCallBack
            public void cancel() {
            }

            @Override // com.seven.movie.commonservice.lvideo.service.SelectPicCallBack
            public void getPicPath(@Nullable String str) {
                String qrcontent = QRUtils.getInstance().decodeQRcode(str);
                boolean z = false;
                if (qrcontent == null || qrcontent.length() == 0) {
                    String decodeQRcodeByZxing = QRUtils.getInstance().decodeQRcodeByZxing(str);
                    if (decodeQRcodeByZxing == null || decodeQRcodeByZxing.length() == 0) {
                        z = true;
                    }
                    if (z) {
                        ScanLoginPresenter.access$getMRootView$p(ScanLoginPresenter.this).showMessage("识别失败");
                        return;
                    }
                    ScanLoginPresenter scanLoginPresenter = ScanLoginPresenter.this;
                    Intrinsics.checkNotNullExpressionValue(qrcontent, "qrcontent");
                    scanLoginPresenter.handleResult(qrcontent);
                    return;
                }
                ScanLoginPresenter.this.handleResult(qrcontent);
            }
        });
    }

    public final void handleResult(@NotNull String result) {
        boolean contains$default;
        Intrinsics.checkNotNullParameter(result, "result");
        Boolean bool = null;
        contains$default = StringsKt__StringsKt.contains$default((CharSequence) result, (CharSequence) ApiConstant.IDENTITYCARD, false, 2, (Object) null);
        if (contains$default) {
            SessionManager sessionManager = SessionManager.getDefault();
            Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
            SessionUser sessionUser = sessionManager.getSessionUser();
            if (sessionUser != null) {
                bool = Boolean.valueOf(sessionUser.isGlobalCanIdentifyCard());
            }
            Intrinsics.checkNotNull(bool);
            if (bool.booleanValue()) {
                ScanBizService scanBizService = this.scanBizService;
                if (scanBizService == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scanBizService");
                }
                V mRootView = this.mRootView;
                Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
                scanBizService.identifyInfo(result, false, ((ScanLoginContract.View) mRootView).getHActivity(), new LoadDialogListener() { // from class: com.seven.movie.user.mvp.presenter.ScanLoginPresenter$handleResult$1
                    @Override // com.seven.movie.commonservice.user.listener.LoadDialogListener
                    public void onError(@NotNull String text) {
                        Intrinsics.checkNotNullParameter(text, "text");
                        ScanLoginPresenter.access$getMRootView$p(ScanLoginPresenter.this).showMessage(text);
                        ScanLoginPresenter.access$getMRootView$p(ScanLoginPresenter.this).clearAndRest();
                    }

                    @Override // com.seven.movie.commonservice.user.listener.LoadDialogListener
                    public void showDialog() {
                        ScanLoginPresenter.access$getMRootView$p(ScanLoginPresenter.this).showLoadingView();
                    }

                    @Override // com.seven.movie.commonservice.user.listener.LoadDialogListener
                    public void hiddenDialog() {
                        ScanLoginPresenter.access$getMRootView$p(ScanLoginPresenter.this).clearAndRest();
                        ScanLoginPresenter.access$getMRootView$p(ScanLoginPresenter.this).hiddenLoading();
                    }
                });
                return;
            }
            ((ScanLoginContract.View) this.mRootView).clearAndRest();
            ((ScanLoginContract.View) this.mRootView).showMessage("识别失败");
            return;
        }
        decodeResult(result);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v12, types: [T, java.lang.String] */
    /* JADX WARN: Unknown variable types count: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void decodeResult(@org.jetbrains.annotations.NotNull java.lang.String r15) {
        /*
            r14 = this;
            java.lang.String r0 = "result"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            kotlin.jvm.internal.Ref$ObjectRef r0 = new kotlin.jvm.internal.Ref$ObjectRef     // Catch: Exception -> 0x00d5
            r0.<init>()     // Catch: Exception -> 0x00d5
            java.net.URL r1 = new java.net.URL     // Catch: Exception -> 0x00d5
            r1.<init>(r15)     // Catch: Exception -> 0x00d5
            java.lang.String r1 = r1.getQuery()     // Catch: Exception -> 0x00d5
            r0.element = r1     // Catch: Exception -> 0x00d5
            T r1 = r0.element     // Catch: Exception -> 0x00d5
            java.lang.String r1 = (java.lang.String) r1     // Catch: Exception -> 0x00d5
            if (r1 == 0) goto L_0x00d9
            T r1 = r0.element     // Catch: Exception -> 0x00d5
            java.lang.String r1 = (java.lang.String) r1     // Catch: Exception -> 0x00d5
            r2 = 2
            java.lang.String r3 = "="
            r4 = 0
            r5 = 0
            if (r1 == 0) goto L_0x002f
            boolean r1 = kotlin.text.StringsKt.contains$default(r1, r3, r4, r2, r5)     // Catch: Exception -> 0x00d5
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)     // Catch: Exception -> 0x00d5
            goto L_0x0030
        L_0x002f:
            r1 = r5
        L_0x0030:
            r1.booleanValue()     // Catch: Exception -> 0x00d5
            T r1 = r0.element     // Catch: Exception -> 0x00d5
            r6 = r1
            java.lang.String r6 = (java.lang.String) r6     // Catch: Exception -> 0x00d5
            java.lang.String[] r7 = new java.lang.String[]{r3}     // Catch: Exception -> 0x00d5
            r8 = 0
            r9 = 0
            r10 = 6
            r11 = 0
            java.util.List r1 = kotlin.text.StringsKt.split$default(r6, r7, r8, r9, r10, r11)     // Catch: Exception -> 0x00d5
            r3 = 1
            java.lang.Object r1 = r1.get(r3)     // Catch: Exception -> 0x00d5
            java.lang.String r1 = (java.lang.String) r1     // Catch: Exception -> 0x00d5
            java.lang.String r6 = "UTF-8"
            java.lang.String r1 = java.net.URLDecoder.decode(r1, r6)     // Catch: Exception -> 0x00d5
            java.lang.String r6 = "URLDecoder.decode(code, \"UTF-8\")"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r6)     // Catch: Exception -> 0x00d5
            kotlin.jvm.internal.Ref$ObjectRef r6 = new kotlin.jvm.internal.Ref$ObjectRef     // Catch: Exception -> 0x00d5
            r6.<init>()     // Catch: Exception -> 0x00d5
            java.lang.String r7 = "a29120hjcb51"
            java.lang.String r1 = com.seven.movie.commonsdk.utils.DesUtil.decrypt(r1, r7)     // Catch: Exception -> 0x00d5
            if (r1 == 0) goto L_0x00cd
            r6.element = r1     // Catch: Exception -> 0x00d5
            T r1 = r6.element     // Catch: Exception -> 0x00d5
            java.lang.String r1 = (java.lang.String) r1     // Catch: Exception -> 0x00d5
            java.lang.String r7 = ":"
            if (r1 == 0) goto L_0x0075
            boolean r1 = kotlin.text.StringsKt.contains$default(r1, r7, r4, r2, r5)     // Catch: Exception -> 0x00d5
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r1)     // Catch: Exception -> 0x00d5
        L_0x0075:
            r5.booleanValue()     // Catch: Exception -> 0x00d5
            T r1 = r6.element     // Catch: Exception -> 0x00d5
            r8 = r1
            java.lang.String r8 = (java.lang.String) r8     // Catch: Exception -> 0x00d5
            java.lang.String[] r9 = new java.lang.String[]{r7}     // Catch: Exception -> 0x00d5
            r10 = 0
            r11 = 0
            r12 = 6
            r13 = 0
            java.util.List r1 = kotlin.text.StringsKt.split$default(r8, r9, r10, r11, r12, r13)     // Catch: Exception -> 0x00d5
            java.lang.Object r2 = r1.get(r4)     // Catch: Exception -> 0x00d5
            java.lang.String r2 = (java.lang.String) r2     // Catch: Exception -> 0x00d5
            int r2 = java.lang.Integer.parseInt(r2)     // Catch: Exception -> 0x00d5
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: Exception -> 0x00d5
            r14.brand = r2     // Catch: Exception -> 0x00d5
            java.lang.Object r1 = r1.get(r3)     // Catch: Exception -> 0x00d5
            java.lang.String r1 = (java.lang.String) r1     // Catch: Exception -> 0x00d5
            r14.token = r1     // Catch: Exception -> 0x00d5
            boolean r1 = r14.checkBrand()     // Catch: Exception -> 0x00d5
            if (r1 == 0) goto L_0x00ab
            r14.checkUserInfo()     // Catch: Exception -> 0x00d5
            goto L_0x00cc
        L_0x00ab:
            com.seven.movie.commonservice.dialog.service.PopupWindowService r1 = r14.mPopupWindowService     // Catch: Exception -> 0x00d5
            if (r1 == 0) goto L_0x00cc
            com.jess.arms.integration.AppManager r2 = com.jess.arms.integration.AppManager.getAppManager()     // Catch: Exception -> 0x00d5
            java.lang.String r3 = "AppManager.getAppManager()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)     // Catch: Exception -> 0x00d5
            android.app.Activity r2 = r2.getTopActivity()     // Catch: Exception -> 0x00d5
            java.lang.String r3 = "授权失败，上传系统地址错误。"
            java.lang.String r4 = "确定"
            com.seven.movie.user.mvp.presenter.ScanLoginPresenter$decodeResult$$inlined$let$lambda$1 r5 = new com.seven.movie.user.mvp.presenter.ScanLoginPresenter$decodeResult$$inlined$let$lambda$1     // Catch: Exception -> 0x00d5
            r5.<init>()     // Catch: Exception -> 0x00d5
            r6 = 0
            r7 = 0
            r1.centerPopupOneConfirm(r2, r3, r4, r5, r6, r7)     // Catch: Exception -> 0x00d5
        L_0x00cc:
            return
        L_0x00cd:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException     // Catch: Exception -> 0x00d5
            java.lang.String r1 = "null cannot be cast to non-null type kotlin.String"
            r0.<init>(r1)     // Catch: Exception -> 0x00d5
            throw r0     // Catch: Exception -> 0x00d5
        L_0x00d5:
            r0 = move-exception
            r0.printStackTrace()
        L_0x00d9:
            V extends com.jess.arms.mvp.IView r0 = r14.mRootView
            com.seven.movie.user.mvp.contract.ScanLoginContract$View r0 = (com.seven.movie.user.mvp.contract.ScanLoginContract.View) r0
            r0.startWithWeb(r15)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.user.mvp.presenter.ScanLoginPresenter.decodeResult(java.lang.String):void");
    }

    private final void checkUserInfo() {
        V mRootView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
        if (StartActivityUtils.isLogin(((ScanLoginContract.View) mRootView).getHActivity(), new View.OnClickListener() { // from class: com.seven.movie.user.mvp.presenter.ScanLoginPresenter$checkUserInfo$login$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ScanLoginPresenter.access$getMRootView$p(ScanLoginPresenter.this).clearAndRest();
            }
        }, new View.OnClickListener() { // from class: com.seven.movie.user.mvp.presenter.ScanLoginPresenter$checkUserInfo$login$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ScanLoginPresenter.access$getMRootView$p(ScanLoginPresenter.this).finish();
                StartActivityUtils.login();
            }
        }, new DialogInterface.OnDismissListener() { // from class: com.seven.movie.user.mvp.presenter.ScanLoginPresenter$checkUserInfo$login$3
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                ScanLoginPresenter.access$getMRootView$p(ScanLoginPresenter.this).clearAndRest();
            }
        })) {
            Integer num = this.brand;
            Intrinsics.checkNotNull(num);
            int intValue = num.intValue();
            String str = this.token;
            Intrinsics.checkNotNull(str);
            ((ScanLoginContract.View) this.mRootView).decodeFinish(intValue, str);
        }
    }

    private final void goCharge() {
        if (!ChannelInfoMgr.getPaySwitch()) {
            ToastUtils.showShort("功能正在维护中，请稍后尝试");
            return;
        }
        refreshUserInfoFromKd();
        StartActivityUtils.promotionVIPBuy();
    }

    private final void refreshUserInfoFromKd() {
        WalletModelService walletModelService = this.mWalletModelService;
        if (walletModelService != null) {
            walletModelService.reflushUserInfoFromKd(composeNoLoading(), new NetModelCallback<Object>() { // from class: com.seven.movie.user.mvp.presenter.ScanLoginPresenter$refreshUserInfoFromKd$1
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(@Nullable String str) {
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onSuccess(@Nullable Object obj) {
                }
            });
        }
    }

    private final boolean checkBrand() {
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "SessionManager.getDefault()");
        SessionBrand sessionBrand = sessionManager.getSessionBrand();
        return Intrinsics.areEqual(this.brand, sessionBrand != null ? Integer.valueOf(sessionBrand.getId()) : null);
    }

    public final void checkResult(int i, int i2, @Nullable Intent intent) {
        if (i != 33052) {
            return;
        }
        if (i2 != -1) {
            if (i2 == 0) {
                Toast.makeText(this.mApplication, "登录取消", 0).show();
            }
        } else if (intent == null) {
            Toast.makeText(this.mApplication, "登录取消", 0).show();
        } else {
            int intExtra = intent.getIntExtra("action", -1);
            if (intExtra == 0) {
                login(0);
            } else if (intExtra == 1) {
                login(1);
            }
        }
    }

    public final void login(int i) {
        String str = this.token;
        if (str != null) {
            Intrinsics.checkNotNull(str);
            Observable<BaseRep<Object>> upVideoLoginTokenBind = ((ScanLoginContract.Model) this.mModel).upVideoLoginTokenBind(str, i);
            V mRootView = this.mRootView;
            Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
            upVideoLoginTokenBind.compose(composeHasLoading(((ScanLoginContract.View) mRootView).getHActivity(), this.mRootView)).subscribe(new ScanLoginPresenter$login$1(this, i));
        }
    }
}
