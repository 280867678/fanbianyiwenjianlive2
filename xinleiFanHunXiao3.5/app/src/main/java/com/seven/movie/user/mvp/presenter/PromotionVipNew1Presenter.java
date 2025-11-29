package com.seven.movie.user.mvp.presenter;

import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Bundle;
import com.common.use.util.ImageUtils;
import com.jess.arms.p047di.scope.FragmentScope;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonres.utils.BitmapUtil;
import com.seven.movie.commonres.utils.CopyUtils;
import com.seven.movie.commonres.utils.ShareUtils;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.common.BizCallback;
import com.seven.movie.commonservice.share.service.ShareBizService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.user.mvp.contract.PromotionVipNew1Contract;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@FragmentScope
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0006\u0010\t\u001a\u00020\nJ\u0012\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0006\u0010\u000e\u001a\u00020\nJ\u0006\u0010\u000f\u001a\u00020\nR\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m104d2 = {"Lcom/seven/movie/user/mvp/presenter/PromotionVipNew1Presenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/user/mvp/contract/PromotionVipNew1Contract$Model;", "Lcom/seven/movie/user/mvp/contract/PromotionVipNew1Contract$View;", "model", "rootView", "(Lcom/seven/movie/user/mvp/contract/PromotionVipNew1Contract$Model;Lcom/seven/movie/user/mvp/contract/PromotionVipNew1Contract$View;)V", "mShareBizService", "Lcom/seven/movie/commonservice/share/service/ShareBizService;", "copyShareAdr", "", "init", "dataBundle", "Landroid/os/Bundle;", "initData", "saveQrcode", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class PromotionVipNew1Presenter extends HLWBasePresenter<PromotionVipNew1Contract.Model, PromotionVipNew1Contract.View> {
    private ShareBizService mShareBizService;

    public static final /* synthetic */ PromotionVipNew1Contract.View access$getMRootView$p(PromotionVipNew1Presenter promotionVipNew1Presenter) {
        return (PromotionVipNew1Contract.View) promotionVipNew1Presenter.mRootView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public PromotionVipNew1Presenter(@NotNull PromotionVipNew1Contract.Model model, @NotNull PromotionVipNew1Contract.View rootView) {
        super(model, rootView);
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(@Nullable Bundle bundle) {
        super.init(bundle);
        this.mShareBizService = (ShareBizService) ARouterUtils.convertServiceForUri(RouterHub.ShareComponent.BIZ);
        initData();
    }

    public final void initData() {
        int dip2px = ArmsUtils.dip2px(this.mApplication, 120.0f);
        ShareBizService shareBizService = this.mShareBizService;
        if (shareBizService != null) {
            shareBizService.fetchShareQrcode(new BizCallback<Bitmap>() { // from class: com.seven.movie.user.mvp.presenter.PromotionVipNew1Presenter$initData$1
                @Override // com.seven.movie.commonservice.common.BizCallback
                public /* synthetic */ void onError() {
                    BizCallback.CC.$default$onError(this);
                }

                @Override // com.seven.movie.commonservice.common.BizCallback
                public /* synthetic */ void onError(int i) {
                    BizCallback.CC.$default$onError(this, i);
                }

                @Override // com.seven.movie.commonservice.common.BizCallback
                public /* synthetic */ void onError(String str) {
                    BizCallback.CC.$default$onError(this, str);
                }

                @Override // com.seven.movie.commonservice.common.BizCallback
                public /* synthetic */ void onProgress() {
                    BizCallback.CC.$default$onProgress(this);
                }

                @Override // com.seven.movie.commonservice.common.BizCallback
                public /* synthetic */ void onSuccess() {
                    BizCallback.CC.$default$onSuccess(this);
                }

                public void onSuccess(@NotNull Bitmap data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    PromotionVipNew1Presenter.access$getMRootView$p(PromotionVipNew1Presenter.this).showQrCode(data);
                }
            }, dip2px);
        }
    }

    public final void copyShareAdr() {
        ShareBizService shareBizService = this.mShareBizService;
        if (shareBizService != null) {
            shareBizService.fetchShareAdr(new BizCallback<String>() { // from class: com.seven.movie.user.mvp.presenter.PromotionVipNew1Presenter$copyShareAdr$1
                @Override // com.seven.movie.commonservice.common.BizCallback
                public /* synthetic */ void onError() {
                    BizCallback.CC.$default$onError(this);
                }

                @Override // com.seven.movie.commonservice.common.BizCallback
                public /* synthetic */ void onError(int i) {
                    BizCallback.CC.$default$onError(this, i);
                }

                @Override // com.seven.movie.commonservice.common.BizCallback
                public /* synthetic */ void onError(String str) {
                    BizCallback.CC.$default$onError(this, str);
                }

                @Override // com.seven.movie.commonservice.common.BizCallback
                public /* synthetic */ void onProgress() {
                    BizCallback.CC.$default$onProgress(this);
                }

                @Override // com.seven.movie.commonservice.common.BizCallback
                public /* synthetic */ void onSuccess() {
                    BizCallback.CC.$default$onSuccess(this);
                }

                public void onSuccess(@NotNull String data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    PromotionVipNew1Contract.View mRootView = PromotionVipNew1Presenter.access$getMRootView$p(PromotionVipNew1Presenter.this);
                    Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
                    CopyUtils.copyText(mRootView.getHActivity(), ShareUtils.getShareContent(data), "复制成功，您可以发给好友了");
                }
            });
        }
    }

    public final void saveQrcode() {
        ShareBizService shareBizService = this.mShareBizService;
        if (shareBizService != null) {
            shareBizService.generateQrcodeImg(new BizCallback<String>() { // from class: com.seven.movie.user.mvp.presenter.PromotionVipNew1Presenter$saveQrcode$1
                @Override // com.seven.movie.commonservice.common.BizCallback
                public /* synthetic */ void onError() {
                    BizCallback.CC.$default$onError(this);
                }

                @Override // com.seven.movie.commonservice.common.BizCallback
                public /* synthetic */ void onError(String str) {
                    BizCallback.CC.$default$onError(this, str);
                }

                @Override // com.seven.movie.commonservice.common.BizCallback
                public /* synthetic */ void onSuccess() {
                    BizCallback.CC.$default$onSuccess(this);
                }

                @Override // com.seven.movie.commonservice.common.BizCallback
                public void onProgress() {
                    PromotionVipNew1Presenter.access$getMRootView$p(PromotionVipNew1Presenter.this).showLoadingDialog();
                }

                public void onSuccess(@NotNull String data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    Bitmap bitmap = ImageUtils.getBitmap(data);
                    PromotionVipNew1Contract.View mRootView = PromotionVipNew1Presenter.access$getMRootView$p(PromotionVipNew1Presenter.this);
                    Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
                    Activity hActivity = mRootView.getHActivity();
                    Intrinsics.checkNotNull(bitmap);
                    BitmapUtil.save2Album(hActivity, bitmap);
                    PromotionVipNew1Presenter.access$getMRootView$p(PromotionVipNew1Presenter.this).hiddenDialog();
                }

                @Override // com.seven.movie.commonservice.common.BizCallback
                public void onError(int i) {
                    PromotionVipNew1Presenter.access$getMRootView$p(PromotionVipNew1Presenter.this).hiddenDialog();
                }
            });
        }
    }
}
