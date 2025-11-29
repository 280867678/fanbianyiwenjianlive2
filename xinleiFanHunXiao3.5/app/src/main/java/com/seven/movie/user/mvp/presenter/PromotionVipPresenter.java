package com.seven.movie.user.mvp.presenter;

import android.graphics.Bitmap;
import android.os.Bundle;
import com.common.use.util.ImageUtils;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.ActivityScope;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonres.utils.BitmapUtil;
import com.seven.movie.commonres.utils.CopyUtils;
import com.seven.movie.commonres.utils.ShareUtils;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.BizCallback;
import com.seven.movie.commonservice.share.service.ShareBizService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.user.mvp.contract.PromotionVipContract;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes6.dex */
public class PromotionVipPresenter extends HLWBasePresenter<PromotionVipContract.Model, PromotionVipContract.View> {
    private ShareBizService mShareBizService;

    @Inject
    public PromotionVipPresenter(PromotionVipContract.Model model, PromotionVipContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        super.init(bundle);
        this.mShareBizService = (ShareBizService) ARouterUtils.convertServiceForUri(RouterHub.ShareComponent.BIZ);
        if (!SessionManager.getDefault().isSystemStartup()) {
            ((PromotionVipContract.View) this.mRootView).showErrorView();
        } else {
            initData();
        }
    }

    private void initData() {
        this.mShareBizService.fetchShareQrcode(new BizCallback<Bitmap>() { // from class: com.seven.movie.user.mvp.presenter.PromotionVipPresenter.1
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

            public void onSuccess(Bitmap bitmap) {
                ((PromotionVipContract.View) ((BasePresenter) PromotionVipPresenter.this).mRootView).showQrCode(bitmap);
            }
        }, ArmsUtils.dip2px(this.mApplication, 120.0f));
        ((PromotionVipContract.View) this.mRootView).showInvitationCode(SessionManager.getDefault().getInvitationCode());
        SessionBrand sessionBrand = SessionManager.getDefault().getSessionBrand();
        SessionUser sessionUser = SessionManager.getDefault().getSessionUser();
        if (SessionManager.getDefault().isMoneyVipPermissions()) {
            if (sessionBrand.getVipDays() == 0 && sessionBrand.getNonVipDays() == 0) {
                ((PromotionVipContract.View) this.mRootView).showNoInvitationInterest(sessionBrand.getH5Url());
            } else {
                ((PromotionVipContract.View) this.mRootView).showVipInvitationInterest(sessionBrand.getNonVipDays(), sessionUser.getShareExprireTime(), sessionBrand.getVipDays());
            }
        } else if (SessionManager.getDefault().isPromotion()) {
            if (sessionBrand.getTotalDays() == 0) {
                ((PromotionVipContract.View) this.mRootView).showNoInvitationInterest(sessionBrand.getH5Url());
            } else {
                ((PromotionVipContract.View) this.mRootView).showNormalInvitationInterest(sessionBrand.getTotalDays());
            }
        } else if (sessionBrand.getNonVipDays() == 0) {
            ((PromotionVipContract.View) this.mRootView).showNoInvitationInterest(sessionBrand.getH5Url());
        } else {
            ((PromotionVipContract.View) this.mRootView).showNormalInvitationInterest(sessionBrand.getNonVipDays());
        }
        ((PromotionVipContract.View) this.mRootView).showShareInterest(String.format("分享1人送%d天『VIP』 可无限叠加", Integer.valueOf(sessionUser.getPromoteNum1())));
    }

    public void copyShareAdr() {
        this.mShareBizService.fetchShareAdr(new BizCallback<String>() { // from class: com.seven.movie.user.mvp.presenter.PromotionVipPresenter.2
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

            public void onSuccess(String str) {
                CopyUtils.copyText(((PromotionVipContract.View) ((BasePresenter) PromotionVipPresenter.this).mRootView).getHActivity(), ShareUtils.getShareContent(str), "复制成功，您可以发给好友了");
            }
        });
    }

    public void saveQrcode() {
        this.mShareBizService.generateQrcodeImg(new BizCallback<String>() { // from class: com.seven.movie.user.mvp.presenter.PromotionVipPresenter.3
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
                ((PromotionVipContract.View) ((BasePresenter) PromotionVipPresenter.this).mRootView).showLoadingDialog();
            }

            public void onSuccess(String str) {
                BitmapUtil.save2Album(((PromotionVipContract.View) ((BasePresenter) PromotionVipPresenter.this).mRootView).getHActivity(), ImageUtils.getBitmap(str));
                ((PromotionVipContract.View) ((BasePresenter) PromotionVipPresenter.this).mRootView).hiddenDialog();
            }

            @Override // com.seven.movie.commonservice.common.BizCallback
            public void onError(int i) {
                ((PromotionVipContract.View) ((BasePresenter) PromotionVipPresenter.this).mRootView).hiddenDialog();
            }
        });
    }

    public void copyInvitationCode() {
        CopyUtils.copyText(((PromotionVipContract.View) this.mRootView).getHActivity(), SessionManager.getDefault().getInvitationCode(), "复制成功");
    }
}
