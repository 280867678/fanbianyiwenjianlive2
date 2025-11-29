package com.seven.movie.svideo.mvp.contract;

import androidx.exifinterface.media.ExifInterface;
import com.alipay.sdk.util.C1050l;
import com.jess.arms.mvp.IModel;
import com.seven.movie.common.mvp.IPageView;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.search.bean.SearchReq;
import com.seven.movie.commonservice.svideo.bean.SearchLongResultRep;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, m104d2 = {"Lcom/seven/movie/svideo/mvp/contract/SearchResultLongVideoContract;", "", ExifInterface.TAG_MODEL, "View", "module_svideo_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes4.dex */
public interface SearchResultLongVideoContract {

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00040\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH&¨\u0006\n"}, m104d2 = {"Lcom/seven/movie/svideo/mvp/contract/SearchResultLongVideoContract$Model;", "Lcom/jess/arms/mvp/IModel;", "searchLongVodOpt", "Lio/reactivex/Observable;", "Lcom/seven/movie/commonservice/api/BaseRep;", "", "Lcom/seven/movie/commonservice/svideo/bean/SearchLongResultRep;", "request", "Lcom/seven/movie/commonservice/api/BasePageReq;", "Lcom/seven/movie/commonservice/search/bean/SearchReq;", "module_svideo_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes4.dex */
    public interface Model extends IModel {
        @NotNull
        Observable<BaseRep<List<SearchLongResultRep>>> searchLongVodOpt(@NotNull BasePageReq<SearchReq> basePageReq);
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H&J\u0018\u0010\u0007\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H&¨\u0006\b"}, m104d2 = {"Lcom/seven/movie/svideo/mvp/contract/SearchResultLongVideoContract$View;", "Lcom/seven/movie/common/mvp/IPageView;", "showEmptyRecommend", "", C1050l.f661c, "", "", "showSearchResult", "module_svideo_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes4.dex */
    public interface View extends IPageView {
        void showEmptyRecommend(@Nullable List<? extends Object> list);

        void showSearchResult(@Nullable List<? extends Object> list);
    }
}
