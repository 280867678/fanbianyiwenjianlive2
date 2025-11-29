package com.seven.movie.community.mvp.presenter;

import android.content.Intent;
import com.common.use.util.GsonUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.Transformer;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.community.bean.OperationRep;
import com.seven.movie.commonservice.community.bean.rep.ApplyMoviePage;
import com.seven.movie.commonservice.community.bean.rep.AskVideoItemp;
import com.seven.movie.commonservice.community.bean.rep.RefreshApplyMovieData;
import com.seven.movie.commonservice.community.bean.rep.UserInfo;
import com.seven.movie.commonservice.community.listener.RewardListener;
import com.seven.movie.commonservice.community.service.CommunityModelService;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.operation.bean.PlayLog;
import com.seven.movie.commonservice.p069ad.bean.PVideoDetail;
import com.seven.movie.commonservice.p069ad.bean.ResourceEntity;
import com.seven.movie.commonservice.p069ad.bean.VideoType;
import com.seven.movie.commonservice.pay.listener.PayPwListener;
import com.seven.movie.commonservice.pay.service.PayPwService;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.community.mvp.contract.CommunityApplyMovieDetailContract;
import com.seven.movie.community.mvp.p073ui.widget.CommunityItemView;
import com.seven.movie.community.mvp.p073ui.widget.CommunityMovieItemView;
import com.seven.movie.community.mvp.p073ui.widget.CommunityVideoView;
import com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesAdapter;
import com.seven.movie.player.mvp.p099ui.widget.player.FinishScreenListener;
import com.seven.movie.player.mvp.p099ui.widget.player.VideoOperationListener;
import com.seven.movie.player.mvp.uitls.ResolutionUtils;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import io.reactivex.ObservableTransformer;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@FragmentScope
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\b\u0010?\u001a\u00020@H\u0002J\u0006\u0010A\u001a\u00020@J\u0006\u0010B\u001a\u00020@J \u0010C\u001a\u00020@2\u0006\u0010D\u001a\u00020\u00112\b\u0010\u0004\u001a\u0004\u0018\u00010\"2\u0006\u0010E\u001a\u00020FJ\u0006\u0010G\u001a\u00020@J\u0006\u0010H\u001a\u00020@J\u0006\u0010I\u001a\u00020\bJ\b\u0010J\u001a\u00020@H\u0002J\u0010\u0010K\u001a\u00020@2\u0006\u0010L\u001a\u00020MH\u0014J\u0006\u0010N\u001a\u00020@J\u000e\u0010O\u001a\u00020@2\u0006\u0010P\u001a\u00020-J\u0006\u0010Q\u001a\u00020@J\u000e\u0010R\u001a\u00020@2\u0006\u0010\r\u001a\u00020\bJ\u0010\u0010S\u001a\u00020@2\u0006\u0010T\u001a\u00020-H\u0002J\u0010\u0010U\u001a\u00020@2\u0006\u0010\r\u001a\u00020\bH\u0002J\u0006\u0010V\u001a\u00020@J\u000e\u0010W\u001a\u00020@2\u0006\u0010X\u001a\u00020\bJ\u0010\u0010Y\u001a\u00020@2\b\u0010!\u001a\u0004\u0018\u00010\"J\u0006\u0010Z\u001a\u00020@J\u000e\u0010[\u001a\u00020@2\u0006\u0010\\\u001a\u00020]J\u000e\u0010^\u001a\u00020@2\u0006\u0010\r\u001a\u00020\bR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0015\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010!\u001a\u0004\u0018\u00010\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001b\u0010'\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010\u001a\u001a\u0004\b)\u0010*R\u001c\u0010,\u001a\u0004\u0018\u00010-X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001b\u00102\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u0010\u001a\u001a\u0004\b4\u00105R\u001b\u00107\u001a\u0002088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010\u001a\u001a\u0004\b9\u0010:R\u001a\u0010<\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\n\"\u0004\b>\u0010\f¨\u0006_"}, m104d2 = {"Lcom/seven/movie/community/mvp/presenter/CommunityApplyMovieDetailPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/community/mvp/contract/CommunityApplyMovieDetailContract$Model;", "Lcom/seven/movie/community/mvp/contract/CommunityApplyMovieDetailContract$View;", "model", "rootView", "(Lcom/seven/movie/community/mvp/contract/CommunityApplyMovieDetailContract$Model;Lcom/seven/movie/community/mvp/contract/CommunityApplyMovieDetailContract$View;)V", "currentPage", "", "getCurrentPage", "()I", "setCurrentPage", "(I)V", "id", "getId", "setId", "isFirst", "", "()Z", "setFirst", "(Z)V", "lVideoModelService", "Lcom/seven/movie/commonservice/lvideo/service/LVideoModelService;", "getLVideoModelService", "()Lcom/seven/movie/commonservice/lvideo/service/LVideoModelService;", "lVideoModelService$delegate", "Lkotlin/Lazy;", "m3u8Map", "Lcom/seven/movie/commonservice/ad/bean/VideoType;", "getM3u8Map", "()Lcom/seven/movie/commonservice/ad/bean/VideoType;", "setM3u8Map", "(Lcom/seven/movie/commonservice/ad/bean/VideoType;)V", "mApplyMoviePage", "Lcom/seven/movie/commonservice/community/bean/rep/ApplyMoviePage;", "getMApplyMoviePage", "()Lcom/seven/movie/commonservice/community/bean/rep/ApplyMoviePage;", "setMApplyMoviePage", "(Lcom/seven/movie/commonservice/community/bean/rep/ApplyMoviePage;)V", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "getMPopupWindowService", "()Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "mPopupWindowService$delegate", "mVideoView", "Lcom/seven/movie/community/mvp/ui/widget/CommunityMovieItemView;", "getMVideoView", "()Lcom/seven/movie/community/mvp/ui/widget/CommunityMovieItemView;", "setMVideoView", "(Lcom/seven/movie/community/mvp/ui/widget/CommunityMovieItemView;)V", "operaService", "Lcom/seven/movie/commonservice/community/service/CommunityModelService;", "getOperaService", "()Lcom/seven/movie/commonservice/community/service/CommunityModelService;", "operaService$delegate", "payPwService", "Lcom/seven/movie/commonservice/pay/service/PayPwService;", "getPayPwService", "()Lcom/seven/movie/commonservice/pay/service/PayPwService;", "payPwService$delegate", "position", "getPosition", "setPosition", "addPlayRecord", "", "backPressed", "destroy", "doFellow", "isFellow", "communityItemView", "Lcom/seven/movie/community/mvp/ui/widget/CommunityItemView;", "doLike", "finishPlay", "getUpId", "initListener", "initParameter", "dataBundle", "Landroid/content/Intent;", "initPlay", "initPlayer", "movieView", PlayRecord.FLOW_TAG_PAUSE, "pay", "play", "videoPosterView", "queryAskDetail", "queryAskVideoItemList", "refreshApplyMovieNum", "count", "refreshPageData", "resume", "setOperaListener", "operationListener", "Lcom/seven/movie/player/mvp/ui/widget/player/VideoOperationListener;", "showRewardView", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class CommunityApplyMovieDetailPresenter extends HLWBasePresenter<CommunityApplyMovieDetailContract.Model, CommunityApplyMovieDetailContract.View> {

    /* renamed from: id */
    private int f2019id;
    private final Lazy lVideoModelService$delegate;
    @Nullable
    private VideoType m3u8Map;
    @Nullable
    private ApplyMoviePage mApplyMoviePage;
    private final Lazy mPopupWindowService$delegate;
    @Nullable
    private CommunityMovieItemView mVideoView;
    private final Lazy operaService$delegate;
    private final Lazy payPwService$delegate;
    private int position = -1;
    private boolean isFirst = true;
    private int currentPage = 1;

    private final LVideoModelService getLVideoModelService() {
        return (LVideoModelService) this.lVideoModelService$delegate.getValue();
    }

    private final PopupWindowService getMPopupWindowService() {
        return (PopupWindowService) this.mPopupWindowService$delegate.getValue();
    }

    private final CommunityModelService getOperaService() {
        return (CommunityModelService) this.operaService$delegate.getValue();
    }

    private final PayPwService getPayPwService() {
        return (PayPwService) this.payPwService$delegate.getValue();
    }

    public final void resume() {
    }

    public static final /* synthetic */ CommunityApplyMovieDetailContract.View access$getMRootView$p(CommunityApplyMovieDetailPresenter communityApplyMovieDetailPresenter) {
        return (CommunityApplyMovieDetailContract.View) communityApplyMovieDetailPresenter.mRootView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public CommunityApplyMovieDetailPresenter(@NotNull CommunityApplyMovieDetailContract.Model model, @NotNull CommunityApplyMovieDetailContract.View rootView) {
        super(model, rootView);
        Lazy lazy;
        Lazy lazy2;
        Lazy lazy3;
        Lazy lazy4;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        lazy = LazyKt__LazyJVMKt.lazy(CommunityApplyMovieDetailPresenter$operaService$2.INSTANCE);
        this.operaService$delegate = lazy;
        lazy2 = LazyKt__LazyJVMKt.lazy(CommunityApplyMovieDetailPresenter$lVideoModelService$2.INSTANCE);
        this.lVideoModelService$delegate = lazy2;
        lazy3 = LazyKt__LazyJVMKt.lazy(CommunityApplyMovieDetailPresenter$mPopupWindowService$2.INSTANCE);
        this.mPopupWindowService$delegate = lazy3;
        lazy4 = LazyKt__LazyJVMKt.lazy(CommunityApplyMovieDetailPresenter$payPwService$2.INSTANCE);
        this.payPwService$delegate = lazy4;
    }

    public final int getPosition() {
        return this.position;
    }

    public final void setPosition(int i) {
        this.position = i;
    }

    @Nullable
    public final CommunityMovieItemView getMVideoView() {
        return this.mVideoView;
    }

    public final void setMVideoView(@Nullable CommunityMovieItemView communityMovieItemView) {
        this.mVideoView = communityMovieItemView;
    }

    @Nullable
    public final ApplyMoviePage getMApplyMoviePage() {
        return this.mApplyMoviePage;
    }

    public final void setMApplyMoviePage(@Nullable ApplyMoviePage applyMoviePage) {
        this.mApplyMoviePage = applyMoviePage;
    }

    @Nullable
    public final VideoType getM3u8Map() {
        return this.m3u8Map;
    }

    public final void setM3u8Map(@Nullable VideoType videoType) {
        this.m3u8Map = videoType;
    }

    public final int getId() {
        return this.f2019id;
    }

    public final void setId(int i) {
        this.f2019id = i;
    }

    public final boolean isFirst() {
        return this.isFirst;
    }

    public final void setFirst(boolean z) {
        this.isFirst = z;
    }

    public final int getCurrentPage() {
        return this.currentPage;
    }

    public final void setCurrentPage(int i) {
        this.currentPage = i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePresenter
    public void initParameter(@NotNull Intent dataBundle) {
        Intrinsics.checkNotNullParameter(dataBundle, "dataBundle");
        this.position = dataBundle.getIntExtra(EventBusHub.Community.DETAIL_POSITION, -1);
        this.f2019id = dataBundle.getIntExtra(EventBusHub.Community.DETAIL_POSTS_ID, 0);
        queryAskDetail(this.f2019id);
    }

    private final void queryAskDetail(int i) {
        CommunityModelService operaService;
        if (i != 0 && (operaService = getOperaService()) != null) {
            ObservableTransformer<BaseRep<ApplyMoviePage>, BaseRep<ApplyMoviePage>> composeHasLoading = composeHasLoading(this.mRootView);
            Intrinsics.checkNotNullExpressionValue(composeHasLoading, "composeHasLoading(mRootView)");
            operaService.queryAskDetail(composeHasLoading, new NetModelCallback<ApplyMoviePage>() { // from class: com.seven.movie.community.mvp.presenter.CommunityApplyMovieDetailPresenter$queryAskDetail$1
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

                public void onSuccess(@Nullable ApplyMoviePage applyMoviePage) {
                    CommunityApplyMovieDetailPresenter.this.setMApplyMoviePage(applyMoviePage);
                    if (applyMoviePage != null) {
                        CommunityApplyMovieDetailContract.View access$getMRootView$p = CommunityApplyMovieDetailPresenter.access$getMRootView$p(CommunityApplyMovieDetailPresenter.this);
                        if (access$getMRootView$p != null) {
                            access$getMRootView$p.setDetailData(applyMoviePage);
                        }
                        CommunityApplyMovieDetailPresenter.this.refreshPageData(applyMoviePage);
                    }
                }
            }, i);
        }
    }

    public final void doFellow(final boolean z, @Nullable ApplyMoviePage applyMoviePage, @NotNull final CommunityItemView communityItemView) {
        final UserInfo userVo;
        Intrinsics.checkNotNullParameter(communityItemView, "communityItemView");
        if (applyMoviePage != null && (userVo = applyMoviePage.getUserVo()) != null) {
            String avatarUrl = userVo.getAvatarUrl();
            Integer upUid = userVo.getUpUid();
            int i = 0;
            ShortAuthorRep shortAuthorRep = new ShortAuthorRep(avatarUrl, upUid != null ? upUid.intValue() : 0, userVo.getNickName());
            Integer relation = userVo.getRelation();
            if (relation != null) {
                i = relation.intValue();
            }
            shortAuthorRep.setRelation(i);
            LVideoModelService lVideoModelService = getLVideoModelService();
            if (lVideoModelService != null) {
                lVideoModelService.subscribeUpUser(Transformer.getInstance().composeNoLoading(), shortAuthorRep, new NetModelCallback<ShortAuthorRep>() { // from class: com.seven.movie.community.mvp.presenter.CommunityApplyMovieDetailPresenter$doFellow$$inlined$let$lambda$1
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
                        ApplyMoviePage mApplyMoviePage = this.getMApplyMoviePage();
                        if (mApplyMoviePage != null) {
                            mApplyMoviePage.setUserVo(UserInfo.this);
                        }
                        CommunityApplyMovieDetailPresenter communityApplyMovieDetailPresenter = this;
                        communityApplyMovieDetailPresenter.refreshPageData(communityApplyMovieDetailPresenter.getMApplyMoviePage());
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

    public final void initPlayer(@NotNull CommunityMovieItemView movieView) {
        Intrinsics.checkNotNullParameter(movieView, "movieView");
        if (this.mVideoView != null) {
            finishPlay();
        }
        this.mVideoView = movieView;
        initListener();
        play(movieView);
    }

    public final void initPlay() {
        CommunityMovieItemView communityMovieItemView = this.mVideoView;
        if (communityMovieItemView != null) {
            finishPlay();
            initListener();
            play(communityMovieItemView);
        }
    }

    public final void setOperaListener(@NotNull VideoOperationListener operationListener) {
        Intrinsics.checkNotNullParameter(operationListener, "operationListener");
        CommunityMovieItemView communityMovieItemView = this.mVideoView;
        if (communityMovieItemView != null) {
            communityMovieItemView.setOperationListener(operationListener);
        }
    }

    public final void finishPlay() {
        CommunityVideoView videoView;
        CommunityMovieItemView communityMovieItemView = this.mVideoView;
        if (!(communityMovieItemView == null || (videoView = communityMovieItemView.getVideoView()) == null || !Intrinsics.areEqual(videoView.getParent(), this.mVideoView))) {
            videoView.release();
            videoView.setVisibility(8);
        }
        this.mVideoView = null;
    }

    private final void play(CommunityMovieItemView communityMovieItemView) {
        String str;
        String str2;
        String askContent;
        String askContent2;
        ApplyMoviePage applyMoviePage = this.mApplyMoviePage;
        if (applyMoviePage != null) {
            if (((applyMoviePage == null || (askContent2 = applyMoviePage.getAskContent()) == null) ? 0 : askContent2.length()) > 8) {
                ApplyMoviePage applyMoviePage2 = this.mApplyMoviePage;
                if (applyMoviePage2 == null || (askContent = applyMoviePage2.getAskContent()) == null) {
                    str2 = null;
                } else if (askContent != null) {
                    str2 = askContent.substring(0, 8);
                    Intrinsics.checkNotNullExpressionValue(str2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                }
                str = str2 + "...";
            } else {
                ApplyMoviePage applyMoviePage3 = this.mApplyMoviePage;
                if (applyMoviePage3 == null || (str = applyMoviePage3.getAskContent()) == null) {
                    str = "";
                }
            }
            try {
                this.m3u8Map = (VideoType) GsonUtils.fromJson(applyMoviePage.getM3u8Format(), (Class<Object>) VideoType.class);
                VideoType videoType = this.m3u8Map;
                Intrinsics.checkNotNull(videoType);
                List<ResourceEntity> createVideoList = videoType.createVideoList(null);
                Intrinsics.checkNotNullExpressionValue(createVideoList, "m3u8Map!!.createVideoList(null)");
                communityMovieItemView.startPlay(createVideoList, str);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public final void backPressed() {
        CommunityVideoView videoView;
        CommunityMovieItemView communityMovieItemView = this.mVideoView;
        if (communityMovieItemView != null && (videoView = communityMovieItemView.getVideoView()) != null && !videoView.isLockLand() && videoView.isIfCurrentIsFullscreen()) {
            videoView.getBackButton().callOnClick();
        }
    }

    private final void initListener() {
        final CommunityVideoView videoView;
        CommunityMovieItemView communityMovieItemView = this.mVideoView;
        if (communityMovieItemView != null && (videoView = communityMovieItemView.getVideoView()) != null) {
            videoView.setStatusListener(new PlayerStatesAdapter() { // from class: com.seven.movie.community.mvp.presenter.CommunityApplyMovieDetailPresenter$initListener$$inlined$apply$lambda$1
                @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
                public boolean checkPlayerStateCanPlay() {
                    return true;
                }

                @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesAdapter
                public boolean doCheckDoubleSpeed() {
                    return true;
                }

                @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesAdapter
                @Nullable
                public PlayLog getPlayLog() {
                    return null;
                }

                @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesAdapter
                @Nullable
                public PVideoDetail getPlayerVideoDetail() {
                    return null;
                }

                @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
                public boolean isCanPlay() {
                    return false;
                }

                @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
                public boolean onCheckClarity(@Nullable ResourceEntity resourceEntity) {
                    return true;
                }

                @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
                @NotNull
                public String provideResource(int i) {
                    VideoType m3u8Map = this.getM3u8Map();
                    if (m3u8Map != null) {
                        this.addPlayRecord();
                        String videoHost = SessionManager.getDefault().getVideoHost(ResolutionUtils.getM3u8FormatByClarity(m3u8Map, i));
                        if (videoHost != null) {
                            return videoHost;
                        }
                    }
                    return "";
                }

                @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
                @NotNull
                public String fetchVideoInfo() {
                    String videoType;
                    VideoType m3u8Map = this.getM3u8Map();
                    return (m3u8Map == null || (videoType = m3u8Map.toString()) == null) ? "" : videoType;
                }

                @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesAdapter, com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
                public void onBackClick(boolean z, boolean z2) {
                    CommunityVideoView videoView2;
                    CommunityApplyMovieDetailContract.View access$getMRootView$p;
                    super.onBackClick(z, z2);
                    if (!z2 && z) {
                        CommunityVideoView.this.setFinishScreen(new FinishScreenListener() { // from class: com.seven.movie.community.mvp.presenter.CommunityApplyMovieDetailPresenter$initListener$$inlined$apply$lambda$1.1
                            @Override // com.seven.movie.player.mvp.p099ui.widget.player.FinishScreenListener
                            public void finishScreen() {
                                CommunityMovieItemView mVideoView = this.getMVideoView();
                                if (mVideoView != null) {
                                    mVideoView.addPlayerView();
                                }
                            }
                        });
                        CommunityMovieItemView mVideoView = this.getMVideoView();
                        if (mVideoView != null && (videoView2 = mVideoView.getVideoView()) != null && (access$getMRootView$p = CommunityApplyMovieDetailPresenter.access$getMRootView$p(this)) != null) {
                            access$getMRootView$p.backViewToListView(videoView2);
                        }
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addPlayRecord() {
        ApplyMoviePage applyMoviePage = this.mApplyMoviePage;
        OperationRep operationRep = new OperationRep(applyMoviePage != null ? applyMoviePage.getId() : 0, 0, 2);
        CommunityModelService operaService = getOperaService();
        if (operaService != null) {
            ObservableTransformer<BaseRep<Integer>, BaseRep<Integer>> composeNoLoading = composeNoLoading();
            Intrinsics.checkNotNullExpressionValue(composeNoLoading, "composeNoLoading<BaseRep<Int>>()");
            operaService.operation(false, composeNoLoading, new NetModelCallback<Integer>() { // from class: com.seven.movie.community.mvp.presenter.CommunityApplyMovieDetailPresenter$addPlayRecord$1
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
                }
            }, operationRep);
        }
    }

    public final void pause() {
        CommunityVideoView videoView;
        CommunityMovieItemView communityMovieItemView = this.mVideoView;
        if (communityMovieItemView != null && (videoView = communityMovieItemView.getVideoView()) != null) {
            videoView.release();
        }
    }

    public final void destroy() {
        CommunityVideoView videoView;
        CommunityMovieItemView communityMovieItemView = this.mVideoView;
        if (communityMovieItemView != null && (videoView = communityMovieItemView.getVideoView()) != null) {
            videoView.release();
        }
    }

    public final void doLike() {
        final ApplyMoviePage applyMoviePage = this.mApplyMoviePage;
        if (applyMoviePage != null) {
            Integer isLike = applyMoviePage.isLike();
            final boolean z = isLike != null && isLike.intValue() == 1;
            OperationRep operationRep = new OperationRep(applyMoviePage.getId(), 1, 0);
            CommunityModelService operaService = getOperaService();
            if (operaService != null) {
                ObservableTransformer<BaseRep<Integer>, BaseRep<Integer>> composeNoLoading = Transformer.getInstance().composeNoLoading();
                Intrinsics.checkNotNullExpressionValue(composeNoLoading, "Transformer.getInstance(…NoLoading<BaseRep<Int>>()");
                operaService.operation(z, composeNoLoading, new NetModelCallback<Integer>() { // from class: com.seven.movie.community.mvp.presenter.CommunityApplyMovieDetailPresenter$doLike$$inlined$let$lambda$1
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
                        ApplyMoviePage.this.setLike(z ? 0 : 1);
                        int intValue = ApplyMoviePage.this.getCommunityData().get(0).intValue();
                        int i = z ? intValue - 1 : intValue + 1;
                        if (i <= 0) {
                            i = 0;
                        }
                        ApplyMoviePage.this.getCommunityData().set(0, Integer.valueOf(i));
                        CommunityApplyMovieDetailContract.View access$getMRootView$p = CommunityApplyMovieDetailPresenter.access$getMRootView$p(this);
                        int intValue2 = ApplyMoviePage.this.getCommunityData().get(0).intValue();
                        Integer isLike2 = ApplyMoviePage.this.isLike();
                        if (isLike2 == null || isLike2.intValue() != 1) {
                            z2 = false;
                        }
                        access$getMRootView$p.setLikeNum(intValue2, z2);
                        this.refreshPageData(ApplyMoviePage.this);
                    }
                }, operationRep);
            }
        }
    }

    public final void pay(final int i) {
        getPayPwService().onPwOnClick(new PayPwListener() { // from class: com.seven.movie.community.mvp.presenter.CommunityApplyMovieDetailPresenter$pay$1
            @Override // com.seven.movie.commonservice.pay.listener.PayPwListener
            public void pay() {
                CommunityApplyMovieDetailPresenter.this.showRewardView(i);
            }
        });
    }

    public final void showRewardView(int i) {
        PopupWindowService mPopupWindowService = getMPopupWindowService();
        if (mPopupWindowService != null) {
            V mRootView = this.mRootView;
            Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
            mPopupWindowService.rewardAppendMoneyView(((CommunityApplyMovieDetailContract.View) mRootView).getHActivity(), i, new RewardListener() { // from class: com.seven.movie.community.mvp.presenter.CommunityApplyMovieDetailPresenter$showRewardView$1
                @Override // com.seven.movie.commonservice.community.listener.RewardListener
                public void rewardFailed(@NotNull String msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                }

                @Override // com.seven.movie.commonservice.community.listener.RewardListener
                public void rewardSuccess(int i2) {
                    ApplyMoviePage mApplyMoviePage = CommunityApplyMovieDetailPresenter.this.getMApplyMoviePage();
                    if (mApplyMoviePage != null) {
                        mApplyMoviePage.addMoney(i2);
                    }
                    CommunityApplyMovieDetailPresenter.access$getMRootView$p(CommunityApplyMovieDetailPresenter.this).addMoney(i2);
                    AskVideoItemp askVideoItemp = new AskVideoItemp();
                    SessionManager sessionManager = SessionManager.getDefault();
                    Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
                    SessionUser sessionUser = sessionManager.getSessionUser();
                    askVideoItemp.setNickName(sessionUser != null ? sessionUser.getNickName() : null);
                    askVideoItemp.setBounty(i2);
                    askVideoItemp.setAskType(1);
                    askVideoItemp.setUpId(sessionUser != null ? sessionUser.getUserId() : 0);
                    CommunityApplyMovieDetailPresenter.access$getMRootView$p(CommunityApplyMovieDetailPresenter.this).addHeadData(askVideoItemp);
                    CommunityApplyMovieDetailPresenter communityApplyMovieDetailPresenter = CommunityApplyMovieDetailPresenter.this;
                    communityApplyMovieDetailPresenter.refreshPageData(communityApplyMovieDetailPresenter.getMApplyMoviePage());
                    ApplyMoviePage mApplyMoviePage2 = CommunityApplyMovieDetailPresenter.this.getMApplyMoviePage();
                    if (mApplyMoviePage2 != null) {
                        Integer isLike = mApplyMoviePage2.isLike();
                        if (isLike == null || isLike.intValue() != 1) {
                            CommunityApplyMovieDetailPresenter.this.doLike();
                        }
                    }
                }
            });
        }
    }

    public final int getUpId() {
        UserInfo userVo;
        Integer upUid;
        ApplyMoviePage applyMoviePage = this.mApplyMoviePage;
        if (applyMoviePage == null || (userVo = applyMoviePage.getUserVo()) == null || (upUid = userVo.getUpUid()) == null) {
            return 0;
        }
        return upUid.intValue();
    }

    public final void queryAskVideoItemList() {
        BasePageReq basePageReq = new BasePageReq();
        basePageReq.setData(Integer.valueOf(this.f2019id));
        basePageReq.setCurrentPage(this.currentPage);
        basePageReq.setPageSize(10);
        ((CommunityApplyMovieDetailContract.View) this.mRootView).loadIng();
        CommunityModelService operaService = getOperaService();
        ObservableTransformer<BaseRep<List<AskVideoItemp>>, BaseRep<List<AskVideoItemp>>> composeNoLoading = composeNoLoading();
        Intrinsics.checkNotNullExpressionValue(composeNoLoading, "composeNoLoading()");
        operaService.queryAskVideoItemList(composeNoLoading, new NetModelCallback<List<? extends AskVideoItemp>>() { // from class: com.seven.movie.community.mvp.presenter.CommunityApplyMovieDetailPresenter$queryAskVideoItemList$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* bridge */ /* synthetic */ void onSuccess(List<? extends AskVideoItemp> list) {
                onSuccess2((List<AskVideoItemp>) list);
            }

            /* renamed from: onSuccess  reason: avoid collision after fix types in other method */
            public void onSuccess2(@Nullable List<AskVideoItemp> list) {
                if (CommunityApplyMovieDetailPresenter.this.getCurrentPage() == 1) {
                    CommunityApplyMovieDetailPresenter.access$getMRootView$p(CommunityApplyMovieDetailPresenter.this).setAskVideoItem(list);
                } else {
                    CommunityApplyMovieDetailPresenter.access$getMRootView$p(CommunityApplyMovieDetailPresenter.this).addAskVideoItem(list);
                }
                if (list != null) {
                    if (list.size() < 10) {
                        CommunityApplyMovieDetailPresenter.access$getMRootView$p(CommunityApplyMovieDetailPresenter.this).loadSuccess();
                    } else {
                        CommunityApplyMovieDetailPresenter.access$getMRootView$p(CommunityApplyMovieDetailPresenter.this).loadMore();
                    }
                }
                CommunityApplyMovieDetailPresenter communityApplyMovieDetailPresenter = CommunityApplyMovieDetailPresenter.this;
                communityApplyMovieDetailPresenter.setCurrentPage(communityApplyMovieDetailPresenter.getCurrentPage() + 1);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str) {
                CommunityApplyMovieDetailPresenter.access$getMRootView$p(CommunityApplyMovieDetailPresenter.this).loadFailure();
            }
        }, basePageReq);
    }

    public final void refreshApplyMovieNum(int i) {
        ApplyMoviePage applyMoviePage = this.mApplyMoviePage;
        if (applyMoviePage != null) {
            applyMoviePage.setApplyMovie(i);
        }
        refreshPageData(this.mApplyMoviePage);
    }

    public final void refreshPageData(@Nullable ApplyMoviePage applyMoviePage) {
        if (applyMoviePage != null) {
            RefreshApplyMovieData refreshApplyMovieData = new RefreshApplyMovieData();
            refreshApplyMovieData.setPosition(this.position);
            refreshApplyMovieData.setApplyMoviePage(applyMoviePage);
            EventBus.getDefault().post(refreshApplyMovieData, EventBusHub.REFRESH_APPLY_MOVIE_PAGE_DATA);
        }
    }
}
