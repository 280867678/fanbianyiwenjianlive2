package com.seven.movie.user.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.user.bean.SendCodeq;
import com.seven.movie.user.mvp.model.entity.req.PasswordForgetq;
import io.reactivex.Observable;

/* loaded from: classes5.dex */
public interface ForgetPasswordContract {

    /* loaded from: classes6.dex */
    public interface Model extends IModel {
        Observable<BaseRep> getSendCode(SendCodeq sendCodeq);

        Observable<BaseRep> passwordForget(PasswordForgetq passwordForgetq);
    }

    /* loaded from: classes6.dex */
    public interface View extends IView {
        boolean isUserVerficationViewNull();

        void modifySuccess();

        void setMobileCountryNum(String str, String str2);

        void setUserVerificationBackground(int i);

        void setUserVerificationEnable(boolean z);

        void setUserVerificationText(String str);
    }
}
