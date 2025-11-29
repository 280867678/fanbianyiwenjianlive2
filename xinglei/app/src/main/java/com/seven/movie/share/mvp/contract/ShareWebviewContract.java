package com.seven.movie.share.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.wallet.bean.Sharep;
import io.reactivex.Observable;

/* loaded from: classes3.dex */
public interface ShareWebviewContract {

    /* loaded from: classes3.dex */
    public interface Model extends IModel {
        Observable<BaseRep<Sharep>> queryShareAddr(String str);
    }

    /* loaded from: classes3.dex */
    public interface View extends IView {
        String getWebviewUrl();

        void hidePromotionAndBuy();

        void onLeftTitleClickEvent();

        void shareUrl(String str);

        void showBuy();

        void showPromotion();
    }
}
