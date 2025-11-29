package com.seven.movie.lvideo.mvp.model;

import com.jess.arms.di.scope.FragmentScope;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.lvideo.bean.UpUserStat;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.lvideo.mvp.contract.UpInfoFragmentContract$Model;
import com.seven.movie.lvideo.mvp.model.api.Api;
import io.reactivex.Observable;
import javax.inject.Inject;

@FragmentScope
public class UpInfoFragmentModel extends HBaseModel implements UpInfoFragmentContract$Model {
    @Inject
    public UpInfoFragmentModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    public Observable<BaseRep<UpUserStat>> queryUpUserStat(int i) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).upUserStat(convertBaseReq(Integer.valueOf(i)));
    }

    public Observable<BaseRep<String>> subscribeUpUser(int i) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).subscribeUpUser(convertBaseReq(Integer.valueOf(i)));
    }

    public Observable<BaseRep<String>> unsubscribeUpUser(int i) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).unsubscribeUpUser(convertBaseReq(Integer.valueOf(i)));
    }

    public Observable<BaseRep<ShortAuthorRep>> queryUpUserInfo(int i) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).upUserInfo(convertBaseReq(Integer.valueOf(i)));
    }
}
