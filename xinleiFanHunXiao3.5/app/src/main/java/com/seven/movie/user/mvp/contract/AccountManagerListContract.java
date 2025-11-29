package com.seven.movie.user.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.api.BaseRep;
import io.reactivex.Observable;

/* loaded from: classes6.dex */
public interface AccountManagerListContract {

    /* loaded from: classes6.dex */
    public interface Model extends IModel {
        Observable<BaseRep> updateUserGender(String str);
    }

    /* loaded from: classes6.dex */
    public interface View extends IView {
        void initData();

        void setCountryCodeText(String str, String str2);

        void setGender(String str);

        void setNoGender();

        void showGenderRedPoint(boolean z);
    }
}
