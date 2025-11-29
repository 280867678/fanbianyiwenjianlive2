package com.seven.movie.search.mvp.contract;

import android.os.Bundle;
import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commondata.entity.rep.SearchAvp;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.search.mvp.model.rep.AVinfop;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes3.dex */
public interface SearchResultNewContract {

    /* loaded from: classes3.dex */
    public interface Model extends IModel {
        Observable<BaseRep<List<AVinfop>>> getSearchResultInfo(SearchAvp searchAvp);
    }

    /* loaded from: classes3.dex */
    public interface View extends IView {
        void bindViewPager();

        void showTitle(Bundle bundle);
    }
}
