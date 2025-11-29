package com.seven.movie.community.mvp.presenter;

import android.os.Bundle;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.commonres.adapter.multihelper.BaseTypeItemHelper;
import com.seven.movie.commonsdk.core.EventBusHub.Community;
import com.seven.movie.commonsdk.core.RouterHub.ADComponent;
import com.seven.movie.commonservice.ad.service.ADBizService;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.community.bean.rep.PageResponse;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.community.app.service.PostsSessionSingleton;
import com.seven.movie.community.mvp.contract.CommunityViewContract$Model;
import com.seven.movie.community.mvp.contract.CommunityViewContract$View;
import com.seven.movie.community.mvp.model.entity.req.AskQueryPostsReq;
import com.seven.movie.community.mvp.model.entity.req.QueryNextReq;
import com.seven.movie.community.mvp.model.entity.req.QueryPostReq;
import com.seven.movie.community.mvp.model.entity.req.QueryPostsByTagIdReq;
import com.seven.movie.community.mvp.model.entity.req.QueryUpPostsReq;
import com.seven.movie.community.mvp.ui.adapter.item.CommunityItemAdapter;
import com.seven.movie.community.mvp.ui.adapter.item.CommunityItemHelper;
import com.seven.movie.community.mvp.ui.widget.CommunityPageView$TypeCheck;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0001B\u0015\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\u001e\u0010H\u001a\b\u0012\u0004\u0012\u00020.0I2\u000e\u0010J\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010.0IH\u0002J\u001e\u0010K\u001a\b\u0012\u0004\u0012\u00020.0I2\u000e\u0010L\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010.0\u0004H\u0014J\f\u0010M\u001a\u0006\u0012\u0002\b\u00030NH\u0014J\u0012\u0010O\u001a\u00020P2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\b\u0010Q\u001a\u00020PH\u0016J\b\u0010R\u001a\u00020PH\u0016J\u0010\u0010S\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030TH\u0014J\u0016\u0010U\u001a\u00020P2\f\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00160IH\u0002J\u000e\u0010W\u001a\u00020P2\u0006\u0010(\u001a\u00020\u0016J\u0016\u0010X\u001a\u00020P2\f\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00160IH\u0002J\u0016\u0010Y\u001a\u00020P2\f\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00160IH\u0002J\u0010\u0010Z\u001a\u00020P2\b\b\u0001\u0010?\u001a\u00020\u0016J\u0014\u0010[\u001a\u00020P2\f\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00160IJ\u0016\u0010\\\u001a\u00020P2\f\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00160IH\u0002R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001e\u0010\"\u001a\u0004\u0018\u00010\u0016X\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b#\u0010\u0018\"\u0004\b$\u0010\u001aR\u001e\u0010%\u001a\u0004\u0018\u00010\u0016X\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b&\u0010\u0018\"\u0004\b'\u0010\u001aR\u001a\u0010(\u001a\u00020\u0016X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001c\u0010-\u001a\u0004\u0018\u00010.X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001a\u00103\u001a\u000204X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001e\u00109\u001a\u0004\u0018\u00010\u0016X\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b:\u0010\u0018\"\u0004\b;\u0010\u001aR\u001e\u0010<\u001a\u0004\u0018\u00010\u0016X\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b=\u0010\u0018\"\u0004\b>\u0010\u001aR\u001a\u0010?\u001a\u00020\u0016X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010*\"\u0004\bA\u0010,R\u001c\u0010B\u001a\u0004\u0018\u00010CX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010E\"\u0004\bF\u0010G¨\u0006]"}, d2 = {"Lcom/seven/movie/community/mvp/presenter/CommunityPageViewPresenter;", "Lcom/seven/movie/common/base/HLWBasePagePresenter;", "Lcom/seven/movie/community/mvp/contract/CommunityViewContract$Model;", "Lcom/seven/movie/community/mvp/contract/CommunityViewContract$View;", "", "Lcom/seven/movie/commonservice/community/bean/rep/PageResponse;", "model", "rootView", "(Lcom/seven/movie/community/mvp/contract/CommunityViewContract$Model;Lcom/seven/movie/community/mvp/contract/CommunityViewContract$View;)V", "adService", "Lcom/seven/movie/commonservice/ad/service/ADBizService;", "getAdService", "()Lcom/seven/movie/commonservice/ad/service/ADBizService;", "setAdService", "(Lcom/seven/movie/commonservice/ad/service/ADBizService;)V", "askQueryPostsReq", "Lcom/seven/movie/community/mvp/model/entity/req/AskQueryPostsReq;", "getAskQueryPostsReq", "()Lcom/seven/movie/community/mvp/model/entity/req/AskQueryPostsReq;", "setAskQueryPostsReq", "(Lcom/seven/movie/community/mvp/model/entity/req/AskQueryPostsReq;)V", "bounty", "", "getBounty", "()Ljava/lang/Integer;", "setBounty", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "dataBundle", "Landroid/os/Bundle;", "getDataBundle", "()Landroid/os/Bundle;", "setDataBundle", "(Landroid/os/Bundle;)V", "lastDay", "getLastDay", "setLastDay", "orderType", "getOrderType", "setOrderType", "pageId", "getPageId", "()I", "setPageId", "(I)V", "pageRequest", "", "getPageRequest", "()Ljava/lang/Object;", "setPageRequest", "(Ljava/lang/Object;)V", "queryPostReq", "Lcom/seven/movie/community/mvp/model/entity/req/QueryPostReq;", "getQueryPostReq", "()Lcom/seven/movie/community/mvp/model/entity/req/QueryPostReq;", "setQueryPostReq", "(Lcom/seven/movie/community/mvp/model/entity/req/QueryPostReq;)V", "queryType", "getQueryType", "setQueryType", "status", "getStatus", "setStatus", "type", "getType", "setType", "typeHelper", "Lcom/seven/movie/community/mvp/ui/adapter/item/CommunityItemHelper;", "getTypeHelper", "()Lcom/seven/movie/community/mvp/ui/adapter/item/CommunityItemHelper;", "setTypeHelper", "(Lcom/seven/movie/community/mvp/ui/adapter/item/CommunityItemHelper;)V", "checkUserList", "", "list", "convertPageHiddenData", "l", "exePageRequest", "Lio/reactivex/Observable;", "init", "", "loadFirstData", "onRefresh", "providerAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "setAttentionResult", "data", "setDefaultData", "setMovieResult", "setRecommendResult", "setRequestType", "setSearchResultData", "setUpdateResult", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityPageViewPresenter extends HLWBasePagePresenter<CommunityViewContract$Model, CommunityViewContract$View, List<PageResponse>> {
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

    public CommunityPageViewPresenter(@NotNull CommunityViewContract$Model communityViewContract$Model, @NotNull CommunityViewContract$View communityViewContract$View) {
        Intrinsics.checkNotNullParameter(communityViewContract$Model, "model");
        Intrinsics.checkNotNullParameter(communityViewContract$View, "rootView");
        super(communityViewContract$Model, communityViewContract$View);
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

    public void init(@Nullable Bundle bundle) {
        this.dataBundle = bundle;
        this.adService = (ADBizService) ARouterUtils.convertServiceForUri(ADComponent.FETCH_AD_SERVICE);
        this.typeHelper = new CommunityItemHelper();
        setDefaultData(this.pageId);
        super.init(bundle);
    }

    public final void setRequestType(@CommunityPageView$TypeCheck int i) {
        this.type = i;
    }

    @NotNull
    protected BaseQuickAdapter<?, ?> providerAdapter() {
        return new CommunityItemAdapter();
    }

    @NotNull
    protected Observable<?> exePageRequest() {
        int i = this.type;
        int i2 = 1;
        String str = "mPageEngine.getmPage()";
        int i3 = 0;
        Bundle bundle;
        CommunityViewContract$Model communityViewContract$Model;
        BasePageReq basePageReq;
        if (i != 1) {
            Object obj = null;
            if (i == 2) {
                bundle = this.dataBundle;
                if (bundle != null) {
                    obj = (QueryNextReq) bundle.getParcelable(StoryMenuPresenter.DATA_REQUEST);
                }
                this.pageRequest = obj;
                this.mPageEngine.setParam(this.pageRequest);
                communityViewContract$Model = (CommunityViewContract$Model) this.mModel;
                basePageReq = this.mPageEngine.getmPage();
                Intrinsics.checkNotNullExpressionValue(basePageReq, str);
                return communityViewContract$Model.queryMenu(basePageReq);
            } else if (i == 3 || i == 4) {
                Integer valueOf;
                bundle = this.dataBundle;
                if (bundle != null) {
                    i3 = bundle.getInt(Community.QUERY_TYPE, 0);
                }
                bundle = this.dataBundle;
                if (bundle != null) {
                    valueOf = Integer.valueOf(bundle.getInt(Community.UP_ID));
                }
                this.pageRequest = new QueryUpPostsReq(i3, valueOf);
                this.mPageEngine.setParam(this.pageRequest);
                communityViewContract$Model = (CommunityViewContract$Model) this.mModel;
                basePageReq = this.mPageEngine.getmPage();
                Intrinsics.checkNotNullExpressionValue(basePageReq, str);
                return communityViewContract$Model.queryUpPosts(basePageReq);
            } else {
                this.mPageEngine.newBuilder().setPageSize(10).builder();
                bundle = this.dataBundle;
                if (bundle != null) {
                    i3 = bundle.getInt(CommunityPagePresenter.DATA, 0);
                }
                this.pageId = i3;
                this.queryPostReq.setPageId(this.pageId);
                this.mPageEngine.setParam(this.queryPostReq);
                communityViewContract$Model = (CommunityViewContract$Model) this.mModel;
                basePageReq = this.mPageEngine.getmPage();
                Intrinsics.checkNotNullExpressionValue(basePageReq, str);
                return communityViewContract$Model.queryNewPage(basePageReq);
            }
        }
        bundle = this.dataBundle;
        if (bundle != null) {
            i3 = bundle.getInt(CommunityTagPagePresenter.TAG_ID, 0);
        }
        bundle = this.dataBundle;
        if (bundle != null) {
            i2 = bundle.getInt(CommunityTagPagePresenter.TAG_TYPE, 1);
        }
        this.pageRequest = new QueryPostsByTagIdReq(i3, i2);
        this.mPageEngine.setParam(this.pageRequest);
        communityViewContract$Model = (CommunityViewContract$Model) this.mModel;
        basePageReq = this.mPageEngine.getmPage();
        Intrinsics.checkNotNullExpressionValue(basePageReq, str);
        return communityViewContract$Model.queryPostsByTagId(basePageReq);
    }

    public void onRefresh() {
        BaseTypeItemHelper baseTypeItemHelper = this.typeHelper;
        if (baseTypeItemHelper != null) {
            baseTypeItemHelper.initLoader();
        }
        super.onRefresh();
    }

    public void loadFirstData() {
        BaseTypeItemHelper baseTypeItemHelper = this.typeHelper;
        if (baseTypeItemHelper != null) {
            baseTypeItemHelper.initLoader();
        }
        super.loadFirstData();
    }

    @NotNull
    protected List<Object> convertPageHiddenData(@NotNull List<Object> list) {
        Intrinsics.checkNotNullParameter(list, "l");
        BaseTypeItemHelper baseTypeItemHelper = this.typeHelper;
        if (baseTypeItemHelper != null) {
            baseTypeItemHelper.initLoader();
        }
        if (this.type == 4) {
            int i = this.requestDataType;
            if (i == 1 || i == 2) {
                return checkUserList(list);
            }
        }
        for (Object next : list) {
            if (next != null) {
                PageResponse pageResponse = (PageResponse) next;
                int i2 = this.pageId;
                if (i2 == 0 || i2 == 2) {
                    pageResponse.setTopNum(0);
                }
                BaseTypeItemHelper baseTypeItemHelper2;
                if (pageResponse.getPostAdKey() != null) {
                    baseTypeItemHelper2 = this.typeHelper;
                    if (baseTypeItemHelper2 != null) {
                        baseTypeItemHelper2.addItem(pageResponse, 1);
                    }
                    baseTypeItemHelper2 = this.typeHelper;
                    if (baseTypeItemHelper2 != null) {
                        ADBizService aDBizService = this.adService;
                        baseTypeItemHelper2.addItem(aDBizService != null ? aDBizService.fetchOrderADByKey(pageResponse.getPostAdKey()) : null, 2);
                    }
                } else {
                    baseTypeItemHelper2 = this.typeHelper;
                    if (baseTypeItemHelper2 != null) {
                        baseTypeItemHelper2.addItem(pageResponse, 1);
                    }
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commonservice.community.bean.rep.PageResponse");
            }
        }
        list = this.typeHelper;
        if (list != null) {
            list = list.getTypeItemLinkedList();
            if (list != null) {
                return list;
            }
        }
        list = new ArrayList();
        return list;
    }

    private final List<Object> checkUserList(List<? extends Object> list) {
        Collection arrayList;
        Iterable toMutableList = CollectionsKt.toMutableList(PostsSessionSingleton.INSTANCE.getUsefulSessionList());
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            String str = "null cannot be cast to non-null type com.seven.movie.commonservice.community.bean.rep.PageResponse";
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next != null) {
                arrayList2.add(Integer.valueOf(((PageResponse) next).getId()));
            } else {
                throw new NullPointerException(str);
            }
        }
        if (toMutableList != null) {
            arrayList = new ArrayList();
            for (Object next2 : toMutableList) {
                if (next2 == null) {
                    throw new NullPointerException(str);
                } else if ((arrayList2.contains(Integer.valueOf(((PageResponse) next2).getId())) ^ 1) != 0) {
                    arrayList.add(next2);
                }
            }
        } else {
            arrayList = null;
        }
        toMutableList = CollectionsKt.toMutableList(arrayList);
        toMutableList.addAll(list);
        if (toMutableList != null) {
            for (Object next3 : toMutableList) {
                if (next3 != null) {
                    PageResponse pageResponse = (PageResponse) next3;
                    int i = this.pageId;
                    if (i == 0 || i == 2) {
                        pageResponse.setTopNum(0);
                    }
                    BaseTypeItemHelper baseTypeItemHelper = this.typeHelper;
                    if (baseTypeItemHelper != null) {
                        baseTypeItemHelper.addItem(next3, 1);
                    }
                } else {
                    throw new NullPointerException(str);
                }
            }
        }
        list = this.typeHelper;
        if (list != null) {
            list = list.getTypeItemLinkedList();
            if (list != null) {
                return list;
            }
        }
        return new ArrayList();
    }

    public final void setDefaultData(int i) {
        if (i == 0 || i == 1 || i == 3) {
            this.queryPostReq.setOrderType(Integer.valueOf(0));
        } else {
            this.queryPostReq.setOrderType(null);
        }
    }

    public final void setSearchResultData(@NotNull List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "data");
        this.mAdapter.setNewData(new ArrayList());
        int i = this.pageId;
        if (i == 0) {
            setAttentionResult(list);
        } else if (i == 1) {
            setRecommendResult(list);
        } else if (i == 2) {
            setUpdateResult(list);
        } else if (i == 3) {
            setMovieResult(list);
        }
        loadFirstData();
    }

    private final void setAttentionResult(List<Integer> list) {
        int intValue = ((Number) list.get(0)).intValue();
        if (intValue != 0) {
            this.queryPostReq.setPostsMsgType(Integer.valueOf(intValue));
        } else {
            this.queryPostReq.setPostsMsgType(null);
        }
        if (((Number) list.get(1)).intValue() != 0) {
            this.queryPostReq.setSameCity(Integer.valueOf(1));
        } else {
            this.queryPostReq.setSameCity(null);
        }
        this.queryPostReq.setOrderType((Integer) list.get(2));
    }

    private final void setRecommendResult(List<Integer> list) {
        int intValue = ((Number) list.get(0)).intValue();
        if (intValue != 0) {
            this.queryPostReq.setPostsMsgType(Integer.valueOf(intValue));
        } else {
            this.queryPostReq.setPostsMsgType(null);
        }
        if (((Number) list.get(1)).intValue() != 0) {
            this.queryPostReq.setSameCity(Integer.valueOf(1));
        } else {
            this.queryPostReq.setSameCity(null);
        }
        list = ((Number) list.get(2)).intValue();
        if (list == null) {
            this.queryPostReq.setOrderType(Integer.valueOf(0));
        } else if (list == 1) {
            this.queryPostReq.setOrderType(Integer.valueOf(2));
        } else if (list == 2) {
            this.queryPostReq.setOrderType(Integer.valueOf(3));
        }
    }

    private final void setUpdateResult(List<Integer> list) {
        int intValue = ((Number) list.get(0)).intValue();
        if (intValue != 0) {
            this.queryPostReq.setPostsMsgType(Integer.valueOf(intValue));
        } else {
            this.queryPostReq.setPostsMsgType(null);
        }
        if (((Number) list.get(1)).intValue() != null) {
            this.queryPostReq.setSameCity(Integer.valueOf(1));
        } else {
            this.queryPostReq.setSameCity(null);
        }
    }

    private final void setMovieResult(List<Integer> list) {
        int intValue = ((Number) list.get(0)).intValue();
        if (intValue == 0) {
            this.queryPostReq.setPostsMsgType(null);
        } else if (intValue == 1) {
            this.queryPostReq.setPostsMsgType(Integer.valueOf(3));
        } else if (intValue == 2) {
            this.queryPostReq.setPostsMsgType(Integer.valueOf(4));
        }
        list = ((Number) list.get(1)).intValue();
        if (list == null) {
            this.queryPostReq.setOrderType(Integer.valueOf(0));
        } else if (list == 1) {
            this.queryPostReq.setOrderType(Integer.valueOf(2));
        } else if (list == 2) {
            this.queryPostReq.setOrderType(Integer.valueOf(3));
        }
    }
}
