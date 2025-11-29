package com.seven.movie.agent.mvp.contract;

import android.text.Editable;
import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.agent.mvp.model.rep.AccountExistp;
import com.seven.movie.agent.mvp.model.req.CountryInfoq;
import com.seven.movie.commondata.entity.rep.PromotionOTCTp;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.wallet.bean.CashConfigp;
import io.reactivex.Observable;

/* loaded from: classes8.dex */
public interface MyCashContract {

    /* loaded from: classes9.dex */
    public interface Model extends IModel {
        Observable<BaseRep<AccountExistp>> getAccount(CountryInfoq countryInfoq);

        Observable<BaseRep<PromotionOTCTp>> getPromotionOTCToken();

        Observable<BaseRep<CashConfigp>> queryWithDrawConfig();

        Observable<BaseRep<String>> withdraw(int i, String str, String str2, String str3);
    }

    /* loaded from: classes9.dex */
    public interface View extends IView {
        void disimissDialog();

        String getAmount();

        String getCountryCode();

        String getPotato();

        void hideInputAmount();

        void hidePotatoClear();

        void refreshSysConfig();

        void setAccountSuccess();

        void setBalance(String str);

        void setCountry(String str);

        void setCountryCode(String str);

        void setInputAmount(int i);

        void setValue(CashConfigp cashConfigp);

        void showInputAmount(Editable editable);

        void showPotatoClear();

        void startOTCActivity();
    }
}
