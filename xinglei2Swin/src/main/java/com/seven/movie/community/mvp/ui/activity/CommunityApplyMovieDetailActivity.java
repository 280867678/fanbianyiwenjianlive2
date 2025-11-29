package com.seven.movie.community.mvp.ui.activity;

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
import com.gyf.immersionbar.ImmersionBar;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonservice.community.bean.rep.ApplyMoviePage;
import com.seven.movie.commonservice.community.bean.rep.AskVideoItemp;
import com.seven.movie.commonservice.player.PlayerManager;
import com.seven.movie.commonservice.search.bean.RankDataHelper;
import com.seven.movie.community.R;
import com.seven.movie.community.di.component.DaggerCommunityApplyMovieDetailComponent;
import com.seven.movie.community.di.module.CommunityApplyMovieDetailModule;
import com.seven.movie.community.mvp.contract.CommunityApplyMovieDetailContract$View;
import com.seven.movie.community.mvp.presenter.CommunityApplyMovieDetailPresenter;
import com.seven.movie.community.mvp.ui.widget.CommunityApplyMovieItemView;
import com.seven.movie.community.mvp.ui.widget.applymoive.VideoApplyMovieView;
import com.seven.movie.player.mvp.ui.playercontroller.page.PlayerPageManager;
import com.seven.movie.player.mvp.ui.widget.player.UpPlayerVideoView;
import com.seven.movie.player.mvp.ui.widget.player.VideoOperationListener;
import com.seven.movie.player.mvp.ui.widget.player.VideoOperationListener$DefaultImpls;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.Subscriber;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u0018\u0010\n\u001a\u00020\u000b2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0016J\u0010\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000eH\u0016J\u0010\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\tH\u0016J\u0010\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0017\u001a\u00020\tH\u0014J\u000e\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0019J\b\u0010\u001a\u001a\u00020\u000bH\u0014J\b\u0010\u001b\u001a\u00020\u000bH\u0014J\b\u0010\u001c\u001a\u00020\u000bH\u0016J\b\u0010\u001d\u001a\u00020\u000bH\u0016J\b\u0010\u001e\u001a\u00020\u000bH\u0016J\b\u0010\u001f\u001a\u00020\u000bH\u0016J\u001a\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\"H\u0016J\u0018\u0010#\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\t2\u0006\u0010%\u001a\u00020\tH\u0002J\b\u0010&\u001a\u00020\u000bH\u0016J\b\u0010'\u001a\u00020\u000bH\u0016J\u0018\u0010(\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020\t2\u0006\u0010*\u001a\u00020+H\u0016J\u0010\u0010,\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020.H\u0016J\b\u0010/\u001a\u00020\u000bH\u0014J\u0010\u00100\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u00101\u001a\u00020\u000bH\u0014J\b\u00102\u001a\u00020\u000bH\u0016J\b\u00103\u001a\u00020\u000bH\u0014J\u0010\u00104\u001a\u00020\u000b2\u0006\u00105\u001a\u00020\u0007H\u0007J\u000e\u00106\u001a\u00020\u000b2\u0006\u00107\u001a\u00020\u0007J\u0018\u00108\u001a\u00020\u000b2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0016J\u0010\u00109\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0019H\u0016J\u0018\u0010:\u001a\u00020\u000b2\u0006\u0010;\u001a\u00020\t2\u0006\u0010<\u001a\u00020\u0007H\u0016J\u0010\u0010=\u001a\u00020\u000b2\u0006\u0010>\u001a\u00020\u0007H\u0002J\u0010\u0010?\u001a\u00020\u000b2\u0006\u0010@\u001a\u00020AH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000¨\u0006B"}, d2 = {"Lcom/seven/movie/community/mvp/ui/activity/CommunityApplyMovieDetailActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/community/mvp/presenter/CommunityApplyMovieDetailPresenter;", "Lcom/seven/movie/community/mvp/contract/CommunityApplyMovieDetailContract$View;", "Lcom/seven/movie/player/mvp/ui/widget/player/VideoOperationListener;", "()V", "hasPlayerMovie", "", "totalCommentCount", "", "addAskVideoItem", "", "data", "", "Lcom/seven/movie/commonservice/community/bean/rep/AskVideoItemp;", "addHeadData", "askVideoItemp", "addMoney", "money", "addVideo2FullScreen", "videoView", "Lcom/seven/movie/player/mvp/ui/widget/player/UpPlayerVideoView;", "backViewToListView", "getLayoutId", "initApplyMovieView", "Lcom/seven/movie/commonservice/community/bean/rep/ApplyMoviePage;", "initTitleBarView", "initWidget", "loadFailure", "loadIng", "loadMore", "loadSuccess", "onActivityReenter", "resultCode", "Landroid/content/Intent;", "onApplyMovieClick", "upId", "objId", "onBackPressed", "onClickTotalBounty", "onClosePlay", "id", "position", "", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onDestroy", "onFullScreen", "onPause", "onPlay", "onResume", "refreshApplyMovie", "refresh", "setApplyMovieBtn", "enable", "setAskVideoItem", "setDetailData", "setLikeNum", "num", "isLike", "setOrientationMode", "ifFull", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
@Route(path = "/community/CommunityApplyMovieDetailActivity")
public final class CommunityApplyMovieDetailActivity extends HLWBaseActivity<CommunityApplyMovieDetailPresenter> implements CommunityApplyMovieDetailContract$View, VideoOperationListener {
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
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

    public void onClosePlay(int i, long j) {
    }

    public void buyComplete(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "videoView");
        VideoOperationListener$DefaultImpls.buyComplete(this, view);
    }

    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerCommunityApplyMovieDetailComponent.builder().appComponent(appComponent).communityApplyMovieDetailModule(new CommunityApplyMovieDetailModule(this)).build().inject(this);
    }

    protected int getLayoutId() {
        return R.layout.activity_community_apply_movie_detail;
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("求片详情");
        this.mTitleBarView.chooseWhiteTheme();
        this.mTitleBarView.isLine(true);
    }

    protected void initWidget() {
        super.initWidget();
        View inflate = LayoutInflater.from(this).inflate(R.layout.widget_apply_movie_detail, null, false);
        VideoApplyMovieView videoApplyMovieView = (VideoApplyMovieView) _$_findCachedViewById(R.id.vam_community);
        Intrinsics.checkNotNullExpressionValue(inflate, "view");
        videoApplyMovieView.addHeaderView(inflate);
        ((CommunityApplyMovieItemView) _$_findCachedViewById(R.id.civ_community_item)).detailOperation();
        setApplyMovieBtn(false);
        ((TextView) _$_findCachedViewById(R.id.tv_apply_mv)).setOnClickListener(new CommunityApplyMovieDetailActivity$initWidget$1(this, 1000));
        ((VideoApplyMovieView) _$_findCachedViewById(R.id.vam_community)).setApplyMovieViewListener(new CommunityApplyMovieDetailActivity$initWidget$2(this));
        ((CommunityApplyMovieItemView) _$_findCachedViewById(R.id.civ_community_item)).setDetailActivity(true);
    }

    public void setDetailData(@NotNull ApplyMoviePage applyMoviePage) {
        Intrinsics.checkNotNullParameter(applyMoviePage, "data");
        this.hasPlayerMovie = TextUtils.isEmpty(applyMoviePage.getM3u8Format()) ^ true;
        setApplyMovieBtn(applyMoviePage.isFinish() ^ true);
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_detail_comment);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_detail_comment");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("所有推片（");
        List communityData = applyMoviePage.getCommunityData();
        stringBuilder.append((communityData != null ? (Integer) communityData.get(1) : null).intValue());
        stringBuilder.append('）');
        textView.setText(stringBuilder.toString());
        if (!TextUtils.isEmpty(applyMoviePage.getM3u8Format())) {
            CommunityApplyMovieItemView communityApplyMovieItemView = (CommunityApplyMovieItemView) _$_findCachedViewById(R.id.civ_community_item);
            if (communityApplyMovieItemView != null) {
                communityApplyMovieItemView.setVideoViewInitCallback(new CommunityApplyMovieDetailActivity$setDetailData$1(this));
            }
        }
        initApplyMovieView(applyMoviePage);
        ((CommunityApplyMovieItemView) _$_findCachedViewById(R.id.civ_community_item)).setItemClickListener(new CommunityApplyMovieDetailActivity$setDetailData$2(this, applyMoviePage));
        ((CommunityApplyMovieItemView) _$_findCachedViewById(R.id.civ_community_item)).setApplyMovieListener(new CommunityApplyMovieDetailActivity$setDetailData$3(this, applyMoviePage));
        ((CommunityApplyMovieItemView) _$_findCachedViewById(R.id.civ_community_item)).setMoneyListener(new CommunityApplyMovieDetailActivity$setDetailData$4(this));
        ((CommunityApplyMovieItemView) _$_findCachedViewById(R.id.civ_community_item)).setData(applyMoviePage);
    }

    public final void initApplyMovieView(@NotNull ApplyMoviePage applyMoviePage) {
        boolean z;
        VideoApplyMovieView videoApplyMovieView;
        Intrinsics.checkNotNullParameter(applyMoviePage, "data");
        ((VideoApplyMovieView) _$_findCachedViewById(R.id.vam_community)).fullScrollTop();
        VideoApplyMovieView videoApplyMovieView2 = (VideoApplyMovieView) _$_findCachedViewById(R.id.vam_community);
        Bundle bundle = new Bundle();
        bundle.putInt("args_video_id", applyMoviePage.getId());
        Unit unit = Unit.INSTANCE;
        videoApplyMovieView2.initData(bundle);
        Long endTime = applyMoviePage.getEndTime();
        int longValue = (int) ((endTime != null ? endTime.longValue() : 0) - System.currentTimeMillis());
        Integer askStatus = applyMoviePage.getAskStatus();
        int i = 0;
        if (askStatus != null) {
            if (askStatus.intValue() == 3 && longValue <= 0) {
                z = true;
                videoApplyMovieView = (VideoApplyMovieView) _$_findCachedViewById(R.id.vam_community);
                applyMoviePage = applyMoviePage.getReplyId();
                if (applyMoviePage != null) {
                    i = applyMoviePage.intValue();
                }
                videoApplyMovieView.setBestId(i, z);
            }
        }
        z = false;
        videoApplyMovieView = (VideoApplyMovieView) _$_findCachedViewById(R.id.vam_community);
        applyMoviePage = applyMoviePage.getReplyId();
        if (applyMoviePage != null) {
            i = applyMoviePage.intValue();
        }
        videoApplyMovieView.setBestId(i, z);
    }

    private final void addVideo2FullScreen(UpPlayerVideoView upPlayerVideoView) {
        View view = this.titleView;
        Intrinsics.checkNotNullExpressionValue(view, "titleView");
        view.setVisibility(8);
        FrameLayout frameLayout = (FrameLayout) _$_findCachedViewById(R.id.fl_apply_mv);
        Intrinsics.checkNotNullExpressionValue(frameLayout, "fl_apply_mv");
        frameLayout.setVisibility(8);
        ViewParent parent = upPlayerVideoView.getParent();
        if (parent != null) {
            ((ViewGroup) parent).removeView(upPlayerVideoView);
            RelativeLayout relativeLayout = (RelativeLayout) _$_findCachedViewById(R.id.rl_community_player_container);
            Intrinsics.checkNotNullExpressionValue(relativeLayout, "rl_community_player_container");
            relativeLayout.setVisibility(0);
            ((RelativeLayout) _$_findCachedViewById(R.id.rl_community_player_container)).addView(upPlayerVideoView);
            setRequestedOrientation(0);
            upPlayerVideoView.onFullScreen();
            upPlayerVideoView.setIfCurrentIsFullscreen(true);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
    }

    public void backViewToListView(@NotNull UpPlayerVideoView upPlayerVideoView) {
        Intrinsics.checkNotNullParameter(upPlayerVideoView, "videoView");
        View view = this.titleView;
        if (view != null) {
            Intrinsics.checkNotNullExpressionValue(view, "titleView");
            view.setVisibility(0);
        }
        FrameLayout frameLayout = (FrameLayout) _$_findCachedViewById(R.id.fl_apply_mv);
        Intrinsics.checkNotNullExpressionValue(frameLayout, "fl_apply_mv");
        frameLayout.setVisibility(0);
        ViewParent parent = upPlayerVideoView.getParent();
        if (parent != null) {
            ((ViewGroup) parent).removeView(upPlayerVideoView);
            RelativeLayout relativeLayout = (RelativeLayout) _$_findCachedViewById(R.id.rl_community_player_container);
            Intrinsics.checkNotNullExpressionValue(relativeLayout, "rl_community_player_container");
            relativeLayout.setVisibility(8);
            setRequestedOrientation(1);
            upPlayerVideoView.quiteFullScreen();
            upPlayerVideoView.setIfCurrentIsFullscreen(false);
            upPlayerVideoView.finishScreen();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
    }

    public void addMoney(int i) {
        ((CommunityApplyMovieItemView) _$_findCachedViewById(R.id.civ_community_item)).addMoney(i);
    }

    public void setAskVideoItem(@Nullable List<AskVideoItemp> list) {
        ((CommunityApplyMovieItemView) _$_findCachedViewById(R.id.civ_community_item)).setAskVideoItemData(list);
    }

    public void addAskVideoItem(@Nullable List<AskVideoItemp> list) {
        ((CommunityApplyMovieItemView) _$_findCachedViewById(R.id.civ_community_item)).addAskVideoItemData(list);
    }

    public void setLikeNum(int i, boolean z) {
        ((CommunityApplyMovieItemView) _$_findCachedViewById(R.id.civ_community_item)).setLikeNum(i);
        ((CommunityApplyMovieItemView) _$_findCachedViewById(R.id.civ_community_item)).setLike(z);
    }

    public void onClickTotalBounty() {
        ((CommunityApplyMovieItemView) _$_findCachedViewById(R.id.civ_community_item)).onClickTotalBounty();
    }

    public void loadSuccess() {
        ((CommunityApplyMovieItemView) _$_findCachedViewById(R.id.civ_community_item)).setStatus(3);
    }

    public void loadMore() {
        ((CommunityApplyMovieItemView) _$_findCachedViewById(R.id.civ_community_item)).setStatus(0);
    }

    public void loadFailure() {
        ((CommunityApplyMovieItemView) _$_findCachedViewById(R.id.civ_community_item)).setStatus(1);
    }

    public void loadIng() {
        ((CommunityApplyMovieItemView) _$_findCachedViewById(R.id.civ_community_item)).setStatus(2);
    }

    public void addHeadData(@NotNull AskVideoItemp askVideoItemp) {
        Intrinsics.checkNotNullParameter(askVideoItemp, "askVideoItemp");
        ((CommunityApplyMovieItemView) _$_findCachedViewById(R.id.civ_community_item)).addHeadAskVideoItemData(askVideoItemp);
    }

    private final void onApplyMovieClick(int i, int i2) {
        ((VideoApplyMovieView) _$_findCachedViewById(R.id.vam_community)).setApplyMovieBtn(this, i, i2);
    }

    public void onPlay() {
        CommunityApplyMovieDetailPresenter communityApplyMovieDetailPresenter = (CommunityApplyMovieDetailPresenter) this.mPresenter;
        if (communityApplyMovieDetailPresenter != null) {
            communityApplyMovieDetailPresenter.initPlay();
        }
    }

    public void onConfigurationChanged(@NotNull Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        configuration = configuration.orientation;
        if (configuration == 1) {
            setOrientationMode(null);
        } else if (configuration == 2) {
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

    public void onBackPressed() {
        PlayerManager.getInstance().onRelease();
        View view = this.titleView;
        if (view != null) {
            Intrinsics.checkNotNullExpressionValue(view, "titleView");
            if (view.getVisibility() == 8) {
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

    public void onActivityReenter(int i, @Nullable Intent intent) {
        super.onActivityReenter(i, intent);
        i = RankDataHelper.INSTANCE;
        Intrinsics.checkNotNull(intent);
        i.putBundle(new Bundle(intent.getExtras()));
    }

    public void onFullScreen(@NotNull UpPlayerVideoView upPlayerVideoView) {
        Intrinsics.checkNotNullParameter(upPlayerVideoView, "videoView");
        addVideo2FullScreen(upPlayerVideoView);
    }

    public final void setApplyMovieBtn(boolean z) {
        ((TextView) _$_findCachedViewById(R.id.tv_apply_mv)).setTextColor(ContextCompat.getColor(this, z ? R.color.color_btn_text : R.color.public_white));
        ((TextView) _$_findCachedViewById(R.id.tv_apply_mv)).setBackgroundResource(z ? R.drawable.btn_white_nomal : R.drawable.btn_white_enable_nomal);
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_apply_mv);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_apply_mv");
        textView.setEnabled(z);
    }

    @Subscriber(tag = "refresh_apply_movie_comment_data")
    public final void refreshApplyMovie(boolean z) {
        ((VideoApplyMovieView) _$_findCachedViewById(R.id.vam_community)).refreshApplyMovieData();
    }

    protected void onPause() {
        super.onPause();
        CommunityApplyMovieDetailPresenter communityApplyMovieDetailPresenter = (CommunityApplyMovieDetailPresenter) this.mPresenter;
        if (communityApplyMovieDetailPresenter != null) {
            communityApplyMovieDetailPresenter.pause();
        }
    }

    protected void onResume() {
        super.onResume();
        CommunityApplyMovieDetailPresenter communityApplyMovieDetailPresenter = (CommunityApplyMovieDetailPresenter) this.mPresenter;
        if (communityApplyMovieDetailPresenter != null) {
            communityApplyMovieDetailPresenter.resume();
        }
    }

    protected void onDestroy() {
        super.onDestroy();
        CommunityApplyMovieDetailPresenter communityApplyMovieDetailPresenter = (CommunityApplyMovieDetailPresenter) this.mPresenter;
        if (communityApplyMovieDetailPresenter != null) {
            communityApplyMovieDetailPresenter.destroy();
        }
    }
}
