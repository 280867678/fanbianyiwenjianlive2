package com.seven.movie.pay.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.pay.mvp.model.entity.rep.LiveConfigIncomep;
import io.reactivex.Observable;

public interface WalletNewContract {

    public interface Model extends IModel {
        Observable<BaseRep<LiveConfigIncomep>> getBalanceInfo();
    }

    public interface View extends IView {
        void refreshBalance(String str);

        void setBalance(LiveConfigIncomep liveConfigIncomep);

        void setBalanceConfig(LiveConfigIncomep liveConfigIncomep);

        void showContent(boolean z);
    }
}
