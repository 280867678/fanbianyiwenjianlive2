package com.seven.movie.community.mvp.p073ui.adapter;

import android.view.View;
import com.common.use.util.ToastUtils;
import com.seven.movie.common.Transformer;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.community.bean.OperationRep;
import com.seven.movie.commonservice.community.bean.rep.ApplyMoviePage;
import com.seven.movie.commonservice.community.bean.rep.PageResponse;
import com.seven.movie.commonservice.community.bean.rep.UserInfo;
import com.seven.movie.commonservice.community.listener.RewardListener;
import com.seven.movie.commonservice.community.service.CommunityModelService;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.pay.listener.PayPwListener;
import com.seven.movie.commonservice.pay.service.PayPwService;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.community.C4334R;
import com.seven.movie.community.mvp.p073ui.widget.CommunityApplyMovieItemView;
import com.seven.movie.community.mvp.p073ui.widget.CommunityItemView;
import com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemApplyClickListener;
import com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemClickListener;
import io.reactivex.ObservableTransformer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0002H\u0014J \u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J(\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0006H\u0002J\u0006\u0010!\u001a\u00020\u0006J&\u0010\"\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0006J&\u0010$\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0006R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/adapter/CommunityApplyMovieItemAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/seven/movie/commonservice/community/bean/rep/ApplyMoviePage;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "currentPosition", "", "lVideoModelService", "Lcom/seven/movie/commonservice/lvideo/service/LVideoModelService;", "operaService", "Lcom/seven/movie/commonservice/community/service/CommunityModelService;", "payPwService", "Lcom/seven/movie/commonservice/pay/service/PayPwService;", "getPayPwService", "()Lcom/seven/movie/commonservice/pay/service/PayPwService;", "payPwService$delegate", "Lkotlin/Lazy;", "popupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "convert", "", "holder", "model", "doFellow", "isFellow", "", "Lcom/seven/movie/commonservice/community/bean/rep/PageResponse;", "communityItemView", "Lcom/seven/movie/community/mvp/ui/widget/CommunityItemView;", "doLike", "applyMoviePage", "Lcom/seven/movie/community/mvp/ui/widget/CommunityApplyMovieItemView;", "position", "getCurrentPosition", "pay", "id", "showRewardView", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.community.mvp.ui.adapter.CommunityApplyMovieItemAdapter */
/* loaded from: classes11.dex */
public final class CommunityApplyMovieItemAdapter extends HLWBaseAdapter<ApplyMoviePage, HLWBaseViewHolder> {
    private int currentPosition;
    private LVideoModelService lVideoModelService;
    private CommunityModelService operaService;
    private final Lazy payPwService$delegate;
    private PopupWindowService popupWindowService;

    private final PayPwService getPayPwService() {
        return (PayPwService) this.payPwService$delegate.getValue();
    }

    public CommunityApplyMovieItemAdapter() {
        super(C4334R.C4341layout.item_apply_movie_item);
        Lazy lazy;
        lazy = LazyKt__LazyJVMKt.lazy(CommunityApplyMovieItemAdapter$payPwService$2.INSTANCE);
        this.payPwService$delegate = lazy;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(@NotNull final HLWBaseViewHolder holder, @NotNull final ApplyMoviePage model) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(model, "model");
        View view = holder.getView(C4334R.C4339id.item);
        Intrinsics.checkNotNullExpressionValue(view, "holder.getView(R.id.item)");
        final CommunityApplyMovieItemView communityApplyMovieItemView = (CommunityApplyMovieItemView) view;
        communityApplyMovieItemView.setData(model);
        communityApplyMovieItemView.setApplyMovieListener(new CommunityItemApplyClickListener() { // from class: com.seven.movie.community.mvp.ui.adapter.CommunityApplyMovieItemAdapter$convert$1
            @Override // com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemApplyClickListener
            public void onLikeClick() {
                CommunityApplyMovieItemAdapter.this.doLike(model.convertPageResponse(), model, communityApplyMovieItemView, holder.getLayoutPosition());
            }

            @Override // com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemApplyClickListener
            public void onShowTotalBounty() {
                CommunityApplyMovieItemAdapter.this.currentPosition = holder.getLayoutPosition();
                StartActivityUtils.startCommunityApplyMovieDetail(model.getId(), holder.getLayoutPosition());
            }

            @Override // com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemApplyClickListener
            public void onAppendMoneyClick() {
                CommunityApplyMovieItemAdapter communityApplyMovieItemAdapter = CommunityApplyMovieItemAdapter.this;
                ApplyMoviePage applyMoviePage = model;
                communityApplyMovieItemAdapter.pay(applyMoviePage, applyMoviePage.getId(), communityApplyMovieItemView, holder.getLayoutPosition());
            }

            @Override // com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemApplyClickListener
            public void onDetailClick() {
                CommunityApplyMovieItemAdapter.this.currentPosition = holder.getLayoutPosition();
                StartActivityUtils.startCommunityApplyMovieDetail(model.getId(), holder.getLayoutPosition());
            }
        });
        communityApplyMovieItemView.setItemClickListener(new CommunityItemClickListener() { // from class: com.seven.movie.community.mvp.ui.adapter.CommunityApplyMovieItemAdapter$convert$2
            @Override // com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemClickListener
            public void onCommentClick() {
            }

            @Override // com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemClickListener
            public void onLikeClick() {
            }

            @Override // com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemClickListener
            public void onMoneyClick() {
            }

            @Override // com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemClickListener
            public void onPlayerDetail() {
            }

            @Override // com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemClickListener
            public void onShareClick() {
            }

            @Override // com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemClickListener
            public void onDetailClick() {
                CommunityApplyMovieItemAdapter.this.currentPosition = holder.getLayoutPosition();
                StartActivityUtils.startCommunityApplyMovieDetail(model.getId(), holder.getLayoutPosition());
            }

            @Override // com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemClickListener
            public void onFellowClick() {
                CommunityApplyMovieItemAdapter communityApplyMovieItemAdapter = CommunityApplyMovieItemAdapter.this;
                UserInfo userVo = model.getUserVo();
                communityApplyMovieItemAdapter.doFellow(userVo != null ? userVo.checkFellow() : false, model.convertPageResponse(), communityApplyMovieItemView);
            }

            @Override // com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemClickListener
            public void onMessageClick() {
                Integer upUid;
                UserInfo userVo = model.getUserVo();
                if (userVo != null && (upUid = userVo.getUpUid()) != null) {
                    StartActivityUtils.startChatSession(upUid.intValue());
                }
            }

            @Override // com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemClickListener
            public void onAllMovie() {
                CommunityApplyMovieItemAdapter.this.currentPosition = holder.getLayoutPosition();
                StartActivityUtils.startCommunityApplyMovieDetail(model.getId(), holder.getLayoutPosition());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void doLike(final PageResponse pageResponse, final ApplyMoviePage applyMoviePage, final CommunityApplyMovieItemView communityApplyMovieItemView, final int i) {
        if (this.operaService == null) {
            this.operaService = (CommunityModelService) ARouterUtils.convertServiceForUri(RouterHub.CommunityComponent.COMMUNITY_MODEL_SERVICE);
        }
        Integer isLike = pageResponse.isLike();
        final boolean z = isLike != null && isLike.intValue() == 1;
        OperationRep operationRep = new OperationRep(pageResponse.getId(), 1, 0);
        CommunityModelService communityModelService = this.operaService;
        if (communityModelService != null) {
            ObservableTransformer<BaseRep<Integer>, BaseRep<Integer>> composeNoLoading = Transformer.getInstance().composeNoLoading();
            Intrinsics.checkNotNullExpressionValue(composeNoLoading, "Transformer.getInstance(…NoLoading<BaseRep<Int>>()");
            communityModelService.operation(z, composeNoLoading, new NetModelCallback<Integer>() { // from class: com.seven.movie.community.mvp.ui.adapter.CommunityApplyMovieItemAdapter$doLike$1
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(@Nullable String str) {
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onFail(String str, String str2) {
                    NetModelCallback.CC.$default$onFail(this, str, str2);
                }

                public void onSuccess(@Nullable Integer num) {
                    boolean z2 = true;
                    pageResponse.setLike(z ? 0 : 1);
                    int intValue = applyMoviePage.getCommunityData().get(0).intValue();
                    int i2 = z ? intValue - 1 : intValue + 1;
                    if (i2 <= 0) {
                        i2 = 0;
                    }
                    applyMoviePage.getCommunityData().set(0, Integer.valueOf(i2));
                    communityApplyMovieItemView.setLikeNum(applyMoviePage.getCommunityData().get(0).intValue());
                    CommunityApplyMovieItemAdapter.this.getData().get(i).setCommunityData(applyMoviePage.getCommunityData());
                    CommunityApplyMovieItemAdapter.this.getData().get(i).setLike(pageResponse.isLike());
                    CommunityApplyMovieItemView communityApplyMovieItemView2 = communityApplyMovieItemView;
                    Integer isLike2 = pageResponse.isLike();
                    if (isLike2 == null || isLike2.intValue() != 1) {
                        z2 = false;
                    }
                    communityApplyMovieItemView2.setLike(z2);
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
                lVideoModelService.subscribeUpUser(Transformer.getInstance().composeNoLoading(), shortAuthorRep, new NetModelCallback<ShortAuthorRep>() { // from class: com.seven.movie.community.mvp.ui.adapter.CommunityApplyMovieItemAdapter$doFellow$$inlined$let$lambda$1
                    @Override // com.seven.movie.commonservice.common.NetModelCallback
                    public /* synthetic */ void onError(Throwable th) {
                        NetModelCallback.CC.$default$onError(this, th);
                    }

                    @Override // com.seven.movie.commonservice.common.NetModelCallback
                    public /* synthetic */ void onFail(String str, String str2) {
                        NetModelCallback.CC.$default$onFail(this, str, str2);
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

    public final void pay(@NotNull final ApplyMoviePage model, final int i, @NotNull final CommunityApplyMovieItemView communityItemView, final int i2) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(communityItemView, "communityItemView");
        getPayPwService().onPwOnClick(new PayPwListener() { // from class: com.seven.movie.community.mvp.ui.adapter.CommunityApplyMovieItemAdapter$pay$1
            @Override // com.seven.movie.commonservice.pay.listener.PayPwListener
            public void pay() {
                CommunityApplyMovieItemAdapter.this.showRewardView(model, i, communityItemView, i2);
            }
        });
    }

    public final void showRewardView(@NotNull final ApplyMoviePage model, int i, @NotNull final CommunityApplyMovieItemView communityItemView, final int i2) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(communityItemView, "communityItemView");
        if (this.popupWindowService == null) {
            this.popupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);
        }
        PopupWindowService popupWindowService = this.popupWindowService;
        if (popupWindowService != null) {
            popupWindowService.rewardAppendMoneyView(this.mContext, i, new RewardListener() { // from class: com.seven.movie.community.mvp.ui.adapter.CommunityApplyMovieItemAdapter$showRewardView$1
                @Override // com.seven.movie.commonservice.community.listener.RewardListener
                public void rewardFailed(@NotNull String msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                }

                @Override // com.seven.movie.commonservice.community.listener.RewardListener
                public void rewardSuccess(int i3) {
                    communityItemView.addMoney(i3);
                    Integer isLike = model.isLike();
                    if (isLike == null || isLike.intValue() != 1) {
                        CommunityApplyMovieItemAdapter.this.doLike(model.convertPageResponse(), model, communityItemView, i2);
                    }
                }
            });
        }
    }

    public final int getCurrentPosition() {
        return this.currentPosition;
    }
}
