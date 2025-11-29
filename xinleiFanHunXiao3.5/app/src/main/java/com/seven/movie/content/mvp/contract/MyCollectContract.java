package com.seven.movie.content.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.content.bean.DeleteLikeq;
import com.seven.movie.commonservice.content.bean.Likeq;
import io.reactivex.Observable;

/* loaded from: classes11.dex */
public interface MyCollectContract {

    /* loaded from: classes11.dex */
    public interface Model extends IModel {
        Observable<BaseRep<Boolean>> addLike(Likeq likeq);

        Observable<BaseRep<Boolean>> removeLikes(DeleteLikeq deleteLikeq);
    }

    /* loaded from: classes.dex */
    public interface View extends IView {
    }
}
