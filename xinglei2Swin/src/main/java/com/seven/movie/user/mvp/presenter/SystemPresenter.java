package com.seven.movie.user.mvp.presenter;

import android.content.Intent;
import android.os.Bundle;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commondata.redpoint.BadgeManager;
import com.seven.movie.commonsdk.core.EventBusHub.RED;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.core.RouterHub.CommunityComponent;
import com.seven.movie.commonsdk.core.RouterHub.LittleVideoComponent;
import com.seven.movie.commonsdk.core.RouterHub.PlayerComponent;
import com.seven.movie.commonsdk.utils.Singleton;
import com.seven.movie.commonservice.ad.service.PlayerModelService;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.comment.bean.QQueryComment;
import com.seven.movie.commonservice.comment.service.CommentModelService;
import com.seven.movie.commonservice.community.service.CommunityModelService;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.commonservice.user.bean.FansAdtionsInfo;
import com.seven.movie.commonservice.user.bean.MessageNewp;
import com.seven.movie.commonservice.user.bean.MessageNewp.InteractiveMessagesBean;
import com.seven.movie.commonservice.user.bean.Messageq;
import com.seven.movie.commonservice.user.service.UserModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.user.mvp.adapter.FansAdapter;
import com.seven.movie.user.mvp.adapter.FeedBackMessageNewAdapter;
import com.seven.movie.user.mvp.adapter.SystemMessageNewAdapter;
import com.seven.movie.user.mvp.contract.SystemContract$Model;
import com.seven.movie.user.mvp.contract.SystemContract$View;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

@ActivityScope
public class SystemPresenter extends HLWBasePagePresenter<SystemContract$Model, SystemContract$View, MessageNewp> {
    public static final int APPLY_MOVIE = 4;
    public static final int COMMUNITY = 2;
    public static final int LONG_VIDEO = 1;
    public static final int SHORT_VIDEO = 0;
    CommentModelService commentModelService;
    CommunityModelService communityModelService;
    public int fromType = null;
    private boolean isFirstRequest = true;
    LVideoModelService lVideoModelService;
    private FansAdapter mFansAdapter;
    LVideoModelService mLVideoModelService;
    UserModelService mUserModelService = ((UserModelService) ARouterUtils.convertServiceForUri(RouterHub.USER_MODEL_SERVICE));
    PlayerModelService playerModelService;
    private long time;
    private int type;

    public String getTitle(int i) {
        return i == 1 ? "系统" : i == 3 ? "用户" : i == 2 ? "意见反馈回复" : i == 6 ? "粉丝" : i == 4 ? "点赞" : i == 5 ? "评论" : i == 7 ? "打赏" : i == 8 ? "求片" : "";
    }

    public boolean isFeedBack(int i) {
        return i == 2;
    }

    @Inject
    public SystemPresenter(SystemContract$Model systemContract$Model, SystemContract$View systemContract$View) {
        super(systemContract$Model, systemContract$View);
        systemContract$Model = LittleVideoComponent.LVIDEO_MODEL_SERVICE;
        this.mLVideoModelService = (LVideoModelService) ARouterUtils.convertServiceForUri(systemContract$Model);
        this.commentModelService = (CommentModelService) ARouterUtils.convertServiceForUri(RouterHub.COMMENT_MODEL_SERVICE);
        this.communityModelService = (CommunityModelService) ARouterUtils.convertServiceForUri(CommunityComponent.COMMUNITY_MODEL_SERVICE);
        this.playerModelService = (PlayerModelService) ARouterUtils.convertServiceForUri(PlayerComponent.PLAYER_SERVICE);
        this.lVideoModelService = (LVideoModelService) ARouterUtils.convertServiceForUri(systemContract$Model);
        this.mPageEngine.newBuilder().setPageSize(20).builder();
    }

    public void init(Intent intent) {
        this.type = intent.getIntExtra("type", 1);
        this.fromType = intent.getIntExtra(ApiConstant.FROM, 0);
        super.init(intent);
    }

    protected BaseQuickAdapter providerAdapter() {
        int i = this.type;
        if (i != 1) {
            if (i != 3) {
                if (i == 2) {
                    return new FeedBackMessageNewAdapter();
                }
                this.mFansAdapter = new FansAdapter(i);
                initFansAdapter();
                return this.mFansAdapter;
            }
        }
        return new SystemMessageNewAdapter();
    }

