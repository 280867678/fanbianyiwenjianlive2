package com.seven.movie.share.mvp.presenter;

import android.os.Bundle;
import com.common.use.util.StringUtils;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.wallet.bean.Sharep;
import com.seven.movie.share.mvp.contract.ShareWebviewContract;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes3.dex */
public class ShareWebviewPresenter extends HLWBasePresenter<ShareWebviewContract.Model, ShareWebviewContract.View> {
    private boolean isActivity;
    private long time;
    private int type;

    @Inject
    public ShareWebviewPresenter(ShareWebviewContract.Model model, ShareWebviewContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        super.init(bundle);
    }

    public void queryShareAddr(String str) {
        ((ShareWebviewContract.Model) this.mModel).queryShareAddr(str).compose(compose(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<Sharep>(this.mApplication) { // from class: com.seven.movie.share.mvp.presenter.ShareWebviewPresenter.1
            public void onSuccessHandler(Sharep sharep) throws Exception {
                if (sharep != null) {
                    ((ShareWebviewContract.View) ((BasePresenter) ShareWebviewPresenter.this).mRootView).shareUrl(StringUtils.emptyString(sharep.getShortAddr()));
                } else {
                    ((ShareWebviewContract.View) ((BasePresenter) ShareWebviewPresenter.this).mRootView).showMessage("分享失败");
                }
            }
        });
    }

    public void initStatus(Bundle bundle) {
        if (bundle != null) {
            this.isActivity = bundle.getBoolean(ApiConstant.IS_ACTIVITY);
            if (bundle != null) {
                this.type = bundle.getInt("type", 0);
            }
            int i = this.type;
            if (i == 1) {
                ((ShareWebviewContract.View) this.mRootView).showPromotion();
            } else if (i == 2) {
                ((ShareWebviewContract.View) this.mRootView).showBuy();
            } else {
                ((ShareWebviewContract.View) this.mRootView).hidePromotionAndBuy();
            }
        }
    }

    public void onRightTitleClick() {
        if (System.currentTimeMillis() - this.time > 2000) {
            this.time = System.currentTimeMillis();
            queryShareAddr(((ShareWebviewContract.View) this.mRootView).getWebviewUrl());
        }
    }

    public void onLeftTitleClick() {
        ((ShareWebviewContract.View) this.mRootView).killMyself();
    }
}
