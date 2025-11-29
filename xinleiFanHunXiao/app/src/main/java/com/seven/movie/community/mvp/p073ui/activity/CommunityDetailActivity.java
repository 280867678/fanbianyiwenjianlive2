package com.seven.movie.community.mvp.p073ui.activity;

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
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.StringUtils;
import com.facebook.common.util.UriUtil;
import com.gyf.immersionbar.ImmersionBar;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.comment.view.VideoCommentView;
import com.seven.movie.comment.view.presenter.VideoCommentViewPresenter;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.community.bean.rep.PageResponse;
import com.seven.movie.commonservice.community.bean.rep.UserInfo;
import com.seven.movie.commonservice.player.PlayerManager;
import com.seven.movie.commonservice.search.bean.RankDataHelper;
import com.seven.movie.community.C4333R;
import com.seven.movie.community.mvp.contract.CommunityDetailContract;
import com.seven.movie.community.mvp.model.entity.rep.PostsMenuRep;
import com.seven.movie.community.mvp.p073ui.adapter.content.MovieAdapterProvider;
import com.seven.movie.community.mvp.p073ui.widget.CommunityItemView;
import com.seven.movie.community.mvp.p073ui.widget.CommunityMovieItemView;
import com.seven.movie.community.mvp.p073ui.widget.listener.BookMenuClickListener;
import com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemClickListener;
import com.seven.movie.community.mvp.presenter.CommunityDetailPresenter;
import com.seven.movie.community.mvp.presenter.StoryMenuPresenter;
import com.seven.movie.community.p072di.component.DaggerCommunityDetailComponent;
import com.seven.movie.community.p072di.module.CommunityDetailModule;
import com.seven.movie.player.mvp.p099ui.playercontroller.page.PlayerPageManager;
import com.seven.movie.player.mvp.p099ui.widget.player.UpPlayerVideoView;
import com.seven.movie.player.mvp.p099ui.widget.player.VideoOperationListener;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import me.jessyan.autosize.internal.CancelAdapt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = RouterHub.CommunityComponent.COMMUNITY_DETAIL_ACTIVITY)
@Metadata(m233bv = {1, 0, 3}, m232d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006B\u0005¢\u0006\u0002\u0010\u0007J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\tH\u0014J\u000e\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000bJ\b\u0010\u0017\u001a\u00020\u000eH\u0014J\b\u0010\u0018\u001a\u00020\u000eH\u0014J\u001a\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u000eH\u0016J\u0010\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0018\u0010\u001f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\t2\u0006\u0010!\u001a\u00020\"H\u0016J\u0010\u0010#\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020%H\u0016J\b\u0010&\u001a\u00020\u000eH\u0014J\u0010\u0010'\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010(\u001a\u00020\u000eH\u0014J\u0010\u0010)\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020+H\u0016J\u0010\u0010,\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020+H\u0016J\b\u0010-\u001a\u00020\u000eH\u0014J\b\u0010.\u001a\u00020\u000eH\u0016J\b\u0010/\u001a\u00020\u000eH\u0014J\u0010\u00100\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020+H\u0016J\u0010\u00101\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u00102\u001a\u00020\u000e2\u0006\u00103\u001a\u00020\u0014H\u0016J\u0010\u00104\u001a\u00020\u000e2\u0006\u00105\u001a\u000206H\u0002J\u0010\u00107\u001a\u00020\u000e2\u0006\u00108\u001a\u000209H\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006:"}, m231d2 = {"Lcom/seven/movie/community/mvp/ui/activity/CommunityDetailActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/community/mvp/presenter/CommunityDetailPresenter;", "Lcom/seven/movie/community/mvp/contract/CommunityDetailContract$View;", "Lme/jessyan/autosize/internal/CancelAdapt;", "Lcom/seven/movie/community/mvp/ui/widget/listener/BookMenuClickListener;", "Lcom/seven/movie/player/mvp/ui/widget/player/VideoOperationListener;", "()V", "addCommentType", "", "pageResponse", "Lcom/seven/movie/commonservice/community/bean/rep/PageResponse;", "totalCommentCount", "addVideo2FullScreen", "", "videoView", "Lcom/seven/movie/player/mvp/ui/widget/player/UpPlayerVideoView;", "backViewToListView", "clickSendComment", UriUtil.LOCAL_CONTENT_SCHEME, "", "getLayoutId", "initPostView", "initTitleBarView", "initWidget", "onActivityReenter", "resultCode", "data", "Landroid/content/Intent;", "onBackPressed", "onCancel", "onClosePlay", "id", "position", "", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onDestroy", "onFullScreen", "onLeftTitleClick", "onMenuClick", "postsMenuRep", "Lcom/seven/movie/community/mvp/model/entity/rep/PostsMenuRep;", "onNextClick", "onPause", "onPlay", "onResume", "setBookMenu", "setDetailData", "setInputHint", "hintText", "setOrientationMode", "ifFull", "", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "module_community_hlwRelease"}, m230k = 1, m229mv = {1, 4, 0})
/* renamed from: com.seven.movie.community.mvp.ui.activity.CommunityDetailActivity */
/* loaded from: classes11.dex */
public final class CommunityDetailActivity extends HLWBaseActivity<CommunityDetailPresenter> implements CommunityDetailContract.View, CancelAdapt, BookMenuClickListener, VideoOperationListener {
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
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.VideoOperationListener
    public void onClosePlay(int i, long j) {
    }

    public static final /* synthetic */ CommunityDetailPresenter access$getMPresenter$p(CommunityDetailActivity communityDetailActivity) {
        return (CommunityDetailPresenter) communityDetailActivity.mPresenter;
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.VideoOperationListener
    public void buyComplete(@NotNull View videoView) {
        Intrinsics.checkNotNullParameter(videoView, "videoView");
        VideoOperationListener.DefaultImpls.buyComplete(this, videoView);
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerCommunityDetailComponent.builder().appComponent(appComponent).communityDetailModule(new CommunityDetailModule(this)).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C4333R.C4340layout.activity_community_detail;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("帖子详情");
        this.mTitleBarView.chooseWhiteTheme();
        this.mTitleBarView.isLine(true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        View view = LayoutInflater.from(this).inflate(C4333R.C4340layout.widget_community_detail, (ViewGroup) null, false);
        Intrinsics.checkNotNullExpressionValue(view, "view");
        ((VideoCommentView) _$_findCachedViewById(C4333R.C4338id.vcv_community_comment)).addHeaderView(view);
        CommunityItemView communityItemView = (CommunityItemView) _$_findCachedViewById(C4333R.C4338id.civ_community_item);
        if (communityItemView != null) {
            communityItemView.detailOperation();
        }
    }

    @Override // com.seven.movie.community.mvp.contract.CommunityDetailContract.View
    public void setDetailData(@NotNull final PageResponse pageResponse) {
        CommunityItemView communityItemView;
        CommunityDetailPresenter communityDetailPresenter;
        Intrinsics.checkNotNullParameter(pageResponse, "pageResponse");
        this.pageResponse = pageResponse;
        if (pageResponse.getPostsType() == 1 && (communityDetailPresenter = (CommunityDetailPresenter) this.mPresenter) != null) {
            communityDetailPresenter.queryBookMenu();
        }
        TextView tv_detail_comment = (TextView) _$_findCachedViewById(C4333R.C4338id.tv_detail_comment);
        Intrinsics.checkNotNullExpressionValue(tv_detail_comment, "tv_detail_comment");
        tv_detail_comment.setText("所有评论（" + pageResponse.getCommunityData().get(1).intValue() + (char) 65289);
        if ((pageResponse.getPostsMsgType() == 2 || pageResponse.getPostsMsgType() == 3 || pageResponse.getPostsMsgType() == 4) && (communityItemView = (CommunityItemView) _$_findCachedViewById(C4333R.C4338id.civ_community_item)) != null) {
            communityItemView.setVideoViewInitCallback(new MovieAdapterProvider.VideoInitCallBack() { // from class: com.seven.movie.community.mvp.ui.activity.CommunityDetailActivity$setDetailData$1
                @Override // com.seven.movie.community.mvp.p073ui.adapter.content.MovieAdapterProvider.VideoInitCallBack
                public void onVideoInitSuccess(@NotNull CommunityMovieItemView movieView) {
                    Intrinsics.checkNotNullParameter(movieView, "movieView");
                    movieView.getVideoView().setNormal(true);
                    CommunityDetailPresenter access$getMPresenter$p = CommunityDetailActivity.access$getMPresenter$p(CommunityDetailActivity.this);
                    if (access$getMPresenter$p != null) {
                        access$getMPresenter$p.initPlayer(movieView);
                    }
                    CommunityDetailPresenter access$getMPresenter$p2 = CommunityDetailActivity.access$getMPresenter$p(CommunityDetailActivity.this);
                    if (access$getMPresenter$p2 != null) {
                        access$getMPresenter$p2.setOperaListener(CommunityDetailActivity.this);
                    }
                }
            });
        }
        initPostView(pageResponse);
        final CommunityItemView communityItemView2 = (CommunityItemView) _$_findCachedViewById(C4333R.C4338id.civ_community_item);
        if (communityItemView2 != null) {
            communityItemView2.setItemClickListener(new CommunityItemClickListener() { // from class: com.seven.movie.community.mvp.ui.activity.CommunityDetailActivity$setDetailData$$inlined$let$lambda$1
                @Override // com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemClickListener
                public void onAllMovie() {
                }

                @Override // com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemClickListener
                public void onDetailClick() {
                }

                @Override // com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemClickListener
                public void onFellowClick() {
                    CommunityDetailPresenter access$getMPresenter$p = CommunityDetailActivity.access$getMPresenter$p(this);
                    if (access$getMPresenter$p != null) {
                        UserInfo userVo = pageResponse.getUserVo();
                        access$getMPresenter$p.doFellow(userVo != null ? userVo.checkFellow() : false, pageResponse, CommunityItemView.this);
                    }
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
                    CommunityDetailPresenter access$getMPresenter$p = CommunityDetailActivity.access$getMPresenter$p(this);
                    if (access$getMPresenter$p != null) {
                        access$getMPresenter$p.doLike(pageResponse, CommunityItemView.this);
                    }
                }

                @Override // com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemClickListener
                public void onCommentClick() {
                    this.addCommentType = 1;
                    CommunityDetailPresenter access$getMPresenter$p = CommunityDetailActivity.access$getMPresenter$p(this);
                    if (access$getMPresenter$p != null) {
                        String string = this.getString(C4333R.string.comment_guide_tip);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.comment_guide_tip)");
                        TextView tv_comment_reply_input = (TextView) this._$_findCachedViewById(C4333R.C4338id.tv_comment_reply_input);
                        Intrinsics.checkNotNullExpressionValue(tv_comment_reply_input, "tv_comment_reply_input");
                        access$getMPresenter$p.dialogInputView(string, tv_comment_reply_input.getText().toString());
                    }
                }

                @Override // com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemClickListener
                public void onShareClick() {
                    CommunityDetailPresenter access$getMPresenter$p = CommunityDetailActivity.access$getMPresenter$p(this);
                    if (access$getMPresenter$p != null) {
                        access$getMPresenter$p.doShare(pageResponse, CommunityItemView.this);
                    }
                }

                @Override // com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemClickListener
                public void onMoneyClick() {
                    Integer upUid;
                    UserInfo userVo = pageResponse.getUserVo();
                    if (userVo != null && (upUid = userVo.getUpUid()) != null) {
                        int intValue = upUid.intValue();
                        CommunityDetailPresenter access$getMPresenter$p = CommunityDetailActivity.access$getMPresenter$p(this);
                        if (access$getMPresenter$p != null) {
                            access$getMPresenter$p.showRewardView(pageResponse.getId(), intValue, CommunityItemView.this);
                        }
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
        }
        CommunityItemView communityItemView3 = (CommunityItemView) _$_findCachedViewById(C4333R.C4338id.civ_community_item);
        if (communityItemView3 != null) {
            CommunityItemView.bindData$default(communityItemView3, pageResponse, false, false, false, 0, 30, null);
        }
        ((TextView) _$_findCachedViewById(C4333R.C4338id.tv_comment_reply_input)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.community.mvp.ui.activity.CommunityDetailActivity$setDetailData$3
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@NotNull View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                CommunityDetailActivity.this.addCommentType = 1;
                CommunityDetailPresenter access$getMPresenter$p = CommunityDetailActivity.access$getMPresenter$p(CommunityDetailActivity.this);
                if (access$getMPresenter$p != null) {
                    TextView tv_comment_reply_input = (TextView) CommunityDetailActivity.this._$_findCachedViewById(C4333R.C4338id.tv_comment_reply_input);
                    Intrinsics.checkNotNullExpressionValue(tv_comment_reply_input, "tv_comment_reply_input");
                    access$getMPresenter$p.dialogInputView("自古评论出人才，是你吗", tv_comment_reply_input.getText().toString());
                }
            }
        });
        ((TextView) _$_findCachedViewById(C4333R.C4338id.tv_comment_reply_send)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.community.mvp.ui.activity.CommunityDetailActivity$setDetailData$4
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@Nullable View view) {
                TextView tv_comment_reply_input = (TextView) CommunityDetailActivity.this._$_findCachedViewById(C4333R.C4338id.tv_comment_reply_input);
                Intrinsics.checkNotNullExpressionValue(tv_comment_reply_input, "tv_comment_reply_input");
                CommunityDetailActivity.this.clickSendComment(tv_comment_reply_input.getText().toString());
            }
        });
    }

    public final void initPostView(@NotNull PageResponse pageResponse) {
        Intrinsics.checkNotNullParameter(pageResponse, "pageResponse");
        ((VideoCommentView) _$_findCachedViewById(C4333R.C4338id.vcv_community_comment)).fullScrollTop();
        Bundle bundle = new Bundle();
        bundle.putInt("args_video_id", pageResponse.getId());
        bundle.putInt("args_video_type", 3);
        bundle.putInt("args_video_comment_id", 0);
        bundle.putInt(VideoCommentViewPresenter.ARGS_VIDEO_COMMUNITY_USER_ID, pageResponse.getUpId());
        bundle.putBoolean(VideoCommentViewPresenter.ARGS_VIDEO_IS_AUTHOR, pageResponse.isAuthor());
        Unit unit = Unit.INSTANCE;
        ((VideoCommentView) _$_findCachedViewById(C4333R.C4338id.vcv_community_comment)).initData(bundle);
        ((VideoCommentView) _$_findCachedViewById(C4333R.C4338id.vcv_community_comment)).setCommentViewListener(new VideoCommentView.OnCommentViewListener() { // from class: com.seven.movie.community.mvp.ui.activity.CommunityDetailActivity$initPostView$2
            @Override // com.seven.movie.comment.view.VideoCommentView.OnCommentViewListener
            public void showCommentInfo(int i) {
                CommunityDetailActivity.this.totalCommentCount = i;
                TextView tv_detail_comment = (TextView) CommunityDetailActivity.this._$_findCachedViewById(C4333R.C4338id.tv_detail_comment);
                Intrinsics.checkNotNullExpressionValue(tv_detail_comment, "tv_detail_comment");
                tv_detail_comment.setText("所有评论（" + i + (char) 65289);
            }

            @Override // com.seven.movie.comment.view.VideoCommentView.OnCommentViewListener
            public void showInput(@NotNull String hintText, int i) {
                Intrinsics.checkNotNullParameter(hintText, "hintText");
                CommunityDetailPresenter access$getMPresenter$p = CommunityDetailActivity.access$getMPresenter$p(CommunityDetailActivity.this);
                if (access$getMPresenter$p != null) {
                    TextView tv_comment_reply_input = (TextView) CommunityDetailActivity.this._$_findCachedViewById(C4333R.C4338id.tv_comment_reply_input);
                    Intrinsics.checkNotNullExpressionValue(tv_comment_reply_input, "tv_comment_reply_input");
                    access$getMPresenter$p.dialogInputView(hintText, tv_comment_reply_input.getText().toString());
                }
                CommunityDetailActivity.this.addCommentType = i;
            }

            @Override // com.seven.movie.comment.view.VideoCommentView.OnCommentViewListener
            public void addCommentResult(int i) {
                int i2;
                int i3;
                if (i == 1) {
                    CommunityDetailActivity communityDetailActivity = CommunityDetailActivity.this;
                    i2 = communityDetailActivity.totalCommentCount;
                    communityDetailActivity.totalCommentCount = i2 + 1;
                    TextView tv_detail_comment = (TextView) CommunityDetailActivity.this._$_findCachedViewById(C4333R.C4338id.tv_detail_comment);
                    Intrinsics.checkNotNullExpressionValue(tv_detail_comment, "tv_detail_comment");
                    StringBuilder sb = new StringBuilder();
                    sb.append("所有评论（");
                    i3 = CommunityDetailActivity.this.totalCommentCount;
                    sb.append(i3);
                    sb.append((char) 65289);
                    tv_detail_comment.setText(sb.toString());
                    CommunityDetailActivity communityDetailActivity2 = CommunityDetailActivity.this;
                    String string = communityDetailActivity2.getString(C4333R.string.comment_guide_tip);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.comment_guide_tip)");
                    communityDetailActivity2.setInputHint(string);
                }
            }
        });
        ((TextView) _$_findCachedViewById(C4333R.C4338id.tv_comment_reply_input)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.community.mvp.ui.activity.CommunityDetailActivity$initPostView$3
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@NotNull View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                CommunityDetailActivity.this.addCommentType = 1;
                CommunityDetailPresenter access$getMPresenter$p = CommunityDetailActivity.access$getMPresenter$p(CommunityDetailActivity.this);
                if (access$getMPresenter$p != null) {
                    String string = CommunityDetailActivity.this.getString(C4333R.string.comment_guide_tip);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.comment_guide_tip)");
                    TextView tv_comment_reply_input = (TextView) CommunityDetailActivity.this._$_findCachedViewById(C4333R.C4338id.tv_comment_reply_input);
                    Intrinsics.checkNotNullExpressionValue(tv_comment_reply_input, "tv_comment_reply_input");
                    access$getMPresenter$p.dialogInputView(string, tv_comment_reply_input.getText().toString());
                }
            }
        });
        ((TextView) _$_findCachedViewById(C4333R.C4338id.tv_comment_reply_send)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.community.mvp.ui.activity.CommunityDetailActivity$initPostView$4
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@Nullable View view) {
                TextView tv_comment_reply_input = (TextView) CommunityDetailActivity.this._$_findCachedViewById(C4333R.C4338id.tv_comment_reply_input);
                Intrinsics.checkNotNullExpressionValue(tv_comment_reply_input, "tv_comment_reply_input");
                CommunityDetailActivity.this.clickSendComment(tv_comment_reply_input.getText().toString());
            }
        });
    }

    @Override // com.seven.movie.community.mvp.contract.CommunityDetailContract.View
    public void setBookMenu(@NotNull PostsMenuRep postsMenuRep) {
        Intrinsics.checkNotNullParameter(postsMenuRep, "postsMenuRep");
        CommunityItemView communityItemView = (CommunityItemView) _$_findCachedViewById(C4333R.C4338id.civ_community_item);
        if (communityItemView != null) {
            communityItemView.setBookMenu(postsMenuRep, this);
        }
    }

    @Override // com.seven.movie.community.mvp.p073ui.widget.listener.BookMenuClickListener
    public void onNextClick(@NotNull PostsMenuRep postsMenuRep) {
        Intrinsics.checkNotNullParameter(postsMenuRep, "postsMenuRep");
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        SessionUser sessionUser = sessionManager.getSessionUser();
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

    @Override // com.seven.movie.community.mvp.p073ui.widget.listener.BookMenuClickListener
    public void onMenuClick(@NotNull PostsMenuRep postsMenuRep) {
        Intrinsics.checkNotNullParameter(postsMenuRep, "postsMenuRep");
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        SessionUser sessionUser = sessionManager.getSessionUser();
        if (sessionUser != null ? sessionUser.getAuth(SessionUser.AUTH_FICTION) : false) {
            Intent intent = new Intent(this, StoryMenuActivity.class);
            intent.putExtra(StoryMenuPresenter.DATA, postsMenuRep);
            Unit unit = Unit.INSTANCE;
            startActivity(intent);
            return;
        }
        CommunityDetailPresenter communityDetailPresenter = (CommunityDetailPresenter) this.mPresenter;
        if (communityDetailPresenter != null) {
            communityDetailPresenter.showPopupWindow("成为【超级VIP】即可使用本功能");
        }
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

    private final void addVideo2FullScreen(UpPlayerVideoView upPlayerVideoView) {
        View titleView = this.titleView;
        Intrinsics.checkNotNullExpressionValue(titleView, "titleView");
        titleView.setVisibility(8);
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

    @Override // com.seven.movie.community.mvp.contract.CommunityDetailContract.View
    public void backViewToListView(@NotNull UpPlayerVideoView videoView) {
        Intrinsics.checkNotNullParameter(videoView, "videoView");
        View titleView = this.titleView;
        if (titleView != null) {
            Intrinsics.checkNotNullExpressionValue(titleView, "titleView");
            titleView.setVisibility(0);
        }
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

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.VideoOperationListener
    public void onPlay() {
        CommunityDetailPresenter communityDetailPresenter = (CommunityDetailPresenter) this.mPresenter;
        if (communityDetailPresenter != null) {
            communityDetailPresenter.initPlay();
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

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        CommunityDetailPresenter communityDetailPresenter = (CommunityDetailPresenter) this.mPresenter;
        if (communityDetailPresenter != null) {
            communityDetailPresenter.pause();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        CommunityDetailPresenter communityDetailPresenter;
        super.onResume();
        PageResponse pageResponse = this.pageResponse;
        if ((pageResponse == null || pageResponse == null || pageResponse.getPostsMsgType() != 4) && (communityDetailPresenter = (CommunityDetailPresenter) this.mPresenter) != null) {
            communityDetailPresenter.resume();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void onLeftTitleClick() {
        super.onLeftTitleClick();
        PlayerManager.getInstance().onRelease();
    }

    @Override // com.seven.movie.community.mvp.contract.CommunityDetailContract.View
    public void clickSendComment(@NotNull String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        ((VideoCommentView) _$_findCachedViewById(C4333R.C4338id.vcv_community_comment)).addComment(content, this.addCommentType);
    }

    @Override // com.seven.movie.community.mvp.contract.CommunityDetailContract.View
    public void setInputHint(@NotNull String hintText) {
        Intrinsics.checkNotNullParameter(hintText, "hintText");
        TextView tv_comment_reply_input = (TextView) _$_findCachedViewById(C4333R.C4338id.tv_comment_reply_input);
        Intrinsics.checkNotNullExpressionValue(tv_comment_reply_input, "tv_comment_reply_input");
        tv_comment_reply_input.setText("");
        TextView tv_comment_reply_input2 = (TextView) _$_findCachedViewById(C4333R.C4338id.tv_comment_reply_input);
        Intrinsics.checkNotNullExpressionValue(tv_comment_reply_input2, "tv_comment_reply_input");
        tv_comment_reply_input2.setHint(hintText);
    }

    @Override // com.seven.movie.community.mvp.contract.CommunityDetailContract.View
    public void onCancel(@NotNull String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        TextView tv_comment_reply_input = (TextView) _$_findCachedViewById(C4333R.C4338id.tv_comment_reply_input);
        Intrinsics.checkNotNullExpressionValue(tv_comment_reply_input, "tv_comment_reply_input");
        tv_comment_reply_input.setText(content);
        TextView tv_comment_reply_send = (TextView) _$_findCachedViewById(C4333R.C4338id.tv_comment_reply_send);
        Intrinsics.checkNotNullExpressionValue(tv_comment_reply_send, "tv_comment_reply_send");
        tv_comment_reply_send.setSelected(StringUtils.isNotEmpty(content));
        TextViewCompat.setTextAppearance((TextView) _$_findCachedViewById(C4333R.C4338id.tv_comment_reply_send), StringUtils.isNotEmpty(content) ? C4333R.C4341style.text_btn_12_regular : C4333R.C4341style.text_main_12_regular);
    }
}
