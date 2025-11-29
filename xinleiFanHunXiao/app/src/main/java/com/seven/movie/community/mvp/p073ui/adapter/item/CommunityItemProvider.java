package com.seven.movie.community.mvp.p073ui.adapter.item;

import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.common.use.util.ToastUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.jess.arms.integration.AppManager;
import com.seven.movie.common.Transformer;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.adapter.multihelper.MultiTypeItem;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.utils.HLWurlUtils;
import com.seven.movie.commonres.utils.ShareUtils;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.community.bean.OperationRep;
import com.seven.movie.commonservice.community.bean.rep.PageResponse;
import com.seven.movie.commonservice.community.bean.rep.UserInfo;
import com.seven.movie.commonservice.community.listener.RewardListener;
import com.seven.movie.commonservice.community.service.CommunityModelService;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.community.C4333R;
import com.seven.movie.community.app.service.PostsSessionSingleton;
import com.seven.movie.community.mvp.p073ui.widget.CommunityItemView;
import com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemClickListener;
import io.reactivex.ObservableTransformer;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@Metadata(m233bv = {1, 0, 3}, m232d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J \u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\nH\u0016J \u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0018\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0018\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\b\u0010\u001e\u001a\u00020\nH\u0016J\u000e\u0010\u001f\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010 \u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020!J\u001e\u0010\"\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\n2\u0006\u0010$\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u001bJ\u000e\u0010\u000f\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0010J\b\u0010%\u001a\u00020\nH\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, m231d2 = {"Lcom/seven/movie/community/mvp/ui/adapter/item/CommunityItemProvider;", "Lcom/chad/library/adapter/base/provider/BaseItemProvider;", "Lcom/seven/movie/commonres/adapter/multihelper/MultiTypeItem;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "lVideoModelService", "Lcom/seven/movie/commonservice/lvideo/service/LVideoModelService;", "operaService", "Lcom/seven/movie/commonservice/community/service/CommunityModelService;", "pageId", "", "popupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "shareUtils", "Lcom/seven/movie/commonres/utils/ShareUtils;", "showUserInfo", "", "convert", "", "holder", "data", "position", "doFellow", "isFellow", "model", "Lcom/seven/movie/commonservice/community/bean/rep/PageResponse;", "communityItemView", "Lcom/seven/movie/community/mvp/ui/widget/CommunityItemView;", "doLike", "doShare", TtmlNode.TAG_LAYOUT, "setPageId", "showPopupWindow", "", "showRewardView", "id", "upUid", "viewType", "module_community_hlwRelease"}, m230k = 1, m229mv = {1, 4, 0})
/* renamed from: com.seven.movie.community.mvp.ui.adapter.item.CommunityItemProvider */
/* loaded from: classes11.dex */
public final class CommunityItemProvider extends BaseItemProvider<MultiTypeItem, HLWBaseViewHolder> {
    private LVideoModelService lVideoModelService;
    private CommunityModelService operaService;
    private PopupWindowService popupWindowService;
    private ShareUtils shareUtils;
    private boolean showUserInfo = true;
    private int pageId = -1;

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int viewType() {
        return 1;
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int layout() {
        return C4333R.C4340layout.item_community;
    }

    public void convert(@NotNull final HLWBaseViewHolder holder, @NotNull MultiTypeItem data, final int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(data, "data");
        final PageResponse pageResponse = (PageResponse) data.getData();
        if (pageResponse != null) {
            PageResponse sessionData = PostsSessionSingleton.INSTANCE.getSessionData(String.valueOf(pageResponse.getId()));
            if (sessionData == null) {
                sessionData = pageResponse;
            }
            pageResponse.setLike(sessionData.isLike());
            final CommunityItemView communityItemView = (CommunityItemView) holder.getView(C4333R.C4338id.civ_community_item);
            if (communityItemView != null) {
                communityItemView.setItemClickListener(new CommunityItemClickListener() { // from class: com.seven.movie.community.mvp.ui.adapter.item.CommunityItemProvider$convert$$inlined$let$lambda$1
                    @Override // com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemClickListener
                    public void onAllMovie() {
                    }

                    @Override // com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemClickListener
                    public void onCommentClick() {
                    }

                    @Override // com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemClickListener
                    public void onDetailClick() {
                        int i2;
                        int id = pageResponse.getId();
                        PageResponse pageResponse2 = pageResponse;
                        i2 = this.pageId;
                        StartActivityUtils.startCommunityDetail(id, pageResponse2, i2, i);
                    }

                    @Override // com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemClickListener
                    public void onFellowClick() {
                        CommunityItemProvider communityItemProvider = this;
                        UserInfo userVo = pageResponse.getUserVo();
                        communityItemProvider.doFellow(userVo != null ? userVo.checkFellow() : false, pageResponse, CommunityItemView.this);
                    }

                    @Override // com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemClickListener
                    public void onMessageClick() {
                        Integer upUid;
                        UserInfo userVo = pageResponse.getUserVo();
                        if (userVo != null && (upUid = userVo.getUpUid()) != null) {
                            StartActivityUtils.startChatSession(upUid.intValue());
                        }
                    }

                    @Override // com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemClickListener
                    public void onLikeClick() {
                        this.doLike(pageResponse, CommunityItemView.this);
                    }

                    @Override // com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemClickListener
                    public void onShareClick() {
                        this.doShare(pageResponse, CommunityItemView.this);
                    }

                    @Override // com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemClickListener
                    public void onMoneyClick() {
                        UserInfo userVo;
                        Integer upUid;
                        PageResponse pageResponse2 = pageResponse;
                        if (pageResponse2 != null && (userVo = pageResponse2.getUserVo()) != null && (upUid = userVo.getUpUid()) != null) {
                            this.showRewardView(pageResponse.getId(), upUid.intValue(), CommunityItemView.this);
                        }
                    }

                    @Override // com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemClickListener
                    public void onPlayerDetail() {
                        if (pageResponse.getPostsMsgType() == 3) {
                            Integer vodId = pageResponse.getVodId();
                            StartActivityUtils.playerActivity(vodId != null ? vodId.intValue() : 0, false, 0, 10);
                        } else if (pageResponse.getPostsMsgType() == 4) {
                            Integer vodId2 = pageResponse.getVodId();
                            StartActivityUtils.openLVideoPlayerActivity(vodId2 != null ? vodId2.intValue() : 0, 0);
                        }
                    }
                });
                CommunityItemView.bindData$default(communityItemView, pageResponse, this.showUserInfo, false, false, 0, 28, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void doLike(final PageResponse pageResponse, final CommunityItemView communityItemView) {
        if (this.operaService == null) {
            this.operaService = (CommunityModelService) ARouterUtils.convertServiceForUri(RouterHub.CommunityComponent.COMMUNITY_MODEL_SERVICE);
        }
        Integer isLike = pageResponse.isLike();
        final boolean z = true;
        if (isLike == null || isLike.intValue() != 1) {
            z = false;
        }
        OperationRep operationRep = new OperationRep(pageResponse.getId(), 0, 0);
        CommunityModelService communityModelService = this.operaService;
        if (communityModelService != null) {
            ObservableTransformer<BaseRep<Integer>, BaseRep<Integer>> composeNoLoading = Transformer.getInstance().composeNoLoading();
            Intrinsics.checkNotNullExpressionValue(composeNoLoading, "Transformer.getInstance(…NoLoading<BaseRep<Int>>()");
            communityModelService.operation(z, composeNoLoading, new NetModelCallback<Integer>() { // from class: com.seven.movie.community.mvp.ui.adapter.item.CommunityItemProvider$doLike$1
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                public void onSuccess(@Nullable Integer num) {
                    PageResponse.this.setLike(z ? 0 : 1);
                    PageResponse pageResponse2 = PageResponse.this;
                    List<Integer> list = null;
                    int intValue = (pageResponse2 != null ? pageResponse2.getCommunityData() : null).get(0).intValue();
                    int i = z ? intValue - 1 : intValue + 1;
                    if (i <= 0) {
                        i = 0;
                    }
                    PageResponse pageResponse3 = PageResponse.this;
                    if (pageResponse3 != null) {
                        list = pageResponse3.getCommunityData();
                    }
                    list.set(0, Integer.valueOf(i));
                    PostsSessionSingleton.INSTANCE.putSessionData(PageResponse.this);
                    communityItemView.changeLike();
                    Integer isLike2 = PageResponse.this.isLike();
                    if (isLike2 != null && isLike2.intValue() == 0) {
                        EventBus.getDefault().post("", EventBusHub.Community.LIKE_REMOVE);
                    }
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(@Nullable String str) {
                    ToastUtils.showShort(str);
                }
            }, operationRep);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void doShare(PageResponse pageResponse, CommunityItemView communityItemView) {
        String shareCommunityContent = ShareUtils.getShareCommunityContent(pageResponse.getPostsLess(), HLWurlUtils.getCommunityWebSiteUrl(pageResponse.getId()));
        if (this.shareUtils == null) {
            this.shareUtils = new ShareUtils();
        }
        ShareUtils shareUtils = this.shareUtils;
        if (shareUtils != null) {
            shareUtils.Share(communityItemView.getContext(), shareCommunityContent);
        }
        if (this.operaService == null) {
            this.operaService = (CommunityModelService) ARouterUtils.convertServiceForUri(RouterHub.CommunityComponent.COMMUNITY_MODEL_SERVICE);
        }
        OperationRep operationRep = new OperationRep(pageResponse.getId(), 0, 1);
        CommunityModelService communityModelService = this.operaService;
        if (communityModelService != null) {
            ObservableTransformer<BaseRep<Integer>, BaseRep<Integer>> composeNoLoading = Transformer.getInstance().composeNoLoading();
            Intrinsics.checkNotNullExpressionValue(composeNoLoading, "Transformer.getInstance(…NoLoading<BaseRep<Int>>()");
            communityModelService.operation(false, composeNoLoading, new NetModelCallback<Integer>() { // from class: com.seven.movie.community.mvp.ui.adapter.item.CommunityItemProvider$doShare$1
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                public void onSuccess(@Nullable Integer num) {
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(@Nullable String str) {
                    ToastUtils.showShort(str);
                }
            }, operationRep);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void doFellow(final boolean z, PageResponse pageResponse, final CommunityItemView communityItemView) {
        final UserInfo userVo;
        if (pageResponse != null && (userVo = pageResponse.getUserVo()) != null) {
            String avatarUrl = userVo.getAvatarUrl();
            Integer upUid = userVo.getUpUid();
            int i = 0;
            ShortAuthorRep shortAuthorRep = new ShortAuthorRep(avatarUrl, upUid != null ? upUid.intValue() : 0, userVo.getNickName());
            Integer relation = userVo.getRelation();
            if (relation != null) {
                i = relation.intValue();
            }
            shortAuthorRep.setRelation(i);
            if (this.lVideoModelService == null) {
                this.lVideoModelService = (LVideoModelService) ARouterUtils.convertServiceForUri(RouterHub.LittleVideoComponent.LVIDEO_MODEL_SERVICE);
            }
            LVideoModelService lVideoModelService = this.lVideoModelService;
            if (lVideoModelService != null) {
                lVideoModelService.subscribeUpUser(Transformer.getInstance().composeNoLoading(), shortAuthorRep, new NetModelCallback<ShortAuthorRep>() { // from class: com.seven.movie.community.mvp.ui.adapter.item.CommunityItemProvider$doFellow$$inlined$let$lambda$1
                    @Override // com.seven.movie.commonservice.common.NetModelCallback
                    public /* synthetic */ void onError(Throwable th) {
                        NetModelCallback.CC.$default$onError(this, th);
                    }

                    public void onSuccess(@Nullable ShortAuthorRep shortAuthorRep2) {
                        String str = z ? "已取消关注" : "关注成功";
                        UserInfo.this.setRelation(Integer.valueOf(z ? 0 : 1));
                        ToastUtils.showShort(str);
                        communityItemView.changeFellow();
                    }

                    @Override // com.seven.movie.commonservice.common.NetModelCallback
                    public void onFail(@Nullable String str) {
                        if (str == null) {
                            str = "关注失败";
                        }
                        ToastUtils.showShort(str);
                    }
                });
            }
        }
    }

    public final void showPopupWindow(@NotNull String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.popupWindowService == null) {
            this.popupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);
        }
        PopupWindowService popupWindowService = this.popupWindowService;
        if (popupWindowService != null) {
            AppManager appManager = AppManager.getAppManager();
            Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
            popupWindowService.centerPopupChoose(appManager.getTopActivity(), data, "去购买", CommunityItemProvider$showPopupWindow$1.INSTANCE, "取消", null);
        }
    }

    public final void showRewardView(int i, int i2, @NotNull final CommunityItemView communityItemView) {
        Intrinsics.checkNotNullParameter(communityItemView, "communityItemView");
        if (this.popupWindowService == null) {
            this.popupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);
        }
        PopupWindowService popupWindowService = this.popupWindowService;
        if (popupWindowService != null) {
            popupWindowService.rewardView(this.mContext, i2, i, new RewardListener() { // from class: com.seven.movie.community.mvp.ui.adapter.item.CommunityItemProvider$showRewardView$1
                @Override // com.seven.movie.commonservice.community.listener.RewardListener
                public void rewardFailed(@NotNull String msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                }

                @Override // com.seven.movie.commonservice.community.listener.RewardListener
                public void rewardSuccess(int i3) {
                    CommunityItemView.this.addReward(i3 * 100);
                }
            });
        }
    }

    public final void showUserInfo(boolean z) {
        this.showUserInfo = z;
    }

    public final void setPageId(int i) {
        this.pageId = i;
    }
}
