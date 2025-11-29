package com.seven.movie.svideo.mvp.presenter;

import android.os.Bundle;
import com.alipay.sdk.util.C1050l;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.facebook.common.util.UriUtil;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.mvp.model.adapter.MultiSearchHelper;
import com.seven.movie.common.mvp.model.adapter.MultiSearchItem;
import com.seven.movie.common.mvp.model.adapter.MultiSearchResultAdapter;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.ResultCode;
import com.seven.movie.commonservice.content.bean.VideoDataBean;
import com.seven.movie.commonservice.search.bean.RankDataHelper;
import com.seven.movie.commonservice.search.bean.RankInfo;
import com.seven.movie.commonservice.search.bean.SearchReq;
import com.seven.movie.commonservice.svideo.bean.SearchLongResultRep;
import com.seven.movie.svideo.mvp.contract.SearchResultLongVideoContract;
import com.seven.movie.svideo.mvp.p109ui.fragment.SearchResultLongVideoFragment;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 .2\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0001:\u0001.B\u0017\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\u001e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0014J\"\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u00172\u0010\u0010\u0019\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0018\u00010\u0017H\u0014J\f\u0010\u001c\u001a\u0006\u0012\u0002\b\u00030\u001dH\u0014J \u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u00042\u000e\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u0017H\u0002J\u001c\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\n2\b\u0010#\u001a\u0004\u0018\u00010\nH\u0014J\u0012\u0010$\u001a\u00020!2\b\u0010%\u001a\u0004\u0018\u00010&H\u0014J\b\u0010'\u001a\u00020!H\u0016J\b\u0010(\u001a\u00020!H\u0014J\u0010\u0010)\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030*H\u0014J\b\u0010+\u001a\u00020!H\u0002J\u0010\u0010,\u001a\u00020!2\u0006\u0010-\u001a\u00020\u0012H\u0014R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000¨\u0006/"}, m104d2 = {"Lcom/seven/movie/svideo/mvp/presenter/SearchResultLongVideoPresenter;", "Lcom/seven/movie/common/base/HLWBasePagePresenter;", "Lcom/seven/movie/svideo/mvp/contract/SearchResultLongVideoContract$Model;", "Lcom/seven/movie/svideo/mvp/contract/SearchResultLongVideoContract$View;", "", "Lcom/seven/movie/commonservice/svideo/bean/SearchLongResultRep;", "model", "rootView", "(Lcom/seven/movie/svideo/mvp/contract/SearchResultLongVideoContract$Model;Lcom/seven/movie/svideo/mvp/contract/SearchResultLongVideoContract$View;)V", UriUtil.LOCAL_CONTENT_SCHEME, "", "hasHeaderView", "", "isNoData", "isSearchKey", "multiSearchResultAdapter", "Lcom/seven/movie/common/mvp/model/adapter/MultiSearchResultAdapter;", "playType", "", "type", "typeHelper", "Lcom/seven/movie/common/mvp/model/adapter/MultiSearchHelper;", "convertPageData", "", "Lcom/seven/movie/common/mvp/model/adapter/MultiSearchItem;", "l", "convertPageHiddenData", "", "exePageRequest", "Lio/reactivex/Observable;", "filterData", C1050l.f661c, "handlerError", "", "errorCode", "errorMsg", "initParameter", "dataBundle", "Landroid/os/Bundle;", "loadFirstData", "loadPageEnd", "providerAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "showEmptyRecommend", "showErrorView", "requestDataType", "Companion", "module_svideo_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
@FragmentScope
/* loaded from: classes4.dex */
public final class SearchResultLongVideoPresenter extends HLWBasePagePresenter<SearchResultLongVideoContract.Model, SearchResultLongVideoContract.View, List<? extends SearchLongResultRep>> {
    public static final Companion Companion = new Companion(null);
    public static final int LONG_VIDEO = 0;
    private boolean hasHeaderView;
    private boolean isNoData;
    private boolean isSearchKey;
    private MultiSearchResultAdapter multiSearchResultAdapter;
    private int type;
    private MultiSearchHelper typeHelper;
    private int playType = 4;
    private String content = "";

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected void showErrorView(int i) {
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public /* bridge */ /* synthetic */ List convertPageData(List<? extends SearchLongResultRep> list) {
        return convertPageData2((List<SearchLongResultRep>) list);
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, m104d2 = {"Lcom/seven/movie/svideo/mvp/presenter/SearchResultLongVideoPresenter$Companion;", "", "()V", "LONG_VIDEO", "", "module_svideo_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes4.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public SearchResultLongVideoPresenter(@NotNull SearchResultLongVideoContract.Model model, @NotNull SearchResultLongVideoContract.View rootView) {
        super(model, rootView);
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter
    protected void initParameter(@Nullable Bundle bundle) {
        String string;
        this.typeHelper = new MultiSearchHelper();
        if (bundle != null && (string = bundle.getString("keyWord")) != null) {
            this.mPageEngine.newBuilder().setPageSize(10).builder();
            SearchReq searchReq = new SearchReq();
            searchReq.setContent(string);
            this.content = string;
            if (bundle.containsKey(EventBusHub.SEARCH_TYPE)) {
                searchReq.setQueryType(bundle.getInt(EventBusHub.SEARCH_TYPE));
            }
            this.type = bundle.getInt(SearchResultLongVideoFragment.VOD_TYPE);
            this.playType = bundle.getInt(EventBusHub.PLAY_TYPE);
            searchReq.setVodType(Integer.valueOf(this.type));
            this.mPageEngine.setParam(searchReq);
        }
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @NotNull
    protected BaseQuickAdapter<?, ?> providerAdapter() {
        this.multiSearchResultAdapter = new MultiSearchResultAdapter(false, this.playType, this.content);
        MultiSearchResultAdapter multiSearchResultAdapter = this.multiSearchResultAdapter;
        Intrinsics.checkNotNull(multiSearchResultAdapter);
        return multiSearchResultAdapter;
    }

    @NotNull
    /* renamed from: convertPageData  reason: avoid collision after fix types in other method */
    protected List<MultiSearchItem> convertPageData2(@Nullable List<SearchLongResultRep> list) {
        if (list == null || !(!list.isEmpty())) {
            return new ArrayList();
        }
        MultiSearchHelper multiSearchHelper = this.typeHelper;
        if (multiSearchHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("typeHelper");
        }
        multiSearchHelper.addList(RankDataHelper.INSTANCE.convertLongVideoSearchResult(list), 1);
        MultiSearchHelper multiSearchHelper2 = this.typeHelper;
        if (multiSearchHelper2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("typeHelper");
        }
        return multiSearchHelper2.getMultiTypeItemLinkedList();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @NotNull
    protected List<Object> convertPageHiddenData(@Nullable List<Object> list) {
        int i;
        List<Object> mutableList;
        List<Object> mutableList2;
        if (list != null && (!list.isEmpty())) {
            this.isNoData = false;
            mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) filterData(list));
            if (!mutableList2.isEmpty()) {
                return mutableList2;
            }
        }
        this.isNoData = true;
        List<RankInfo> list2 = RankDataHelper.INSTANCE.getRankInfo().get(Integer.valueOf(this.type));
        if (list2 == null || !(!list2.isEmpty()) || ((i = this.requestDataType) != 1 && i != 2)) {
            return new ArrayList();
        }
        this.isSearchKey = true;
        MultiSearchResultAdapter multiSearchResultAdapter = this.multiSearchResultAdapter;
        if (multiSearchResultAdapter != null) {
            multiSearchResultAdapter.setSearchKey("");
        }
        MultiSearchHelper multiSearchHelper = this.typeHelper;
        if (multiSearchHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("typeHelper");
        }
        multiSearchHelper.initLoader();
        MultiSearchHelper multiSearchHelper2 = this.typeHelper;
        if (multiSearchHelper2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("typeHelper");
        }
        multiSearchHelper2.addTitle();
        this.hasHeaderView = true;
        MultiSearchHelper multiSearchHelper3 = this.typeHelper;
        if (multiSearchHelper3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("typeHelper");
        }
        multiSearchHelper3.addList(RankDataHelper.INSTANCE.convertEmptyRecommendResult(list2), 1);
        MultiSearchHelper multiSearchHelper4 = this.typeHelper;
        if (multiSearchHelper4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("typeHelper");
        }
        mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) multiSearchHelper4.getMultiTypeItemLinkedList());
        return mutableList;
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter, com.seven.movie.common.mvp.IPagePresenter
    public void loadFirstData() {
        super.loadFirstData();
        MultiSearchHelper multiSearchHelper = this.typeHelper;
        if (multiSearchHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("typeHelper");
        }
        multiSearchHelper.initLoader();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected void loadPageEnd() {
        super.loadPageEnd();
        MultiSearchHelper multiSearchHelper = this.typeHelper;
        if (multiSearchHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("typeHelper");
        }
        multiSearchHelper.clearData();
        if (this.isNoData) {
            this.mStatusViewUse.showNoNextPage(4);
        } else {
            this.mStatusViewUse.showNoNextPage(5);
        }
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @NotNull
    protected Observable<?> exePageRequest() {
        SearchResultLongVideoContract.Model model = (SearchResultLongVideoContract.Model) this.mModel;
        BasePageReq<SearchReq> basePageReq = this.mPageEngine.getmPage();
        if (basePageReq != null) {
            return model.searchLongVodOpt(basePageReq);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commonservice.api.BasePageReq<com.seven.movie.commonservice.search.bean.SearchReq>");
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected void handlerError(@Nullable String str, @Nullable String str2) {
        boolean equals;
        super.handlerError(str, str2);
        if (str != null) {
            equals = StringsKt__StringsJVMKt.equals(str, ResultCode.SEARCH_GUID_EMPTY, true);
            if (equals) {
                SearchResultLongVideoContract.View view = (SearchResultLongVideoContract.View) this.mRootView;
                if (str2 == null) {
                    str2 = "";
                }
                view.showEmptyView(str2);
                return;
            }
        }
        super.showErrorView(this.requestDataType);
    }

    private final void showEmptyRecommend() {
        List<RankInfo> list = RankDataHelper.INSTANCE.getRankInfo().get(0);
        if (list != null) {
            ((SearchResultLongVideoContract.View) this.mRootView).showEmptyRecommend(list);
        }
    }

    private final List<Object> filterData(List<Object> list) {
        VideoDataBean videoData;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj != null) {
                MultiSearchItem multiSearchItem = (MultiSearchItem) obj;
                if (multiSearchItem == null || (videoData = multiSearchItem.getVideoData()) == null || videoData.getId() != -1) {
                    arrayList.add(obj);
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.common.mvp.model.adapter.MultiSearchItem");
            }
        }
        return arrayList;
    }
}
