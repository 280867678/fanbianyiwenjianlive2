package com.seven.movie.lvideo.mvp.presenter;

import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup.LayoutParams;
import android.widget.LinearLayout;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.di.scope.FragmentScope;
import com.jess.arms.mvp.IView;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.mvp.model.adapter.MultiSearchHelper;
import com.seven.movie.common.mvp.model.adapter.MultiSearchItem;
import com.seven.movie.common.mvp.model.adapter.MultiSearchResultAdapter;
import com.seven.movie.commonres.widget.SearchResultNotExistHeaderView;
import com.seven.movie.commonsdk.core.RouterHub.LittleVideoComponent;
import com.seven.movie.commonservice.api.ResultCode;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.search.bean.RankDataHelper;
import com.seven.movie.commonservice.search.bean.SearchResultq;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.lvideo.mvp.contract.SearchResultShortVideoContract$Model;
import com.seven.movie.lvideo.mvp.contract.SearchResultShortVideoContract$View;
import com.seven.movie.lvideo.mvp.model.data.SVideoAdDataManager;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\u001e\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00042\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0014J&\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u001fj\b\u0012\u0004\u0012\u00020\u0005` 2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001c0\"H\u0002J\u000e\u0010#\u001a\b\u0012\u0002\b\u0003\u0018\u00010$H\u0014J\u001c\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\f2\b\u0010(\u001a\u0004\u0018\u00010\fH\u0014J\b\u0010)\u001a\u00020&H\u0002J\u0012\u0010*\u001a\u00020&2\b\u0010+\u001a\u0004\u0018\u00010,H\u0014J\b\u0010-\u001a\u00020&H\u0016J\b\u0010.\u001a\u00020&H\u0014J\b\u0010/\u001a\u00020&H\u0016J\u0012\u00100\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u000101H\u0014J\u0010\u00102\u001a\u00020&2\u0006\u00103\u001a\u000204H\u0014R\u000e\u0010\t\u001a\u00020\nX.¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u00020\u000eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u000eX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X.¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX.¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/seven/movie/lvideo/mvp/presenter/SearchResultShortVideoPresenter;", "Lcom/seven/movie/common/base/HLWBasePagePresenter;", "Lcom/seven/movie/lvideo/mvp/contract/SearchResultShortVideoContract$Model;", "Lcom/seven/movie/lvideo/mvp/contract/SearchResultShortVideoContract$View;", "", "Lcom/seven/movie/commonservice/content/bean/LVideoPage;", "model", "rootView", "(Lcom/seven/movie/lvideo/mvp/contract/SearchResultShortVideoContract$Model;Lcom/seven/movie/lvideo/mvp/contract/SearchResultShortVideoContract$View;)V", "baseCardAdapter", "Lcom/seven/movie/common/mvp/model/adapter/MultiSearchResultAdapter;", "content", "", "isNoData", "", "()Z", "setNoData", "(Z)V", "isSearchKey", "mLVideoModelService", "Lcom/seven/movie/commonservice/lvideo/service/LVideoModelService;", "sVideoAdDataManager", "Lcom/seven/movie/lvideo/mvp/model/data/SVideoAdDataManager;", "searchResultShortVideop", "Lcom/seven/movie/commonres/widget/SearchResultNotExistHeaderView;", "typeHelper", "Lcom/seven/movie/common/mvp/model/adapter/MultiSearchHelper;", "convertPageData", "Lcom/seven/movie/common/mvp/model/adapter/MultiSearchItem;", "l", "convertShortList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "list", "", "exePageRequest", "Lio/reactivex/Observable;", "handlerError", "", "errorCode", "errorMsg", "initHeadView", "initParameter", "dataBundle", "Landroid/os/Bundle;", "loadFirstData", "loadPageEnd", "onRefresh", "providerAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "showErrorView", "requestDataType", "", "module_little_video_hlwRelease"}, k = 1, mv = {1, 4, 0})
@FragmentScope
public final class SearchResultShortVideoPresenter extends HLWBasePagePresenter<SearchResultShortVideoContract$Model, SearchResultShortVideoContract$View, List<? extends LVideoPage>> {
    private MultiSearchResultAdapter baseCardAdapter;
    private String content;
    private boolean isNoData;
    private boolean isSearchKey;
    private LVideoModelService mLVideoModelService;
    private SVideoAdDataManager sVideoAdDataManager;
    private SearchResultNotExistHeaderView searchResultShortVideop;
    private MultiSearchHelper typeHelper;

    protected void showErrorView(int i) {
    }

    public static final /* synthetic */ MultiSearchResultAdapter access$getBaseCardAdapter$p(SearchResultShortVideoPresenter searchResultShortVideoPresenter) {
        searchResultShortVideoPresenter = searchResultShortVideoPresenter.baseCardAdapter;
        if (searchResultShortVideoPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("baseCardAdapter");
        }
        return searchResultShortVideoPresenter;
    }

    @Inject
    public SearchResultShortVideoPresenter(@NotNull SearchResultShortVideoContract$Model searchResultShortVideoContract$Model, @NotNull SearchResultShortVideoContract$View searchResultShortVideoContract$View) {
        Intrinsics.checkNotNullParameter(searchResultShortVideoContract$Model, "model");
        Intrinsics.checkNotNullParameter(searchResultShortVideoContract$View, "rootView");
        super(searchResultShortVideoContract$Model, searchResultShortVideoContract$View);
    }

    public final boolean isNoData() {
        return this.isNoData;
    }

    public final void setNoData(boolean z) {
        this.isNoData = z;
    }

    protected void initParameter(@Nullable Bundle bundle) {
        Object convertServiceForUri = ARouterUtils.convertServiceForUri(LittleVideoComponent.LVIDEO_MODEL_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri, "ARouterUtils.convertServ…ent.LVIDEO_MODEL_SERVICE)");
        this.mLVideoModelService = (LVideoModelService) convertServiceForUri;
        this.content = bundle != null ? bundle.getString("keyWord", "") : null;
        this.typeHelper = new MultiSearchHelper();
        this.sVideoAdDataManager = new SVideoAdDataManager();
    }

    @Nullable
    protected BaseQuickAdapter<?, ?> providerAdapter() {
        this.baseCardAdapter = new MultiSearchResultAdapter(true, 0, null, 6, null);
        BaseQuickAdapter baseQuickAdapter = this.baseCardAdapter;
        String str = "baseCardAdapter";
        if (baseQuickAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        baseQuickAdapter.setOnItemChildClickListener(new SearchResultShortVideoPresenter$providerAdapter$1(this));
        baseQuickAdapter = this.baseCardAdapter;
        if (baseQuickAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        return baseQuickAdapter;
    }

    private final ArrayList<LVideoPage> convertShortList(List<MultiSearchItem> list) {
        ArrayList<LVideoPage> arrayList = new ArrayList();
        for (MultiSearchItem multiSearchItem : list) {
            if (multiSearchItem != null && multiSearchItem.getItemType() == 2) {
                LVideoPage videoPage = multiSearchItem.getVideoPage();
                Intrinsics.checkNotNull(videoPage);
                arrayList.add(videoPage);
            }
        }
        return arrayList;
    }

    public void onRefresh() {
        MultiSearchHelper multiSearchHelper = this.typeHelper;
        if (multiSearchHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("typeHelper");
        }
        multiSearchHelper.initLoader();
        super.onRefresh();
    }

    public void loadFirstData() {
        MultiSearchHelper multiSearchHelper = this.typeHelper;
        if (multiSearchHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("typeHelper");
        }
        multiSearchHelper.initLoader();
        super.loadFirstData();
    }

    @Nullable
    protected Observable<?> exePageRequest() {
        SearchResultq searchResultq = new SearchResultq();
        searchResultq.setContent(this.content);
        this.mPageEngine.setParam(searchResultq);
        LVideoModelService lVideoModelService = this.mLVideoModelService;
        if (lVideoModelService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLVideoModelService");
        }
        return lVideoModelService.searchShortVodOptScoll(this.mPageEngine.getmPage());
    }

    @NotNull
    protected List<MultiSearchItem> convertPageData(@Nullable List<? extends LVideoPage> list) {
        Object obj;
        List list2;
        String str;
        MultiSearchHelper multiSearchHelper;
        SVideoAdDataManager sVideoAdDataManager;
        if (list != null) {
            if (!list.isEmpty()) {
                obj = null;
                list2 = null;
                str = "typeHelper";
                if (obj == null && this.requestDataType == 1) {
                    Object lVideoAdsVideoDatas;
                    list = this.sVideoAdDataManager;
                    if (list != null) {
                        lVideoAdsVideoDatas = list.getLVideoAdsVideoDatas(RankDataHelper.getShortRankInfo$default(RankDataHelper.INSTANCE, false, 1, null));
                    }
                    this.isSearchKey = true;
                    if (lVideoAdsVideoDatas == null || (lVideoAdsVideoDatas.isEmpty() ^ 1) != 1) {
                        return new ArrayList();
                    }
                    this.isNoData = true;
                    list = this.typeHelper;
                    if (list == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(str);
                    }
                    list.initLoader();
                    list = this.typeHelper;
                    if (list == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(str);
                    }
                    list.addTitle();
                    list = this.typeHelper;
                    if (list == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(str);
                    }
                    list.addList(lVideoAdsVideoDatas, 2);
                    list = this.typeHelper;
                    if (list == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(str);
                    }
                    return list.getMultiTypeItemLinkedList();
                }
                this.isNoData = false;
                multiSearchHelper = this.typeHelper;
                if (multiSearchHelper == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str);
                }
                sVideoAdDataManager = this.sVideoAdDataManager;
                if (sVideoAdDataManager != null) {
                    Intrinsics.checkNotNull(list);
                    list2 = sVideoAdDataManager.getLVideoAdsVideoDatas(list);
                }
                multiSearchHelper.addList(list2, 2);
                list = this.typeHelper;
                if (list == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(str);
                }
                return list.getMultiTypeItemLinkedList();
            }
        }
        obj = 1;
        list2 = null;
        str = "typeHelper";
        if (obj == null) {
        }
        this.isNoData = false;
        multiSearchHelper = this.typeHelper;
        if (multiSearchHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        sVideoAdDataManager = this.sVideoAdDataManager;
        if (sVideoAdDataManager != null) {
            Intrinsics.checkNotNull(list);
            list2 = sVideoAdDataManager.getLVideoAdsVideoDatas(list);
        }
        multiSearchHelper.addList(list2, 2);
        list = this.typeHelper;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        return list.getMultiTypeItemLinkedList();
    }

    protected void handlerError(@Nullable String str, @Nullable String str2) {
        super.handlerError(str, str2);
        if (str == null || StringsKt.equals(str, ResultCode.SEARCH_GUID_EMPTY, true) != 1) {
            super.showErrorView(this.requestDataType);
            return;
        }
        SearchResultShortVideoContract$View searchResultShortVideoContract$View = (SearchResultShortVideoContract$View) this.mRootView;
        if (str2 == null) {
            str2 = "";
        }
        searchResultShortVideoContract$View.showEmptyView(str2);
    }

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

    private final void initHeadView() {
        IView iView = this.mRootView;
        String str = "mRootView";
        Intrinsics.checkNotNullExpressionValue(iView, str);
        Context hActivity = ((SearchResultShortVideoContract$View) iView).getHActivity();
        Intrinsics.checkNotNullExpressionValue(hActivity, "mRootView.hActivity");
        this.searchResultShortVideop = new SearchResultNotExistHeaderView(hActivity, null, 2, null);
        iView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(iView, str);
        LayoutParams layoutParams = new LayoutParams(-1, (int) DeviceUtils.dpToPixel(((SearchResultShortVideoContract$View) iView).getHActivity(), 132.0f));
        LinearLayout linearLayout = this.searchResultShortVideop;
        if (linearLayout != null) {
            linearLayout.setLayoutParams(layoutParams);
        }
        SearchResultNotExistHeaderView searchResultNotExistHeaderView = this.searchResultShortVideop;
        if (searchResultNotExistHeaderView != null) {
            searchResultNotExistHeaderView.setShortVideo();
        }
    }
}
