package com.seven.movie.community.mvp.presenter;

import android.content.Intent;
import android.widget.FrameLayout;
import com.common.use.util.GsonUtils;
import com.jess.arms.di.scope.FragmentScope;
import com.jess.arms.mvp.IView;
import com.seven.movie.common.Transformer;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.EventBusHub.Community;
import com.seven.movie.commonservice.ad.bean.VideoType;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.community.bean.OperationRep;
import com.seven.movie.commonservice.community.bean.rep.ApplyMoviePage;
import com.seven.movie.commonservice.community.bean.rep.RefreshApplyMovieData;
import com.seven.movie.commonservice.community.bean.rep.UserInfo;
import com.seven.movie.commonservice.community.service.CommunityModelService;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.community.mvp.contract.CommunityApplyMovieDetailContract$Model;
import com.seven.movie.community.mvp.contract.CommunityApplyMovieDetailContract$View;
import com.seven.movie.community.mvp.ui.widget.CommunityItemView;
import com.seven.movie.community.mvp.ui.widget.CommunityMovieItemView;
import com.seven.movie.player.mvp.ui.widget.player.HVideoView;
import com.seven.movie.player.mvp.ui.widget.player.VideoOperationListener;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;
import io.reactivex.ObservableTransformer;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\b\u0010:\u001a\u00020;H\u0002J\u0006\u0010<\u001a\u00020;J\u0006\u0010=\u001a\u00020;J \u0010>\u001a\u00020;2\u0006\u0010?\u001a\u00020\u00112\b\u0010\u0004\u001a\u0004\u0018\u00010\"2\u0006\u0010@\u001a\u00020AJ\u0006\u0010B\u001a\u00020;J\u0006\u0010C\u001a\u00020;J\u0006\u0010D\u001a\u00020\bJ\b\u0010E\u001a\u00020;H\u0002J\u0010\u0010F\u001a\u00020;2\u0006\u0010G\u001a\u00020HH\u0014J\u0006\u0010I\u001a\u00020;J\u000e\u0010J\u001a\u00020;2\u0006\u0010K\u001a\u00020-J\u0006\u0010L\u001a\u00020;J\u0010\u0010M\u001a\u00020;2\u0006\u0010N\u001a\u00020-H\u0002J\u0010\u0010O\u001a\u00020;2\u0006\u0010\r\u001a\u00020\bH\u0002J\u0006\u0010P\u001a\u00020;J\u000e\u0010Q\u001a\u00020;2\u0006\u0010R\u001a\u00020\bJ\u0010\u0010S\u001a\u00020;2\b\u0010!\u001a\u0004\u0018\u00010\"J\u0006\u0010T\u001a\u00020;J\u000e\u0010U\u001a\u00020;2\u0006\u0010V\u001a\u00020WJ\u000e\u0010X\u001a\u00020;2\u0006\u0010\r\u001a\u00020\bR\u001a\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\fR\u001a\u0010\u0010\u001a\u00020\u0011X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0015\u001a\u00020\u00168BX\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010!\u001a\u0004\u0018\u00010\"X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001b\u0010'\u001a\u00020(8BX\u0002¢\u0006\f\n\u0004\b+\u0010\u001a\u001a\u0004\b)\u0010*R\u001c\u0010,\u001a\u0004\u0018\u00010-X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001b\u00102\u001a\u0002038BX\u0002¢\u0006\f\n\u0004\b6\u0010\u001a\u001a\u0004\b4\u00105R\u001a\u00107\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\n\"\u0004\b9\u0010\f¨\u0006Y"}, d2 = {"Lcom/seven/movie/community/mvp/presenter/CommunityApplyMovieDetailPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/community/mvp/contract/CommunityApplyMovieDetailContract$Model;", "Lcom/seven/movie/community/mvp/contract/CommunityApplyMovieDetailContract$View;", "model", "rootView", "(Lcom/seven/movie/community/mvp/contract/CommunityApplyMovieDetailContract$Model;Lcom/seven/movie/community/mvp/contract/CommunityApplyMovieDetailContract$View;)V", "currentPage", "", "getCurrentPage", "()I", "setCurrentPage", "(I)V", "id", "getId", "setId", "isFirst", "", "()Z", "setFirst", "(Z)V", "lVideoModelService", "Lcom/seven/movie/commonservice/lvideo/service/LVideoModelService;", "getLVideoModelService", "()Lcom/seven/movie/commonservice/lvideo/service/LVideoModelService;", "lVideoModelService$delegate", "Lkotlin/Lazy;", "m3u8Map", "Lcom/seven/movie/commonservice/ad/bean/VideoType;", "getM3u8Map", "()Lcom/seven/movie/commonservice/ad/bean/VideoType;", "setM3u8Map", "(Lcom/seven/movie/commonservice/ad/bean/VideoType;)V", "mApplyMoviePage", "Lcom/seven/movie/commonservice/community/bean/rep/ApplyMoviePage;", "getMApplyMoviePage", "()Lcom/seven/movie/commonservice/community/bean/rep/ApplyMoviePage;", "setMApplyMoviePage", "(Lcom/seven/movie/commonservice/community/bean/rep/ApplyMoviePage;)V", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "getMPopupWindowService", "()Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "mPopupWindowService$delegate", "mVideoView", "Lcom/seven/movie/community/mvp/ui/widget/CommunityMovieItemView;", "getMVideoView", "()Lcom/seven/movie/community/mvp/ui/widget/CommunityMovieItemView;", "setMVideoView", "(Lcom/seven/movie/community/mvp/ui/widget/CommunityMovieItemView;)V", "operaService", "Lcom/seven/movie/commonservice/community/service/CommunityModelService;", "getOperaService", "()Lcom/seven/movie/commonservice/community/service/CommunityModelService;", "operaService$delegate", "position", "getPosition", "setPosition", "addPlayRecord", "", "backPressed", "destroy", "doFellow", "isFellow", "communityItemView", "Lcom/seven/movie/community/mvp/ui/widget/CommunityItemView;", "doLike", "finishPlay", "getUpId", "initListener", "initParameter", "dataBundle", "Landroid/content/Intent;", "initPlay", "initPlayer", "movieView", "pause", "play", "videoPosterView", "queryAskDetail", "queryAskVideoItemList", "refreshApplyMovieNum", "count", "refreshPageData", "resume", "setOperaListener", "operationListener", "Lcom/seven/movie/player/mvp/ui/widget/player/VideoOperationListener;", "showRewardView", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
@FragmentScope
public final class CommunityApplyMovieDetailPresenter extends HLWBasePresenter<CommunityApplyMovieDetailContract$Model, CommunityApplyMovieDetailContract$View> {
    private int currentPage = 1;
    private int id;
    private boolean isFirst = true;
    private final Lazy lVideoModelService$delegate = LazyKt.lazy(CommunityApplyMovieDetailPresenter$lVideoModelService$2.INSTANCE);
    @Nullable
    private VideoType m3u8Map;
    @Nullable
    private ApplyMoviePage mApplyMoviePage;
    private final Lazy mPopupWindowService$delegate = LazyKt.lazy(CommunityApplyMovieDetailPresenter$mPopupWindowService$2.INSTANCE);
    @Nullable
    private CommunityMovieItemView mVideoView;
    private final Lazy operaService$delegate = LazyKt.lazy(CommunityApplyMovieDetailPresenter$operaService$2.INSTANCE);
    private int position = -1;

    private final LVideoModelService getLVideoModelService() {
        return (LVideoModelService) this.lVideoModelService$delegate.getValue();
    }

    private final PopupWindowService getMPopupWindowService() {
        return (PopupWindowService) this.mPopupWindowService$delegate.getValue();
    }

    private final CommunityModelService getOperaService() {
        return (CommunityModelService) this.operaService$delegate.getValue();
    }

    public final void resume() {
    }

    @Inject
    public CommunityApplyMovieDetailPresenter(@NotNull CommunityApplyMovieDetailContract$Model communityApplyMovieDetailContract$Model, @NotNull CommunityApplyMovieDetailContract$View communityApplyMovieDetailContract$View) {
        Intrinsics.checkNotNullParameter(communityApplyMovieDetailContract$Model, "model");
        Intrinsics.checkNotNullParameter(communityApplyMovieDetailContract$View, "rootView");
        super(communityApplyMovieDetailContract$Model, communityApplyMovieDetailContract$View);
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
        return this.id;
    }

    public final void setId(int i) {
        this.id = i;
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

    protected void initParameter(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "dataBundle");
        this.position = intent.getIntExtra(Community.DETAIL_POSITION, -1);
        this.id = intent.getIntExtra(Community.DETAIL_POSTS_ID, 0);
        queryAskDetail(this.id);
    }

    private final void queryAskDetail(int i) {
        if (i != 0) {
            CommunityModelService operaService = getOperaService();
            if (operaService != null) {
                ObservableTransformer composeHasLoading = composeHasLoading(this.mRootView);
                Intrinsics.checkNotNullExpressionValue(composeHasLoading, "composeHasLoading(mRootView)");
                operaService.queryAskDetail(composeHasLoading, new CommunityApplyMovieDetailPresenter$queryAskDetail$1(this), i);
            }
        }
    }

    public final void doFellow(boolean z, @Nullable ApplyMoviePage applyMoviePage, @NotNull CommunityItemView communityItemView) {
        Intrinsics.checkNotNullParameter(communityItemView, "communityItemView");
        if (applyMoviePage != null) {
            applyMoviePage = applyMoviePage.getUserVo();
            if (applyMoviePage != null) {
                String avatarUrl = applyMoviePage.getAvatarUrl();
                Integer upUid = applyMoviePage.getUpUid();
                int i = 0;
                ShortAuthorRep shortAuthorRep = new ShortAuthorRep(avatarUrl, upUid != null ? upUid.intValue() : 0, applyMoviePage.getNickName());
                Integer relation = applyMoviePage.getRelation();
                if (relation != null) {
                    i = relation.intValue();
                }
                shortAuthorRep.setRelation(i);
                LVideoModelService lVideoModelService = getLVideoModelService();
                if (lVideoModelService != null) {
                    lVideoModelService.subscribeUpUser(Transformer.getInstance().composeNoLoading(), shortAuthorRep, new CommunityApplyMovieDetailPresenter$doFellow$$inlined$let$lambda$1(applyMoviePage, this, z, communityItemView));
                }
            }
        }
    }

    public final void initPlayer(@NotNull CommunityMovieItemView communityMovieItemView) {
        Intrinsics.checkNotNullParameter(communityMovieItemView, "movieView");
        if (this.mVideoView != null) {
            finishPlay();
        }
        this.mVideoView = communityMovieItemView;
        initListener();
        play(communityMovieItemView);
    }

    public final void initPlay() {
        CommunityMovieItemView communityMovieItemView = this.mVideoView;
        if (communityMovieItemView != null) {
            finishPlay();
            initListener();
            play(communityMovieItemView);
        }
    }

    public final void setOperaListener(@NotNull VideoOperationListener videoOperationListener) {
        Intrinsics.checkNotNullParameter(videoOperationListener, "operationListener");
        CommunityMovieItemView communityMovieItemView = this.mVideoView;
        if (communityMovieItemView != null) {
            communityMovieItemView.setOperationListener(videoOperationListener);
        }
    }

    public final void finishPlay() {
        CommunityMovieItemView communityMovieItemView = this.mVideoView;
        if (communityMovieItemView != null) {
            FrameLayout videoView = communityMovieItemView.getVideoView();
            if (videoView != null && Intrinsics.areEqual(videoView.getParent(), this.mVideoView)) {
                videoView.release();
                videoView.setVisibility(8);
            }
        }
        this.mVideoView = null;
    }

    private final void play(CommunityMovieItemView communityMovieItemView) {
        ApplyMoviePage applyMoviePage = this.mApplyMoviePage;
        if (applyMoviePage != null) {
            String askContent;
            int length;
            ApplyMoviePage applyMoviePage2;
            String substring;
            StringBuilder stringBuilder;
            ApplyMoviePage applyMoviePage3;
            VideoType videoType;
            List createVideoList;
            if (applyMoviePage != null) {
                askContent = applyMoviePage.getAskContent();
                if (askContent != null) {
                    length = askContent.length();
                    if (length <= 8) {
                        applyMoviePage2 = this.mApplyMoviePage;
                        if (applyMoviePage2 != null) {
                            askContent = applyMoviePage2.getAskContent();
                            if (askContent != null) {
                                if (askContent == null) {
                                    substring = askContent.substring(0, 8);
                                    Intrinsics.checkNotNullExpressionValue(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                                    stringBuilder = new StringBuilder();
                                    stringBuilder.append(substring);
                                    stringBuilder.append("...");
                                    substring = stringBuilder.toString();
                                } else {
                                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                                }
                            }
                        }
                        substring = null;
                        stringBuilder = new StringBuilder();
                        stringBuilder.append(substring);
                        stringBuilder.append("...");
                        substring = stringBuilder.toString();
                    } else {
                        applyMoviePage3 = this.mApplyMoviePage;
                        if (applyMoviePage3 != null) {
                            substring = applyMoviePage3.getAskContent();
                            if (substring != null) {
                            }
                        }
                        substring = "";
                    }
                    this.m3u8Map = (VideoType) GsonUtils.fromJson(applyMoviePage.getM3u8Format(), VideoType.class);
                    videoType = this.m3u8Map;
                    Intrinsics.checkNotNull(videoType);
                    createVideoList = videoType.createVideoList(null);
                    Intrinsics.checkNotNullExpressionValue(createVideoList, "m3u8Map!!.createVideoList(null)");
                    communityMovieItemView.startPlay(createVideoList, substring);
                }
            }
            length = 0;
            if (length <= 8) {
                applyMoviePage3 = this.mApplyMoviePage;
                if (applyMoviePage3 != null) {
                    substring = applyMoviePage3.getAskContent();
                    if (substring != null) {
                    }
                }
                substring = "";
            } else {
                applyMoviePage2 = this.mApplyMoviePage;
                if (applyMoviePage2 != null) {
                    askContent = applyMoviePage2.getAskContent();
                    if (askContent != null) {
                        if (askContent == null) {
                            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                        }
                        substring = askContent.substring(0, 8);
                        Intrinsics.checkNotNullExpressionValue(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                        stringBuilder = new StringBuilder();
                        stringBuilder.append(substring);
                        stringBuilder.append("...");
                        substring = stringBuilder.toString();
                    }
                }
                substring = null;
                stringBuilder = new StringBuilder();
                stringBuilder.append(substring);
                stringBuilder.append("...");
                substring = stringBuilder.toString();
            }
            try {
                this.m3u8Map = (VideoType) GsonUtils.fromJson(applyMoviePage.getM3u8Format(), VideoType.class);
                videoType = this.m3u8Map;
                Intrinsics.checkNotNull(videoType);
                createVideoList = videoType.createVideoList(null);
                Intrinsics.checkNotNullExpressionValue(createVideoList, "m3u8Map!!.createVideoList(null)");
                communityMovieItemView.startPlay(createVideoList, substring);
            } catch (CommunityMovieItemView communityMovieItemView2) {
                communityMovieItemView2.printStackTrace();
            }
        }
    }

    public final void backPressed() {
        CommunityMovieItemView communityMovieItemView = this.mVideoView;
        if (communityMovieItemView != null) {
            GSYVideoView videoView = communityMovieItemView.getVideoView();
            if (videoView != null && !videoView.isLockLand() && videoView.isIfCurrentIsFullscreen()) {
                videoView.getBackButton().callOnClick();
            }
        }
    }

    private final void initListener() {
        CommunityMovieItemView communityMovieItemView = this.mVideoView;
        if (communityMovieItemView != null) {
            HVideoView videoView = communityMovieItemView.getVideoView();
            if (videoView != null) {
                videoView.setStatusListener(new CommunityApplyMovieDetailPresenter$initListener$$inlined$apply$lambda$1(videoView, this));
            }
        }
    }

    private final void addPlayRecord() {
        ApplyMoviePage applyMoviePage = this.mApplyMoviePage;
        OperationRep operationRep = new OperationRep(applyMoviePage != null ? applyMoviePage.getId() : 0, 0, 2);
        CommunityModelService operaService = getOperaService();
        if (operaService != null) {
            ObservableTransformer composeNoLoading = composeNoLoading();
            Intrinsics.checkNotNullExpressionValue(composeNoLoading, "composeNoLoading<BaseRep<Int>>()");
            operaService.operation(false, composeNoLoading, new CommunityApplyMovieDetailPresenter$addPlayRecord$1(), operationRep);
        }
    }

    public final void pause() {
        CommunityMovieItemView communityMovieItemView = this.mVideoView;
        if (communityMovieItemView != null) {
            HVideoView videoView = communityMovieItemView.getVideoView();
            if (videoView != null) {
                videoView.release();
            }
        }
    }

    public final void destroy() {
        CommunityMovieItemView communityMovieItemView = this.mVideoView;
        if (communityMovieItemView != null) {
            HVideoView videoView = communityMovieItemView.getVideoView();
            if (videoView != null) {
                videoView.release();
            }
        }
    }

    public final void doLike() {
        ApplyMoviePage applyMoviePage = this.mApplyMoviePage;
        if (applyMoviePage != null) {
            boolean z;
            OperationRep operationRep;
            CommunityModelService operaService;
            ObservableTransformer composeNoLoading;
            Integer isLike = applyMoviePage.isLike();
            if (isLike != null) {
                if (isLike.intValue() == 1) {
                    z = true;
                    operationRep = new OperationRep(applyMoviePage.getId(), 1, 0);
                    operaService = getOperaService();
                    if (operaService != null) {
                        composeNoLoading = Transformer.getInstance().composeNoLoading();
                        Intrinsics.checkNotNullExpressionValue(composeNoLoading, "Transformer.getInstance(…NoLoading<BaseRep<Int>>()");
                        operaService.operation(z, composeNoLoading, new CommunityApplyMovieDetailPresenter$doLike$$inlined$let$lambda$1(applyMoviePage, z, this), operationRep);
                    }
                }
            }
            z = false;
            operationRep = new OperationRep(applyMoviePage.getId(), 1, 0);
            operaService = getOperaService();
            if (operaService != null) {
                composeNoLoading = Transformer.getInstance().composeNoLoading();
                Intrinsics.checkNotNullExpressionValue(composeNoLoading, "Transformer.getInstance(…NoLoading<BaseRep<Int>>()");
                operaService.operation(z, composeNoLoading, new CommunityApplyMovieDetailPresenter$doLike$$inlined$let$lambda$1(applyMoviePage, z, this), operationRep);
            }
        }
    }

    public final void showRewardView(int i) {
        PopupWindowService mPopupWindowService = getMPopupWindowService();
        if (mPopupWindowService != null) {
            IView iView = this.mRootView;
            Intrinsics.checkNotNullExpressionValue(iView, "mRootView");
            mPopupWindowService.rewardAppendMoneyView(((CommunityApplyMovieDetailContract$View) iView).getHActivity(), i, new CommunityApplyMovieDetailPresenter$showRewardView$1(this));
        }
    }

    public final int getUpId() {
        ApplyMoviePage applyMoviePage = this.mApplyMoviePage;
        if (applyMoviePage != null) {
            UserInfo userVo = applyMoviePage.getUserVo();
            if (userVo != null) {
                Integer upUid = userVo.getUpUid();
                if (upUid != null) {
                    return upUid.intValue();
                }
            }
        }
        return 0;
    }

    public final void queryAskVideoItemList() {
        BaseReq basePageReq = new BasePageReq();
        basePageReq.setData(Integer.valueOf(this.id));
        basePageReq.setCurrentPage(this.currentPage);
        basePageReq.setPageSize(10);
        ((CommunityApplyMovieDetailContract$View) this.mRootView).loadIng();
        CommunityModelService operaService = getOperaService();
        ObservableTransformer composeNoLoading = composeNoLoading();
        Intrinsics.checkNotNullExpressionValue(composeNoLoading, "composeNoLoading()");
        operaService.queryAskVideoItemList(composeNoLoading, new CommunityApplyMovieDetailPresenter$queryAskVideoItemList$1(this), basePageReq);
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
