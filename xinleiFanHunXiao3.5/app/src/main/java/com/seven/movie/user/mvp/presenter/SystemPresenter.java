package com.seven.movie.user.mvp.presenter;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.integration.AppManager;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commondata.redpoint.BadgeManager;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Singleton;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.ResultCode;
import com.seven.movie.commonservice.comment.bean.PQueryComment;
import com.seven.movie.commonservice.comment.bean.QQueryComment;
import com.seven.movie.commonservice.comment.service.CommentModelService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.community.service.CommunityModelService;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.p069ad.bean.PVideoDetail;
import com.seven.movie.commonservice.p069ad.service.PlayerModelService;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.commonservice.user.bean.FansAdtionsInfo;
import com.seven.movie.commonservice.user.bean.MessageNewp;
import com.seven.movie.commonservice.user.bean.Messageq;
import com.seven.movie.commonservice.user.service.UserModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.mvp.adapter.FansAdapter;
import com.seven.movie.user.mvp.adapter.FeedBackMessageNewAdapter;
import com.seven.movie.user.mvp.adapter.SystemMessageNewAdapter;
import com.seven.movie.user.mvp.contract.SystemContract;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

@ActivityScope
/* loaded from: classes.dex */
public class SystemPresenter extends HLWBasePagePresenter<SystemContract.Model, SystemContract.View, MessageNewp> {
    public static final int APPLY_MOVIE = 4;
    public static final int COMMUNITY = 2;
    public static final int LONG_VIDEO = 1;
    public static final int SHORT_VIDEO = 0;
    private FansAdapter mFansAdapter;
    private long time;
    private int type;
    private boolean isFirstRequest = true;
    public int fromType = 0;
    UserModelService mUserModelService = (UserModelService) ARouterUtils.convertServiceForUri(RouterHub.USER_MODEL_SERVICE);
    LVideoModelService mLVideoModelService = (LVideoModelService) ARouterUtils.convertServiceForUri(RouterHub.LittleVideoComponent.LVIDEO_MODEL_SERVICE);
    CommentModelService commentModelService = (CommentModelService) ARouterUtils.convertServiceForUri(RouterHub.COMMENT_MODEL_SERVICE);
    CommunityModelService communityModelService = (CommunityModelService) ARouterUtils.convertServiceForUri(RouterHub.CommunityComponent.COMMUNITY_MODEL_SERVICE);
    PlayerModelService playerModelService = (PlayerModelService) ARouterUtils.convertServiceForUri(RouterHub.PlayerComponent.PLAYER_SERVICE);
    LVideoModelService lVideoModelService = (LVideoModelService) ARouterUtils.convertServiceForUri(RouterHub.LittleVideoComponent.LVIDEO_MODEL_SERVICE);

    public String getTitle(int i) {
        return i == 1 ? "系统" : i == 3 ? "用户" : i == 2 ? "意见反馈回复" : i == 6 ? "粉丝" : i == 4 ? "点赞" : i == 5 ? "评论" : i == 7 ? "打赏" : i == 8 ? "求片" : "";
    }

    public boolean isFeedBack(int i) {
        return i == 2;
    }

