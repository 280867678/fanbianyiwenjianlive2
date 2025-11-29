package com.seven.movie.community.mvp.ui.activity;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.widget.TextViewCompat;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.util.StringUtils;
import com.facebook.common.util.UriUtil;
import com.gyf.immersionbar.ImmersionBar;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.comment.view.VideoCommentView;
import com.seven.movie.comment.view.presenter.VideoCommentViewPresenter;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonservice.cache.entity.ISessionUser;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.community.bean.rep.PageResponse;
import com.seven.movie.commonservice.player.PlayerManager;
import com.seven.movie.commonservice.search.bean.RankDataHelper;
import com.seven.movie.community.R;
import com.seven.movie.community.di.component.DaggerCommunityDetailComponent;
import com.seven.movie.community.di.module.CommunityDetailModule;
import com.seven.movie.community.mvp.contract.CommunityDetailContract$View;
import com.seven.movie.community.mvp.model.entity.rep.PostsMenuRep;
import com.seven.movie.community.mvp.presenter.CommunityDetailPresenter;
import com.seven.movie.community.mvp.presenter.StoryMenuPresenter;
import com.seven.movie.community.mvp.ui.widget.CommunityItemView;
import com.seven.movie.community.mvp.ui.widget.listener.BookMenuClickListener;
import com.seven.movie.player.mvp.ui.playercontroller.page.PlayerPageManager;
import com.seven.movie.player.mvp.ui.widget.player.UpPlayerVideoView;
import com.seven.movie.player.mvp.ui.widget.player.VideoOperationListener;
import com.seven.movie.player.mvp.ui.widget.player.VideoOperationListener$DefaultImpls;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import me.jessyan.autosize.internal.CancelAdapt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006B\u0005¢\u0006\u0002\u0010\u0007J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\tH\u0014J\u000e\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000bJ\b\u0010\u0017\u001a\u00020\u000eH\u0014J\b\u0010\u0018\u001a\u00020\u000eH\u0014J\u001a\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u000eH\u0016J\u0010\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0018\u0010\u001f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\t2\u0006\u0010!\u001a\u00020\"H\u0016J\u0010\u0010#\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020%H\u0016J\b\u0010&\u001a\u00020\u000eH\u0014J\u0010\u0010'\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010(\u001a\u00020\u000eH\u0014J\u0010\u0010)\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020+H\u0016J\u0010\u0010,\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020+H\u0016J\b\u0010-\u001a\u00020\u000eH\u0014J\b\u0010.\u001a\u00020\u000eH\u0016J\b\u0010/\u001a\u00020\u000eH\u0014J\u0010\u00100\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020+H\u0016J\u0010\u00101\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u00102\u001a\u00020\u000e2\u0006\u00103\u001a\u00020\u0014H\u0016J\u0010\u00104\u001a\u00020\u000e2\u0006\u00105\u001a\u000206H\u0002J\u0010\u00107\u001a\u00020\u000e2\u0006\u00108\u001a\u000209H\u0016R\u000e\u0010\b\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/seven/movie/community/mvp/ui/activity/CommunityDetailActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/community/mvp/presenter/CommunityDetailPresenter;", "Lcom/seven/movie/community/mvp/contract/CommunityDetailContract$View;", "Lme/jessyan/autosize/internal/CancelAdapt;", "Lcom/seven/movie/community/mvp/ui/widget/listener/BookMenuClickListener;", "Lcom/seven/movie/player/mvp/ui/widget/player/VideoOperationListener;", "()V", "addCommentType", "", "pageResponse", "Lcom/seven/movie/commonservice/community/bean/rep/PageResponse;", "totalCommentCount", "addVideo2FullScreen", "", "videoView", "Lcom/seven/movie/player/mvp/ui/widget/player/UpPlayerVideoView;", "backViewToListView", "clickSendComment", "content", "", "getLayoutId", "initPostView", "initTitleBarView", "initWidget", "onActivityReenter", "resultCode", "data", "Landroid/content/Intent;", "onBackPressed", "onCancel", "onClosePlay", "id", "position", "", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onDestroy", "onFullScreen", "onLeftTitleClick", "onMenuClick", "postsMenuRep", "Lcom/seven/movie/community/mvp/model/entity/rep/PostsMenuRep;", "onNextClick", "onPause", "onPlay", "onResume", "setBookMenu", "setDetailData", "setInputHint", "hintText", "setOrientationMode", "ifFull", "", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
@Route(path = "/community/CommunityDetailActivity")
public final class CommunityDetailActivity extends HLWBaseActivity<CommunityDetailPresenter> implements CommunityDetailContract$View, CancelAdapt, BookMenuClickListener, VideoOperationListener {
    private HashMap _$_findViewCache;
    private int addCommentType = 1;
    private PageResponse pageResponse;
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
        DaggerCommunityDetailComponent.builder().appComponent(appComponent).communityDetailModule(new CommunityDetailModule(this)).build().inject(this);
    }

    protected int getLayoutId() {
        return R.layout.activity_community_detail;
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("帖子详情");
        this.mTitleBarView.chooseWhiteTheme();
        this.mTitleBarView.isLine(true);
    }

    protected void initWidget() {
        super.initWidget();
        View inflate = LayoutInflater.from(this).inflate(R.layout.widget_community_detail, null, false);
        VideoCommentView videoCommentView = (VideoCommentView) _$_findCachedViewById(R.id.vcv_community_comment);
        Intrinsics.checkNotNullExpressionValue(inflate, "view");
        videoCommentView.addHeaderView(inflate);
        CommunityItemView communityItemView = (CommunityItemView) _$_findCachedViewById(R.id.civ_community_item);
        if (communityItemView != null) {
            communityItemView.detailOperation();
        }
    }

    public void setDetailData(@NotNull PageResponse pageResponse) {
        CommunityItemView communityItemView;
        Intrinsics.checkNotNullParameter(pageResponse, "pageResponse");
        this.pageResponse = pageResponse;
        if (pageResponse.getPostsType() == 1) {
            CommunityDetailPresenter communityDetailPresenter = (CommunityDetailPresenter) this.mPresenter;
            if (communityDetailPresenter != null) {
                communityDetailPresenter.queryBookMenu();
            }
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_detail_comment);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_detail_comment");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("所有评论（");
        stringBuilder.append(((Number) pageResponse.getCommunityData().get(1)).intValue());
        stringBuilder.append('）');
        textView.setText(stringBuilder.toString());
        if (pageResponse.getPostsMsgType() == 2 || pageResponse.getPostsMsgType() == 3 || pageResponse.getPostsMsgType() == 4) {
            communityItemView = (CommunityItemView) _$_findCachedViewById(R.id.civ_community_item);
            if (communityItemView != null) {
                communityItemView.setVideoViewInitCallback(new CommunityDetailActivity$setDetailData$1(this));
            }
        }
        initPostView(pageResponse);
        communityItemView = (CommunityItemView) _$_findCachedViewById(R.id.civ_community_item);
        if (communityItemView != null) {
            communityItemView.setItemClickListener(new CommunityDetailActivity$setDetailData$$inlined$let$lambda$1(communityItemView, this, pageResponse));
        }
        CommunityItemView communityItemView2 = (CommunityItemView) _$_findCachedViewById(R.id.civ_community_item);
        if (communityItemView2 != null) {
            CommunityItemView.bindData$default(communityItemView2, pageResponse, false, false, false, 0, 30, null);
        }
        ((TextView) _$_findCachedViewById(R.id.tv_comment_reply_input)).setOnClickListener(new CommunityDetailActivity$setDetailData$3(this));
        ((TextView) _$_findCachedViewById(R.id.tv_comment_reply_send)).setOnClickListener(new CommunityDetailActivity$setDetailData$4(this));
    }

    public final void initPostView(@NotNull PageResponse pageResponse) {
        Intrinsics.checkNotNullParameter(pageResponse, "pageResponse");
        ((VideoCommentView) _$_findCachedViewById(R.id.vcv_community_comment)).fullScrollTop();
        VideoCommentView videoCommentView = (VideoCommentView) _$_findCachedViewById(R.id.vcv_community_comment);
        Bundle bundle = new Bundle();
        bundle.putInt("args_video_id", pageResponse.getId());
        bundle.putInt("args_video_type", 3);
        bundle.putInt("args_video_comment_id", 0);
        bundle.putInt(VideoCommentViewPresenter.ARGS_VIDEO_COMMUNITY_USER_ID, pageResponse.getUpId());
        bundle.putBoolean(VideoCommentViewPresenter.ARGS_VIDEO_IS_AUTHOR, pageResponse.isAuthor());
        pageResponse = Unit.INSTANCE;
        videoCommentView.initData(bundle);
        ((VideoCommentView) _$_findCachedViewById(R.id.vcv_community_comment)).setCommentViewListener(new CommunityDetailActivity$initPostView$2(this));
        ((TextView) _$_findCachedViewById(R.id.tv_comment_reply_input)).setOnClickListener(new CommunityDetailActivity$initPostView$3(this));
        ((TextView) _$_findCachedViewById(R.id.tv_comment_reply_send)).setOnClickListener(new CommunityDetailActivity$initPostView$4(this));
    }

    public void setBookMenu(@NotNull PostsMenuRep postsMenuRep) {
        Intrinsics.checkNotNullParameter(postsMenuRep, "postsMenuRep");
        CommunityItemView communityItemView = (CommunityItemView) _$_findCachedViewById(R.id.civ_community_item);
        if (communityItemView != null) {
            communityItemView.setBookMenu(postsMenuRep, this);
        }
    }

    public void onNextClick(@NotNull PostsMenuRep postsMenuRep) {
        Intrinsics.checkNotNullParameter(postsMenuRep, "postsMenuRep");
        ISessionUser iSessionUser = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(iSessionUser, "MMKVSessionManager.getDefault()");
        SessionUser sessionUser = iSessionUser.getSessionUser();
        if (sessionUser != null ? sessionUser.getAuth(SessionUser.AUTH_FICTION) : false) {
            CommunityDetailPresenter communityDetailPresenter = (CommunityDetailPresenter) this.mPresenter;
            if (communityDetailPresenter != null) {
                communityDetailPresenter.queryNext(postsMenuRep);
                return;
            }
            return;
        }
        CommunityDetailPresenter communityDetailPresenter2 = (CommunityDetailPresenter) this.mPresenter;
        if (communityDetailPresenter2 != null) {
            communityDetailPresenter2.showPopupWindow("成为【超级VIP】即可使用本功能");
        }
    }

    public void onMenuClick(@NotNull PostsMenuRep postsMenuRep) {
        Intrinsics.checkNotNullParameter(postsMenuRep, "postsMenuRep");
        ISessionUser iSessionUser = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(iSessionUser, "MMKVSessionManager.getDefault()");
        SessionUser sessionUser = iSessionUser.getSessionUser();
        if (sessionUser != null ? sessionUser.getAuth(SessionUser.AUTH_FICTION) : false) {
            Intent intent = new Intent(this, StoryMenuActivity.class);
            intent.putExtra(StoryMenuPresenter.DATA, postsMenuRep);
            postsMenuRep = Unit.INSTANCE;
            startActivity(intent);
            return;
        }
        CommunityDetailPresenter communityDetailPresenter = (CommunityDetailPresenter) this.mPresenter;
        if (communityDetailPresenter != null) {
            communityDetailPresenter.showPopupWindow("成为【超级VIP】即可使用本功能");
        }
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

    private final void addVideo2FullScreen(UpPlayerVideoView upPlayerVideoView) {
        View view = this.titleView;
        Intrinsics.checkNotNullExpressionValue(view, "titleView");
        view.setVisibility(8);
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

    public void onPlay() {
        CommunityDetailPresenter communityDetailPresenter = (CommunityDetailPresenter) this.mPresenter;
        if (communityDetailPresenter != null) {
            communityDetailPresenter.initPlay();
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
                CommunityDetailPresenter communityDetailPresenter = (CommunityDetailPresenter) this.mPresenter;
                if (communityDetailPresenter != null) {
                    communityDetailPresenter.backPressed();
                    return;
                }
                return;
            }
        }
        super.onBackPressed();
        PlayerPageManager.getInstance().notUseActivity();
    }

    protected void onPause() {
        super.onPause();
        CommunityDetailPresenter communityDetailPresenter = (CommunityDetailPresenter) this.mPresenter;
        if (communityDetailPresenter != null) {
            communityDetailPresenter.pause();
        }
    }

    protected void onResume() {
        super.onResume();
        PageResponse pageResponse = this.pageResponse;
        if (pageResponse == null || pageResponse == null || pageResponse.getPostsMsgType() != 4) {
            CommunityDetailPresenter communityDetailPresenter = (CommunityDetailPresenter) this.mPresenter;
            if (communityDetailPresenter != null) {
                communityDetailPresenter.resume();
            }
        }
    }

    protected void onDestroy() {
        super.onDestroy();
    }

    protected void onLeftTitleClick() {
        super.onLeftTitleClick();
        PlayerManager.getInstance().onRelease();
    }

    public void clickSendComment(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, UriUtil.LOCAL_CONTENT_SCHEME);
        ((VideoCommentView) _$_findCachedViewById(R.id.vcv_community_comment)).addComment(str, this.addCommentType);
    }

    public void setInputHint(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "hintText");
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_comment_reply_input);
        String str2 = "tv_comment_reply_input";
        Intrinsics.checkNotNullExpressionValue(textView, str2);
        textView.setText("");
        textView = (TextView) _$_findCachedViewById(R.id.tv_comment_reply_input);
        Intrinsics.checkNotNullExpressionValue(textView, str2);
        textView.setHint(str);
    }

    public void onCancel(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, UriUtil.LOCAL_CONTENT_SCHEME);
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_comment_reply_input);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_comment_reply_input");
        textView.setText(str);
        textView = (TextView) _$_findCachedViewById(R.id.tv_comment_reply_send);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_comment_reply_send");
        textView.setSelected(StringUtils.isNotEmpty(str));
        TextViewCompat.setTextAppearance((TextView) _$_findCachedViewById(R.id.tv_comment_reply_send), StringUtils.isNotEmpty(str) != null ? R.style.text_btn_12_regular : R.style.text_main_12_regular);
    }
}
