package com.seven.movie.lvideo.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.lvideo.bean.UpUserStat;
import io.reactivex.Observable;

/* loaded from: classes14.dex */
public interface AttentionAndFanContract {

    /* loaded from: classes14.dex */
    public interface Model extends IModel {
        Observable<BaseRep<UpUserStat>> queryUpUserStat(int i);
    }

    /* loaded from: classes14.dex */
    public interface View extends IView {
        void initTittle(UpUserStat upUserStat);

        void setSelect(int i);
    }
}
