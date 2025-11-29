package com.seven.movie.user.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commondata.entity.rep.SignUpq;
import com.seven.movie.commonres.entity.Loginp;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.user.bean.PhoneCheckq;
import com.seven.movie.commonservice.user.bean.SendCodeq;
import com.seven.movie.commonservice.user.bean.UserInfop;
import com.seven.movie.user.mvp.model.entity.rep.PhoneCheckp;
import com.seven.movie.user.mvp.model.entity.rep.SignUpBeforep;
import com.seven.movie.user.mvp.model.entity.req.FastLoginq;
import com.seven.movie.user.mvp.model.entity.req.Loginq;
import com.seven.movie.user.mvp.model.entity.req.Registerq;
import io.reactivex.Observable;

/* loaded from: classes5.dex */
public interface LoginRegisterContract {

    /* loaded from: classes6.dex */
    public interface Model extends IModel {
        Observable<BaseRep<SignUpBeforep>> checkBeforeSignUp(SignUpq signUpq);

        Observable<BaseRep<Loginp>> faseLogin(FastLoginq fastLoginq);

        Observable<BaseRep> getSendCode(SendCodeq sendCodeq);

        Observable<BaseRep<UserInfop>> getUserInfo();

        Observable<BaseRep<PhoneCheckp>> isPhoneNum(PhoneCheckq phoneCheckq);

        Observable<BaseRep<Loginp>> login(Loginq loginq);

        Observable<BaseRep<Loginp>> registerPhone(Registerq registerq);
    }

    /* loaded from: classes6.dex */
    public interface View extends IView {
        String getAppInvitationCode();

        String getContryCode();

        String getInvitationCode();

        String getLoginCountryCode();

        String getLoginMobileNum();

        String getMobileNum();

        String getRegisterInvitation();

        String getVerficationCountry();

        String getVerficationCountryCode();

        void hideTitleRightText();

        void initLoginView();

        void initNoticePop();

        void initRegisterView();

        void initVerficationView();

        void isLoginPhoneRigster();

        void isLoginVerficationCodeEnable(boolean z);

        void isPhoneSuccess(PhoneCheckp phoneCheckp);

        void isVerficationCodeEnable(boolean z);

        void lunchActivity();

        void lunchLoginToRegister();

        void lunchRegisterToLogin();

        void lunchRegisterToVerfication();

        void lunchVerficationToRegister();

        void setLoginCountry(String str);

        void setLoginCountryCode(String str);

        void setLoginVerficationCodeText(String str);

        void setRegisterCountry(String str);

        void setRegisterCountryCode(String str);

        void setVerficationCodeText(String str);

        void showLoginView();

        void showRegisterView();

        void showVerficaitonView();
    }
}
