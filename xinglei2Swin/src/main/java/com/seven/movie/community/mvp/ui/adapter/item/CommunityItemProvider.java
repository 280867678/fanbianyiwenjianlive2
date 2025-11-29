package com.seven.movie.community.mvp.ui.adapter.item;

import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.jess.arms.integration.AppManager;
import com.seven.movie.common.Transformer;
import com.seven.movie.commonres.adapter.multihelper.MultiTypeItem;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.utils.HLWurlUtils;
import com.seven.movie.commonres.utils.ShareUtils;
import com.seven.movie.commonsdk.core.RouterHub.CommunityComponent;
import com.seven.movie.commonsdk.core.RouterHub.DialogComponent;
import com.seven.movie.commonsdk.core.RouterHub.LittleVideoComponent;
import com.seven.movie.commonservice.community.bean.OperationRep;
import com.seven.movie.commonservice.community.bean.rep.PageResponse;
import com.seven.movie.commonservice.community.service.CommunityModelService;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.community.R;
import com.seven.movie.community.app.service.PostsSessionSingleton;
import com.seven.movie.community.mvp.ui.widget.CommunityItemView;
import io.reactivex.ObservableTransformer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J \u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\nH\u0016J \u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0018\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0018\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\b\u0010\u001e\u001a\u00020\nH\u0016J\u000e\u0010\u001f\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010 \u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020!J\u001e\u0010\"\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\n2\u0006\u0010$\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u001bJ\u000e\u0010\u000f\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0010J\b\u0010%\u001a\u00020\nH\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/seven/movie/community/mvp/ui/adapter/item/CommunityItemProvider;", "Lcom/chad/library/adapter/base/provider/BaseItemProvider;", "Lcom/seven/movie/commonres/adapter/multihelper/MultiTypeItem;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "lVideoModelService", "Lcom/seven/movie/commonservice/lvideo/service/LVideoModelService;", "operaService", "Lcom/seven/movie/commonservice/community/service/CommunityModelService;", "pageId", "", "popupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "shareUtils", "Lcom/seven/movie/commonres/utils/ShareUtils;", "showUserInfo", "", "convert", "", "holder", "data", "position", "doFellow", "isFellow", "model", "Lcom/seven/movie/commonservice/community/bean/rep/PageResponse;", "communityItemView", "Lcom/seven/movie/community/mvp/ui/widget/CommunityItemView;", "doLike", "doShare", "layout", "setPageId", "showPopupWindow", "", "showRewardView", "id", "upUid", "viewType", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityItemProvider extends BaseItemProvider<MultiTypeItem, HLWBaseViewHolder> {
    private LVideoModelService lVideoModelService;
    private CommunityModelService operaService;
    private int pageId = -1;
    private PopupWindowService popupWindowService;
    private ShareUtils shareUtils;
    private boolean showUserInfo = true;

    public int viewType() {
        return 1;
    }

    public int layout() {
        return R.layout.item_community;
    }

    public void convert(@NotNull HLWBaseViewHolder hLWBaseViewHolder, @NotNull MultiTypeItem multiTypeItem, int i) {
        Intrinsics.checkNotNullParameter(hLWBaseViewHolder, "holder");
        Intrinsics.checkNotNullParameter(multiTypeItem, "data");
        PageResponse pageResponse = (PageResponse) multiTypeItem.getData();
        if (pageResponse != null) {
            PageResponse sessionData = PostsSessionSingleton.INSTANCE.getSessionData(String.valueOf(pageResponse.getId()));
            if (sessionData == null) {
                sessionData = pageResponse;
            }
            pageResponse.setLike(sessionData.isLike());
            CommunityItemView communityItemView = (CommunityItemView) hLWBaseViewHolder.getView(R.id.civ_community_item);
            if (communityItemView != null) {
                communityItemView.setItemClickListener(new CommunityItemProvider$convert$$inlined$let$lambda$1(communityItemView, pageResponse, this, hLWBaseViewHolder, i));
                CommunityItemView.bindData$default(communityItemView, pageResponse, this.showUserInfo, false, false, 0, 28, null);
            }
        }
    }

    private final void doLike(PageResponse pageResponse, CommunityItemView communityItemView) {
        OperationRep operationRep;
        CommunityModelService communityModelService;
        if (this.operaService == null) {
            this.operaService = (CommunityModelService) ARouterUtils.convertServiceForUri(CommunityComponent.COMMUNITY_MODEL_SERVICE);
        }
        Integer isLike = pageResponse.isLike();
        boolean z = true;
        if (isLike != null) {
            if (isLike.intValue() == 1) {
                operationRep = new OperationRep(pageResponse.getId(), 0, 0);
                communityModelService = this.operaService;
                if (communityModelService != null) {
                    ObservableTransformer composeNoLoading = Transformer.getInstance().composeNoLoading();
                    Intrinsics.checkNotNullExpressionValue(composeNoLoading, "Transformer.getInstance(…NoLoading<BaseRep<Int>>()");
                    communityModelService.operation(z, composeNoLoading, new CommunityItemProvider$doLike$1(pageResponse, z, communityItemView), operationRep);
                }
            }
        }
        z = false;
        operationRep = new OperationRep(pageResponse.getId(), 0, 0);
        communityModelService = this.operaService;
        if (communityModelService != null) {
            ObservableTransformer composeNoLoading2 = Transformer.getInstance().composeNoLoading();
            Intrinsics.checkNotNullExpressionValue(composeNoLoading2, "Transformer.getInstance(…NoLoading<BaseRep<Int>>()");
            communityModelService.operation(z, composeNoLoading2, new CommunityItemProvider$doLike$1(pageResponse, z, communityItemView), operationRep);
        }
    }

    private final void doShare(PageResponse pageResponse, CommunityItemView communityItemView) {
        String shareCommunityContent = ShareUtils.getShareCommunityContent(pageResponse.getPostsLess(), HLWurlUtils.getCommunityWebSiteUrl(pageResponse.getId()));
        if (this.shareUtils == null) {
            this.shareUtils = new ShareUtils();
        }
        ShareUtils shareUtils = this.shareUtils;
        if (shareUtils != null) {
            shareUtils.Share(communityItemView.getContext(), shareCommunityContent);
        }
        if (this.operaService == null) {
            this.operaService = (CommunityModelService) ARouterUtils.convertServiceForUri(CommunityComponent.COMMUNITY_MODEL_SERVICE);
        }
        communityItemView = new OperationRep(pageResponse.getId(), 0, 1);
        pageResponse = this.operaService;
        if (pageResponse != null) {
            ObservableTransformer composeNoLoading = Transformer.getInstance().composeNoLoading();
            Intrinsics.checkNotNullExpressionValue(composeNoLoading, "Transformer.getInstance(…NoLoading<BaseRep<Int>>()");
            pageResponse.operation(false, composeNoLoading, new CommunityItemProvider$doShare$1(), communityItemView);
        }
    }

    private final void doFellow(boolean z, PageResponse pageResponse, CommunityItemView communityItemView) {
        if (pageResponse != null) {
            pageResponse = pageResponse.getUserVo();
            if (pageResponse != null) {
                String avatarUrl = pageResponse.getAvatarUrl();
                Integer upUid = pageResponse.getUpUid();
                int i = 0;
                ShortAuthorRep shortAuthorRep = new ShortAuthorRep(avatarUrl, upUid != null ? upUid.intValue() : 0, pageResponse.getNickName());
                Integer relation = pageResponse.getRelation();
                if (relation != null) {
                    i = relation.intValue();
                }
                shortAuthorRep.setRelation(i);
                if (this.lVideoModelService == null) {
                    this.lVideoModelService = (LVideoModelService) ARouterUtils.convertServiceForUri(LittleVideoComponent.LVIDEO_MODEL_SERVICE);
                }
                LVideoModelService lVideoModelService = this.lVideoModelService;
                if (lVideoModelService != null) {
                    lVideoModelService.subscribeUpUser(Transformer.getInstance().composeNoLoading(), shortAuthorRep, new CommunityItemProvider$doFellow$$inlined$let$lambda$1(pageResponse, this, z, communityItemView));
                }
            }
        }
    }

    public final void showPopupWindow(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "data");
        if (this.popupWindowService == null) {
            this.popupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(DialogComponent.POPUP_WINDOW_SERVICE);
        }
        PopupWindowService popupWindowService = this.popupWindowService;
        if (popupWindowService != null) {
            AppManager appManager = AppManager.getAppManager();
            Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
            String str2 = str;
            popupWindowService.centerPopupChoose(appManager.getTopActivity(), str2, "去购买", CommunityItemProvider$showPopupWindow$1.INSTANCE, "取消", null);
        }
    }

    public final void showRewardView(int i, int i2, @NotNull CommunityItemView communityItemView) {
        Intrinsics.checkNotNullParameter(communityItemView, "communityItemView");
        if (this.popupWindowService == null) {
            this.popupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(DialogComponent.POPUP_WINDOW_SERVICE);
        }
        PopupWindowService popupWindowService = this.popupWindowService;
        if (popupWindowService != null) {
            popupWindowService.rewardView(this.mContext, i2, i, new CommunityItemProvider$showRewardView$1(communityItemView));
        }
    }

    public final void showUserInfo(boolean z) {
        this.showUserInfo = z;
    }

    public final void setPageId(int i) {
        this.pageId = i;
    }
}