    @Inject
    public SystemPresenter(SystemContract.Model model, SystemContract.View view) {
        super(model, view);
        this.mPageEngine.newBuilder().setPageSize(20).builder();
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Intent intent) {
        this.type = intent.getIntExtra("type", 1);
        this.fromType = intent.getIntExtra(ApiConstant.FROM, 0);
        super.init(intent);
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected BaseQuickAdapter providerAdapter() {
        int i = this.type;
        if (i == 1 || i == 3) {
            return new SystemMessageNewAdapter();
        }
        if (i == 2) {
            return new FeedBackMessageNewAdapter();
        }
        this.mFansAdapter = new FansAdapter(i);
        initFansAdapter();
        return this.mFansAdapter;
    }

    public void initFansAdapter() {
        this.mFansAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.seven.movie.user.mvp.presenter.SystemPresenter.1
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                if (view.getId() != C5753R.C5758id.rl_attention) {
                    return;
                }
                if (SystemPresenter.this.type == 6) {
                    SystemPresenter systemPresenter = SystemPresenter.this;
                    systemPresenter.attentionUser(systemPresenter.mFansAdapter.getData().get(i).getSendUserId(), i);
                } else if (SystemPresenter.this.type == 7) {
                    SystemPresenter systemPresenter2 = SystemPresenter.this;
                    systemPresenter2.rewardUser(systemPresenter2.mFansAdapter.getData().get(i).getSendUserId());
                }
            }
        });
        this.mFansAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.seven.movie.user.mvp.presenter.SystemPresenter.2
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                SystemPresenter systemPresenter = SystemPresenter.this;
                systemPresenter.initFansListener(systemPresenter.type, i);
            }
        });
    }

    public void initFansListener(int i, int i2) {
        MessageNewp.InteractiveMessagesBean interactiveMessagesBean = this.mFansAdapter.getData().get(i2);
        switch (i) {
            case 4:
                initLikeOnClick(interactiveMessagesBean);
                return;
            case 5:
                initCommentOnClick(interactiveMessagesBean);
                return;
            case 6:
            case 7:
                Bundle bundle = new Bundle();
                bundle.putParcelable(ApiConstant.DATA, new ShortAuthorRep(interactiveMessagesBean.getSendAvatarUrl(), interactiveMessagesBean.getSendUserId(), interactiveMessagesBean.getSendUserName()));
                bundle.putInt("type", 1);
                StartActivityUtils.upInfo(bundle);
                return;
            case 8:
                likeApplyMovie(interactiveMessagesBean);
                return;
            default:
                return;
        }
    }

    public void attentionUser(int i, final int i2) {
        this.mLVideoModelService.subscribeUpUser(composeHasLoading(this.mRootView), new NetModelCallback<String>() { // from class: com.seven.movie.user.mvp.presenter.SystemPresenter.3
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(String str) {
                SystemPresenter.this.mFansAdapter.getData().get(i2).setShowFans(false);
                SystemPresenter.this.mFansAdapter.notifyItemChanged(i2);
            }
        }, i);
    }

    public void rewardUser(int i) {
        StartActivityUtils.startChatSession(i);
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected Observable exePageRequest() {
        Messageq messageq = new Messageq();
        messageq.setMsgType(this.type);
        messageq.setFetchTime(this.time);
        this.mPageEngine.setParam(messageq);
        return this.mUserModelService.queryTypeUserMessage(this.mPageEngine.getmPage());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public List convertPageData(MessageNewp messageNewp) {
        this.time = messageNewp.getLastTime();
        int i = this.type;
        if (i == 1 || i == 3 || i == 2) {
            List<MessageNewp.MessagesBean> messages = messageNewp.getMessages();
            return (messages == null || messages.size() == 0) ? new ArrayList() : messages;
        }
        List<MessageNewp.InteractiveMessagesBean> interactiveMessages = messageNewp.getInteractiveMessages();
        return (interactiveMessages == null || interactiveMessages.size() == 0) ? new ArrayList() : interactiveMessages;
    }

    public int getType() {
        return this.type;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public void loadPageEnd() {
        super.loadPageEnd();
        if (this.isFirstRequest) {
            this.isFirstRequest = false;
            int i = this.type;
            if (i == 1) {
                ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).removeGroup(4);
            } else if (i == 3) {
                ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).removeGroup(6);
            } else if (i == 2) {
                ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).removeGroup(5);
            } else if (i == 6) {
                ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).removeGroup(401);
            } else if (i == 4) {
                ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).removeGroup(402);
            } else if (i == 5) {
                ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).removeGroup(403);
            } else if (i == 7) {
                ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).removeGroup(404);
            } else if (i == 8) {
                ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).removeGroup(405);
            }
            EventBus.getDefault().post(true, EventBusHub.RED.MESSAGE);
        }
    }

    public void initLikeOnClick(MessageNewp.InteractiveMessagesBean interactiveMessagesBean) {
        int videoType = interactiveMessagesBean.getVideoType();
        if (videoType == 0) {
            likeShortVideo(interactiveMessagesBean);
        } else if (videoType == 1) {
            likeLongVideo(interactiveMessagesBean);
        } else if (videoType == 2) {
            likeCommunity(interactiveMessagesBean);
        } else if (videoType == 4) {
            likeApplyMovie(interactiveMessagesBean);
        }
    }

    public void likeLongVideo(MessageNewp.InteractiveMessagesBean interactiveMessagesBean) {
        if (interactiveMessagesBean.getAdditions() == null || interactiveMessagesBean.getAdditions().getLikeType() != 2) {
            getVideoDetail(interactiveMessagesBean.getVideoId(), 0);
        } else {
            getVideoDetail(interactiveMessagesBean.getVideoId(), interactiveMessagesBean.getAdditions().getCommentId());
        }
    }

    public void likeShortVideo(MessageNewp.InteractiveMessagesBean interactiveMessagesBean) {
        queryWorksVideoInfo(interactiveMessagesBean.getVideoId(), (interactiveMessagesBean.getAdditions() == null || interactiveMessagesBean.getAdditions().getLikeType() != 2) ? 0 : interactiveMessagesBean.getAdditions().getCommentId());
    }

    public void likeCommunity(MessageNewp.InteractiveMessagesBean interactiveMessagesBean) {
        FansAdtionsInfo additions = interactiveMessagesBean.getAdditions();
        queryPostsStatus(interactiveMessagesBean.getVideoId(), additions != null ? additions.getCommentId() : 0);
    }

    public void likeApplyMovie(MessageNewp.InteractiveMessagesBean interactiveMessagesBean) {
        FansAdtionsInfo additions = interactiveMessagesBean.getAdditions();
        queryAskStatus(interactiveMessagesBean.getVideoId(), additions != null ? additions.getCommentId() : 0);
    }

    public void initCommentOnClick(MessageNewp.InteractiveMessagesBean interactiveMessagesBean) {
        int videoType = interactiveMessagesBean.getVideoType();
        if (videoType == 0) {
            commentShortVideo(interactiveMessagesBean);
        } else if (videoType == 1) {
            commentLongVideo(interactiveMessagesBean);
        } else if (videoType == 2) {
            commentCommunity(interactiveMessagesBean);
        }
    }

    public void commentLongVideo(MessageNewp.InteractiveMessagesBean interactiveMessagesBean) {
        if (interactiveMessagesBean.getAdditions() != null) {
            getVideoDetail(interactiveMessagesBean.getVideoId(), interactiveMessagesBean.getAdditions().getVodInfoCommentId());
        } else {
            getVideoDetail(interactiveMessagesBean.getVideoId(), 0);
        }
    }

    public void commentShortVideo(MessageNewp.InteractiveMessagesBean interactiveMessagesBean) {
        queryWorksVideoInfo(interactiveMessagesBean.getVideoId(), interactiveMessagesBean.getAdditions() != null ? interactiveMessagesBean.getAdditions().getVodInfoCommentId() : 0);
    }

    public void commentCommunity(MessageNewp.InteractiveMessagesBean interactiveMessagesBean) {
        FansAdtionsInfo additions = interactiveMessagesBean.getAdditions();
        queryPostsStatus(interactiveMessagesBean.getVideoId(), additions != null ? additions.getVodInfoCommentId() : 0);
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter, com.seven.movie.common.mvp.IPagePresenter
    public void onRefresh() {
        this.time = 0L;
        super.onRefresh();
    }

    @Subscriber(tag = EventBusHub.SVIDEO.ATTENTION_CHANGE)
    public void refreshFans(ShortAuthorRep shortAuthorRep) {
        if (this.type == 6) {
            onRefresh();
        }
    }

    public void queryPostsStatus(final int i, final int i2) {
        ((SystemContract.View) this.mRootView).showNewDialog();
        this.communityModelService.queryPostsStatus(composeNoLoading(), new NetModelCallback<String>() { // from class: com.seven.movie.user.mvp.presenter.SystemPresenter.4
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(String str) {
                int i3 = i2;
                if (i3 != 0) {
                    SystemPresenter.this.queryCommentStatus(i, i3, 2);
                    return;
                }
                ((SystemContract.View) ((BasePresenter) SystemPresenter.this).mRootView).hiddenDialog();
                StartActivityUtils.startCommunityDetail(i, null);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                ((SystemContract.View) ((BasePresenter) SystemPresenter.this).mRootView).hiddenDialog();
            }
        }, i);
    }

    public void queryAskStatus(final int i, final int i2) {
        ((SystemContract.View) this.mRootView).showNewDialog();
        this.communityModelService.queryAskStatus(composeNoLoading(), new NetModelCallback<String>() { // from class: com.seven.movie.user.mvp.presenter.SystemPresenter.5
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(String str) {
                int i3 = i2;
                if (i3 != 0) {
                    SystemPresenter.this.commentStatus(i, i3);
                    return;
                }
                ((SystemContract.View) ((BasePresenter) SystemPresenter.this).mRootView).hiddenDialog();
                StartActivityUtils.startCommunityApplyMovieDetail(i, -1);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                ((SystemContract.View) ((BasePresenter) SystemPresenter.this).mRootView).hiddenDialog();
            }
        }, i);
    }

    public void getVideoDetail(final int i, final int i2) {
        ((SystemContract.View) this.mRootView).showNewDialog();
        this.playerModelService.getVideoDetail(i).compose(composeNoLoading()).subscribe(new ResultHandleSubscriber<PVideoDetail>(this.mApplication) { // from class: com.seven.movie.user.mvp.presenter.SystemPresenter.6
            public void onSuccessHandler(PVideoDetail pVideoDetail) throws Exception {
                int i3 = i2;
                if (i3 != 0) {
                    SystemPresenter.this.queryCommentStatus(i, i3, 1);
                    return;
                }
                ((SystemContract.View) ((BasePresenter) SystemPresenter.this).mRootView).hiddenDialog();
                StartActivityUtils.playerActivity(i, true, 0);
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                ((SystemContract.View) ((BasePresenter) SystemPresenter.this).mRootView).hiddenDialog();
                if (str.contains(ResultCode.MOVIE_NOT_EXIST)) {
                    ((SystemContract.View) ((BasePresenter) SystemPresenter.this).mRootView).showMessage("该视频已下架 错误码：3143");
                } else {
                    super.onErrorHandlerCode(str);
                }
            }
        });
    }

    public void queryWorksVideoInfo(final int i, final int i2) {
        ((SystemContract.View) this.mRootView).showNewDialog();
        this.lVideoModelService.queryNewWorksVideoInfo(composeNoLoading(), new NetModelCallback<LVideoPage>() { // from class: com.seven.movie.user.mvp.presenter.SystemPresenter.7
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(LVideoPage lVideoPage) {
                int i3 = i2;
                if (i3 != 0) {
                    SystemPresenter.this.queryCommentStatus(i, i3, 0);
                    return;
                }
                ((SystemContract.View) ((BasePresenter) SystemPresenter.this).mRootView).hiddenDialog();
                Bundle bundle = new Bundle();
                bundle.putInt(ApiConstant.VIDEO_ID, i);
                Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.LVideo.LVIDEO_SINGLE_VIDEO_ACTIVITY, bundle);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                ((SystemContract.View) ((BasePresenter) SystemPresenter.this).mRootView).hiddenDialog();
                if (str.contains(ResultCode.MOVIE_NOT_EXIST)) {
                    ((SystemContract.View) ((BasePresenter) SystemPresenter.this).mRootView).showMessage("该视频已下架 错误码：3143");
                } else {
                    ((SystemContract.View) ((BasePresenter) SystemPresenter.this).mRootView).showMessage(str);
                }
            }
        }, i);
    }

    public void queryComment(final int i, final int i2, final boolean z) {
        BasePageReq<QQueryComment> basePageReq = new BasePageReq<>();
        QQueryComment qQueryComment = new QQueryComment();
        qQueryComment.setVodId(Integer.valueOf(i));
        qQueryComment.setId(Integer.valueOf(i2));
        qQueryComment.setBusinessType(z ? 2 : 1);
        basePageReq.setData(qQueryComment);
        this.commentModelService.queryComment(basePageReq).compose(composeNoLoading()).subscribe(new ResultHandleSubscriber<List<PQueryComment>>(this.mApplication) { // from class: com.seven.movie.user.mvp.presenter.SystemPresenter.8
            public void onSuccessHandler(List<PQueryComment> list) throws Exception {
                ((SystemContract.View) ((BasePresenter) SystemPresenter.this).mRootView).hiddenDialog();
                if (z) {
                    StartActivityUtils.playerActivity(i, true, i2);
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putInt(ApiConstant.VIDEO_ID, i);
                bundle.putInt("args_video_comment_id", i2);
                Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.LVideo.LVIDEO_SINGLE_VIDEO_ACTIVITY, bundle);
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                ((SystemContract.View) ((BasePresenter) SystemPresenter.this).mRootView).hiddenDialog();
                if (str.contains(ResultCode.MOVIE_NOT_EXIST)) {
                    ((SystemContract.View) ((BasePresenter) SystemPresenter.this).mRootView).showMessage("该评论已不存在 错误码：3143");
                } else {
                    ((SystemContract.View) ((BasePresenter) SystemPresenter.this).mRootView).showMessage(str);
                }
            }
        });
    }

    public void commentStatus(final int i, int i2) {
        this.communityModelService.commentStatus(composeNoLoading(), new NetModelCallback<Object>() { // from class: com.seven.movie.user.mvp.presenter.SystemPresenter.9
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onSuccess(Object obj) {
                ((SystemContract.View) ((BasePresenter) SystemPresenter.this).mRootView).hiddenDialog();
                StartActivityUtils.startCommunityApplyMovieDetail(i, -1);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                ((SystemContract.View) ((BasePresenter) SystemPresenter.this).mRootView).hiddenDialog();
            }
        }, i2);
    }

    public void queryCommentStatus(final int i, final int i2, final int i3) {
        this.communityModelService.queryCommentStatus(composeNoLoading(), new NetModelCallback<String>() { // from class: com.seven.movie.user.mvp.presenter.SystemPresenter.10
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(String str) {
                ((SystemContract.View) ((BasePresenter) SystemPresenter.this).mRootView).hiddenDialog();
                int i4 = i3;
                if (i4 == 1) {
                    StartActivityUtils.playerActivity(i, true, i2);
                } else if (i4 == 0) {
                    Bundle bundle = new Bundle();
                    bundle.putInt(ApiConstant.VIDEO_ID, i);
                    bundle.putInt("args_video_comment_id", i2);
                    Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.LVideo.LVIDEO_SINGLE_VIDEO_ACTIVITY, bundle);
                } else if (i4 == 2) {
                    StartActivityUtils.startCommunityDetail(i, null);
                }
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                ((SystemContract.View) ((BasePresenter) SystemPresenter.this).mRootView).hiddenDialog();
            }
        }, i2);
    }
}
