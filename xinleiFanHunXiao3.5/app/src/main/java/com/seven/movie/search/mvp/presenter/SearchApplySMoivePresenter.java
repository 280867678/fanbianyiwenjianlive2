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
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.commonservice.search.bean.SearchLongParamsq;
import com.seven.movie.commonservice.search.service.SearchService;
import com.seven.movie.search.mvp.contract.SearchApplySMoiveContract;
import com.seven.movie.search.mvp.model.ApplyMovieCommitData;
import com.seven.movie.search.mvp.p101ui.adapter.SearchApplyShortMovieAdapter;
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
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\u0006\u0010\u0019\u001a\u00020\u001aJ\u0006\u0010\u001b\u001a\u00020\u001aJ \u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0014J\u000e\u0010\u001e\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001fH\u0014J\f\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u0004J\u0018\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020\u00050\fj\b\u0012\u0004\u0012\u00020\u0005`\rH\u0002J \u0010\"\u001a\u0012\u0012\u0004\u0012\u00020\u00050\fj\b\u0012\u0004\u0012\u00020\u0005`\r2\u0006\u0010#\u001a\u00020\u000fH\u0002J\u0010\u0010$\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020&H\u0016J\b\u0010'\u001a\u00020\u001aH\u0014J\b\u0010(\u001a\u00020\u001aH\u0016J\u0012\u0010)\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010*H\u0014J\u0006\u0010+\u001a\u00020!J\u0010\u0010,\u001a\u00020\u001a2\u0006\u0010-\u001a\u00020\u000fH\u0007J\u0006\u0010.\u001a\u00020\u001aR\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u00050\fj\b\u0012\u0004\u0012\u00020\u0005`\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0013\u001a\u00020\u00148FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016¨\u0006/"}, m104d2 = {"Lcom/seven/movie/search/mvp/presenter/SearchApplySMoivePresenter;", "Lcom/seven/movie/common/base/HLWBasePagePresenter;", "Lcom/seven/movie/search/mvp/contract/SearchApplySMoiveContract$Model;", "Lcom/seven/movie/search/mvp/contract/SearchApplySMoiveContract$View;", "", "Lcom/seven/movie/commonservice/content/bean/LVideoPage;", "model", "rootView", "(Lcom/seven/movie/search/mvp/contract/SearchApplySMoiveContract$Model;Lcom/seven/movie/search/mvp/contract/SearchApplySMoiveContract$View;)V", "addTime", "", "datas", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "isSearchType", "", "removeTime", "searchApplyShortMovieAdapter", "Lcom/seven/movie/search/mvp/ui/adapter/SearchApplyShortMovieAdapter;", "searchService", "Lcom/seven/movie/commonservice/search/service/SearchService;", "getSearchService", "()Lcom/seven/movie/commonservice/search/service/SearchService;", "searchService$delegate", "Lkotlin/Lazy;", "clearSelectData", "", "commitBtn", "convertPageData", "l", "exePageRequest", "Lio/reactivex/Observable;", "getSVideoIds", "", "getSelectData", "isFistSave", "init", "dataBundle", "Landroid/os/Bundle;", "loadPageEnd", C1065j.f696e, "providerAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "refreshCommit", "refreshErrorId", C1065j.f703l, "saveBtn", "module_search_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes.dex */
public final class SearchApplySMoivePresenter extends HLWBasePagePresenter<SearchApplySMoiveContract.Model, SearchApplySMoiveContract.View, List<? extends LVideoPage>> {
    private long addTime;
    private long removeTime;
    private SearchApplyShortMovieAdapter searchApplyShortMovieAdapter;
    @NotNull
    private final Lazy searchService$delegate;
    private boolean isSearchType = true;
    private ArrayList<LVideoPage> datas = new ArrayList<>();

    @NotNull
    public final SearchService getSearchService() {
        return (SearchService) this.searchService$delegate.getValue();
    }

