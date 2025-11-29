package com.seven.movie.search.mvp.presenter;

import android.content.Intent;
import android.text.TextUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.KeyboardUtils;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.mvp.model.adapter.BaseMovieAdapter;
import com.seven.movie.common.mvp.model.adapter.MultiSearchHelper;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import com.seven.movie.commonservice.search.bean.SearchLongByParamsq;
import com.seven.movie.commonservice.search.service.SearchService;
import com.seven.movie.commonservice.svideo.bean.SearchLongResultRep;
import com.seven.movie.search.mvp.contract.SearchMcnResultContract.Model;
import com.seven.movie.search.mvp.contract.SearchMcnResultContract.View;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 /2\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0001:\u0001/B\u0017\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\u001e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0014J\f\u0010\u001b\u001a\u0006\u0012\u0002\b\u00030\u001cH\u0014J&\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u00190\u001ej\b\u0012\u0004\u0012\u00020\u0019`\u001f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002J\u0012\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0014J\u0016\u0010$\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(J\b\u0010)\u001a\u00020\u000eH\u0014J\b\u0010*\u001a\u00020!H\u0014J\u0010\u0010+\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030,H\u0014J\u000e\u0010-\u001a\u00020!2\u0006\u0010.\u001a\u00020&R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000f\u001a\u00020\u00108FX\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0015\u001a\u00020\u0016X.¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/seven/movie/search/mvp/presenter/SearchMcnResultPresenter;", "Lcom/seven/movie/common/base/HLWBasePagePresenter;", "Lcom/seven/movie/search/mvp/contract/SearchMcnResultContract$Model;", "Lcom/seven/movie/search/mvp/contract/SearchMcnResultContract$View;", "", "Lcom/seven/movie/commonservice/svideo/bean/SearchLongResultRep;", "model", "rootView", "(Lcom/seven/movie/search/mvp/contract/SearchMcnResultContract$Model;Lcom/seven/movie/search/mvp/contract/SearchMcnResultContract$View;)V", "baseMovieAdapter", "Lcom/seven/movie/common/mvp/model/adapter/BaseMovieAdapter;", "data", "Lcom/seven/movie/commonservice/search/bean/SearchLongByParamsq;", "isNoData", "", "searchService", "Lcom/seven/movie/commonservice/search/service/SearchService;", "getSearchService", "()Lcom/seven/movie/commonservice/search/service/SearchService;", "searchService$delegate", "Lkotlin/Lazy;", "typeHelper", "Lcom/seven/movie/common/mvp/model/adapter/MultiSearchHelper;", "convertPageData", "", "Lcom/seven/movie/commonservice/content/bean/PVideoPage;", "l", "exePageRequest", "Lio/reactivex/Observable;", "handleData", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "initParameter", "", "intent", "Landroid/content/Intent;", "isActionSearch", "actionId", "", "searchText", "", "loadPageBefore", "loadPageEnd", "providerAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "setSearchHit", "type", "Companion", "module_search_hlwRelease"}, k = 1, mv = {1, 4, 0})
@FragmentScope
public final class SearchMcnResultPresenter extends HLWBasePagePresenter<Model, View, List<? extends SearchLongResultRep>> {
    public static final SearchMcnResultPresenter$Companion Companion = new SearchMcnResultPresenter$Companion(null);
    public static final int LONG_VIDEO = 0;
    private BaseMovieAdapter baseMovieAdapter;
    private SearchLongByParamsq data = new SearchLongByParamsq();
    private boolean isNoData;
    @NotNull
    private final Lazy searchService$delegate = LazyKt.lazy(SearchMcnResultPresenter$searchService$2.INSTANCE);
    private MultiSearchHelper typeHelper;

    @NotNull
    public final SearchService getSearchService() {
        return (SearchService) this.searchService$delegate.getValue();
    }

    protected boolean loadPageBefore() {
        return true;
    }

    @Inject
    public SearchMcnResultPresenter(@NotNull Model model, @NotNull View view) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(view, "rootView");
        super(model, view);
    }

    protected void initParameter(@Nullable Intent intent) {
        this.typeHelper = new MultiSearchHelper();
        this.data.setType(intent != null ? intent.getIntExtra("type", 0) : 0);
        this.data.setTypeId(intent != null ? Integer.valueOf(intent.getIntExtra(EventBusHub.SEARCH_TYPE, 0)) : null);
        this.mPageEngine.setParam(this.data);
        setSearchHit(this.data.getType());
    }

    public final void setSearchHit(int i) {
        i = i != 0 ? i != 1 ? i != 2 ? "" : "输入标题查找该女优出演的影片" : "输入标题查找该UP主发布的影片" : "输入标题查找该机构发布的影片";
        ((View) this.mRootView).setSearchHit(i);
    }

    @NotNull
    protected BaseQuickAdapter<?, ?> providerAdapter() {
        this.baseMovieAdapter = new BaseMovieAdapter(9);
        BaseQuickAdapter baseQuickAdapter = this.baseMovieAdapter;
        Intrinsics.checkNotNull(baseQuickAdapter);
        return baseQuickAdapter;
    }

    @NotNull
    protected List<PVideoPage> convertPageData(@Nullable List<SearchLongResultRep> list) {
        ((View) this.mRootView).showData(true);
        if (list == null || (list.isEmpty() ^ 1) == 0) {
            this.isNoData = true;
            return new ArrayList();
        }
        this.isNoData = false;
        return handleData(list);
    }

    private final ArrayList<PVideoPage> handleData(List<SearchLongResultRep> list) {
        ArrayList<PVideoPage> arrayList = new ArrayList();
        for (SearchLongResultRep toPVideoPage : list) {
            arrayList.add(toPVideoPage.toPVideoPage());
        }
        return arrayList;
    }

    protected void loadPageEnd() {
        super.loadPageEnd();
        if (this.isNoData) {
            this.mStatusViewUse.showNoNextPage(4);
        } else {
            this.mStatusViewUse.showNoNextPage(5);
        }
    }

    @NotNull
    protected Observable<?> exePageRequest() {
        SearchService searchService = getSearchService();
        BasePageReq basePageReq = this.mPageEngine.getmPage();
        if (basePageReq != null) {
            Observable<?> longFunctionSearchByParams = searchService.longFunctionSearchByParams(basePageReq);
            Intrinsics.checkNotNullExpressionValue(longFunctionSearchByParams, "searchService.longFuncti…Req<SearchLongByParamsq>)");
            return longFunctionSearchByParams;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commonservice.api.BasePageReq<com.seven.movie.commonservice.search.bean.SearchLongByParamsq>");
    }

    public final boolean isActionSearch(int i, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "searchText");
        if (i != 3) {
            return false;
        }
        if (TextUtils.isEmpty(str) == 0) {
            i = this.mRootView;
            Intrinsics.checkNotNullExpressionValue(i, "mRootView");
            KeyboardUtils.hideSoftInput(((View) i).getHActivity());
            this.data.setTitle(str);
            this.mPageEngine.setParam(this.data);
            loadFirstData();
        }
        return true;
    }
}
