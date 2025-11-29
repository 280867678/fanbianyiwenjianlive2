package com.seven.movie.user.mvp.model;

import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commondata.entity.rep.SignUpq;
import com.seven.movie.commonres.entity.Loginp;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.user.bean.PhoneCheckq;
import com.seven.movie.commonservice.user.bean.SendCodeq;
import com.seven.movie.commonservice.user.bean.UserInfop;
import com.seven.movie.user.mvp.contract.LoginRegisterContract;
import com.seven.movie.user.mvp.model.api.Api;
import com.seven.movie.user.mvp.model.dao.UserDao;
import com.seven.movie.user.mvp.model.entity.rep.PhoneCheckp;
import com.seven.movie.user.mvp.model.entity.rep.SignUpBeforep;
import com.seven.movie.user.mvp.model.entity.req.FastLoginq;
import com.seven.movie.user.mvp.model.entity.req.Loginq;
import com.seven.movie.user.mvp.model.entity.req.Registerq;
import io.reactivex.Observable;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes6.dex */
public class LoginRegisterModel extends HBaseModel implements LoginRegisterContract.Model {
    UserDao mUserDao;

    @Inject
    public LoginRegisterModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
        this.mUserDao = new UserDao(iRepositoryManager);
    }

    @Override // com.seven.movie.user.mvp.contract.LoginRegisterContract.Model
    public Observable<BaseRep<PhoneCheckp>> isPhoneNum(PhoneCheckq phoneCheckq) {
        BaseReq<PhoneCheckq> baseReq = new BaseReq<>();
        baseReq.setData(phoneCheckq);
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).isPhoneCheck(baseReq);
    }

    @Override // com.seven.movie.user.mvp.contract.LoginRegisterContract.Model
    public Observable<BaseRep> getSendCode(SendCodeq sendCodeq) {
        return this.mUserDao.getSendCode(sendCodeq);
    }

    @Override // com.seven.movie.user.mvp.contract.LoginRegisterContract.Model
    public Observable<BaseRep<Loginp>> registerPhone(Registerq registerq) {
        return this.mUserDao.registerPhone(registerq);
    }

    @Override // com.seven.movie.user.mvp.contract.LoginRegisterContract.Model
    public Observable<BaseRep<UserInfop>> getUserInfo() {
        return this.mUserDao.getUserInfo();
    }

    @Override // com.seven.movie.user.mvp.contract.LoginRegisterContract.Model
    public Observable<BaseRep<Loginp>> login(Loginq loginq) {
        return this.mUserDao.login(loginq);
    }

    @Override // com.seven.movie.user.mvp.contract.LoginRegisterContract.Model
    public Observable<BaseRep<Loginp>> faseLogin(FastLoginq fastLoginq) {
        return this.mUserDao.fastLogin(fastLoginq);
    }

    @Override // com.seven.movie.user.mvp.contract.LoginRegisterContract.Model
    public Observable<BaseRep<SignUpBeforep>> checkBeforeSignUp(SignUpq signUpq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).checkBeforeSignUp(convertBaseReq(signUpq));
    }
}
