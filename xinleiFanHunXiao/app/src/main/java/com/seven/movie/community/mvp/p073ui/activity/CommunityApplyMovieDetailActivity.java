package com.seven.movie.community.mvp.p073ui.activity;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.alipay.sdk.widget.C1065j;
import com.common.use.delayclick.HOnClickListener;
import com.gyf.immersionbar.ImmersionBar;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.community.bean.rep.ApplyMoviePage;
import com.seven.movie.commonservice.community.bean.rep.AskVideoItemp;
import com.seven.movie.commonservice.community.bean.rep.UserInfo;
import com.seven.movie.commonservice.player.PlayerManager;
import com.seven.movie.commonservice.search.bean.RankDataHelper;
import com.seven.movie.community.C4333R;
import com.seven.movie.community.mvp.contract.CommunityApplyMovieDetailContract;
import com.seven.movie.community.mvp.p073ui.adapter.content.MovieAdapterProvider;
import com.seven.movie.community.mvp.p073ui.widget.CommunityApplyMovieItemView;
import com.seven.movie.community.mvp.p073ui.widget.CommunityMovieItemView;
import com.seven.movie.community.mvp.p073ui.widget.StatusView;
import com.seven.movie.community.mvp.p073ui.widget.applymoive.VideoApplyMovieView;
import com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemApplyClickListener;
import com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemClickListener;
import com.seven.movie.community.mvp.presenter.CommunityApplyMovieDetailPresenter;
import com.seven.movie.community.p072di.component.DaggerCommunityApplyMovieDetailComponent;
import com.seven.movie.community.p072di.module.CommunityApplyMovieDetailModule;
import com.seven.movie.player.mvp.p099ui.playercontroller.page.PlayerPageManager;
import com.seven.movie.player.mvp.p099ui.widget.player.UpPlayerVideoView;
import com.seven.movie.player.mvp.p099ui.widget.player.VideoOperationListener;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.Subscriber;

