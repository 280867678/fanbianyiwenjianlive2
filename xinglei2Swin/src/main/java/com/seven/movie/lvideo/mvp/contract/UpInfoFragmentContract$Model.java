package com.seven.movie.lvideo.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.lvideo.bean.UpUserStat;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import io.reactivex.Observable;

public interface UpInfoFragmentContract$Model extends IModel {
    Observable<BaseRep<ShortAuthorRep>> queryUpUserInfo(int i);

    Observable<BaseRep<UpUserStat>> queryUpUserStat(int i);

    Observable<BaseRep<String>> subscribeUpUser(int i);

    Observable<BaseRep<String>> unsubscribeUpUser(int i);
}