    public void initFansAdapter() {
        this.mFansAdapter.setOnItemChildClickListener(new SystemPresenter$1(this));
        this.mFansAdapter.setOnItemClickListener(new SystemPresenter$2(this));
    }

    public void initFansListener(int i, int i2) {
        InteractiveMessagesBean interactiveMessagesBean = (InteractiveMessagesBean) this.mFansAdapter.getData().get(i2);
        switch (i) {
            case 4:
                initLikeOnClick(interactiveMessagesBean);
                return;
            case 5:
                initCommentOnClick(interactiveMessagesBean);
                return;
            case 6:
            case 7:
                i = new Bundle();
                i.putParcelable(ApiConstant.DATA, new ShortAuthorRep(interactiveMessagesBean.getSendAvatarUrl(), interactiveMessagesBean.getSendUserId(), interactiveMessagesBean.getSendUserName()));
                i.putInt("type", 1);
                StartActivityUtils.upInfo(i);
                return;
            case 8:
                likeApplyMovie(interactiveMessagesBean);
                return;
            default:
                return;
        }
    }

    public void attentionUser(int i, int i2) {
        this.mLVideoModelService.subscribeUpUser(composeHasLoading(this.mRootView), new SystemPresenter$3(this, i2), i);
    }

    public void rewardUser(int i) {
        StartActivityUtils.startChatSession(i);
    }

    protected Observable exePageRequest() {
        Messageq messageq = new Messageq();
        messageq.setMsgType(this.type);
        messageq.setFetchTime(this.time);
        this.mPageEngine.setParam(messageq);
        return this.mUserModelService.queryTypeUserMessage(this.mPageEngine.getmPage());
    }

    protected List convertPageData(MessageNewp messageNewp) {
        this.time = (long) messageNewp.getLastTime();
        int i = this.type;
        if (!(i == 1 || i == 3)) {
            if (i != 2) {
                messageNewp = messageNewp.getInteractiveMessages();
                if (messageNewp != null) {
                    if (messageNewp.size() != 0) {
                        return messageNewp;
                    }
                }
                return new ArrayList();
            }
        }
        messageNewp = messageNewp.getMessages();
        if (messageNewp != null) {
            if (messageNewp.size() != 0) {
                return messageNewp;
            }
        }
        return new ArrayList();
    }

    public int getType() {
        return this.type;
    }

    protected void loadPageEnd() {
        Class cls = BadgeManager.class;
        super.loadPageEnd();
        if (this.isFirstRequest) {
            this.isFirstRequest = false;
            int i = this.type;
            if (i == 1) {
                ((BadgeManager) Singleton.getSingleton(cls)).removeGroup(4);
            } else if (i == 3) {
                ((BadgeManager) Singleton.getSingleton(cls)).removeGroup(6);
            } else if (i == 2) {
                ((BadgeManager) Singleton.getSingleton(cls)).removeGroup(5);
            } else if (i == 6) {
                ((BadgeManager) Singleton.getSingleton(cls)).removeGroup(401);
            } else if (i == 4) {
                ((BadgeManager) Singleton.getSingleton(cls)).removeGroup(402);
            } else if (i == 5) {
                ((BadgeManager) Singleton.getSingleton(cls)).removeGroup(403);
            } else if (i == 7) {
                ((BadgeManager) Singleton.getSingleton(cls)).removeGroup(404);
            } else if (i == 8) {
                ((BadgeManager) Singleton.getSingleton(cls)).removeGroup(405);
            }
            EventBus.getDefault().post(Boolean.valueOf(true), RED.MESSAGE);
        }
    }

