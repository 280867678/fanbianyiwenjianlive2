package com.seven.movie.community.mvp.presenter;

import android.os.Bundle;
import com.alipay.sdk.widget.C1065j;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.commonres.adapter.multihelper.MultiTypeItem;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.community.bean.rep.PageResponse;
import com.seven.movie.commonservice.p069ad.service.ADBizService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.community.app.service.PostsSessionSingleton;
import com.seven.movie.community.mvp.contract.CommunityViewContract;
import com.seven.movie.community.mvp.model.entity.req.AskQueryPostsReq;
import com.seven.movie.community.mvp.model.entity.req.QueryNextReq;
import com.seven.movie.community.mvp.model.entity.req.QueryPostReq;
import com.seven.movie.community.mvp.model.entity.req.QueryPostsByTagIdReq;
import com.seven.movie.community.mvp.model.entity.req.QueryUpPostsReq;
import com.seven.movie.community.mvp.p073ui.adapter.item.CommunityItemAdapter;
import com.seven.movie.community.mvp.p073ui.adapter.item.CommunityItemHelper;
import com.seven.movie.community.mvp.p073ui.widget.CommunityPageView;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0001B\u0015\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\u001e\u0010H\u001a\b\u0012\u0004\u0012\u00020.0I2\u000e\u0010J\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010.0IH\u0002J\u001e\u0010K\u001a\b\u0012\u0004\u0012\u00020.0I2\u000e\u0010L\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010.0\u0004H\u0014J\f\u0010M\u001a\u0006\u0012\u0002\b\u00030NH\u0014J\u0012\u0010O\u001a\u00020P2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\b\u0010Q\u001a\u00020PH\u0016J\b\u0010R\u001a\u00020PH\u0016J\u0010\u0010S\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030TH\u0014J\u0016\u0010U\u001a\u00020P2\f\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00160IH\u0002J\u000e\u0010W\u001a\u00020P2\u0006\u0010(\u001a\u00020\u0016J\u0016\u0010X\u001a\u00020P2\f\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00160IH\u0002J\u0016\u0010Y\u001a\u00020P2\f\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00160IH\u0002J\u0010\u0010Z\u001a\u00020P2\b\b\u0001\u0010?\u001a\u00020\u0016J\u0014\u0010[\u001a\u00020P2\f\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00160IJ\u0016\u0010\\\u001a\u00020P2\f\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00160IH\u0002R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001e\u0010\"\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b#\u0010\u0018\"\u0004\b$\u0010\u001aR\u001e\u0010%\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b&\u0010\u0018\"\u0004\b'\u0010\u001aR\u001a\u0010(\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001c\u0010-\u001a\u0004\u0018\u00010.X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001a\u00103\u001a\u000204X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001e\u00109\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b:\u0010\u0018\"\u0004\b;\u0010\u001aR\u001e\u0010<\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b=\u0010\u0018\"\u0004\b>\u0010\u001aR\u001a\u0010?\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010*\"\u0004\bA\u0010,R\u001c\u0010B\u001a\u0004\u0018\u00010CX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010E\"\u0004\bF\u0010G¨\u0006]"}, m104d2 = {"Lcom/seven/movie/community/mvp/presenter/CommunityPageViewPresenter;", "Lcom/seven/movie/common/base/HLWBasePagePresenter;", "Lcom/seven/movie/community/mvp/contract/CommunityViewContract$Model;", "Lcom/seven/movie/community/mvp/contract/CommunityViewContract$View;", "", "Lcom/seven/movie/commonservice/community/bean/rep/PageResponse;", "model", "rootView", "(Lcom/seven/movie/community/mvp/contract/CommunityViewContract$Model;Lcom/seven/movie/community/mvp/contract/CommunityViewContract$View;)V", "adService", "Lcom/seven/movie/commonservice/ad/service/ADBizService;", "getAdService", "()Lcom/seven/movie/commonservice/ad/service/ADBizService;", "setAdService", "(Lcom/seven/movie/commonservice/ad/service/ADBizService;)V", "askQueryPostsReq", "Lcom/seven/movie/community/mvp/model/entity/req/AskQueryPostsReq;", "getAskQueryPostsReq", "()Lcom/seven/movie/community/mvp/model/entity/req/AskQueryPostsReq;", "setAskQueryPostsReq", "(Lcom/seven/movie/community/mvp/model/entity/req/AskQueryPostsReq;)V", "bounty", "", "getBounty", "()Ljava/lang/Integer;", "setBounty", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "dataBundle", "Landroid/os/Bundle;", "getDataBundle", "()Landroid/os/Bundle;", "setDataBundle", "(Landroid/os/Bundle;)V", "lastDay", "getLastDay", "setLastDay", "orderType", "getOrderType", "setOrderType", "pageId", "getPageId", "()I", "setPageId", "(I)V", "pageRequest", "", "getPageRequest", "()Ljava/lang/Object;", "setPageRequest", "(Ljava/lang/Object;)V", "queryPostReq", "Lcom/seven/movie/community/mvp/model/entity/req/QueryPostReq;", "getQueryPostReq", "()Lcom/seven/movie/community/mvp/model/entity/req/QueryPostReq;", "setQueryPostReq", "(Lcom/seven/movie/community/mvp/model/entity/req/QueryPostReq;)V", "queryType", "getQueryType", "setQueryType", "status", "getStatus", "setStatus", "type", "getType", "setType", "typeHelper", "Lcom/seven/movie/community/mvp/ui/adapter/item/CommunityItemHelper;", "getTypeHelper", "()Lcom/seven/movie/community/mvp/ui/adapter/item/CommunityItemHelper;", "setTypeHelper", "(Lcom/seven/movie/community/mvp/ui/adapter/item/CommunityItemHelper;)V", "checkUserList", "", "list", "convertPageHiddenData", "l", "exePageRequest", "Lio/reactivex/Observable;", "init", "", "loadFirstData", C1065j.f696e, "providerAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "setAttentionResult", "data", "setDefaultData", "setMovieResult", "setRecommendResult", "setRequestType", "setSearchResultData", "setUpdateResult", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class CommunityPageViewPresenter extends HLWBasePagePresenter<CommunityViewContract.Model, CommunityViewContract.View, List<PageResponse>> {
    @Nullable
    private ADBizService adService;
    @Nullable
    private AskQueryPostsReq askQueryPostsReq;
    @Nullable
    private Integer bounty;
    @Nullable
    private Bundle dataBundle;
    @Nullable
    private Integer lastDay;
    @Nullable
    private Integer orderType;
    private int pageId;
    @Nullable
    private Object pageRequest;
    @NotNull
    private QueryPostReq queryPostReq = new QueryPostReq();
    @Nullable
    private Integer queryType;
    @Nullable
    private Integer status;
    private int type;
    @Nullable
    private CommunityItemHelper typeHelper;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunityPageViewPresenter(@NotNull CommunityViewContract.Model model, @NotNull CommunityViewContract.View rootView) {
        super(model, rootView);
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    public final int getPageId() {
        return this.pageId;
    }

    public final void setPageId(int i) {
        this.pageId = i;
    }

    @Nullable
    public final Object getPageRequest() {
        return this.pageRequest;
    }

    public final void setPageRequest(@Nullable Object obj) {
        this.pageRequest = obj;
    }

    public final int getType() {
        return this.type;
    }

    public final void setType(int i) {
        this.type = i;
    }

    @Nullable
    public final Bundle getDataBundle() {
        return this.dataBundle;
    }

    public final void setDataBundle(@Nullable Bundle bundle) {
        this.dataBundle = bundle;
    }

    @Nullable
    public final ADBizService getAdService() {
        return this.adService;
    }

    public final void setAdService(@Nullable ADBizService aDBizService) {
        this.adService = aDBizService;
    }

    @Nullable
    public final CommunityItemHelper getTypeHelper() {
        return this.typeHelper;
    }

    public final void setTypeHelper(@Nullable CommunityItemHelper communityItemHelper) {
        this.typeHelper = communityItemHelper;
    }

    @Nullable
    public final AskQueryPostsReq getAskQueryPostsReq() {
        return this.askQueryPostsReq;
    }

    public final void setAskQueryPostsReq(@Nullable AskQueryPostsReq askQueryPostsReq) {
        this.askQueryPostsReq = askQueryPostsReq;
    }

    @Nullable
    public final Integer getBounty() {
        return this.bounty;
    }

    public final void setBounty(@Nullable Integer num) {
        this.bounty = num;
    }

    @Nullable
    public final Integer getLastDay() {
        return this.lastDay;
    }

    public final void setLastDay(@Nullable Integer num) {
        this.lastDay = num;
    }

    @Nullable
    public final Integer getOrderType() {
        return this.orderType;
    }

    public final void setOrderType(@Nullable Integer num) {
        this.orderType = num;
    }

    @Nullable
    public final Integer getQueryType() {
        return this.queryType;
    }

    public final void setQueryType(@Nullable Integer num) {
        this.queryType = num;
    }

    @Nullable
    public final Integer getStatus() {
        return this.status;
    }

    public final void setStatus(@Nullable Integer num) {
        this.status = num;
    }

    @NotNull
    public final QueryPostReq getQueryPostReq() {
        return this.queryPostReq;
    }

    public final void setQueryPostReq(@NotNull QueryPostReq queryPostReq) {
        Intrinsics.checkNotNullParameter(queryPostReq, "<set-?>");
        this.queryPostReq = queryPostReq;
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(@Nullable Bundle bundle) {
        this.dataBundle = bundle;
        this.adService = (ADBizService) ARouterUtils.convertServiceForUri(RouterHub.ADComponent.FETCH_AD_SERVICE);
        this.typeHelper = new CommunityItemHelper();
        setDefaultData(this.pageId);
        super.init(bundle);
    }

    public final void setRequestType(@CommunityPageView.TypeCheck int i) {
        this.type = i;
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @NotNull
    protected BaseQuickAdapter<?, ?> providerAdapter() {
        return new CommunityItemAdapter();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @NotNull
    protected Observable<?> exePageRequest() {
        int i = this.type;
        int i2 = 1;
        int i3 = 0;
        if (i != 1) {
            QueryNextReq queryNextReq = null;
            Integer num = null;
            if (i == 2) {
                Bundle bundle = this.dataBundle;
                if (bundle != null) {
                    queryNextReq = (QueryNextReq) bundle.getParcelable(StoryMenuPresenter.DATA_REQUEST);
                }
                this.pageRequest = queryNextReq;
                this.mPageEngine.setParam(this.pageRequest);
                BasePageReq<Object> basePageReq = this.mPageEngine.getmPage();
                Intrinsics.checkNotNullExpressionValue(basePageReq, "mPageEngine.getmPage()");
                return ((CommunityViewContract.Model) this.mModel).queryMenu(basePageReq);
            } else if (i == 3 || i == 4) {
                Bundle bundle2 = this.dataBundle;
                if (bundle2 != null) {
                    i3 = bundle2.getInt(EventBusHub.Community.QUERY_TYPE, 0);
                }
                Bundle bundle3 = this.dataBundle;
                if (bundle3 != null) {
                    num = Integer.valueOf(bundle3.getInt(EventBusHub.Community.UP_ID));
                }
                this.pageRequest = new QueryUpPostsReq(i3, num);
                this.mPageEngine.setParam(this.pageRequest);
                BasePageReq<Object> basePageReq2 = this.mPageEngine.getmPage();
                Intrinsics.checkNotNullExpressionValue(basePageReq2, "mPageEngine.getmPage()");
                return ((CommunityViewContract.Model) this.mModel).queryUpPosts(basePageReq2);
            } else {
                this.mPageEngine.newBuilder().setPageSize(10).builder();
                Bundle bundle4 = this.dataBundle;
                if (bundle4 != null) {
                    i3 = bundle4.getInt(CommunityPagePresenter.DATA, 0);
                }
                this.pageId = i3;
                this.queryPostReq.setPageId(this.pageId);
                this.mPageEngine.setParam(this.queryPostReq);
                BasePageReq<Object> basePageReq3 = this.mPageEngine.getmPage();
                Intrinsics.checkNotNullExpressionValue(basePageReq3, "mPageEngine.getmPage()");
                return ((CommunityViewContract.Model) this.mModel).queryNewPage(basePageReq3);
            }
        } else {
            Bundle bundle5 = this.dataBundle;
            if (bundle5 != null) {
                i3 = bundle5.getInt(CommunityTagPagePresenter.TAG_ID, 0);
            }
            Bundle bundle6 = this.dataBundle;
            if (bundle6 != null) {
                i2 = bundle6.getInt(CommunityTagPagePresenter.TAG_TYPE, 1);
            }
            this.pageRequest = new QueryPostsByTagIdReq(i3, i2);
            this.mPageEngine.setParam(this.pageRequest);
            BasePageReq<Object> basePageReq4 = this.mPageEngine.getmPage();
            Intrinsics.checkNotNullExpressionValue(basePageReq4, "mPageEngine.getmPage()");
            return ((CommunityViewContract.Model) this.mModel).queryPostsByTagId(basePageReq4);
        }
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter, com.seven.movie.common.mvp.IPagePresenter
    public void onRefresh() {
        CommunityItemHelper communityItemHelper = this.typeHelper;
        if (communityItemHelper != null) {
            communityItemHelper.initLoader();
        }
        super.onRefresh();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter, com.seven.movie.common.mvp.IPagePresenter
    public void loadFirstData() {
        CommunityItemHelper communityItemHelper = this.typeHelper;
        if (communityItemHelper != null) {
            communityItemHelper.initLoader();
        }
        super.loadFirstData();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @NotNull
    public List<Object> convertPageHiddenData(@NotNull List<Object> l) {
        LinkedList<MultiTypeItem> typeItemLinkedList;
        int i;
        Intrinsics.checkNotNullParameter(l, "l");
        CommunityItemHelper communityItemHelper = this.typeHelper;
        if (communityItemHelper != null) {
            communityItemHelper.initLoader();
        }
        if (this.type == 4 && ((i = this.requestDataType) == 1 || i == 2)) {
            return checkUserList(l);
        }
        for (Object obj : l) {
            if (obj != null) {
                PageResponse pageResponse = (PageResponse) obj;
                int i2 = this.pageId;
                if (i2 == 0 || i2 == 2) {
                    pageResponse.setTopNum(0);
                }
                if (pageResponse.getPostAdKey() != null) {
                    CommunityItemHelper communityItemHelper2 = this.typeHelper;
                    if (communityItemHelper2 != null) {
                        communityItemHelper2.addItem(pageResponse, 1);
                    }
                    CommunityItemHelper communityItemHelper3 = this.typeHelper;
                    if (communityItemHelper3 != null) {
                        ADBizService aDBizService = this.adService;
                        communityItemHelper3.addItem(aDBizService != null ? aDBizService.fetchOrderADByKey(pageResponse.getPostAdKey()) : null, 2);
                    }
                } else {
                    CommunityItemHelper communityItemHelper4 = this.typeHelper;
                    if (communityItemHelper4 != null) {
                        communityItemHelper4.addItem(pageResponse, 1);
                    }
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commonservice.community.bean.rep.PageResponse");
            }
        }
        CommunityItemHelper communityItemHelper5 = this.typeHelper;
        return (communityItemHelper5 == null || (typeItemLinkedList = communityItemHelper5.getTypeItemLinkedList()) == null) ? new ArrayList() : typeItemLinkedList;
    }

    private final List<Object> checkUserList(List<? extends Object> list) {
        List mutableList;
        ArrayList arrayList;
        List mutableList2;
        LinkedList<MultiTypeItem> typeItemLinkedList;
        mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) PostsSessionSingleton.INSTANCE.getUsefulSessionList());
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (obj != null) {
                arrayList2.add(Integer.valueOf(((PageResponse) obj).getId()));
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commonservice.community.bean.rep.PageResponse");
            }
        }
        if (mutableList != null) {
            arrayList = new ArrayList();
            for (Object obj2 : mutableList) {
                if (obj2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commonservice.community.bean.rep.PageResponse");
                } else if (!arrayList2.contains(Integer.valueOf(((PageResponse) obj2).getId()))) {
                    arrayList.add(obj2);
                }
            }
        } else {
            arrayList = null;
        }
        mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        mutableList2.addAll(list);
        if (mutableList2 != null) {
            for (Object obj3 : mutableList2) {
                if (obj3 != null) {
                    PageResponse pageResponse = (PageResponse) obj3;
                    int i = this.pageId;
                    if (i == 0 || i == 2) {
                        pageResponse.setTopNum(0);
                    }
                    CommunityItemHelper communityItemHelper = this.typeHelper;
                    if (communityItemHelper != null) {
                        communityItemHelper.addItem(obj3, 1);
                    }
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commonservice.community.bean.rep.PageResponse");
                }
            }
        }
        CommunityItemHelper communityItemHelper2 = this.typeHelper;
        return (communityItemHelper2 == null || (typeItemLinkedList = communityItemHelper2.getTypeItemLinkedList()) == null) ? new ArrayList() : typeItemLinkedList;
    }

    public final void setDefaultData(int i) {
        if (i == 0 || i == 1 || i == 3) {
            this.queryPostReq.setOrderType(0);
        } else {
            this.queryPostReq.setOrderType(null);
        }
    }

    public final void setSearchResultData(@NotNull List<Integer> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.mAdapter.setNewData(new ArrayList());
        int i = this.pageId;
        if (i == 0) {
            setAttentionResult(data);
        } else if (i == 1) {
            setRecommendResult(data);
        } else if (i == 2) {
            setUpdateResult(data);
        } else if (i == 3) {
            setMovieResult(data);
        }
        loadFirstData();
    }

    private final void setAttentionResult(List<Integer> list) {
        int intValue = list.get(0).intValue();
        if (intValue != 0) {
            this.queryPostReq.setPostsMsgType(Integer.valueOf(intValue));
        } else {
            this.queryPostReq.setPostsMsgType(null);
        }
        if (list.get(1).intValue() != 0) {
            this.queryPostReq.setSameCity(1);
        } else {
            this.queryPostReq.setSameCity(null);
        }
        this.queryPostReq.setOrderType(list.get(2));
    }

    private final void setRecommendResult(List<Integer> list) {
        int intValue = list.get(0).intValue();
        if (intValue != 0) {
            this.queryPostReq.setPostsMsgType(Integer.valueOf(intValue));
        } else {
            this.queryPostReq.setPostsMsgType(null);
        }
        if (list.get(1).intValue() != 0) {
            this.queryPostReq.setSameCity(1);
        } else {
            this.queryPostReq.setSameCity(null);
        }
        int intValue2 = list.get(2).intValue();
        if (intValue2 == 0) {
            this.queryPostReq.setOrderType(0);
        } else if (intValue2 == 1) {
            this.queryPostReq.setOrderType(2);
        } else if (intValue2 == 2) {
            this.queryPostReq.setOrderType(3);
        }
    }

    private final void setUpdateResult(List<Integer> list) {
        int intValue = list.get(0).intValue();
        if (intValue != 0) {
            this.queryPostReq.setPostsMsgType(Integer.valueOf(intValue));
        } else {
            this.queryPostReq.setPostsMsgType(null);
        }
        if (list.get(1).intValue() != 0) {
            this.queryPostReq.setSameCity(1);
        } else {
            this.queryPostReq.setSameCity(null);
        }
    }

    private final void setMovieResult(List<Integer> list) {
        int intValue = list.get(0).intValue();
        if (intValue == 0) {
            this.queryPostReq.setPostsMsgType(null);
        } else if (intValue == 1) {
            this.queryPostReq.setPostsMsgType(3);
        } else if (intValue == 2) {
            this.queryPostReq.setPostsMsgType(4);
        }
        int intValue2 = list.get(1).intValue();
        if (intValue2 == 0) {
            this.queryPostReq.setOrderType(0);
        } else if (intValue2 == 1) {
            this.queryPostReq.setOrderType(2);
        } else if (intValue2 == 2) {
            this.queryPostReq.setOrderType(3);
        }
    }
}
