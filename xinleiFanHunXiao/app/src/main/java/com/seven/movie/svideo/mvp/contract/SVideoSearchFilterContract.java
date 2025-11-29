package com.seven.movie.svideo.mvp.contract;

import android.widget.LinearLayout;
import com.jess.arms.mvp.IModel;
import com.seven.movie.common.mvp.IPageView;
import com.seven.movie.commondata.entity.req.SearchInfoq;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import com.seven.movie.commonservice.lvideo.bean.SearchTypep;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes4.dex */
public interface SVideoSearchFilterContract {

    /* loaded from: classes5.dex */
    public interface Model extends IModel {
        Observable<BaseRep<List<PVideoPage>>> getSearchInfo(BasePageReq<SearchInfoq> basePageReq);

        Observable<BaseRep<List<SearchTypep>>> getSearchTypes(int i);
    }

    /* loaded from: classes5.dex */
    public interface View extends IPageView {
        android.view.View getHeaderView();

        LinearLayout getPlaceHolderView();

        SearchInfoq getSearchInfoq();

        void refreshTabDataSuccess(List<List<String>> list);

        void showTypeError(boolean z);
    }
}
