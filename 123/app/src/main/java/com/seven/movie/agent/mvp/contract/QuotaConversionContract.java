package com.seven.movie.agent.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.seven.movie.common.mvp.IPageView;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.wallet.bean.QuotaConversionWalletp;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes8.dex */
public interface QuotaConversionContract {

    /* loaded from: classes9.dex */
    public interface Model extends IModel {
        Observable<BaseRep<List<QuotaConversionWalletp>>> queryGameWallet();

        Observable<BaseRep> setAutoTransfer(Integer num);

        Observable<BaseRep<QuotaConversionWalletp>> syncGameWallet(Integer num);
    }

    /* loaded from: classes.dex */
    public interface View extends IPageView {
        void dismissLoading();

        void showLoading();
    }
}
