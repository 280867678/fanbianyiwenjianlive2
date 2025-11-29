package com.seven.movie.user.mvp.presenter;

import android.content.Intent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.lvideo.service.SelectPicCallBack;
import com.seven.movie.commonservice.lvideo.service.SelectPicService;
import com.seven.movie.commonservice.systemsetting.service.SystemSettingModelService;
import com.seven.movie.commonservice.user.listener.LoadDialogListener;
import com.seven.movie.commonservice.user.service.ScanBizService;
import com.seven.movie.commonservice.user.service.UserModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.user.mvp.contract.ScanIdentifyCardContract;
import com.seven.movie.user.mvp.utils.QRUtils;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\bJ\u0012\u0010\u001b\u001a\u00020\u00172\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\u0006\u0010\u001e\u001a\u00020\u0017R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\t\"\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001f"}, m104d2 = {"Lcom/seven/movie/user/mvp/presenter/ScanIdentifyCardPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/user/mvp/contract/ScanIdentifyCardContract$Model;", "Lcom/seven/movie/user/mvp/contract/ScanIdentifyCardContract$View;", "model", "rootView", "(Lcom/seven/movie/user/mvp/contract/ScanIdentifyCardContract$Model;Lcom/seven/movie/user/mvp/contract/ScanIdentifyCardContract$View;)V", "isIdentify", "", "()Z", "setIdentify", "(Z)V", "mLVideoModelService", "Lcom/seven/movie/commonservice/lvideo/service/LVideoModelService;", "mSystemSettingModelService", "Lcom/seven/movie/commonservice/systemsetting/service/SystemSettingModelService;", "scanBizService", "Lcom/seven/movie/commonservice/user/service/ScanBizService;", "selectPicService", "Lcom/seven/movie/commonservice/lvideo/service/SelectPicService;", "userModelService", "Lcom/seven/movie/commonservice/user/service/UserModelService;", "identifyInfo", "", "text", "", "isShutActivity", "init", "dataIntent", "Landroid/content/Intent;", "initPic", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
@ActivityScope
/* loaded from: classes6.dex */
public final class ScanIdentifyCardPresenter extends HLWBasePresenter<ScanIdentifyCardContract.Model, ScanIdentifyCardContract.View> {
    private boolean isIdentify;
    private LVideoModelService mLVideoModelService;
    private SystemSettingModelService mSystemSettingModelService;
    private ScanBizService scanBizService;
    private SelectPicService selectPicService;
    private UserModelService userModelService;

    public static final /* synthetic */ ScanIdentifyCardContract.View access$getMRootView$p(ScanIdentifyCardPresenter scanIdentifyCardPresenter) {
        return (ScanIdentifyCardContract.View) scanIdentifyCardPresenter.mRootView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public ScanIdentifyCardPresenter(@NotNull ScanIdentifyCardContract.Model model, @NotNull ScanIdentifyCardContract.View rootView) {
        super(model, rootView);
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    public final boolean isIdentify() {
        return this.isIdentify;
    }

    public final void setIdentify(boolean z) {
        this.isIdentify = z;
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(@Nullable Intent intent) {
        super.init(intent);
        Object convertServiceForUri = ARouterUtils.convertServiceForUri(RouterHub.UploadComponent.UPLOAD_SELECT_PIC_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri, "ARouterUtils.convertServ…PLOAD_SELECT_PIC_SERVICE)");
        this.selectPicService = (SelectPicService) convertServiceForUri;
        Object convertServiceForUri2 = ARouterUtils.convertServiceForUri(RouterHub.USER_MODEL_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri2, "ARouterUtils.convertServ…erHub.USER_MODEL_SERVICE)");
        this.userModelService = (UserModelService) convertServiceForUri2;
        Object convertServiceForUri3 = ARouterUtils.convertServiceForUri(RouterHub.SystemSettingComponent.SYSTEM_SETTING_MODEL_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri3, "ARouterUtils.convertServ…EM_SETTING_MODEL_SERVICE)");
        this.mSystemSettingModelService = (SystemSettingModelService) convertServiceForUri3;
        Object convertServiceForUri4 = ARouterUtils.convertServiceForUri(RouterHub.LittleVideoComponent.LVIDEO_MODEL_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri4, "ARouterUtils.convertServ…ent.LVIDEO_MODEL_SERVICE)");
        this.mLVideoModelService = (LVideoModelService) convertServiceForUri4;
        Object convertServiceForUri5 = ARouterUtils.convertServiceForUri(RouterHub.USER_SCAN_MODEL_SERVICEIMPL);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri5, "ARouterUtils.convertServ…R_SCAN_MODEL_SERVICEIMPL)");
        this.scanBizService = (ScanBizService) convertServiceForUri5;
        Boolean valueOf = intent != null ? Boolean.valueOf(intent.hasExtra(ApiConstant.IS_IDENTIFY_CARD_LOGIN)) : null;
        Intrinsics.checkNotNull(valueOf);
        if (valueOf.booleanValue()) {
            this.isIdentify = intent.getBooleanExtra(ApiConstant.IS_IDENTIFY_CARD_LOGIN, false);
            if (this.isIdentify) {
                ((ScanIdentifyCardContract.View) this.mRootView).setTitle("身份卡登陆");
            } else {
                ((ScanIdentifyCardContract.View) this.mRootView).setTitle("使用身份卡找回账号");
            }
        }
    }

    public final void initPic() {
        SelectPicService selectPicService = this.selectPicService;
        if (selectPicService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectPicService");
        }
        selectPicService.selectPic(new SelectPicCallBack() { // from class: com.seven.movie.user.mvp.presenter.ScanIdentifyCardPresenter$initPic$1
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
                        ScanIdentifyCardPresenter.access$getMRootView$p(ScanIdentifyCardPresenter.this).showMessage("识别失败");
                        return;
                    }
                    ScanIdentifyCardPresenter scanIdentifyCardPresenter = ScanIdentifyCardPresenter.this;
                    Intrinsics.checkNotNullExpressionValue(qrcontent, "qrcontent");
                    scanIdentifyCardPresenter.identifyInfo(qrcontent, ScanIdentifyCardPresenter.this.isIdentify());
                    return;
                }
                ScanIdentifyCardPresenter scanIdentifyCardPresenter2 = ScanIdentifyCardPresenter.this;
                scanIdentifyCardPresenter2.identifyInfo(qrcontent, scanIdentifyCardPresenter2.isIdentify());
            }
        });
    }

    public final void identifyInfo(@NotNull String text, boolean z) {
        Intrinsics.checkNotNullParameter(text, "text");
        ScanBizService scanBizService = this.scanBizService;
        if (scanBizService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanBizService");
        }
        V mRootView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
        scanBizService.identifyInfo(text, z, ((ScanIdentifyCardContract.View) mRootView).getHActivity(), new LoadDialogListener() { // from class: com.seven.movie.user.mvp.presenter.ScanIdentifyCardPresenter$identifyInfo$1
            @Override // com.seven.movie.commonservice.user.listener.LoadDialogListener
            public void onError(@NotNull String text2) {
                Intrinsics.checkNotNullParameter(text2, "text");
                ScanIdentifyCardPresenter.access$getMRootView$p(ScanIdentifyCardPresenter.this).showMessage(text2);
            }

            @Override // com.seven.movie.commonservice.user.listener.LoadDialogListener
            public void showDialog() {
                ScanIdentifyCardPresenter.access$getMRootView$p(ScanIdentifyCardPresenter.this).showLoadingView();
            }

            @Override // com.seven.movie.commonservice.user.listener.LoadDialogListener
            public void hiddenDialog() {
                ScanIdentifyCardPresenter.access$getMRootView$p(ScanIdentifyCardPresenter.this).hiddenLoading();
            }
        });
    }
}