@Route(path = RouterHub.CommunityComponent.COMMUNITY_APPLY_MOVIE_DETAIL_ACTIVITY)
@Metadata(m233bv = {1, 0, 3}, m232d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u0018\u0010\n\u001a\u00020\u000b2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0016J\u0010\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000eH\u0016J\u0010\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\tH\u0016J\u0010\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0017\u001a\u00020\tH\u0014J\u000e\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0019J\b\u0010\u001a\u001a\u00020\u000bH\u0014J\b\u0010\u001b\u001a\u00020\u000bH\u0014J\b\u0010\u001c\u001a\u00020\u000bH\u0016J\b\u0010\u001d\u001a\u00020\u000bH\u0016J\b\u0010\u001e\u001a\u00020\u000bH\u0016J\b\u0010\u001f\u001a\u00020\u000bH\u0016J\u001a\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\"H\u0016J\u0018\u0010#\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\t2\u0006\u0010%\u001a\u00020\tH\u0002J\b\u0010&\u001a\u00020\u000bH\u0016J\b\u0010'\u001a\u00020\u000bH\u0016J\u0018\u0010(\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020\t2\u0006\u0010*\u001a\u00020+H\u0016J\u0010\u0010,\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020.H\u0016J\b\u0010/\u001a\u00020\u000bH\u0014J\u0010\u00100\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u00101\u001a\u00020\u000bH\u0014J\b\u00102\u001a\u00020\u000bH\u0016J\b\u00103\u001a\u00020\u000bH\u0014J\u0010\u00104\u001a\u00020\u000b2\u0006\u00105\u001a\u00020\u0007H\u0007J\u000e\u00106\u001a\u00020\u000b2\u0006\u00107\u001a\u00020\u0007J\u0018\u00108\u001a\u00020\u000b2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0016J\u0010\u00109\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0019H\u0016J\u0018\u0010:\u001a\u00020\u000b2\u0006\u0010;\u001a\u00020\t2\u0006\u0010<\u001a\u00020\u0007H\u0016J\u0010\u0010=\u001a\u00020\u000b2\u0006\u0010>\u001a\u00020\u0007H\u0002J\u0010\u0010?\u001a\u00020\u000b2\u0006\u0010@\u001a\u00020AH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006B"}, m231d2 = {"Lcom/seven/movie/community/mvp/ui/activity/CommunityApplyMovieDetailActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/community/mvp/presenter/CommunityApplyMovieDetailPresenter;", "Lcom/seven/movie/community/mvp/contract/CommunityApplyMovieDetailContract$View;", "Lcom/seven/movie/player/mvp/ui/widget/player/VideoOperationListener;", "()V", "hasPlayerMovie", "", "totalCommentCount", "", "addAskVideoItem", "", "data", "", "Lcom/seven/movie/commonservice/community/bean/rep/AskVideoItemp;", "addHeadData", "askVideoItemp", "addMoney", "money", "addVideo2FullScreen", "videoView", "Lcom/seven/movie/player/mvp/ui/widget/player/UpPlayerVideoView;", "backViewToListView", "getLayoutId", "initApplyMovieView", "Lcom/seven/movie/commonservice/community/bean/rep/ApplyMoviePage;", "initTitleBarView", "initWidget", "loadFailure", "loadIng", "loadMore", "loadSuccess", "onActivityReenter", "resultCode", "Landroid/content/Intent;", "onApplyMovieClick", "upId", "objId", "onBackPressed", "onClickTotalBounty", "onClosePlay", "id", "position", "", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onDestroy", "onFullScreen", "onPause", "onPlay", "onResume", "refreshApplyMovie", C1065j.f703l, "setApplyMovieBtn", "enable", "setAskVideoItem", "setDetailData", "setLikeNum", "num", "isLike", "setOrientationMode", "ifFull", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "module_community_hlwRelease"}, m230k = 1, m229mv = {1, 4, 0})
/* renamed from: com.seven.movie.community.mvp.ui.activity.CommunityApplyMovieDetailActivity */
/* loaded from: classes.dex */
public final class CommunityApplyMovieDetailActivity extends HLWBaseActivity<CommunityApplyMovieDetailPresenter> implements CommunityApplyMovieDetailContract.View, VideoOperationListener {
    private HashMap _$_findViewCache;
    private boolean hasPlayerMovie;
    private int totalCommentCount;

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.VideoOperationListener
    public void onClosePlay(int i, long j) {
    }

    public static final /* synthetic */ CommunityApplyMovieDetailPresenter access$getMPresenter$p(CommunityApplyMovieDetailActivity communityApplyMovieDetailActivity) {
        return (CommunityApplyMovieDetailPresenter) communityApplyMovieDetailActivity.mPresenter;
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.VideoOperationListener
    public void buyComplete(@NotNull View videoView) {
        Intrinsics.checkNotNullParameter(videoView, "videoView");
        VideoOperationListener.DefaultImpls.buyComplete(this, videoView);
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerCommunityApplyMovieDetailComponent.builder().appComponent(appComponent).communityApplyMovieDetailModule(new CommunityApplyMovieDetailModule(this)).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C4333R.C4340layout.activity_community_apply_movie_detail;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("求片详情");
        this.mTitleBarView.chooseWhiteTheme();
        this.mTitleBarView.isLine(true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        View view = LayoutInflater.from(this).inflate(C4333R.C4340layout.widget_apply_movie_detail, (ViewGroup) null, false);
        Intrinsics.checkNotNullExpressionValue(view, "view");
        ((VideoApplyMovieView) _$_findCachedViewById(C4333R.C4338id.vam_community)).addHeaderView(view);
        ((CommunityApplyMovieItemView) _$_findCachedViewById(C4333R.C4338id.civ_community_item)).detailOperation();
        setApplyMovieBtn(false);
        ((TextView) _$_findCachedViewById(C4333R.C4338id.tv_apply_mv)).setOnClickListener(new HOnClickListener(1000) { // from class: com.seven.movie.community.mvp.ui.activity.CommunityApplyMovieDetailActivity$initWidget$1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@Nullable View view2) {
                CommunityApplyMovieDetailActivity communityApplyMovieDetailActivity = CommunityApplyMovieDetailActivity.this;
                CommunityApplyMovieDetailPresenter access$getMPresenter$p = CommunityApplyMovieDetailActivity.access$getMPresenter$p(communityApplyMovieDetailActivity);
                int i = 0;
                int upId = access$getMPresenter$p != null ? access$getMPresenter$p.getUpId() : 0;
                CommunityApplyMovieDetailPresenter access$getMPresenter$p2 = CommunityApplyMovieDetailActivity.access$getMPresenter$p(CommunityApplyMovieDetailActivity.this);
                if (access$getMPresenter$p2 != null) {
                    i = access$getMPresenter$p2.getId();
                }
                communityApplyMovieDetailActivity.onApplyMovieClick(upId, i);
            }
        });
        ((VideoApplyMovieView) _$_findCachedViewById(C4333R.C4338id.vam_community)).setApplyMovieViewListener(new VideoApplyMovieView.OnApplyMovieViewListener() { // from class: com.seven.movie.community.mvp.ui.activity.CommunityApplyMovieDetailActivity$initWidget$2
            @Override // com.seven.movie.community.mvp.p073ui.widget.applymoive.VideoApplyMovieView.OnApplyMovieViewListener
            public void showCommentInfo(int i) {
                TextView tv_detail_comment = (TextView) CommunityApplyMovieDetailActivity.this._$_findCachedViewById(C4333R.C4338id.tv_detail_comment);
                Intrinsics.checkNotNullExpressionValue(tv_detail_comment, "tv_detail_comment");
                tv_detail_comment.setText("所有推片（" + i + ')');
                CommunityApplyMovieDetailPresenter access$getMPresenter$p = CommunityApplyMovieDetailActivity.access$getMPresenter$p(CommunityApplyMovieDetailActivity.this);
                if (access$getMPresenter$p != null) {
                    access$getMPresenter$p.refreshApplyMovieNum(i);
                }
                ((CommunityApplyMovieItemView) CommunityApplyMovieDetailActivity.this._$_findCachedViewById(C4333R.C4338id.civ_community_item)).setApplyMovieNum(i);
            }
        });
        ((CommunityApplyMovieItemView) _$_findCachedViewById(C4333R.C4338id.civ_community_item)).setDetailActivity(true);
    }

    @Override // com.seven.movie.community.mvp.contract.CommunityApplyMovieDetailContract.View
    public void setDetailData(@NotNull final ApplyMoviePage data) {
        CommunityApplyMovieItemView communityApplyMovieItemView;
        Intrinsics.checkNotNullParameter(data, "data");
        this.hasPlayerMovie = !TextUtils.isEmpty(data.getM3u8Format());
        setApplyMovieBtn(!data.isFinish());
        TextView tv_detail_comment = (TextView) _$_findCachedViewById(C4333R.C4338id.tv_detail_comment);
        Intrinsics.checkNotNullExpressionValue(tv_detail_comment, "tv_detail_comment");
        StringBuilder sb = new StringBuilder();
        sb.append("所有推片（");
        List<Integer> communityData = data.getCommunityData();
        sb.append((communityData != null ? communityData.get(1) : null).intValue());
        sb.append((char) 65289);
        tv_detail_comment.setText(sb.toString());
        if (!TextUtils.isEmpty(data.getM3u8Format()) && (communityApplyMovieItemView = (CommunityApplyMovieItemView) _$_findCachedViewById(C4333R.C4338id.civ_community_item)) != null) {
            communityApplyMovieItemView.setVideoViewInitCallback(new MovieAdapterProvider.VideoInitCallBack() { // from class: com.seven.movie.community.mvp.ui.activity.CommunityApplyMovieDetailActivity$setDetailData$1
                @Override // com.seven.movie.community.mvp.p073ui.adapter.content.MovieAdapterProvider.VideoInitCallBack
                public void onVideoInitSuccess(@NotNull CommunityMovieItemView movieView) {
                    Intrinsics.checkNotNullParameter(movieView, "movieView");
                    movieView.getVideoView().setNormal(true);
                    CommunityApplyMovieDetailPresenter access$getMPresenter$p = CommunityApplyMovieDetailActivity.access$getMPresenter$p(CommunityApplyMovieDetailActivity.this);
                    if (access$getMPresenter$p != null) {
                        access$getMPresenter$p.initPlayer(movieView);
                    }
                    CommunityApplyMovieDetailPresenter access$getMPresenter$p2 = CommunityApplyMovieDetailActivity.access$getMPresenter$p(CommunityApplyMovieDetailActivity.this);
                    if (access$getMPresenter$p2 != null) {
                        access$getMPresenter$p2.setOperaListener(CommunityApplyMovieDetailActivity.this);
                    }
                }
            });
        }
        initApplyMovieView(data);
        ((CommunityApplyMovieItemView) _$_findCachedViewById(C4333R.C4338id.civ_community_item)).setItemClickListener(new CommunityItemClickListener() { // from class: com.seven.movie.community.mvp.ui.activity.CommunityApplyMovieDetailActivity$setDetailData$2
            @Override // com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemClickListener
            public void onAllMovie() {
            }

            @Override // com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemClickListener
            public void onCommentClick() {
            }

            @Override // com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemClickListener
            public void onDetailClick() {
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
            public void onFellowClick() {
                UserInfo userVo;
                CommunityApplyMovieDetailPresenter access$getMPresenter$p = CommunityApplyMovieDetailActivity.access$getMPresenter$p(CommunityApplyMovieDetailActivity.this);
                if (access$getMPresenter$p != null) {
                    ApplyMoviePage applyMoviePage = data;
                    boolean checkFellow = (applyMoviePage == null || (userVo = applyMoviePage.getUserVo()) == null) ? false : userVo.checkFellow();
                    ApplyMoviePage applyMoviePage2 = data;
                    CommunityApplyMovieItemView civ_community_item = (CommunityApplyMovieItemView) CommunityApplyMovieDetailActivity.this._$_findCachedViewById(C4333R.C4338id.civ_community_item);
                    Intrinsics.checkNotNullExpressionValue(civ_community_item, "civ_community_item");
                    access$getMPresenter$p.doFellow(checkFellow, applyMoviePage2, civ_community_item);
                }
            }

            @Override // com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemClickListener
            public void onMessageClick() {
                UserInfo userVo;
                Integer upUid;
                ApplyMoviePage applyMoviePage = data;
                if (applyMoviePage != null && (userVo = applyMoviePage.getUserVo()) != null && (upUid = userVo.getUpUid()) != null) {
                    StartActivityUtils.startChatSession(upUid.intValue());
                }
            }
        });
        ((CommunityApplyMovieItemView) _$_findCachedViewById(C4333R.C4338id.civ_community_item)).setApplyMovieListener(new CommunityItemApplyClickListener() { // from class: com.seven.movie.community.mvp.ui.activity.CommunityApplyMovieDetailActivity$setDetailData$3
            @Override // com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemApplyClickListener
            public void onDetailClick() {
            }

            @Override // com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemApplyClickListener
            public void onLikeClick() {
                CommunityApplyMovieDetailPresenter access$getMPresenter$p = CommunityApplyMovieDetailActivity.access$getMPresenter$p(CommunityApplyMovieDetailActivity.this);
                if (access$getMPresenter$p != null) {
                    access$getMPresenter$p.doLike();
                }
            }

            @Override // com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemApplyClickListener
            public void onShowTotalBounty() {
                CommunityApplyMovieDetailActivity.this.onClickTotalBounty();
                CommunityApplyMovieDetailPresenter access$getMPresenter$p = CommunityApplyMovieDetailActivity.access$getMPresenter$p(CommunityApplyMovieDetailActivity.this);
                if (access$getMPresenter$p != null && access$getMPresenter$p.isFirst()) {
                    CommunityApplyMovieDetailPresenter access$getMPresenter$p2 = CommunityApplyMovieDetailActivity.access$getMPresenter$p(CommunityApplyMovieDetailActivity.this);
                    if (access$getMPresenter$p2 != null) {
                        access$getMPresenter$p2.setFirst(false);
                    }
                    CommunityApplyMovieDetailPresenter access$getMPresenter$p3 = CommunityApplyMovieDetailActivity.access$getMPresenter$p(CommunityApplyMovieDetailActivity.this);
                    if (access$getMPresenter$p3 != null) {
                        access$getMPresenter$p3.queryAskVideoItemList();
                    }
                }
            }

            @Override // com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemApplyClickListener
            public void onAppendMoneyClick() {
                CommunityApplyMovieDetailPresenter access$getMPresenter$p = CommunityApplyMovieDetailActivity.access$getMPresenter$p(CommunityApplyMovieDetailActivity.this);
                if (access$getMPresenter$p != null) {
                    access$getMPresenter$p.showRewardView(data.getId());
                }
            }
        });
        ((CommunityApplyMovieItemView) _$_findCachedViewById(C4333R.C4338id.civ_community_item)).setMoneyListener(new StatusView.RefreshDataListener() { // from class: com.seven.movie.community.mvp.ui.activity.CommunityApplyMovieDetailActivity$setDetailData$4
            @Override // com.seven.movie.community.mvp.p073ui.widget.StatusView.RefreshDataListener
            public void loadFailure() {
                CommunityApplyMovieDetailPresenter access$getMPresenter$p = CommunityApplyMovieDetailActivity.access$getMPresenter$p(CommunityApplyMovieDetailActivity.this);
                if (access$getMPresenter$p != null) {
                    access$getMPresenter$p.queryAskVideoItemList();
                }
            }

            @Override // com.seven.movie.community.mvp.p073ui.widget.StatusView.RefreshDataListener
            public void loadMore() {
                CommunityApplyMovieDetailPresenter access$getMPresenter$p = CommunityApplyMovieDetailActivity.access$getMPresenter$p(CommunityApplyMovieDetailActivity.this);
                if (access$getMPresenter$p != null) {
                    access$getMPresenter$p.queryAskVideoItemList();
                }
            }
        });
        ((CommunityApplyMovieItemView) _$_findCachedViewById(C4333R.C4338id.civ_community_item)).setData(data);
    }

    public final void initApplyMovieView(@NotNull ApplyMoviePage data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ((VideoApplyMovieView) _$_findCachedViewById(C4333R.C4338id.vam_community)).fullScrollTop();
        Bundle bundle = new Bundle();
        bundle.putInt("args_video_id", data.getId());
        Unit unit = Unit.INSTANCE;
        ((VideoApplyMovieView) _$_findCachedViewById(C4333R.C4338id.vam_community)).initData(bundle);
        Long endTime = data.getEndTime();
        int longValue = (int) ((endTime != null ? endTime.longValue() : 0L) - System.currentTimeMillis());
        Integer askStatus = data.getAskStatus();
        int i = 0;
        boolean z = askStatus != null && askStatus.intValue() == 3 && longValue <= 0;
        VideoApplyMovieView videoApplyMovieView = (VideoApplyMovieView) _$_findCachedViewById(C4333R.C4338id.vam_community);
        Integer replyId = data.getReplyId();
        if (replyId != null) {
            i = replyId.intValue();
        }
        videoApplyMovieView.setBestId(i, z);
    }

    private final void addVideo2FullScreen(UpPlayerVideoView upPlayerVideoView) {
        View titleView = this.titleView;
        Intrinsics.checkNotNullExpressionValue(titleView, "titleView");
        titleView.setVisibility(8);
        FrameLayout fl_apply_mv = (FrameLayout) _$_findCachedViewById(C4333R.C4338id.fl_apply_mv);
        Intrinsics.checkNotNullExpressionValue(fl_apply_mv, "fl_apply_mv");
        fl_apply_mv.setVisibility(8);
        ViewParent parent = upPlayerVideoView.getParent();
        if (parent != null) {
            ((ViewGroup) parent).removeView(upPlayerVideoView);
            RelativeLayout rl_community_player_container = (RelativeLayout) _$_findCachedViewById(C4333R.C4338id.rl_community_player_container);
            Intrinsics.checkNotNullExpressionValue(rl_community_player_container, "rl_community_player_container");
            rl_community_player_container.setVisibility(0);
            ((RelativeLayout) _$_findCachedViewById(C4333R.C4338id.rl_community_player_container)).addView(upPlayerVideoView);
            setRequestedOrientation(0);
            upPlayerVideoView.onFullScreen();
            upPlayerVideoView.setIfCurrentIsFullscreen(true);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
    }

    @Override // com.seven.movie.community.mvp.contract.CommunityApplyMovieDetailContract.View
    public void backViewToListView(@NotNull UpPlayerVideoView videoView) {
        Intrinsics.checkNotNullParameter(videoView, "videoView");
        View titleView = this.titleView;
        if (titleView != null) {
            Intrinsics.checkNotNullExpressionValue(titleView, "titleView");
            titleView.setVisibility(0);
        }
        FrameLayout fl_apply_mv = (FrameLayout) _$_findCachedViewById(C4333R.C4338id.fl_apply_mv);
        Intrinsics.checkNotNullExpressionValue(fl_apply_mv, "fl_apply_mv");
        fl_apply_mv.setVisibility(0);
        ViewParent parent = videoView.getParent();
        if (parent != null) {
            ((ViewGroup) parent).removeView(videoView);
            RelativeLayout rl_community_player_container = (RelativeLayout) _$_findCachedViewById(C4333R.C4338id.rl_community_player_container);
            Intrinsics.checkNotNullExpressionValue(rl_community_player_container, "rl_community_player_container");
            rl_community_player_container.setVisibility(8);
            setRequestedOrientation(1);
            videoView.quiteFullScreen();
            videoView.setIfCurrentIsFullscreen(false);
            videoView.finishScreen();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
    }

    @Override // com.seven.movie.community.mvp.contract.CommunityApplyMovieDetailContract.View
    public void addMoney(int i) {
        ((CommunityApplyMovieItemView) _$_findCachedViewById(C4333R.C4338id.civ_community_item)).addMoney(i);
    }

    @Override // com.seven.movie.community.mvp.contract.CommunityApplyMovieDetailContract.View
    public void setAskVideoItem(@Nullable List<AskVideoItemp> list) {
        ((CommunityApplyMovieItemView) _$_findCachedViewById(C4333R.C4338id.civ_community_item)).setAskVideoItemData(list);
    }

    @Override // com.seven.movie.community.mvp.contract.CommunityApplyMovieDetailContract.View
    public void addAskVideoItem(@Nullable List<AskVideoItemp> list) {
        ((CommunityApplyMovieItemView) _$_findCachedViewById(C4333R.C4338id.civ_community_item)).addAskVideoItemData(list);
    }

    @Override // com.seven.movie.community.mvp.contract.CommunityApplyMovieDetailContract.View
    public void setLikeNum(int i, boolean z) {
        ((CommunityApplyMovieItemView) _$_findCachedViewById(C4333R.C4338id.civ_community_item)).setLikeNum(i);
        ((CommunityApplyMovieItemView) _$_findCachedViewById(C4333R.C4338id.civ_community_item)).setLike(z);
    }

    @Override // com.seven.movie.community.mvp.contract.CommunityApplyMovieDetailContract.View
    public void onClickTotalBounty() {
        ((CommunityApplyMovieItemView) _$_findCachedViewById(C4333R.C4338id.civ_community_item)).onClickTotalBounty();
    }

    @Override // com.seven.movie.community.mvp.contract.CommunityApplyMovieDetailContract.View
    public void loadSuccess() {
        ((CommunityApplyMovieItemView) _$_findCachedViewById(C4333R.C4338id.civ_community_item)).setStatus(3);
    }

    @Override // com.seven.movie.community.mvp.contract.CommunityApplyMovieDetailContract.View
    public void loadMore() {
        ((CommunityApplyMovieItemView) _$_findCachedViewById(C4333R.C4338id.civ_community_item)).setStatus(0);
    }

    @Override // com.seven.movie.community.mvp.contract.CommunityApplyMovieDetailContract.View
    public void loadFailure() {
        ((CommunityApplyMovieItemView) _$_findCachedViewById(C4333R.C4338id.civ_community_item)).setStatus(1);
    }

    @Override // com.seven.movie.community.mvp.contract.CommunityApplyMovieDetailContract.View
    public void loadIng() {
        ((CommunityApplyMovieItemView) _$_findCachedViewById(C4333R.C4338id.civ_community_item)).setStatus(2);
    }

    @Override // com.seven.movie.community.mvp.contract.CommunityApplyMovieDetailContract.View
    public void addHeadData(@NotNull AskVideoItemp askVideoItemp) {
        Intrinsics.checkNotNullParameter(askVideoItemp, "askVideoItemp");
        ((CommunityApplyMovieItemView) _$_findCachedViewById(C4333R.C4338id.civ_community_item)).addHeadAskVideoItemData(askVideoItemp);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onApplyMovieClick(int i, int i2) {
        ((VideoApplyMovieView) _$_findCachedViewById(C4333R.C4338id.vam_community)).setApplyMovieBtn(this, i, i2);
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.VideoOperationListener
    public void onPlay() {
        CommunityApplyMovieDetailPresenter communityApplyMovieDetailPresenter = (CommunityApplyMovieDetailPresenter) this.mPresenter;
        if (communityApplyMovieDetailPresenter != null) {
            communityApplyMovieDetailPresenter.initPlay();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NotNull Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        int i = newConfig.orientation;
        if (i == 1) {
            setOrientationMode(false);
        } else if (i == 2) {
            setOrientationMode(true);
        }
    }

    private final void setOrientationMode(boolean z) {
        if (z) {
            ArmsUtils.setFullScreen(this);
            ArmsUtils.hideNavKey(this);
            return;
        }
        ArmsUtils.removeFullScreen(this);
        ArmsUtils.showNavKey(this);
        ImmersionBar.with(this).init();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        PlayerManager.getInstance().onRelease();
        View titleView = this.titleView;
        if (titleView != null) {
            Intrinsics.checkNotNullExpressionValue(titleView, "titleView");
            if (titleView.getVisibility() == 8) {
                CommunityApplyMovieDetailPresenter communityApplyMovieDetailPresenter = (CommunityApplyMovieDetailPresenter) this.mPresenter;
                if (communityApplyMovieDetailPresenter != null) {
                    communityApplyMovieDetailPresenter.backPressed();
                    return;
                }
                return;
            }
        }
        super.onBackPressed();
        PlayerPageManager.getInstance().notUseActivity();
    }

    @Override // android.app.Activity
    public void onActivityReenter(int i, @Nullable Intent intent) {
        super.onActivityReenter(i, intent);
        RankDataHelper rankDataHelper = RankDataHelper.INSTANCE;
        Intrinsics.checkNotNull(intent);
        rankDataHelper.putBundle(new Bundle(intent.getExtras()));
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.VideoOperationListener
    public void onFullScreen(@NotNull UpPlayerVideoView videoView) {
        Intrinsics.checkNotNullParameter(videoView, "videoView");
        addVideo2FullScreen(videoView);
    }

    public final void setApplyMovieBtn(boolean z) {
        ((TextView) _$_findCachedViewById(C4333R.C4338id.tv_apply_mv)).setTextColor(ContextCompat.getColor(this, z ? C4333R.C4336color.color_btn_text : C4333R.C4336color.public_white));
        ((TextView) _$_findCachedViewById(C4333R.C4338id.tv_apply_mv)).setBackgroundResource(z ? C4333R.C4337drawable.btn_white_nomal : C4333R.C4337drawable.btn_white_enable_nomal);
        TextView tv_apply_mv = (TextView) _$_findCachedViewById(C4333R.C4338id.tv_apply_mv);
        Intrinsics.checkNotNullExpressionValue(tv_apply_mv, "tv_apply_mv");
        tv_apply_mv.setEnabled(z);
    }

    @Subscriber(tag = EventBusHub.REFRESH_APPLY_MOVIE_COMMENT_DATA)
    public final void refreshApplyMovie(boolean z) {
        ((VideoApplyMovieView) _$_findCachedViewById(C4333R.C4338id.vam_community)).refreshApplyMovieData();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        CommunityApplyMovieDetailPresenter communityApplyMovieDetailPresenter = (CommunityApplyMovieDetailPresenter) this.mPresenter;
        if (communityApplyMovieDetailPresenter != null) {
            communityApplyMovieDetailPresenter.pause();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        CommunityApplyMovieDetailPresenter communityApplyMovieDetailPresenter = (CommunityApplyMovieDetailPresenter) this.mPresenter;
        if (communityApplyMovieDetailPresenter != null) {
            communityApplyMovieDetailPresenter.resume();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        CommunityApplyMovieDetailPresenter communityApplyMovieDetailPresenter = (CommunityApplyMovieDetailPresenter) this.mPresenter;
        if (communityApplyMovieDetailPresenter != null) {
            communityApplyMovieDetailPresenter.destroy();
        }
    }
}
