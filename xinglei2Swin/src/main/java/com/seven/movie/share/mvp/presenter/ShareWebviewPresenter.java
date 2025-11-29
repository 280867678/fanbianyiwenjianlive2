package com.seven.movie.share.mvp.presenter;

import android.os.Bundle;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.share.mvp.contract.ShareWebviewContract.Model;
import com.seven.movie.share.mvp.contract.ShareWebviewContract.View;
import javax.inject.Inject;

@FragmentScope
public class ShareWebviewPresenter extends HLWBasePresenter<Model, View> {
    private boolean isActivity;
    private long time;
    private int type;

    @Inject
    public ShareWebviewPresenter(Model model, View view) {
        super(model, view);
    }

    public void init(Bundle bundle) {
        super.init(bundle);
    }

    public void queryShareAddr(String str) {
        ((Model) this.mModel).queryShareAddr(str).compose(compose(this.mApplication, this.mRootView)).subscribe(new ShareWebviewPresenter$1(this, this.mApplication));
    }

    public void initStatus(Bundle bundle) {
        if (bundle != null) {
            this.isActivity = bundle.getBoolean(ApiConstant.IS_ACTIVITY);
            if (bundle != null) {
                this.type = bundle.getInt("type", 0);
            }
            bundle = this.type;
            if (bundle == 1) {
                ((View) this.mRootView).showPromotion();
            } else if (bundle == 2) {
                ((View) this.mRootView).showBuy();
            } else {
                ((View) this.mRootView).hidePromotionAndBuy();
            }
        }
    }

    public void onRightTitleClick() {
        if (System.currentTimeMillis() - this.time > 2000) {
            this.time = System.currentTimeMillis();
            queryShareAddr(((View) this.mRootView).getWebviewUrl());
        }
    }

    public void onLeftTitleClick() {
        ((View) this.mRootView).killMyself();
    }
}
