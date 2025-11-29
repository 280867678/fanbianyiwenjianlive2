package com.seven.movie.search.mvp.presenter;

import android.content.Intent;
import android.text.TextUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.KeyboardUtils;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.mvp.model.adapter.BaseMovieAdapter;
import com.seven.movie.common.mvp.model.adapter.MultiSearchHelper;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import com.seven.movie.commonservice.search.bean.SearchLongByParamsq;
import com.seven.movie.commonservice.search.service.SearchService;
import com.seven.movie.commonservice.svideo.bean.SearchLongResultRep;
import com.seven.movie.search.mvp.contract.SearchMcnResultContract;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 /2\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0001:\u0001/B\u0017\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\u001e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0014J\f\u0010\u001b\u001a\u0006\u0012\u0002\b\u00030\u001cH\u0014J&\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u00190\u001ej\b\u0012\u0004\u0012\u00020\u0019`\u001f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002J\u0012\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0014J\u0016\u0010$\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(J\b\u0010)\u001a\u00020\u000eH\u0014J\b\u0010*\u001a\u00020!H\u0014J\u0010\u0010+\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030,H\u0014J\u000e\u0010-\u001a\u00020!2\u0006\u0010.\u001a\u00020&R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000f\u001a\u00020\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000¨\u00060"}, m104d2 = {"Lcom/seven/movie/search/mvp/presenter/SearchMcnResultPresenter;", "Lcom/seven/movie/common/base/HLWBasePagePresenter;", "Lcom/seven/movie/search/mvp/contract/SearchMcnResultContract$Model;", "Lcom/seven/movie/search/mvp/contract/SearchMcnResultContract$View;", "", "Lcom/seven/movie/commonservice/svideo/bean/SearchLongResultRep;", "model", "rootView", "(Lcom/seven/movie/search/mvp/contract/SearchMcnResultContract$Model;Lcom/seven/movie/search/mvp/contract/SearchMcnResultContract$View;)V", "baseMovieAdapter", "Lcom/seven/movie/common/mvp/model/adapter/BaseMovieAdapter;", "data", "Lcom/seven/movie/commonservice/search/bean/SearchLongByParamsq;", "isNoData", "", "searchService", "Lcom/seven/movie/commonservice/search/service/SearchService;", "getSearchService", "()Lcom/seven/movie/commonservice/search/service/SearchService;", "searchService$delegate", "Lkotlin/Lazy;", "typeHelper", "Lcom/seven/movie/common/mvp/model/adapter/MultiSearchHelper;", "convertPageData", "", "Lcom/seven/movie/commonservice/content/bean/PVideoPage;", "l", "exePageRequest", "Lio/reactivex/Observable;", "handleData", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "initParameter", "", "intent", "Landroid/content/Intent;", "isActionSearch", "actionId", "", "searchText", "", "loadPageBefore", "loadPageEnd", "providerAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "setSearchHit", "type", "Companion", "module_search_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
@FragmentScope
/* loaded from: classes3.dex */
public final class SearchMcnResultPresenter extends HLWBasePagePresenter<SearchMcnResultContract.Model, SearchMcnResultContract.View, List<? extends SearchLongResultRep>> {
    public static final Companion Companion = new Companion(null);
    public static final int LONG_VIDEO = 0;
    private BaseMovieAdapter baseMovieAdapter;
    private SearchLongByParamsq data = new SearchLongByParamsq();
    private boolean isNoData;
    @NotNull
    private final Lazy searchService$delegate;
    private MultiSearchHelper typeHelper;

    @NotNull
    public final SearchService getSearchService() {
        return (SearchService) this.searchService$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public boolean loadPageBefore() {
        return true;
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public /* bridge */ /* synthetic */ List convertPageData(List<? extends SearchLongResultRep> list) {
        return convertPageData2((List<SearchLongResultRep>) list);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public SearchMcnResultPresenter(@NotNull SearchMcnResultContract.Model model, @NotNull SearchMcnResultContract.View rootView) {
        super(model, rootView);
        Lazy lazy;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        lazy = LazyKt__LazyJVMKt.lazy(SearchMcnResultPresenter$searchService$2.INSTANCE);
        this.searchService$delegate = lazy;
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, m104d2 = {"Lcom/seven/movie/search/mvp/presenter/SearchMcnResultPresenter$Companion;", "", "()V", "LONG_VIDEO", "", "module_search_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes3.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePresenter
    public void initParameter(@Nullable Intent intent) {
        this.typeHelper = new MultiSearchHelper();
        this.data.setType(intent != null ? intent.getIntExtra("type", 0) : 0);
        this.data.setTypeId(intent != null ? Integer.valueOf(intent.getIntExtra(EventBusHub.SEARCH_TYPE, 0)) : null);
        this.mPageEngine.setParam(this.data);
        setSearchHit(this.data.getType());
    }

    public final void setSearchHit(int i) {
        ((SearchMcnResultContract.View) this.mRootView).setSearchHit(i != 0 ? i != 1 ? i != 2 ? "" : "输入标题查找该女优出演的影片" : "输入标题查找该UP主发布的影片" : "输入标题查找该机构发布的影片");
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @NotNull
    protected BaseQuickAdapter<?, ?> providerAdapter() {
        this.baseMovieAdapter = new BaseMovieAdapter(9);
        BaseMovieAdapter baseMovieAdapter = this.baseMovieAdapter;
        Intrinsics.checkNotNull(baseMovieAdapter);
        return baseMovieAdapter;
    }

    @NotNull
    /* renamed from: convertPageData  reason: avoid collision after fix types in other method */
    protected List<PVideoPage> convertPageData2(@Nullable List<SearchLongResultRep> list) {
        ((SearchMcnResultContract.View) this.mRootView).showData(true);
        if (list == null || !(!list.isEmpty())) {
            this.isNoData = true;
            return new ArrayList();
        }
        this.isNoData = false;
        return handleData(list);
    }

    private final ArrayList<PVideoPage> handleData(List<SearchLongResultRep> list) {
        ArrayList<PVideoPage> arrayList = new ArrayList<>();
        for (SearchLongResultRep searchLongResultRep : list) {
            arrayList.add(searchLongResultRep.toPVideoPage());
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public void loadPageEnd() {
        super.loadPageEnd();
        if (this.isNoData) {
            this.mStatusViewUse.showNoNextPage(4);
        } else {
            this.mStatusViewUse.showNoNextPage(5);
        }
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @NotNull
    protected Observable<?> exePageRequest() {
        SearchService searchService = getSearchService();
        BasePageReq basePageReq = this.mPageEngine.getmPage();
        if (basePageReq != null) {
            Observable<BaseRep<List<SearchLongResultRep>>> longFunctionSearchByParams = searchService.longFunctionSearchByParams(basePageReq);
            Intrinsics.checkNotNullExpressionValue(longFunctionSearchByParams, "searchService.longFuncti…Req<SearchLongByParamsq>)");
            return longFunctionSearchByParams;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commonservice.api.BasePageReq<com.seven.movie.commonservice.search.bean.SearchLongByParamsq>");
    }

    public final boolean isActionSearch(int i, @NotNull String searchText) {
        Intrinsics.checkNotNullParameter(searchText, "searchText");
        if (i != 3) {
            return false;
        }
        if (!TextUtils.isEmpty(searchText)) {
            V mRootView = this.mRootView;
            Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
            KeyboardUtils.hideSoftInput(((SearchMcnResultContract.View) mRootView).getHActivity());
            this.data.setTitle(searchText);
            this.mPageEngine.setParam(this.data);
            loadFirstData();
        }
        return true;
    }
}
