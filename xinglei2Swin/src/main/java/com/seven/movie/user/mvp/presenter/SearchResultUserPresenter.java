package com.seven.movie.user.mvp.presenter;

import android.os.Bundle;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.mvp.model.adapter.MultiSearchHelper;
import com.seven.movie.common.mvp.model.adapter.MultiSearchItem;
import com.seven.movie.common.mvp.model.adapter.MultiSearchResultAdapter;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.core.RouterHub.LittleVideoComponent;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.api.ResultCode;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.search.bean.SearchResultq;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.commonservice.user.bean.SearchResultUserInfop;
import com.seven.movie.commonservice.user.service.UserModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.user.mvp.contract.SearchResultUserContract$Model;
import com.seven.movie.user.mvp.contract.SearchResultUserContract$View;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.Subscriber;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016H\u0002J \u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00192\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0014J\u001a\u0010\u001c\u001a\u0006\u0012\u0002\b\u00030\u00192\f\u0010\u001b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0019H\u0014J\f\u0010\u001d\u001a\u0006\u0012\u0002\b\u00030\u001eH\u0014J\u001c\u0010\u001f\u001a\u00020\u00142\b\u0010 \u001a\u0004\u0018\u00010\n2\b\u0010!\u001a\u0004\u0018\u00010\nH\u0014J\u0012\u0010\"\u001a\u00020\u00142\b\u0010#\u001a\u0004\u0018\u00010$H\u0014J\b\u0010%\u001a\u00020\u0014H\u0016J\b\u0010&\u001a\u00020\u0014H\u0014J\b\u0010'\u001a\u00020\u0014H\u0016J\u0010\u0010(\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030)H\u0014J\u0010\u0010*\u001a\u00020\u00142\u0006\u0010+\u001a\u00020,H\u0007J\u0010\u0010-\u001a\u00020\u00142\u0006\u0010.\u001a\u00020\u0016H\u0014J\u0010\u0010/\u001a\u00020\u00142\u0006\u00100\u001a\u00020\u0005H\u0002R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X.¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/seven/movie/user/mvp/presenter/SearchResultUserPresenter;", "Lcom/seven/movie/common/base/HLWBasePagePresenter;", "Lcom/seven/movie/user/mvp/contract/SearchResultUserContract$Model;", "Lcom/seven/movie/user/mvp/contract/SearchResultUserContract$View;", "", "Lcom/seven/movie/commonservice/user/bean/SearchResultUserInfop;", "model", "rootView", "(Lcom/seven/movie/user/mvp/contract/SearchResultUserContract$Model;Lcom/seven/movie/user/mvp/contract/SearchResultUserContract$View;)V", "content", "", "itemType", "Lcom/seven/movie/common/mvp/model/adapter/MultiSearchHelper;", "mLVideoModelService", "Lcom/seven/movie/commonservice/lvideo/service/LVideoModelService;", "mSearchResultUserInfoAdapter", "Lcom/seven/movie/common/mvp/model/adapter/MultiSearchResultAdapter;", "mUserModelService", "Lcom/seven/movie/commonservice/user/service/UserModelService;", "attentionUser", "", "upId", "", "position", "convertPageData", "", "Lcom/seven/movie/common/mvp/model/adapter/MultiSearchItem;", "l", "convertPageHiddenData", "exePageRequest", "Lio/reactivex/Observable;", "handlerError", "errorCode", "errorMsg", "initParameter", "dataBundle", "Landroid/os/Bundle;", "loadFirstData", "loadPageEnd", "onRefresh", "providerAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "refreshFans", "shortAuthorRep", "Lcom/seven/movie/commonservice/svideo/bean/ShortAuthorRep;", "showErrorView", "requestDataType", "upInfo", "item", "module_user_hlwRelease"}, k = 1, mv = {1, 4, 0})
@FragmentScope
public final class SearchResultUserPresenter extends HLWBasePagePresenter<SearchResultUserContract$Model, SearchResultUserContract$View, List<? extends SearchResultUserInfop>> {
    private String content;
    private MultiSearchHelper itemType;
    private LVideoModelService mLVideoModelService;
    private MultiSearchResultAdapter mSearchResultUserInfoAdapter;
    private UserModelService mUserModelService;

    protected void showErrorView(int i) {
    }

    public static final /* synthetic */ MultiSearchResultAdapter access$getMSearchResultUserInfoAdapter$p(SearchResultUserPresenter searchResultUserPresenter) {
        searchResultUserPresenter = searchResultUserPresenter.mSearchResultUserInfoAdapter;
        if (searchResultUserPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSearchResultUserInfoAdapter");
        }
        return searchResultUserPresenter;
    }

    @Inject
    public SearchResultUserPresenter(@NotNull SearchResultUserContract$Model searchResultUserContract$Model, @NotNull SearchResultUserContract$View searchResultUserContract$View) {
        Intrinsics.checkNotNullParameter(searchResultUserContract$Model, "model");
        Intrinsics.checkNotNullParameter(searchResultUserContract$View, "rootView");
        super(searchResultUserContract$Model, searchResultUserContract$View);
    }

    protected void initParameter(@Nullable Bundle bundle) {
        this.content = bundle != null ? bundle.getString("keyWord", "") : null;
        this.itemType = new MultiSearchHelper();
        bundle = ARouterUtils.convertServiceForUri(RouterHub.USER_MODEL_SERVICE);
        Intrinsics.checkNotNullExpressionValue(bundle, "ARouterUtils.convertServ…erHub.USER_MODEL_SERVICE)");
        this.mUserModelService = (UserModelService) bundle;
        bundle = ARouterUtils.convertServiceForUri(LittleVideoComponent.LVIDEO_MODEL_SERVICE);
        Intrinsics.checkNotNullExpressionValue(bundle, "ARouterUtils.convertServ…ent.LVIDEO_MODEL_SERVICE)");
        this.mLVideoModelService = (LVideoModelService) bundle;
        this.mPageEngine.newBuilder().setPageSize(20).builder();
    }

