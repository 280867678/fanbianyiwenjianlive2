package com.seven.movie.lvideo.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import io.reactivex.Observable;
import java.util.List;

public interface FriendListContract$Model extends IModel {
    Observable<BaseRep<List<ShortAuthorRep>>> queryFansList(BasePageReq basePageReq);

    Observable<BaseRep<List<ShortAuthorRep>>> queryFollowerList(BasePageReq basePageReq);
}
