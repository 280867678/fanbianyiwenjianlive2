package com.seven.movie.user.mvp.presenter;

import android.os.Bundle;
import android.view.View;
import com.alipay.sdk.widget.C1065j;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.facebook.common.util.UriUtil;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.mvp.model.adapter.MultiSearchHelper;
import com.seven.movie.common.mvp.model.adapter.MultiSearchItem;
import com.seven.movie.common.mvp.model.adapter.MultiSearchResultAdapter;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.ResultCode;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.search.bean.SearchResultq;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.commonservice.user.bean.SearchResultUserInfop;
import com.seven.movie.commonservice.user.service.UserModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.mvp.contract.SearchResultUserContract;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.Subscriber;

@FragmentScope
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016H\u0002J \u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00192\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0014J\u001a\u0010\u001c\u001a\u0006\u0012\u0002\b\u00030\u00192\f\u0010\u001b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0019H\u0014J\f\u0010\u001d\u001a\u0006\u0012\u0002\b\u00030\u001eH\u0014J\u001c\u0010\u001f\u001a\u00020\u00142\b\u0010 \u001a\u0004\u0018\u00010\n2\b\u0010!\u001a\u0004\u0018\u00010\nH\u0014J\u0012\u0010\"\u001a\u00020\u00142\b\u0010#\u001a\u0004\u0018\u00010$H\u0014J\b\u0010%\u001a\u00020\u0014H\u0016J\b\u0010&\u001a\u00020\u0014H\u0014J\b\u0010'\u001a\u00020\u0014H\u0016J\u0010\u0010(\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030)H\u0014J\u0010\u0010*\u001a\u00020\u00142\u0006\u0010+\u001a\u00020,H\u0007J\u0010\u0010-\u001a\u00020\u00142\u0006\u0010.\u001a\u00020\u0016H\u0014J\u0010\u0010/\u001a\u00020\u00142\u0006\u00100\u001a\u00020\u0005H\u0002R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000¨\u00061"}, m104d2 = {"Lcom/seven/movie/user/mvp/presenter/SearchResultUserPresenter;", "Lcom/seven/movie/common/base/HLWBasePagePresenter;", "Lcom/seven/movie/user/mvp/contract/SearchResultUserContract$Model;", "Lcom/seven/movie/user/mvp/contract/SearchResultUserContract$View;", "", "Lcom/seven/movie/commonservice/user/bean/SearchResultUserInfop;", "model", "rootView", "(Lcom/seven/movie/user/mvp/contract/SearchResultUserContract$Model;Lcom/seven/movie/user/mvp/contract/SearchResultUserContract$View;)V", UriUtil.LOCAL_CONTENT_SCHEME, "", "itemType", "Lcom/seven/movie/common/mvp/model/adapter/MultiSearchHelper;", "mLVideoModelService", "Lcom/seven/movie/commonservice/lvideo/service/LVideoModelService;", "mSearchResultUserInfoAdapter", "Lcom/seven/movie/common/mvp/model/adapter/MultiSearchResultAdapter;", "mUserModelService", "Lcom/seven/movie/commonservice/user/service/UserModelService;", "attentionUser", "", "upId", "", "position", "convertPageData", "", "Lcom/seven/movie/common/mvp/model/adapter/MultiSearchItem;", "l", "convertPageHiddenData", "exePageRequest", "Lio/reactivex/Observable;", "handlerError", "errorCode", "errorMsg", "initParameter", "dataBundle", "Landroid/os/Bundle;", "loadFirstData", "loadPageEnd", C1065j.f696e, "providerAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "refreshFans", "shortAuthorRep", "Lcom/seven/movie/commonservice/svideo/bean/ShortAuthorRep;", "showErrorView", "requestDataType", "upInfo", "item", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes.dex */
public final class SearchResultUserPresenter extends HLWBasePagePresenter<SearchResultUserContract.Model, SearchResultUserContract.View, List<? extends SearchResultUserInfop>> {
    private String content;
    private MultiSearchHelper itemType;
    private LVideoModelService mLVideoModelService;
    private MultiSearchResultAdapter mSearchResultUserInfoAdapter;
    private UserModelService mUserModelService;

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected void showErrorView(int i) {
    }

    public static final /* synthetic */ MultiSearchResultAdapter access$getMSearchResultUserInfoAdapter$p(SearchResultUserPresenter searchResultUserPresenter) {
        MultiSearchResultAdapter multiSearchResultAdapter = searchResultUserPresenter.mSearchResultUserInfoAdapter;
        if (multiSearchResultAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSearchResultUserInfoAdapter");
        }
        return multiSearchResultAdapter;
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public /* bridge */ /* synthetic */ List convertPageData(List<? extends SearchResultUserInfop> list) {
        return convertPageData2((List<SearchResultUserInfop>) list);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public SearchResultUserPresenter(@NotNull SearchResultUserContract.Model model, @NotNull SearchResultUserContract.View rootView) {
        super(model, rootView);
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter
    protected void initParameter(@Nullable Bundle bundle) {
        this.content = bundle != null ? bundle.getString("keyWord", "") : null;
        this.itemType = new MultiSearchHelper();
        Object convertServiceForUri = ARouterUtils.convertServiceForUri(RouterHub.USER_MODEL_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri, "ARouterUtils.convertServ…erHub.USER_MODEL_SERVICE)");
        this.mUserModelService = (UserModelService) convertServiceForUri;
        Object convertServiceForUri2 = ARouterUtils.convertServiceForUri(RouterHub.LittleVideoComponent.LVIDEO_MODEL_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri2, "ARouterUtils.convertServ…ent.LVIDEO_MODEL_SERVICE)");
        this.mLVideoModelService = (LVideoModelService) convertServiceForUri2;
        this.mPageEngine.newBuilder().setPageSize(20).builder();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @NotNull
    protected BaseQuickAdapter<?, ?> providerAdapter() {
        this.mSearchResultUserInfoAdapter = new MultiSearchResultAdapter(false, 0, null, 7, null);
        MultiSearchResultAdapter multiSearchResultAdapter = this.mSearchResultUserInfoAdapter;
        if (multiSearchResultAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSearchResultUserInfoAdapter");
        }
        multiSearchResultAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.seven.movie.user.mvp.presenter.SearchResultUserPresenter$providerAdapter$1
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
                SearchResultUserInfop userInfo;
                Intrinsics.checkNotNullExpressionValue(view, "view");
                int id = view.getId();
                if (id == C5753R.C5758id.fl_attention) {
                    SearchResultUserPresenter searchResultUserPresenter = SearchResultUserPresenter.this;
                    MultiSearchItem item = SearchResultUserPresenter.access$getMSearchResultUserInfoAdapter$p(searchResultUserPresenter).getItem(i);
                    searchResultUserPresenter.attentionUser((item == null || (userInfo = item.getUserInfo()) == null) ? 0 : userInfo.getUpUid(), i);
                } else if (id == C5753R.C5758id.ll_user) {
                    SearchResultUserPresenter searchResultUserPresenter2 = SearchResultUserPresenter.this;
                    MultiSearchItem multiSearchItem = SearchResultUserPresenter.access$getMSearchResultUserInfoAdapter$p(searchResultUserPresenter2).getData().get(i);
                    SearchResultUserInfop userInfo2 = multiSearchItem != null ? multiSearchItem.getUserInfo() : null;
                    Intrinsics.checkNotNull(userInfo2);
                    searchResultUserPresenter2.upInfo(userInfo2);
                }
            }
        });
        MultiSearchResultAdapter multiSearchResultAdapter2 = this.mSearchResultUserInfoAdapter;
        if (multiSearchResultAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSearchResultUserInfoAdapter");
        }
        return multiSearchResultAdapter2;
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter, com.seven.movie.common.mvp.IPagePresenter
    public void onRefresh() {
        MultiSearchHelper multiSearchHelper = this.itemType;
        if (multiSearchHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemType");
        }
        multiSearchHelper.initLoader();
        super.onRefresh();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter, com.seven.movie.common.mvp.IPagePresenter
    public void loadFirstData() {
        MultiSearchHelper multiSearchHelper = this.itemType;
        if (multiSearchHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemType");
        }
        multiSearchHelper.initLoader();
        super.loadFirstData();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @NotNull
    protected Observable<?> exePageRequest() {
        SearchResultq searchResultq = new SearchResultq();
        searchResultq.setContent(this.content);
        this.mPageEngine.setParam(searchResultq);
        UserModelService userModelService = this.mUserModelService;
        if (userModelService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUserModelService");
        }
        Observable<BaseRep<List<SearchResultUserInfop>>> searchUserVodOptScoll = userModelService.searchUserVodOptScoll(this.mPageEngine.getmPage());
        Intrinsics.checkNotNullExpressionValue(searchUserVodOptScoll, "mUserModelService.search…l(mPageEngine.getmPage())");
        return searchUserVodOptScoll;
    }

    @NotNull
    /* renamed from: convertPageData  reason: avoid collision after fix types in other method */
    protected List<MultiSearchItem> convertPageData2(@Nullable List<SearchResultUserInfop> list) {
        List<MultiSearchItem> mutableList;
        if (list == null || !(!list.isEmpty())) {
            return new ArrayList();
        }
        MultiSearchHelper multiSearchHelper = this.itemType;
        if (multiSearchHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemType");
        }
        multiSearchHelper.addList(list, 3);
        MultiSearchHelper multiSearchHelper2 = this.itemType;
        if (multiSearchHelper2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemType");
        }
        mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) multiSearchHelper2.getMultiTypeItemLinkedList());
        return mutableList;
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected void handlerError(@Nullable String str, @Nullable String str2) {
        boolean equals;
        super.handlerError(str, str2);
        if (str != null) {
            equals = StringsKt__StringsJVMKt.equals(str, ResultCode.SEARCH_GUID_EMPTY, true);
            if (equals) {
                SearchResultUserContract.View view = (SearchResultUserContract.View) this.mRootView;
                if (str2 == null) {
                    str2 = "";
                }
                view.showEmptyView(str2);
                return;
            }
        }
        super.showErrorView(this.requestDataType);
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @NotNull
    protected List<?> convertPageHiddenData(@Nullable List<?> list) {
        List<?> mutableList;
        Intrinsics.checkNotNull(list);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj != null) {
                SearchResultUserInfop userInfo = ((MultiSearchItem) obj).getUserInfo();
                if (userInfo == null || userInfo.getUpUid() != -1) {
                    arrayList.add(obj);
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.common.mvp.model.adapter.MultiSearchItem");
            }
        }
        mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        return mutableList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void attentionUser(int i, final int i2) {
        LVideoModelService lVideoModelService = this.mLVideoModelService;
        if (lVideoModelService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLVideoModelService");
        }
        lVideoModelService.subscribeUpUser(composeHasLoading(this.mRootView), new NetModelCallback<String>() { // from class: com.seven.movie.user.mvp.presenter.SearchResultUserPresenter$attentionUser$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@NotNull String code) {
                Intrinsics.checkNotNullParameter(code, "code");
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(@Nullable String str) {
                SearchResultUserInfop userInfo = SearchResultUserPresenter.access$getMSearchResultUserInfoAdapter$p(SearchResultUserPresenter.this).getData().get(i2).getUserInfo();
                if (userInfo != null) {
                    userInfo.setRelation(1);
                }
                SearchResultUserInfop userInfo2 = SearchResultUserPresenter.access$getMSearchResultUserInfoAdapter$p(SearchResultUserPresenter.this).getData().get(i2).getUserInfo();
                if (userInfo2 != null) {
                    SearchResultUserInfop userInfo3 = SearchResultUserPresenter.access$getMSearchResultUserInfoAdapter$p(SearchResultUserPresenter.this).getData().get(i2).getUserInfo();
                    userInfo2.setFansCount((userInfo3 != null ? userInfo3.getFansCount() : 0) + 1);
                }
                SearchResultUserPresenter.access$getMSearchResultUserInfoAdapter$p(SearchResultUserPresenter.this).notifyItemChanged(i2);
            }
        }, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void upInfo(SearchResultUserInfop searchResultUserInfop) {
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

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected void loadPageEnd() {
        MultiSearchHelper multiSearchHelper = this.itemType;
        if (multiSearchHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemType");
        }
        multiSearchHelper.clearData();
        super.loadPageEnd();
        this.mStatusViewUse.showNoNextPage(5);
    }

    @Subscriber(tag = EventBusHub.SVIDEO.ATTENTION_CHANGE)
    public final void refreshFans(@NotNull ShortAuthorRep shortAuthorRep) {
        Intrinsics.checkNotNullParameter(shortAuthorRep, "shortAuthorRep");
        onRefresh();
    }
}
