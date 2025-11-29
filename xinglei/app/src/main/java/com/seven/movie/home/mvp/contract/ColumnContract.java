package com.seven.movie.home.mvp.contract;

import com.jess.arms.mvp.IModel;
import com.seven.movie.common.mvp.IPageView;
import com.seven.movie.commondata.entity.rep.GroupPoster;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes11.dex */
public interface ColumnContract {

    /* loaded from: classes12.dex */
    public interface Model extends IModel {
        Observable<BaseRep<List<GroupPoster>>> queryModule(BasePageReq<Integer> basePageReq);
    }

    /* loaded from: classes.dex */
    public interface View extends IPageView {
        void showBannerView();

        void updateTitle(String str);
    }
}