    @NotNull
    protected BaseQuickAdapter<?, ?> providerAdapter() {
        this.mSearchResultUserInfoAdapter = new MultiSearchResultAdapter(false, 0, null, 7, null);
        BaseQuickAdapter baseQuickAdapter = this.mSearchResultUserInfoAdapter;
        String str = "mSearchResultUserInfoAdapter";
        if (baseQuickAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        baseQuickAdapter.setOnItemChildClickListener(new SearchResultUserPresenter$providerAdapter$1(this));
        baseQuickAdapter = this.mSearchResultUserInfoAdapter;
        if (baseQuickAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        return baseQuickAdapter;
    }

    public void onRefresh() {
        MultiSearchHelper multiSearchHelper = this.itemType;
        if (multiSearchHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemType");
        }
        multiSearchHelper.initLoader();
        super.onRefresh();
    }

    public void loadFirstData() {
        MultiSearchHelper multiSearchHelper = this.itemType;
        if (multiSearchHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemType");
        }
        multiSearchHelper.initLoader();
        super.loadFirstData();
    }

    @NotNull
    protected Observable<?> exePageRequest() {
        SearchResultq searchResultq = new SearchResultq();
        searchResultq.setContent(this.content);
        this.mPageEngine.setParam(searchResultq);
        UserModelService userModelService = this.mUserModelService;
        if (userModelService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUserModelService");
        }
        Observable<?> searchUserVodOptScoll = userModelService.searchUserVodOptScoll(this.mPageEngine.getmPage());
        Intrinsics.checkNotNullExpressionValue(searchUserVodOptScoll, "mUserModelService.search…l(mPageEngine.getmPage())");
        return searchUserVodOptScoll;
    }

    @NotNull
    protected List<MultiSearchItem> convertPageData(@Nullable List<SearchResultUserInfop> list) {
        if (list == null || (list.isEmpty() ^ 1) == 0) {
            return new ArrayList();
        }
        MultiSearchHelper multiSearchHelper = this.itemType;
        String str = "itemType";
        if (multiSearchHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        multiSearchHelper.addList(list, 3);
        list = this.itemType;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        return CollectionsKt.toMutableList(list.getMultiTypeItemLinkedList());
    }

    protected void handlerError(@Nullable String str, @Nullable String str2) {
        super.handlerError(str, str2);
        if (str == null || StringsKt.equals(str, ResultCode.SEARCH_GUID_EMPTY, true) != 1) {
            super.showErrorView(this.requestDataType);
            return;
        }
        SearchResultUserContract$View searchResultUserContract$View = (SearchResultUserContract$View) this.mRootView;
        if (str2 == null) {
            str2 = "";
        }
        searchResultUserContract$View.showEmptyView(str2);
    }

    @NotNull
    protected List<?> convertPageHiddenData(@Nullable List<?> list) {
        Intrinsics.checkNotNull(list);
        Collection arrayList = new ArrayList();
        for (Object next : list) {
            if (next != null) {
                Object obj;
                SearchResultUserInfop userInfo = ((MultiSearchItem) next).getUserInfo();
                if (userInfo != null) {
                    if (userInfo.getUpUid() == -1) {
                        obj = null;
                        if (obj != null) {
                            arrayList.add(next);
                        }
                    }
                }
                obj = 1;
                if (obj != null) {
                    arrayList.add(next);
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.common.mvp.model.adapter.MultiSearchItem");
            }
        }
        return CollectionsKt.toMutableList(arrayList);
    }

    private final void attentionUser(int i, int i2) {
        LVideoModelService lVideoModelService = this.mLVideoModelService;
        if (lVideoModelService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLVideoModelService");
        }
        lVideoModelService.subscribeUpUser(composeHasLoading(this.mRootView), new SearchResultUserPresenter$attentionUser$1(this, i2), i);
    }

    private final void upInfo(SearchResultUserInfop searchResultUserInfop) {
        Bundle bundle = new Bundle();
        String str = null;
        String avatarUrl = searchResultUserInfop != null ? searchResultUserInfop.getAvatarUrl() : null;
        Integer valueOf = searchResultUserInfop != null ? Integer.valueOf(searchResultUserInfop.getUpUid()) : null;
        Intrinsics.checkNotNull(valueOf);
        int intValue = valueOf.intValue();
        if (searchResultUserInfop != null) {
            str = searchResultUserInfop.getNickName();
        }
        bundle.putParcelable(ApiConstant.DATA, new ShortAuthorRep(avatarUrl, intValue, str));
        bundle.putInt("type", 1);
        StartActivityUtils.upInfo(bundle);
    }

    protected void loadPageEnd() {
        MultiSearchHelper multiSearchHelper = this.itemType;
        if (multiSearchHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemType");
        }
        multiSearchHelper.clearData();
        super.loadPageEnd();
        this.mStatusViewUse.showNoNextPage(5);
    }

    @Subscriber(tag = "attention_change")
    public final void refreshFans(@NotNull ShortAuthorRep shortAuthorRep) {
        Intrinsics.checkNotNullParameter(shortAuthorRep, "shortAuthorRep");
        onRefresh();
    }
}
