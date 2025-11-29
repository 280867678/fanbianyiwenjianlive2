package com.seven.movie.user.mvp.model.dao;

import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.BaseDao;
import com.seven.movie.commonres.entity.Loginp;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import com.seven.movie.commonservice.pay.bean.rep.Promotionp;
import com.seven.movie.commonservice.user.bean.Feedbackq;
import com.seven.movie.commonservice.user.bean.Messagep;
import com.seven.movie.commonservice.user.bean.Messageq;
import com.seven.movie.commonservice.user.bean.SendCodeq;
import com.seven.movie.commonservice.user.bean.UserInfop;
import com.seven.movie.user.mvp.model.api.Api;
import com.seven.movie.user.mvp.model.entity.rep.EveryDayTaskp;
import com.seven.movie.user.mvp.model.entity.rep.FunctionInfoTaskp;
import com.seven.movie.user.mvp.model.entity.rep.RedemptionCodep;
import com.seven.movie.user.mvp.model.entity.rep.RedemptionMyCodep;
import com.seven.movie.user.mvp.model.entity.rep.Redemptionp;
import com.seven.movie.user.mvp.model.entity.req.FastLoginq;
import com.seven.movie.user.mvp.model.entity.req.Loginq;
import com.seven.movie.user.mvp.model.entity.req.PasswordForgetq;
import com.seven.movie.user.mvp.model.entity.req.RedemptionCodeListq;
import com.seven.movie.user.mvp.model.entity.req.Registerq;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes6.dex */
public class UserDao extends BaseDao {
    public UserDao(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    public Observable<BaseRep<Loginp>> login(Loginq loginq) {
        BaseReq<Loginq> baseReq = new BaseReq<>();
        baseReq.setData(loginq);
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).login(baseReq);
    }

    public Observable<BaseRep<UserInfop>> getUserInfo() {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getUserInfo(new BaseReq());
    }

    public Observable<BaseRep<Loginp>> getLogout() {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getLogout(new BaseReq());
    }

    public Observable<BaseRep<Loginp>> fastLogin(FastLoginq fastLoginq) {
        BaseReq<FastLoginq> baseReq = new BaseReq<>();
        baseReq.setData(fastLoginq);
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).fastLogin(baseReq);
    }

    public Observable<BaseRep<Redemptionp>> setRedemptionCode(String str) {
        BaseReq<String> baseReq = new BaseReq<>();
        baseReq.setData(str);
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).setRedemption(baseReq);
    }

    public Observable<BaseRep<List<RedemptionCodep>>> getRedemptionListInfo(BasePageReq<RedemptionCodeListq> basePageReq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryUserRedemption(basePageReq);
    }

    public Observable<BaseRep<List<RedemptionMyCodep>>> queryUserAgentCodes(BasePageReq basePageReq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).queryUserAgentCodes(basePageReq);
    }

    public Observable<BaseRep<Loginp>> registerPhone(Registerq registerq) {
        BaseReq<Registerq> baseReq = new BaseReq<>();
        baseReq.setData(registerq);
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).registerPhone(baseReq);
    }

    public Observable<BaseRep<Boolean>> submitFeedback(Feedbackq feedbackq) {
        BaseReq<Feedbackq> baseReq = new BaseReq<>();
        baseReq.setData(feedbackq);
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).submitFeedback(baseReq);
    }

    public Observable<BaseRep> passwordForget(PasswordForgetq passwordForgetq) {
        BaseReq<PasswordForgetq> baseReq = new BaseReq<>();
        baseReq.setData(passwordForgetq);
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).passwordForget(baseReq);
    }

    public Observable<BaseRep> getSendCode(SendCodeq sendCodeq) {
        BaseReq<SendCodeq> baseReq = new BaseReq<>();
        baseReq.setData(sendCodeq);
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getSendCode(baseReq);
    }

    public Observable<BaseRep<Messagep>> getMessage(Messageq messageq) {
        BaseReq<Messageq> baseReq = new BaseReq<>();
        baseReq.setData(messageq);
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getMessage(baseReq);
    }

    public Observable<BaseRep<List<Promotionp>>> getPromotions(BasePageReq basePageReq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getPromotionInfos(basePageReq);
    }

    public Observable<BaseRep<FunctionInfoTaskp>> getFunctionInfo() {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getFunctionInfo(new BaseReq());
    }

    public Observable<BaseRep<List<EveryDayTaskp>>> getEveryDayTaskInfo() {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getQueryTask(new BaseReq());
    }

    public Observable<BaseRep<List<PVideoPage>>> getHistoryInfo(BasePageReq<Integer> basePageReq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).getHistoryInfo(basePageReq);
    }

    public Observable<BaseRep> deleteHistoryInfo(String str) {
        BaseReq<String> baseReq = new BaseReq<>();
        baseReq.setData(str);
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).deleteHistoryInfo(baseReq);
    }
}
