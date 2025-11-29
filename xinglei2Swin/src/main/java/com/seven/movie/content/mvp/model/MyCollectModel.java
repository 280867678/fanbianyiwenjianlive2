package com.seven.movie.content.mvp.model;

import com.jess.arms.di.scope.FragmentScope;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.model.HBaseModel;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.content.bean.DeleteLikeq;
import com.seven.movie.commonservice.content.bean.Likeq;
import com.seven.movie.content.mvp.contract.MyCollectContract$Model;
import com.seven.movie.content.mvp.model.api.Api;
import io.reactivex.Observable;
import javax.inject.Inject;

@FragmentScope
public class MyCollectModel extends HBaseModel implements MyCollectContract$Model {
    @Inject
    public MyCollectModel(IRepositoryManager iRepositoryManager) {
        super(iRepositoryManager);
    }

    public Observable<BaseRep<Boolean>> addLike(Likeq likeq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).addLikes(convertBaseReq(likeq));
    }

    public Observable<BaseRep<Boolean>> removeLikes(DeleteLikeq deleteLikeq) {
        return ((Api) this.mRepositoryManager.obtainRetrofitService(Api.class)).removeLikes(convertBaseReq(deleteLikeq));
    }
}
