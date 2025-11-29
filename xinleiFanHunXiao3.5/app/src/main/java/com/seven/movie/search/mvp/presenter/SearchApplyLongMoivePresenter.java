package com.seven.movie.search.mvp.presenter;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.alipay.sdk.widget.C1065j;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.commonres.listener.RefreshTotalNumListener;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.search.bean.SearchLongParamsq;
import com.seven.movie.commonservice.search.service.SearchService;
import com.seven.movie.commonservice.svideo.bean.SearchLongResultRep;
import com.seven.movie.search.mvp.contract.SearchApplyLongMoiveContract;
import com.seven.movie.search.mvp.model.ApplyMovieCommitData;
import com.seven.movie.search.mvp.p101ui.adapter.SearchApplyLongMovieAdapter;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

@FragmentScope
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\u0006\u0010\u0019\u001a\u00020\u001aJ\u0006\u0010\u001b\u001a\u00020\u001aJ \u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0014J\u000e\u0010\u001e\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001fH\u0014J\f\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u0004J\u0018\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020\u00050\fj\b\u0012\u0004\u0012\u00020\u0005`\rH\u0002J \u0010\"\u001a\u0012\u0012\u0004\u0012\u00020\u00050\fj\b\u0012\u0004\u0012\u00020\u0005`\r2\u0006\u0010#\u001a\u00020\u000fH\u0002J\u0010\u0010$\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020&H\u0016J\b\u0010'\u001a\u00020\u001aH\u0014J\b\u0010(\u001a\u00020\u001aH\u0016J\u0012\u0010)\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010*H\u0014J\u0006\u0010+\u001a\u00020!J\u0010\u0010,\u001a\u00020\u001a2\u0006\u0010-\u001a\u00020\u000fH\u0007J\u0006\u0010.\u001a\u00020\u001aR\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u00050\fj\b\u0012\u0004\u0012\u00020\u0005`\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0013\u001a\u00020\u00148FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016¨\u0006/"}, m104d2 = {"Lcom/seven/movie/search/mvp/presenter/SearchApplyLongMoivePresenter;", "Lcom/seven/movie/common/base/HLWBasePagePresenter;", "Lcom/seven/movie/search/mvp/contract/SearchApplyLongMoiveContract$Model;", "Lcom/seven/movie/search/mvp/contract/SearchApplyLongMoiveContract$View;", "", "Lcom/seven/movie/commonservice/svideo/bean/SearchLongResultRep;", "model", "rootView", "(Lcom/seven/movie/search/mvp/contract/SearchApplyLongMoiveContract$Model;Lcom/seven/movie/search/mvp/contract/SearchApplyLongMoiveContract$View;)V", "addTime", "", "datas", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "isSearchType", "", "removeTime", "searchApplyLongMovieAdapter", "Lcom/seven/movie/search/mvp/ui/adapter/SearchApplyLongMovieAdapter;", "searchService", "Lcom/seven/movie/commonservice/search/service/SearchService;", "getSearchService", "()Lcom/seven/movie/commonservice/search/service/SearchService;", "searchService$delegate", "Lkotlin/Lazy;", "clearSelectData", "", "commitBtn", "convertPageData", "l", "exePageRequest", "Lio/reactivex/Observable;", "getLongVideoIds", "", "getSelectData", "isFistSave", "init", "dataBundle", "Landroid/os/Bundle;", "loadPageEnd", C1065j.f696e, "providerAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "refreshCommit", "refreshErrorId", C1065j.f703l, "saveBtn", "module_search_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes.dex */
public final class SearchApplyLongMoivePresenter extends HLWBasePagePresenter<SearchApplyLongMoiveContract.Model, SearchApplyLongMoiveContract.View, List<? extends SearchLongResultRep>> {
    private long addTime;
    private ArrayList<SearchLongResultRep> datas = new ArrayList<>();
    private boolean isSearchType = true;
    private long removeTime;
    private SearchApplyLongMovieAdapter searchApplyLongMovieAdapter;
    @NotNull
    private final Lazy searchService$delegate;