    public void initLikeOnClick(InteractiveMessagesBean interactiveMessagesBean) {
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

    public void likeLongVideo(InteractiveMessagesBean interactiveMessagesBean) {
        if (interactiveMessagesBean.getAdditions() == null || interactiveMessagesBean.getAdditions().getLikeType() != 2) {
            getVideoDetail(interactiveMessagesBean.getVideoId(), 0);
        } else {
            getVideoDetail(interactiveMessagesBean.getVideoId(), interactiveMessagesBean.getAdditions().getCommentId());
        }
    }

    public void likeShortVideo(InteractiveMessagesBean interactiveMessagesBean) {
        int commentId = (interactiveMessagesBean.getAdditions() == null || interactiveMessagesBean.getAdditions().getLikeType() != 2) ? 0 : interactiveMessagesBean.getAdditions().getCommentId();
        queryWorksVideoInfo(interactiveMessagesBean.getVideoId(), commentId);
    }

    public void likeCommunity(InteractiveMessagesBean interactiveMessagesBean) {
        FansAdtionsInfo additions = interactiveMessagesBean.getAdditions();
        queryPostsStatus(interactiveMessagesBean.getVideoId(), additions != null ? additions.getCommentId() : 0);
    }

    public void likeApplyMovie(InteractiveMessagesBean interactiveMessagesBean) {
        FansAdtionsInfo additions = interactiveMessagesBean.getAdditions();
        queryAskStatus(interactiveMessagesBean.getVideoId(), additions != null ? additions.getCommentId() : 0);
    }

    public void initCommentOnClick(InteractiveMessagesBean interactiveMessagesBean) {
        int videoType = interactiveMessagesBean.getVideoType();
        if (videoType == 0) {
            commentShortVideo(interactiveMessagesBean);
        } else if (videoType == 1) {
            commentLongVideo(interactiveMessagesBean);
        } else if (videoType == 2) {
            commentCommunity(interactiveMessagesBean);
        }
    }

    public void commentLongVideo(InteractiveMessagesBean interactiveMessagesBean) {
        if (interactiveMessagesBean.getAdditions() != null) {
            getVideoDetail(interactiveMessagesBean.getVideoId(), interactiveMessagesBean.getAdditions().getVodInfoCommentId());
        } else {
            getVideoDetail(interactiveMessagesBean.getVideoId(), 0);
        }
    }

    public void commentShortVideo(InteractiveMessagesBean interactiveMessagesBean) {
        queryWorksVideoInfo(interactiveMessagesBean.getVideoId(), interactiveMessagesBean.getAdditions() != null ? interactiveMessagesBean.getAdditions().getVodInfoCommentId() : 0);
    }

    public void commentCommunity(InteractiveMessagesBean interactiveMessagesBean) {
        FansAdtionsInfo additions = interactiveMessagesBean.getAdditions();
        queryPostsStatus(interactiveMessagesBean.getVideoId(), additions != null ? additions.getVodInfoCommentId() : 0);
    }

    public void onRefresh() {
        this.time = 0;
        super.onRefresh();
    }

    @Subscriber(tag = "attention_change")
    public void refreshFans(ShortAuthorRep shortAuthorRep) {
        if (this.type == 6) {
            onRefresh();
        }
    }

    public void queryPostsStatus(int i, int i2) {
        ((SystemContract$View) this.mRootView).showNewDialog();
        this.communityModelService.queryPostsStatus(composeNoLoading(), new SystemPresenter$4(this, i2, i), i);
    }

    public void queryAskStatus(int i, int i2) {
        ((SystemContract$View) this.mRootView).showNewDialog();
        this.communityModelService.queryAskStatus(composeNoLoading(), new SystemPresenter$5(this, i2, i), i);
    }

    public void getVideoDetail(int i, int i2) {
        ((SystemContract$View) this.mRootView).showNewDialog();
        this.playerModelService.getVideoDetail(i).compose(composeNoLoading()).subscribe(new SystemPresenter$6(this, this.mApplication, i2, i));
    }

    public void queryWorksVideoInfo(int i, int i2) {
        ((SystemContract$View) this.mRootView).showNewDialog();
        this.lVideoModelService.queryNewWorksVideoInfo(composeNoLoading(), new SystemPresenter$7(this, i2, i), i);
    }

    public void queryComment(int i, int i2, boolean z) {
        BaseReq basePageReq = new BasePageReq();
        QQueryComment qQueryComment = new QQueryComment();
        qQueryComment.setVodId(Integer.valueOf(i));
        qQueryComment.setId(Integer.valueOf(i2));
        qQueryComment.setBusinessType(z ? 2 : 1);
        basePageReq.setData(qQueryComment);
        this.commentModelService.queryComment(basePageReq).compose(composeNoLoading()).subscribe(new SystemPresenter$8(this, this.mApplication, z, i, i2));
    }

    public void commentStatus(int i, int i2) {
        this.communityModelService.commentStatus(composeNoLoading(), new SystemPresenter$9(this, i), i2);
    }

    public void queryCommentStatus(int i, int i2, int i3) {
        this.communityModelService.queryCommentStatus(composeNoLoading(), new SystemPresenter$10(this, i3, i, i2), i2);
    }
}
