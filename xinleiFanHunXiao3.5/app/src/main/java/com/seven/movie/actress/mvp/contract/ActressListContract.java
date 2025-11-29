package com.seven.movie.actress.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.seven.movie.common.mvp.IPageView;
import com.seven.movie.commonservice.actress.bean.PActress;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.player.mvp.model.entity.req.AvQueryBean;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes8.dex */
public interface ActressListContract {

    /* loaded from: classes8.dex */
    public interface Model extends IModel {
        Observable<BaseRep<List<PActress>>> queryFemaleByParams(BasePageReq<AvQueryBean> basePageReq);
    }

    /* loaded from: classes8.dex */
    public interface View extends IPageView {
        void setAgeRange(Integer num);

        void setCup(String str);

        void setQuery(AvQueryBean avQueryBean);

        void setQueryType(Integer num);
    }
}
