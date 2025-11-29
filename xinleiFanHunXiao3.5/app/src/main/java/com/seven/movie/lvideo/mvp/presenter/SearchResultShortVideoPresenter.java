package com.seven.movie.lvideo.mvp.presenter;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.alipay.sdk.widget.C1065j;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.common.use.delayclick.AntiShake;
import com.common.use.util.GsonUtils;
import com.facebook.common.util.UriUtil;
import com.jess.arms.integration.AppManager;
import com.jess.arms.p047di.scope.FragmentScope;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.mvp.model.adapter.MultiSearchHelper;
import com.seven.movie.common.mvp.model.adapter.MultiSearchItem;
import com.seven.movie.common.mvp.model.adapter.MultiSearchResultAdapter;
import com.seven.movie.commonres.widget.SearchResultNotExistHeaderView;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.api.ResultCode;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.player.PlayerManager;
import com.seven.movie.commonservice.search.bean.RankDataHelper;
import com.seven.movie.commonservice.search.bean.SearchResultq;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.lvideo.C4717R;
import com.seven.movie.lvideo.mvp.contract.SearchResultShortVideoContract;
import com.seven.movie.lvideo.mvp.model.data.SVideoAdDataManager;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@FragmentScope
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\u001e\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00042\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0014J&\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u001fj\b\u0012\u0004\u0012\u00020\u0005` 2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001c0\"H\u0002J\u000e\u0010#\u001a\b\u0012\u0002\b\u0003\u0018\u00010$H\u0014J\u001c\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\f2\b\u0010(\u001a\u0004\u0018\u00010\fH\u0014J\b\u0010)\u001a\u00020&H\u0002J\u0012\u0010*\u001a\u00020&2\b\u0010+\u001a\u0004\u0018\u00010,H\u0014J\b\u0010-\u001a\u00020&H\u0016J\b\u0010.\u001a\u00020&H\u0014J\b\u0010/\u001a\u00020&H\u0016J\u0012\u00100\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u000101H\u0014J\u0010\u00102\u001a\u00020&2\u0006\u00103\u001a\u000204H\u0014R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082.¢\u0006\u0002\n\u0000¨\u00065"}, m104d2 = {"Lcom/seven/movie/lvideo/mvp/presenter/SearchResultShortVideoPresenter;", "Lcom/seven/movie/common/base/HLWBasePagePresenter;", "Lcom/seven/movie/lvideo/mvp/contract/SearchResultShortVideoContract$Model;", "Lcom/seven/movie/lvideo/mvp/contract/SearchResultShortVideoContract$View;", "", "Lcom/seven/movie/commonservice/content/bean/LVideoPage;", "model", "rootView", "(Lcom/seven/movie/lvideo/mvp/contract/SearchResultShortVideoContract$Model;Lcom/seven/movie/lvideo/mvp/contract/SearchResultShortVideoContract$View;)V", "baseCardAdapter", "Lcom/seven/movie/common/mvp/model/adapter/MultiSearchResultAdapter;", UriUtil.LOCAL_CONTENT_SCHEME, "", "isNoData", "", "()Z", "setNoData", "(Z)V", "isSearchKey", "mLVideoModelService", "Lcom/seven/movie/commonservice/lvideo/service/LVideoModelService;", "sVideoAdDataManager", "Lcom/seven/movie/lvideo/mvp/model/data/SVideoAdDataManager;", "searchResultShortVideop", "Lcom/seven/movie/commonres/widget/SearchResultNotExistHeaderView;", "typeHelper", "Lcom/seven/movie/common/mvp/model/adapter/MultiSearchHelper;", "convertPageData", "Lcom/seven/movie/common/mvp/model/adapter/MultiSearchItem;", "l", "convertShortList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "list", "", "exePageRequest", "Lio/reactivex/Observable;", "handlerError", "", "errorCode", "errorMsg", "initHeadView", "initParameter", "dataBundle", "Landroid/os/Bundle;", "loadFirstData", "loadPageEnd", C1065j.f696e, "providerAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "showErrorView", "requestDataType", "", "module_little_video_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes14.dex */
public final class SearchResultShortVideoPresenter extends HLWBasePagePresenter<SearchResultShortVideoContract.Model, SearchResultShortVideoContract.View, List<? extends LVideoPage>> {
    private MultiSearchResultAdapter baseCardAdapter;
    private String content;
    private boolean isNoData;
    private boolean isSearchKey;
    private LVideoModelService mLVideoModelService;
    private SVideoAdDataManager sVideoAdDataManager;
    private SearchResultNotExistHeaderView searchResultShortVideop;
    private MultiSearchHelper typeHelper;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public void showErrorView(int i) {
    }

    public static final /* synthetic */ MultiSearchResultAdapter access$getBaseCardAdapter$p(SearchResultShortVideoPresenter searchResultShortVideoPresenter) {
        MultiSearchResultAdapter multiSearchResultAdapter = searchResultShortVideoPresenter.baseCardAdapter;
        if (multiSearchResultAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("baseCardAdapter");
        }
        return multiSearchResultAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public SearchResultShortVideoPresenter(@NotNull SearchResultShortVideoContract.Model model, @NotNull SearchResultShortVideoContract.View rootView) {
        super(model, rootView);
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    public final boolean isNoData() {
        return this.isNoData;
    }

    public final void setNoData(boolean z) {
        this.isNoData = z;
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter
    protected void initParameter(@Nullable Bundle bundle) {
        Object convertServiceForUri = ARouterUtils.convertServiceForUri(RouterHub.LittleVideoComponent.LVIDEO_MODEL_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri, "ARouterUtils.convertServ…ent.LVIDEO_MODEL_SERVICE)");
        this.mLVideoModelService = (LVideoModelService) convertServiceForUri;
        this.content = bundle != null ? bundle.getString("keyWord", "") : null;
        this.typeHelper = new MultiSearchHelper();
        this.sVideoAdDataManager = new SVideoAdDataManager();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @Nullable
    protected BaseQuickAdapter<?, ?> providerAdapter() {
        this.baseCardAdapter = new MultiSearchResultAdapter(true, 0, null, 6, null);
        MultiSearchResultAdapter multiSearchResultAdapter = this.baseCardAdapter;
        if (multiSearchResultAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("baseCardAdapter");
        }
        multiSearchResultAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.seven.movie.lvideo.mvp.presenter.SearchResultShortVideoPresenter$providerAdapter$1
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
                boolean z;
                ArrayList convertShortList;
                String str;
                LVideoPage videoPage;
                Intrinsics.checkNotNullExpressionValue(view, "view");
                int i2 = 0;
                Log.e("id", String.valueOf(view.getId() == C4717R.C4722id.layout_all));
                int id = view.getId();
                if (!AntiShake.check(Integer.valueOf(id)) && id == C4717R.C4722id.layout_all) {
                    PlayerManager.getInstance().onRelease();
                    EventBus.getDefault().post("", EventBusHub.PLAY_SCREEN.CLOSE_VIDEO);
                    Bundle bundle = new Bundle();
                    MultiSearchItem item = SearchResultShortVideoPresenter.access$getBaseCardAdapter$p(SearchResultShortVideoPresenter.this).getItem(i);
                    if (!(item == null || (videoPage = item.getVideoPage()) == null)) {
                        i2 = videoPage.getId();
                    }
                    bundle.putInt(ApiConstant.VIDEO_ID, i2);
                    if (SearchResultShortVideoPresenter.this.isNoData()) {
                        i--;
                    }
                    bundle.putInt("position", i);
                    bundle.putString("type", "searchShortVodOptScoll");
                    SessionManager sessionManager = SessionManager.getDefault();
                    Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
                    SessionUser sessionUser = sessionManager.getSessionUser();
                    Intrinsics.checkNotNull(sessionUser);
                    Intrinsics.checkNotNullExpressionValue(sessionUser, "MMKVSessionManager.getDefault().sessionUser!!");
                    bundle.putInt(ApiConstant.DATA, sessionUser.getUserId());
                    z = SearchResultShortVideoPresenter.this.isSearchKey;
                    if (!z) {
                        str = SearchResultShortVideoPresenter.this.content;
                        bundle.putString(ApiConstant.SEARCH_CONTENT_DATA, str);
                    }
                    bundle.putBoolean(ApiConstant.SEARCH_RESULT_DATA, SearchResultShortVideoPresenter.this.isNoData());
                    SessionManager sessionManager2 = SessionManager.getDefault();
                    SearchResultShortVideoPresenter searchResultShortVideoPresenter = SearchResultShortVideoPresenter.this;
                    List<MultiSearchItem> data = SearchResultShortVideoPresenter.access$getBaseCardAdapter$p(searchResultShortVideoPresenter).getData();
                    Intrinsics.checkNotNullExpressionValue(data, "baseCardAdapter.data");
                    convertShortList = searchResultShortVideoPresenter.convertShortList(data);
                    sessionManager2.putCommonCache(ApiConstant.TAG_LIST, GsonUtils.toJson(convertShortList));
                    AppManager appManager = AppManager.getAppManager();
                    Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
                    Utils.navigation(appManager.getTopActivity(), RouterHub.LVideo.LVIDEO_INFO_ACTIVITY, bundle);
                }
            }
        });
        MultiSearchResultAdapter multiSearchResultAdapter2 = this.baseCardAdapter;
        if (multiSearchResultAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("baseCardAdapter");
        }
        return multiSearchResultAdapter2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ArrayList<LVideoPage> convertShortList(List<MultiSearchItem> list) {
        ArrayList<LVideoPage> arrayList = new ArrayList<>();
        for (MultiSearchItem multiSearchItem : list) {
            if (multiSearchItem != null && multiSearchItem.getItemType() == 2) {
                LVideoPage videoPage = multiSearchItem.getVideoPage();
                Intrinsics.checkNotNull(videoPage);
                arrayList.add(videoPage);
            }
        }
        return arrayList;
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter, com.seven.movie.common.mvp.IPagePresenter
    public void onRefresh() {
        MultiSearchHelper multiSearchHelper = this.typeHelper;
        if (multiSearchHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("typeHelper");
        }
        multiSearchHelper.initLoader();
        super.onRefresh();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter, com.seven.movie.common.mvp.IPagePresenter
    public void loadFirstData() {
        MultiSearchHelper multiSearchHelper = this.typeHelper;
        if (multiSearchHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("typeHelper");
        }
        multiSearchHelper.initLoader();
        super.loadFirstData();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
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

    /* JADX INFO: Access modifiers changed from: protected */
    @NotNull
    public List<MultiSearchItem> convertPageData(@Nullable List<? extends LVideoPage> list) {
        List<LVideoPage> list2 = null;
        if (!(list == null || list.isEmpty()) || this.requestDataType != 1) {
            this.isNoData = false;
            MultiSearchHelper multiSearchHelper = this.typeHelper;
            if (multiSearchHelper == null) {
                Intrinsics.throwUninitializedPropertyAccessException("typeHelper");
            }
            SVideoAdDataManager sVideoAdDataManager = this.sVideoAdDataManager;
            if (sVideoAdDataManager != null) {
                Intrinsics.checkNotNull(list);
                list2 = sVideoAdDataManager.getLVideoAdsVideoDatas(list);
            }
            multiSearchHelper.addList(list2, 2);
            MultiSearchHelper multiSearchHelper2 = this.typeHelper;
            if (multiSearchHelper2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("typeHelper");
            }
            return multiSearchHelper2.getMultiTypeItemLinkedList();
        }
        SVideoAdDataManager sVideoAdDataManager2 = this.sVideoAdDataManager;
        if (sVideoAdDataManager2 != null) {
            list2 = sVideoAdDataManager2.getLVideoAdsVideoDatas(RankDataHelper.getShortRankInfo$default(RankDataHelper.INSTANCE, false, 1, null));
        }
        this.isSearchKey = true;
        if (list2 == null || !(!list2.isEmpty())) {
            return new ArrayList();
        }
        this.isNoData = true;
        MultiSearchHelper multiSearchHelper3 = this.typeHelper;
        if (multiSearchHelper3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("typeHelper");
        }
        multiSearchHelper3.initLoader();
        MultiSearchHelper multiSearchHelper4 = this.typeHelper;
        if (multiSearchHelper4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("typeHelper");
        }
        multiSearchHelper4.addTitle();
        MultiSearchHelper multiSearchHelper5 = this.typeHelper;
        if (multiSearchHelper5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("typeHelper");
        }
        multiSearchHelper5.addList(list2, 2);
        MultiSearchHelper multiSearchHelper6 = this.typeHelper;
        if (multiSearchHelper6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("typeHelper");
        }
        return multiSearchHelper6.getMultiTypeItemLinkedList();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public void handlerError(@Nullable String str, @Nullable String str2) {
        boolean equals;
        super.handlerError(str, str2);
        if (str != null) {
            equals = StringsKt__StringsJVMKt.equals(str, ResultCode.SEARCH_GUID_EMPTY, true);
            if (equals) {
                SearchResultShortVideoContract.View view = (SearchResultShortVideoContract.View) this.mRootView;
                if (str2 == null) {
                    str2 = "";
                }
                view.showEmptyView(str2);
                return;
            }
        }
        super.showErrorView(this.requestDataType);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public void loadPageEnd() {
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
        V mRootView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
        Activity hActivity = ((SearchResultShortVideoContract.View) mRootView).getHActivity();
        Intrinsics.checkNotNullExpressionValue(hActivity, "mRootView.hActivity");
        this.searchResultShortVideop = new SearchResultNotExistHeaderView(hActivity, null, 2, null);
        V mRootView2 = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView2, "mRootView");
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, (int) DeviceUtils.dpToPixel(((SearchResultShortVideoContract.View) mRootView2).getHActivity(), 132.0f));
        SearchResultNotExistHeaderView searchResultNotExistHeaderView = this.searchResultShortVideop;
        if (searchResultNotExistHeaderView != null) {
            searchResultNotExistHeaderView.setLayoutParams(layoutParams);
        }
        SearchResultNotExistHeaderView searchResultNotExistHeaderView2 = this.searchResultShortVideop;
        if (searchResultNotExistHeaderView2 != null) {
            searchResultNotExistHeaderView2.setShortVideo();
        }
    }
}