    @NotNull
    public final SearchService getSearchService() {
        return (SearchService) this.searchService$delegate.getValue();
    }

    public static final /* synthetic */ SearchApplyLongMoiveContract.View access$getMRootView$p(SearchApplyLongMoivePresenter searchApplyLongMoivePresenter) {
        return (SearchApplyLongMoiveContract.View) searchApplyLongMoivePresenter.mRootView;
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public /* bridge */ /* synthetic */ List convertPageData(List<? extends SearchLongResultRep> list) {
        return convertPageData2((List<SearchLongResultRep>) list);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public SearchApplyLongMoivePresenter(@NotNull SearchApplyLongMoiveContract.Model model, @NotNull SearchApplyLongMoiveContract.View rootView) {
        super(model, rootView);
        Lazy lazy;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        lazy = LazyKt__LazyJVMKt.lazy(SearchApplyLongMoivePresenter$searchService$2.INSTANCE);
        this.searchService$delegate = lazy;
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(@NotNull Bundle dataBundle) {
        Intrinsics.checkNotNullParameter(dataBundle, "dataBundle");
        this.mPageEngine.newBuilder().setPageSize(10).builder();
        int i = dataBundle.getInt(ApiConstant.UP_ID);
        if (dataBundle.containsKey("keyWord")) {
            String string = dataBundle.getString("keyWord");
            if (!TextUtils.isEmpty(string)) {
                this.isSearchType = true;
                SearchLongParamsq searchLongParamsq = new SearchLongParamsq();
                if (Intrinsics.areEqual(string, ApiConstant.SEARCH_EMPTY_DATA) && i != 0) {
                    string = "";
                }
                searchLongParamsq.setTitle(string);
                searchLongParamsq.setUpId(Integer.valueOf(i));
                this.mPageEngine.setParam(searchLongParamsq);
            } else {
                this.isSearchType = false;
                this.datas = ApplyMovieCommitData.INSTANCE.getPVideoPageData();
            }
        } else {
            this.isSearchType = false;
            this.datas = ApplyMovieCommitData.INSTANCE.getPVideoPageData();
        }
        super.init(dataBundle);
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @Nullable
    protected BaseQuickAdapter<?, ?> providerAdapter() {
        this.searchApplyLongMovieAdapter = new SearchApplyLongMovieAdapter();
        SearchApplyLongMovieAdapter searchApplyLongMovieAdapter = this.searchApplyLongMovieAdapter;
        if (searchApplyLongMovieAdapter != null) {
            searchApplyLongMovieAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.seven.movie.search.mvp.presenter.SearchApplyLongMoivePresenter$providerAdapter$1
                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
                    SearchApplyLongMovieAdapter searchApplyLongMovieAdapter2;
                    boolean z;
                    SearchApplyLongMovieAdapter searchApplyLongMovieAdapter3;
                    SearchApplyLongMovieAdapter searchApplyLongMovieAdapter4;
                    List<SearchLongResultRep> data;
                    SearchLongResultRep searchLongResultRep;
                    long j;
                    long j2;
                    boolean z2;
                    List<SearchLongResultRep> data2;
                    searchApplyLongMovieAdapter2 = SearchApplyLongMoivePresenter.this.searchApplyLongMovieAdapter;
                    SearchLongResultRep searchLongResultRep2 = (searchApplyLongMovieAdapter2 == null || (data2 = searchApplyLongMovieAdapter2.getData()) == null) ? null : data2.get(i);
                    boolean select = searchLongResultRep2 != null ? searchLongResultRep2.getSelect() : false;
                    if (!select && SearchApplyLongMoivePresenter.this.refreshCommit() >= 4) {
                        z2 = SearchApplyLongMoivePresenter.this.isSearchType;
                        if (!z2) {
                            SearchApplyLongMoivePresenter.access$getMRootView$p(SearchApplyLongMoivePresenter.this).showMessage("最多选择4部推片");
                            return;
                        }
                    }
                    z = SearchApplyLongMoivePresenter.this.isSearchType;
                    if (z) {
                        if (searchLongResultRep2 != null) {
                            if (select) {
                                long currentTimeMillis = System.currentTimeMillis();
                                j2 = SearchApplyLongMoivePresenter.this.removeTime;
                                if (currentTimeMillis - j2 > 2000) {
                                    SearchApplyLongMoivePresenter.this.removeTime = System.currentTimeMillis();
                                    SearchApplyLongMoivePresenter.access$getMRootView$p(SearchApplyLongMoivePresenter.this).showMessage("移除提交列表");
                                }
                                ApplyMovieCommitData.INSTANCE.removePVideoPageData(searchLongResultRep2);
                            } else {
                                long currentTimeMillis2 = System.currentTimeMillis();
                                j = SearchApplyLongMoivePresenter.this.addTime;
                                if (currentTimeMillis2 - j > 2000) {
                                    SearchApplyLongMoivePresenter.this.addTime = System.currentTimeMillis();
                                    SearchApplyLongMoivePresenter.access$getMRootView$p(SearchApplyLongMoivePresenter.this).showMessage("加入提交列表");
                                }
                                ApplyMovieCommitData.INSTANCE.savePVideoPageData(searchLongResultRep2);
                            }
                        }
                        EventBus.getDefault().post(true, EventBusHub.SEARCH_APPLY_MOVIE_NUM);
                    }
                    searchApplyLongMovieAdapter3 = SearchApplyLongMoivePresenter.this.searchApplyLongMovieAdapter;
                    if (!(searchApplyLongMovieAdapter3 == null || (data = searchApplyLongMovieAdapter3.getData()) == null || (searchLongResultRep = data.get(i)) == null)) {
                        searchLongResultRep.setSelect(!select);
                    }
                    searchApplyLongMovieAdapter4 = SearchApplyLongMoivePresenter.this.searchApplyLongMovieAdapter;
                    if (searchApplyLongMovieAdapter4 != null) {
                        searchApplyLongMovieAdapter4.notifyItemChanged(i);
                    }
                }
            });
        }
        return this.searchApplyLongMovieAdapter;
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @Nullable
    protected Observable<?> exePageRequest() {
        if (!this.isSearchType) {
            return null;
        }
        return getSearchService().askLongSearchByParams(this.mPageEngine.getmPage());
    }

    @Nullable
    /* renamed from: convertPageData  reason: avoid collision after fix types in other method */
    protected List<SearchLongResultRep> convertPageData2(@Nullable List<SearchLongResultRep> list) {
        if (this.isSearchType) {
            return ApplyMovieCommitData.INSTANCE.handlePVideoPageData(list);
        }
        RefreshTotalNumListener refreshTotalNumListener = ((SearchApplyLongMoiveContract.View) this.mRootView).getRefreshTotalNumListener();
        if (refreshTotalNumListener != null) {
            refreshTotalNumListener.getTotalNum(0, this.datas.size());
        }
        return this.datas;
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter, com.seven.movie.common.mvp.IPagePresenter
    public void onRefresh() {
        super.onRefresh();
    }

    public final int refreshCommit() {
        return getSelectData().size();
    }

    private final ArrayList<SearchLongResultRep> getSelectData() {
        SearchApplyLongMovieAdapter searchApplyLongMovieAdapter = this.searchApplyLongMovieAdapter;
        List<SearchLongResultRep> data = searchApplyLongMovieAdapter != null ? searchApplyLongMovieAdapter.getData() : null;
        ArrayList<SearchLongResultRep> arrayList = new ArrayList<>();
        if (data == null) {
            data = new ArrayList();
        }
        for (SearchLongResultRep searchLongResultRep : data) {
            if (searchLongResultRep.getSelect()) {
                arrayList.add(searchLongResultRep);
            }
        }
        return arrayList;
    }

    private final ArrayList<SearchLongResultRep> getSelectData(boolean z) {
        ArrayList<SearchLongResultRep> pVideoPageData = ApplyMovieCommitData.INSTANCE.getPVideoPageData();
        if (pVideoPageData != null) {
            int size = pVideoPageData.size();
            for (int i = 0; i < size; i++) {
                if (z && i < 4) {
                    pVideoPageData.get(i).setSelect(true);
                }
            }
        }
        return pVideoPageData;
    }

    public final void clearSelectData() {
        SearchApplyLongMovieAdapter searchApplyLongMovieAdapter = this.searchApplyLongMovieAdapter;
        List<SearchLongResultRep> data = searchApplyLongMovieAdapter != null ? searchApplyLongMovieAdapter.getData() : null;
        if (data != null) {
            for (SearchLongResultRep searchLongResultRep : data) {
                if (searchLongResultRep.getSelect()) {
                    searchLongResultRep.setSelect(false);
                }
            }
        }
        SearchApplyLongMovieAdapter searchApplyLongMovieAdapter2 = this.searchApplyLongMovieAdapter;
        if (searchApplyLongMovieAdapter2 != null) {
            searchApplyLongMovieAdapter2.notifyDataSetChanged();
        }
    }

    public final void commitBtn() {
        ArrayList<SearchLongResultRep> pVideoPageData = ApplyMovieCommitData.INSTANCE.getPVideoPageData();
        if (ApplyMovieCommitData.INSTANCE.getLongFirst() && pVideoPageData.size() > 0) {
            ApplyMovieCommitData applyMovieCommitData = ApplyMovieCommitData.INSTANCE;
            applyMovieCommitData.savePVideoPageData(getSelectData(applyMovieCommitData.getLongFirst()));
            ApplyMovieCommitData.INSTANCE.setLongFirst(false);
        }
    }

    public final void saveBtn() {
        List<SearchLongResultRep> it2;
        SearchApplyLongMovieAdapter searchApplyLongMovieAdapter = this.searchApplyLongMovieAdapter;
        if (searchApplyLongMovieAdapter != null && (it2 = searchApplyLongMovieAdapter.getData()) != null) {
            ApplyMovieCommitData.INSTANCE.clearPVideoPageData();
            ApplyMovieCommitData applyMovieCommitData = ApplyMovieCommitData.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(it2, "it");
            applyMovieCommitData.savePVideoPageData(it2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public void loadPageEnd() {
        super.loadPageEnd();
        if (!this.isSearchType) {
            this.mStatusViewUse.showNoNextPage(4);
        }
    }

    @NotNull
    public final List<Integer> getLongVideoIds() {
        SearchApplyLongMovieAdapter searchApplyLongMovieAdapter = this.searchApplyLongMovieAdapter;
        List<SearchLongResultRep> data = searchApplyLongMovieAdapter != null ? searchApplyLongMovieAdapter.getData() : null;
        ArrayList arrayList = new ArrayList();
        if (data != null) {
            for (SearchLongResultRep searchLongResultRep : data) {
                if (searchLongResultRep.getSelect()) {
                    Integer id = searchLongResultRep.getId();
                    arrayList.add(Integer.valueOf(id != null ? id.intValue() : 0));
                }
            }
        }
        return arrayList;
    }

    @Subscriber(tag = EventBusHub.REFRESH_ERROR_ID_DATA)
    public final void refreshErrorId(boolean z) {
        List<SearchLongResultRep> data;
        if (!this.isSearchType) {
            SearchApplyLongMovieAdapter searchApplyLongMovieAdapter = this.searchApplyLongMovieAdapter;
            if (!(searchApplyLongMovieAdapter == null || (data = searchApplyLongMovieAdapter.getData()) == null)) {
                for (SearchLongResultRep searchLongResultRep : data) {
                    Set<Integer> errorId = ApplyMovieCommitData.INSTANCE.getErrorId();
                    Integer id = searchLongResultRep.getId();
                    if (id != null && errorId.contains(Integer.valueOf(id.intValue()))) {
                        searchLongResultRep.setErrorId(true);
                        searchLongResultRep.setSelect(false);
                    }
                }
            }
            SearchApplyLongMovieAdapter searchApplyLongMovieAdapter2 = this.searchApplyLongMovieAdapter;
            if (searchApplyLongMovieAdapter2 != null) {
                searchApplyLongMovieAdapter2.notifyDataSetChanged();
            }
        }
    }
}
