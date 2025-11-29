package com.seven.movie.content.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.content.bean.DeleteLikeq;
import com.seven.movie.commonservice.content.bean.Likeq;
import io.reactivex.Observable;

public interface MyCollectContract$Model extends IModel {
    Observable<BaseRep<Boolean>> addLike(Likeq likeq);

    Observable<BaseRep<Boolean>> removeLikes(DeleteLikeq deleteLikeq);
}