    public static final /* synthetic */ SearchApplySMoiveContract.View access$getMRootView$p(SearchApplySMoivePresenter searchApplySMoivePresenter) {
        return (SearchApplySMoiveContract.View) searchApplySMoivePresenter.mRootView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public SearchApplySMoivePresenter(@NotNull SearchApplySMoiveContract.Model model, @NotNull SearchApplySMoiveContract.View rootView) {
        super(model, rootView);
        Lazy lazy;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        lazy = LazyKt__LazyJVMKt.lazy(SearchApplySMoivePresenter$searchService$2.INSTANCE);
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
                this.datas = ApplyMovieCommitData.INSTANCE.getLVideoPageData();
            }
        } else {
            this.isSearchType = false;
            this.datas = ApplyMovieCommitData.INSTANCE.getLVideoPageData();
        }
        super.init(dataBundle);
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @Nullable
    protected BaseQuickAdapter<?, ?> providerAdapter() {
        this.searchApplyShortMovieAdapter = new SearchApplyShortMovieAdapter();
        SearchApplyShortMovieAdapter searchApplyShortMovieAdapter = this.searchApplyShortMovieAdapter;
        if (searchApplyShortMovieAdapter != null) {
            searchApplyShortMovieAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.seven.movie.search.mvp.presenter.SearchApplySMoivePresenter$providerAdapter$1
                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
                    SearchApplyShortMovieAdapter searchApplyShortMovieAdapter2;
                    boolean z;
                    SearchApplyShortMovieAdapter searchApplyShortMovieAdapter3;
                    SearchApplyShortMovieAdapter searchApplyShortMovieAdapter4;
                    List<LVideoPage> data;
                    LVideoPage lVideoPage;
                    long j;
                    long j2;
                    boolean z2;
                    List<LVideoPage> data2;
                    searchApplyShortMovieAdapter2 = SearchApplySMoivePresenter.this.searchApplyShortMovieAdapter;
                    LVideoPage lVideoPage2 = (searchApplyShortMovieAdapter2 == null || (data2 = searchApplyShortMovieAdapter2.getData()) == null) ? null : data2.get(i);
                    boolean isSelect = lVideoPage2 != null ? lVideoPage2.isSelect() : false;
                    if (!isSelect && SearchApplySMoivePresenter.this.refreshCommit() >= 4) {
                        z2 = SearchApplySMoivePresenter.this.isSearchType;
                        if (!z2) {
                            SearchApplySMoivePresenter.access$getMRootView$p(SearchApplySMoivePresenter.this).showMessage("最多选择4部推片");
                            return;
                        }
                    }
                    z = SearchApplySMoivePresenter.this.isSearchType;
                    if (z) {
                        if (lVideoPage2 != null) {
                            if (isSelect) {
                                long currentTimeMillis = System.currentTimeMillis();
                                j2 = SearchApplySMoivePresenter.this.removeTime;
                                if (currentTimeMillis - j2 > 2000) {
                                    SearchApplySMoivePresenter.this.removeTime = System.currentTimeMillis();
                                    SearchApplySMoivePresenter.access$getMRootView$p(SearchApplySMoivePresenter.this).showMessage("移除提交列表");
                                }
                                ApplyMovieCommitData.INSTANCE.removeLVideoPageData(lVideoPage2);
                            } else {
                                long currentTimeMillis2 = System.currentTimeMillis();
                                j = SearchApplySMoivePresenter.this.addTime;
                                if (currentTimeMillis2 - j > 2000) {
                                    SearchApplySMoivePresenter.this.addTime = System.currentTimeMillis();
                                    SearchApplySMoivePresenter.access$getMRootView$p(SearchApplySMoivePresenter.this).showMessage("加入提交列表");
                                }
                                ApplyMovieCommitData.INSTANCE.saveLVideoPageData(lVideoPage2);
                            }
                        }
                        EventBus.getDefault().post(true, EventBusHub.SEARCH_APPLY_MOVIE_NUM);
                    }
                    searchApplyShortMovieAdapter3 = SearchApplySMoivePresenter.this.searchApplyShortMovieAdapter;
                    if (!(searchApplyShortMovieAdapter3 == null || (data = searchApplyShortMovieAdapter3.getData()) == null || (lVideoPage = data.get(i)) == null)) {
                        lVideoPage.setSelect(!isSelect);
                    }
                    searchApplyShortMovieAdapter4 = SearchApplySMoivePresenter.this.searchApplyShortMovieAdapter;
                    if (searchApplyShortMovieAdapter4 != null) {
                        searchApplyShortMovieAdapter4.notifyItemChanged(i);
                    }
                }
            });
        }
        return this.searchApplyShortMovieAdapter;
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @Nullable
    protected Observable<?> exePageRequest() {
        if (!this.isSearchType) {
            return null;
        }
        return getSearchService().askShortVodSearchByParams(this.mPageEngine.getmPage());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Nullable
    public List<LVideoPage> convertPageData(@Nullable List<? extends LVideoPage> list) {
        if (this.isSearchType) {
            return ApplyMovieCommitData.INSTANCE.handleLVideoPageData(list);
        }
        RefreshTotalNumListener refreshTotalNumListener = ((SearchApplySMoiveContract.View) this.mRootView).getRefreshTotalNumListener();
        if (refreshTotalNumListener != null) {
            refreshTotalNumListener.getTotalNum(1, this.datas.size());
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

    private final ArrayList<LVideoPage> getSelectData() {
        SearchApplyShortMovieAdapter searchApplyShortMovieAdapter = this.searchApplyShortMovieAdapter;
        List<LVideoPage> data = searchApplyShortMovieAdapter != null ? searchApplyShortMovieAdapter.getData() : null;
        ArrayList<LVideoPage> arrayList = new ArrayList<>();
        if (data == null) {
            data = new ArrayList();
        }
        for (LVideoPage data2 : data) {
            Intrinsics.checkNotNullExpressionValue(data2, "data");
            if (data2.isSelect()) {
                arrayList.add(data2);
            }
        }
        return arrayList;
    }

    private final ArrayList<LVideoPage> getSelectData(boolean z) {
        ArrayList<LVideoPage> lVideoPageData = ApplyMovieCommitData.INSTANCE.getLVideoPageData();
        if (lVideoPageData != null) {
            int size = lVideoPageData.size();
            for (int i = 0; i < size; i++) {
                if (z && i < 4) {
                    LVideoPage lVideoPage = lVideoPageData.get(i);
                    Intrinsics.checkNotNullExpressionValue(lVideoPage, "lists.get(i)");
                    lVideoPage.setSelect(true);
                }
            }
        }
        return lVideoPageData;
    }

    public final void clearSelectData() {
        SearchApplyShortMovieAdapter searchApplyShortMovieAdapter = this.searchApplyShortMovieAdapter;
        List<LVideoPage> data = searchApplyShortMovieAdapter != null ? searchApplyShortMovieAdapter.getData() : null;
        if (data != null) {
            for (LVideoPage it2 : data) {
                Intrinsics.checkNotNullExpressionValue(it2, "it");
                if (it2.isSelect()) {
                    it2.setSelect(false);
                }
            }
        }
        SearchApplyShortMovieAdapter searchApplyShortMovieAdapter2 = this.searchApplyShortMovieAdapter;
        if (searchApplyShortMovieAdapter2 != null) {
            searchApplyShortMovieAdapter2.notifyDataSetChanged();
        }
    }

    public final void commitBtn() {
        ArrayList<LVideoPage> lVideoPageData = ApplyMovieCommitData.INSTANCE.getLVideoPageData();
        if (ApplyMovieCommitData.INSTANCE.getShortFirst() && lVideoPageData.size() > 0) {
            ApplyMovieCommitData applyMovieCommitData = ApplyMovieCommitData.INSTANCE;
            applyMovieCommitData.saveLVideoPageData(getSelectData(applyMovieCommitData.getShortFirst()));
            ApplyMovieCommitData.INSTANCE.setShortFirst(false);
        }
    }

    public final void saveBtn() {
        List<LVideoPage> it2;
        SearchApplyShortMovieAdapter searchApplyShortMovieAdapter = this.searchApplyShortMovieAdapter;
        if (searchApplyShortMovieAdapter != null && (it2 = searchApplyShortMovieAdapter.getData()) != null) {
            ApplyMovieCommitData.INSTANCE.clearLVideoData();
            ApplyMovieCommitData applyMovieCommitData = ApplyMovieCommitData.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(it2, "it");
            applyMovieCommitData.saveLVideoPageData(it2);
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
    public final List<Integer> getSVideoIds() {
        SearchApplyShortMovieAdapter searchApplyShortMovieAdapter = this.searchApplyShortMovieAdapter;
        List<LVideoPage> data = searchApplyShortMovieAdapter != null ? searchApplyShortMovieAdapter.getData() : null;
        ArrayList arrayList = new ArrayList();
        if (data != null) {
            for (LVideoPage it2 : data) {
                Intrinsics.checkNotNullExpressionValue(it2, "it");
                if (it2.isSelect()) {
                    arrayList.add(Integer.valueOf(it2.getId()));
                }
            }
        }
        return arrayList;
    }

    @Subscriber(tag = EventBusHub.REFRESH_ERROR_ID_DATA)
    public final void refreshErrorId(boolean z) {
        List<LVideoPage> data;
        if (!this.isSearchType) {
            SearchApplyShortMovieAdapter searchApplyShortMovieAdapter = this.searchApplyShortMovieAdapter;
            if (!(searchApplyShortMovieAdapter == null || (data = searchApplyShortMovieAdapter.getData()) == null)) {
                for (LVideoPage it2 : data) {
                    Set<Integer> errorId = ApplyMovieCommitData.INSTANCE.getErrorId();
                    Intrinsics.checkNotNullExpressionValue(it2, "it");
                    if (errorId.contains(Integer.valueOf(it2.getId()))) {
                        it2.setErrorId(true);
                        it2.setSelect(false);
                    }
                }
            }
            SearchApplyShortMovieAdapter searchApplyShortMovieAdapter2 = this.searchApplyShortMovieAdapter;
            if (searchApplyShortMovieAdapter2 != null) {
                searchApplyShortMovieAdapter2.notifyDataSetChanged();
            }
        }
    }
}
