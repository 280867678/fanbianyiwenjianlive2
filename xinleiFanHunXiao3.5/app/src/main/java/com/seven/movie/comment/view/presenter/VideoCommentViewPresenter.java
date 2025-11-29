package com.seven.movie.comment.view.presenter;

import android.os.Bundle;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.common.use.util.ArrayUtils;
import com.common.use.util.ToastUtils;
import com.facebook.common.util.UriUtil;
import com.jess.arms.integration.AppManager;
import com.seven.movie.comment.C3932R;
import com.seven.movie.comment.app.service.CommentModelServiceImpl;
import com.seven.movie.comment.mvp.model.entity.PLikeComment;
import com.seven.movie.comment.mvp.model.entity.PReportComment;
import com.seven.movie.comment.mvp.model.entity.PSubmitComment;
import com.seven.movie.comment.mvp.model.entity.QSubmitComment;
import com.seven.movie.comment.view.adapter.ExpandableCommentAdapter;
import com.seven.movie.comment.view.entity.CommentChildItem;
import com.seven.movie.comment.view.entity.CommentExtends;
import com.seven.movie.comment.view.entity.CommentItem;
import com.seven.movie.comment.view.presenter.VideoCommentContract;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.comment.bean.PQueryComment;
import com.seven.movie.commonservice.comment.bean.QQueryComment;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.lvideo.service.OnConfirm;
import com.seven.movie.commonservice.utils.ARouterUtils;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import timber.log.Timber;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 O2\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0001:\u0001OB\u0015\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\u000e\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u0004H\u0002J\b\u0010%\u001a\u00020&H\u0002J\u0016\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020)2\u0006\u0010\f\u001a\u00020\u000bJ\b\u0010*\u001a\u00020$H\u0002J\b\u0010+\u001a\u00020$H\u0002J \u0010,\u001a\u00020&2\u0006\u0010-\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020)2\u0006\u0010/\u001a\u00020\u000bH\u0002J\b\u00100\u001a\u00020$H\u0002J\u001e\u00101\u001a\n\u0012\u0004\u0012\u000202\u0018\u00010\u00042\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0014J8\u00104\u001a\u00020\u00052\u0006\u00105\u001a\u00020)2\u0006\u00106\u001a\u00020)2\u0006\u0010.\u001a\u00020)2\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020\u000b2\u0006\u0010:\u001a\u00020\u000bH\u0002J\u0018\u0010;\u001a\u00020$2\u0006\u0010.\u001a\u00020)2\u0006\u0010-\u001a\u00020\u000bH\u0002J\u0018\u0010<\u001a\u00020\u00052\u0006\u0010.\u001a\u00020)2\u0006\u0010-\u001a\u00020\u000bH\u0002J\u0018\u0010=\u001a\u00020>2\u0006\u0010.\u001a\u00020)2\u0006\u0010-\u001a\u00020\u000bH\u0002J\u000e\u0010?\u001a\b\u0012\u0002\b\u0003\u0018\u00010@H\u0014J\u0012\u0010A\u001a\u00020&2\b\u0010B\u001a\u0004\u0018\u00010CH\u0016J \u0010D\u001a\u00020&2\u0006\u0010-\u001a\u00020\u000b2\u0006\u0010E\u001a\u00020\u00052\u0006\u0010/\u001a\u00020\u000bH\u0002J \u0010F\u001a\u00020&2\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020>2\u0006\u0010/\u001a\u00020\u000bH\u0002J\b\u0010J\u001a\u00020&H\u0014J \u0010K\u001a\u00020&2\u0006\u0010.\u001a\u00020)2\u0006\u0010-\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020\u000bH\u0002J\u0010\u0010L\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030MH\u0014J\u0010\u0010N\u001a\u00020&2\u0006\u0010-\u001a\u00020\u000bH\u0002R\u0016\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010 \u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0014\"\u0004\b\"\u0010\u0016¨\u0006P"}, m104d2 = {"Lcom/seven/movie/comment/view/presenter/VideoCommentViewPresenter;", "Lcom/seven/movie/common/base/HLWBasePagePresenter;", "Lcom/seven/movie/comment/view/presenter/VideoCommentContract$Model;", "Lcom/seven/movie/comment/view/presenter/VideoCommentContract$View;", "", "Lcom/seven/movie/commonservice/comment/bean/PQueryComment;", "model", "rootView", "(Lcom/seven/movie/comment/view/presenter/VideoCommentContract$Model;Lcom/seven/movie/comment/view/presenter/VideoCommentContract$View;)V", "addCommentSet", "", "", "addCommentType", "commentModelService", "Lcom/seven/movie/comment/app/service/CommentModelServiceImpl;", "communityUserId", "isAuthor", "", "loadPageSize", "getLoadPageSize", "()I", "setLoadPageSize", "(I)V", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "replyCommentId", "replyCommentPosition", "replyData", "requestLastVideoId", "showCommentInfo", "videoCommentId", "videoId", "videoType", "getVideoType", "setVideoType", "addChildItem", "Lcom/seven/movie/comment/view/entity/CommentChildItem;", "addClickListener", "", "addComment", "comment", "", "addReplyChild2ChildItem", "addReplyChildItem", "addReplyComment", "commentId", UriUtil.LOCAL_CONTENT_SCHEME, "position", "addSingleChildItem", "convertPageData", "Lcom/chad/library/adapter/base/entity/MultiItemEntity;", "l", "createContent", "avatar", "nikeName", "createTime", "", "likeNum", "commentCount", "createReplyChildComment", "createReplyComment", "createReplyMainComment", "Lcom/seven/movie/comment/view/entity/CommentItem;", "exePageRequest", "Lio/reactivex/Observable;", "init", "dataBundle", "Landroid/os/Bundle;", "likeComment", "commentContent", "loadChildComment", "extends", "Lcom/seven/movie/comment/view/entity/CommentExtends;", "commentItem", "loadPageEnd", "notifyCommentUI", "providerAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "reportComment", "Companion", "module_comment_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes9.dex */
public final class VideoCommentViewPresenter extends HLWBasePagePresenter<VideoCommentContract.Model, VideoCommentContract.View, List<PQueryComment>> {
    public static final int ADD_COMMENT_STATUS_FAIL = 2;
    public static final int ADD_COMMENT_STATUS_SUCCESS = 1;
    public static final int ADD_COMMENT_TYPE_CHILD = 2;
    public static final int ADD_COMMENT_TYPE_CHILD_TO_CHILD = 3;
    public static final int ADD_COMMENT_TYPE_MAIN = 1;
    @NotNull
    public static final String ARGS_VIDEO_COMMENT_ID = "args_video_comment_id";
    @NotNull
    public static final String ARGS_VIDEO_COMMUNITY_USER_ID = "args_video_community_user_id";
    @NotNull
    public static final String ARGS_VIDEO_ID = "args_video_id";
    @NotNull
    public static final String ARGS_VIDEO_IS_AUTHOR = "args_video_is_author";
    @NotNull
    public static final String ARGS_VIDEO_TYPE = "args_video_type";
    public static final Companion Companion = new Companion(null);
    private Set<Integer> addCommentSet;
    private CommentModelServiceImpl commentModelService;
    private boolean isAuthor;
    private PopupWindowService mPopupWindowService;
    private int replyCommentId;
    private int replyCommentPosition;
    private PQueryComment replyData;
    private int requestLastVideoId;
    private boolean showCommentInfo;
    private int videoCommentId;
    private int videoId;
    private int loadPageSize = 20;
    private int videoType = 1;
    private int communityUserId = -1;
    private int addCommentType = 1;

    public static final /* synthetic */ PopupWindowService access$getMPopupWindowService$p(VideoCommentViewPresenter videoCommentViewPresenter) {
        PopupWindowService popupWindowService = videoCommentViewPresenter.mPopupWindowService;
        if (popupWindowService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPopupWindowService");
        }
        return popupWindowService;
    }

    public static final /* synthetic */ VideoCommentContract.View access$getMRootView$p(VideoCommentViewPresenter videoCommentViewPresenter) {
        return (VideoCommentContract.View) videoCommentViewPresenter.mRootView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoCommentViewPresenter(@NotNull VideoCommentContract.Model model, @NotNull VideoCommentContract.View rootView) {
        super(model, rootView);
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Object convertServiceForUri = ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri, "ARouterUtils.convertServ…ent.POPUP_WINDOW_SERVICE)");
        this.mPopupWindowService = (PopupWindowService) convertServiceForUri;
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m104d2 = {"Lcom/seven/movie/comment/view/presenter/VideoCommentViewPresenter$Companion;", "", "()V", "ADD_COMMENT_STATUS_FAIL", "", "ADD_COMMENT_STATUS_SUCCESS", "ADD_COMMENT_TYPE_CHILD", "ADD_COMMENT_TYPE_CHILD_TO_CHILD", "ADD_COMMENT_TYPE_MAIN", "ARGS_VIDEO_COMMENT_ID", "", "ARGS_VIDEO_COMMUNITY_USER_ID", "ARGS_VIDEO_ID", "ARGS_VIDEO_IS_AUTHOR", "ARGS_VIDEO_TYPE", "module_comment_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final int getLoadPageSize() {
        return this.loadPageSize;
    }

    public final void setLoadPageSize(int i) {
        this.loadPageSize = i;
    }

    public final int getVideoType() {
        return this.videoType;
    }

    public final void setVideoType(int i) {
        this.videoType = i;
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(@Nullable Bundle bundle) {
        this.addCommentSet = new LinkedHashSet();
        this.mPageEngine.newBuilder().setPageSize(this.loadPageSize).builder();
        this.commentModelService = new CommentModelServiceImpl();
        this.videoCommentId = bundle != null ? bundle.getInt("args_video_comment_id") : 0;
        this.videoId = bundle != null ? bundle.getInt("args_video_id") : 0;
        this.videoType = bundle != null ? bundle.getInt("args_video_type") : 1;
        this.isAuthor = bundle != null ? bundle.getBoolean(ARGS_VIDEO_IS_AUTHOR) : false;
        this.communityUserId = bundle != null ? bundle.getInt(ARGS_VIDEO_COMMUNITY_USER_ID) : -1;
        super.init(bundle);
        Timber.Tree tag = Timber.tag("Comment");
        tag.mo18i("videoId: " + this.videoId + ", videoType: " + this.videoType, new Object[0]);
        addClickListener();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @NotNull
    protected BaseQuickAdapter<?, ?> providerAdapter() {
        return new ExpandableCommentAdapter(new ArrayList());
    }

    private final void addClickListener() {
        BaseQuickAdapter mAdapter = this.mAdapter;
        Intrinsics.checkNotNullExpressionValue(mAdapter, "mAdapter");
        mAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.seven.movie.comment.view.presenter.VideoCommentViewPresenter$addClickListener$1
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(final BaseQuickAdapter<Object, BaseViewHolder> adapter, View view, final int i) {
                int i2;
                CommentModelServiceImpl commentModelServiceImpl;
                int i3;
                CommentModelServiceImpl commentModelServiceImpl2;
                PQueryComment pQueryComment;
                PQueryComment pQueryComment2;
                PQueryComment pQueryComment3;
                Intrinsics.checkNotNullExpressionValue(view, "view");
                int id = view.getId();
                if (id == C3932R.C3937id.ll_item_comment_reply_extends) {
                    Intrinsics.checkNotNullExpressionValue(adapter, "adapter");
                    Object obj = adapter.getData().get(i);
                    if (obj != null) {
                        CommentExtends commentExtends = (CommentExtends) obj;
                        int currentExpandCount = (i - commentExtends.getCurrentExpandCount()) - 1;
                        Object obj2 = adapter.getData().get(currentExpandCount);
                        if (obj2 != null) {
                            CommentItem commentItem = (CommentItem) obj2;
                            if (!commentExtends.hasExpand()) {
                                adapter.collapse(currentExpandCount, true);
                                commentExtends.collapse();
                                adapter.notifyItemRangeChanged(currentExpandCount + 1, 1);
                            } else if (commentExtends.getLoadFinish()) {
                                adapter.expand(currentExpandCount, true);
                                int size = commentItem.getSubItems().size();
                                commentExtends.addAllCount(size);
                                adapter.notifyItemRangeChanged(currentExpandCount + size + 1, 1);
                            } else {
                                VideoCommentViewPresenter.this.loadChildComment(commentExtends, commentItem, i);
                            }
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.comment.view.entity.CommentItem");
                        }
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.comment.view.entity.CommentExtends");
                    }
                } else {
                    Integer num = null;
                    if (id == C3932R.C3937id.ll_item_comment_content) {
                        Intrinsics.checkNotNullExpressionValue(adapter, "adapter");
                        Object obj3 = adapter.getData().get(i);
                        if (obj3 != null) {
                            CommentItem commentItem2 = (CommentItem) obj3;
                            VideoCommentViewPresenter.this.replyData = commentItem2.getComment();
                            pQueryComment3 = VideoCommentViewPresenter.this.replyData;
                            String nickName = pQueryComment3 != null ? pQueryComment3.getNickName() : null;
                            VideoCommentViewPresenter.access$getMRootView$p(VideoCommentViewPresenter.this).showInput("回复 " + nickName, 2);
                            VideoCommentViewPresenter videoCommentViewPresenter = VideoCommentViewPresenter.this;
                            PQueryComment comment = commentItem2.getComment();
                            if (comment != null) {
                                num = Integer.valueOf(comment.getId());
                            }
                            Intrinsics.checkNotNull(num);
                            videoCommentViewPresenter.replyCommentId = num.intValue();
                            VideoCommentViewPresenter.this.replyCommentPosition = i;
                            return;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.comment.view.entity.CommentItem");
                    } else if (id == C3932R.C3937id.ll_item_comment_child_content) {
                        Intrinsics.checkNotNullExpressionValue(adapter, "adapter");
                        Object obj4 = adapter.getData().get(i);
                        if (obj4 != null) {
                            VideoCommentViewPresenter.this.replyData = ((CommentChildItem) obj4).getComment();
                            pQueryComment = VideoCommentViewPresenter.this.replyData;
                            String nickName2 = pQueryComment != null ? pQueryComment.getNickName() : null;
                            VideoCommentViewPresenter.access$getMRootView$p(VideoCommentViewPresenter.this).showInput("回复 " + nickName2, 3);
                            VideoCommentViewPresenter videoCommentViewPresenter2 = VideoCommentViewPresenter.this;
                            pQueryComment2 = videoCommentViewPresenter2.replyData;
                            if (pQueryComment2 != null) {
                                num = Integer.valueOf(pQueryComment2.getId());
                            }
                            Intrinsics.checkNotNull(num);
                            videoCommentViewPresenter2.replyCommentId = num.intValue();
                            VideoCommentViewPresenter.this.replyCommentPosition = i;
                            return;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.comment.view.entity.CommentChildItem");
                    } else if (id == C3932R.C3937id.ll_item_comment_report) {
                        if (view.getTag().equals("delete")) {
                            QQueryComment qQueryComment = new QQueryComment();
                            Intrinsics.checkNotNullExpressionValue(adapter, "adapter");
                            Object obj5 = adapter.getData().get(i);
                            if (obj5 != null) {
                                qQueryComment.setBusinessType(VideoCommentViewPresenter.this.getVideoType());
                                PQueryComment comment2 = ((CommentItem) obj5).getComment();
                                if (comment2 != null) {
                                    num = Integer.valueOf(comment2.getId());
                                }
                                qQueryComment.setId(num);
                                i3 = VideoCommentViewPresenter.this.videoId;
                                qQueryComment.setVodId(Integer.valueOf(i3));
                                VideoCommentViewPresenter.access$getMRootView$p(VideoCommentViewPresenter.this).showLoadingView();
                                commentModelServiceImpl2 = VideoCommentViewPresenter.this.commentModelService;
                                if (commentModelServiceImpl2 != null) {
                                    commentModelServiceImpl2.deleteComment(qQueryComment, new NetModelCallback<Boolean>() { // from class: com.seven.movie.comment.view.presenter.VideoCommentViewPresenter$addClickListener$1.1
                                        @Override // com.seven.movie.commonservice.common.NetModelCallback
                                        public /* synthetic */ void onError(Throwable th) {
                                            NetModelCallback.CC.$default$onError(this, th);
                                        }

                                        @Override // com.seven.movie.commonservice.common.NetModelCallback
                                        public /* synthetic */ void onFail(String str, String str2) {
                                            NetModelCallback.CC.$default$onFail(this, str, str2);
                                        }

                                        public void onSuccess(@Nullable Boolean bool) {
                                            Set set;
                                            if (VideoCommentViewPresenter.access$getMRootView$p(VideoCommentViewPresenter.this) != null) {
                                                VideoCommentViewPresenter.access$getMRootView$p(VideoCommentViewPresenter.this).hiddenLoading();
                                                VideoCommentViewPresenter.this.requestLastVideoId = 0;
                                                set = VideoCommentViewPresenter.this.addCommentSet;
                                                if (set != null) {
                                                    set.clear();
                                                }
                                                VideoCommentViewPresenter.this.loadData(1);
                                            }
                                        }

                                        @Override // com.seven.movie.commonservice.common.NetModelCallback
                                        public void onFail(@Nullable String str) {
                                            if (VideoCommentViewPresenter.access$getMRootView$p(VideoCommentViewPresenter.this) != null) {
                                                VideoCommentViewPresenter.access$getMRootView$p(VideoCommentViewPresenter.this).hiddenLoading();
                                            }
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.comment.view.entity.CommentItem");
                        }
                        PopupWindowService access$getMPopupWindowService$p = VideoCommentViewPresenter.access$getMPopupWindowService$p(VideoCommentViewPresenter.this);
                        if (access$getMPopupWindowService$p != null) {
                            AppManager appManager = AppManager.getAppManager();
                            Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
                            access$getMPopupWindowService$p.centerPopupConfirm(appManager.getTopActivity(), "确认举报评论？", new OnConfirm() { // from class: com.seven.movie.comment.view.presenter.VideoCommentViewPresenter$addClickListener$1.2
                                @Override // com.seven.movie.commonservice.lvideo.service.OnConfirm
                                public final void onConfirm() {
                                    BaseQuickAdapter adapter2 = adapter;
                                    Intrinsics.checkNotNullExpressionValue(adapter2, "adapter");
                                    Object obj6 = adapter2.getData().get(i);
                                    if (obj6 != null) {
                                        PQueryComment comment3 = ((CommentItem) obj6).getComment();
                                        Integer valueOf = comment3 != null ? Integer.valueOf(comment3.getId()) : null;
                                        VideoCommentViewPresenter videoCommentViewPresenter3 = VideoCommentViewPresenter.this;
                                        Intrinsics.checkNotNull(valueOf);
                                        videoCommentViewPresenter3.reportComment(valueOf.intValue());
                                        return;
                                    }
                                    throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.comment.view.entity.CommentItem");
                                }
                            });
                        }
                    } else if (id == C3932R.C3937id.ll_item_comment_child_report) {
                        if (view.getTag().equals("delete")) {
                            QQueryComment qQueryComment2 = new QQueryComment();
                            Intrinsics.checkNotNullExpressionValue(adapter, "adapter");
                            Object obj6 = adapter.getData().get(i);
                            if (obj6 != null) {
                                qQueryComment2.setBusinessType(VideoCommentViewPresenter.this.getVideoType());
                                PQueryComment comment3 = ((CommentChildItem) obj6).getComment();
                                if (comment3 != null) {
                                    num = Integer.valueOf(comment3.getId());
                                }
                                qQueryComment2.setId(num);
                                i2 = VideoCommentViewPresenter.this.videoId;
                                qQueryComment2.setVodId(Integer.valueOf(i2));
                                VideoCommentViewPresenter.access$getMRootView$p(VideoCommentViewPresenter.this).showLoadingView();
                                commentModelServiceImpl = VideoCommentViewPresenter.this.commentModelService;
                                if (commentModelServiceImpl != null) {
                                    commentModelServiceImpl.deleteComment(qQueryComment2, new NetModelCallback<Boolean>() { // from class: com.seven.movie.comment.view.presenter.VideoCommentViewPresenter$addClickListener$1.3
                                        @Override // com.seven.movie.commonservice.common.NetModelCallback
                                        public /* synthetic */ void onError(Throwable th) {
                                            NetModelCallback.CC.$default$onError(this, th);
                                        }

                                        @Override // com.seven.movie.commonservice.common.NetModelCallback
                                        public /* synthetic */ void onFail(String str, String str2) {
                                            NetModelCallback.CC.$default$onFail(this, str, str2);
                                        }

                                        public void onSuccess(@Nullable Boolean bool) {
                                            if (VideoCommentViewPresenter.access$getMRootView$p(VideoCommentViewPresenter.this) != null) {
                                                VideoCommentViewPresenter.access$getMRootView$p(VideoCommentViewPresenter.this).hiddenLoading();
                                                VideoCommentViewPresenter.this.requestLastVideoId = 0;
                                                VideoCommentViewPresenter.this.loadData(1);
                                            }
                                        }

                                        @Override // com.seven.movie.commonservice.common.NetModelCallback
                                        public void onFail(@Nullable String str) {
                                            if (VideoCommentViewPresenter.access$getMRootView$p(VideoCommentViewPresenter.this) != null) {
                                                VideoCommentViewPresenter.access$getMRootView$p(VideoCommentViewPresenter.this).hiddenLoading();
                                            }
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.comment.view.entity.CommentChildItem");
                        }
                        PopupWindowService access$getMPopupWindowService$p2 = VideoCommentViewPresenter.access$getMPopupWindowService$p(VideoCommentViewPresenter.this);
                        if (access$getMPopupWindowService$p2 != null) {
                            AppManager appManager2 = AppManager.getAppManager();
                            Intrinsics.checkNotNullExpressionValue(appManager2, "AppManager.getAppManager()");
                            access$getMPopupWindowService$p2.centerPopupConfirm(appManager2.getTopActivity(), "确认举报评论？", new OnConfirm() { // from class: com.seven.movie.comment.view.presenter.VideoCommentViewPresenter$addClickListener$1.4
                                @Override // com.seven.movie.commonservice.lvideo.service.OnConfirm
                                public void onConfirm() {
                                    BaseQuickAdapter adapter2 = adapter;
                                    Intrinsics.checkNotNullExpressionValue(adapter2, "adapter");
                                    Object obj7 = adapter2.getData().get(i);
                                    if (obj7 != null) {
                                        PQueryComment comment4 = ((CommentChildItem) obj7).getComment();
                                        Integer valueOf = comment4 != null ? Integer.valueOf(comment4.getId()) : null;
                                        VideoCommentViewPresenter videoCommentViewPresenter3 = VideoCommentViewPresenter.this;
                                        Intrinsics.checkNotNull(valueOf);
                                        videoCommentViewPresenter3.reportComment(valueOf.intValue());
                                        return;
                                    }
                                    throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.comment.view.entity.CommentChildItem");
                                }
                            });
                        }
                    } else if (id == C3932R.C3937id.ll_item_comment_is_like) {
                        Intrinsics.checkNotNullExpressionValue(adapter, "adapter");
                        Object obj7 = adapter.getData().get(i);
                        if (obj7 != null) {
                            CommentItem commentItem3 = (CommentItem) obj7;
                            PQueryComment comment4 = commentItem3.getComment();
                            if (comment4 != null) {
                                num = Integer.valueOf(comment4.getId());
                            }
                            VideoCommentViewPresenter videoCommentViewPresenter3 = VideoCommentViewPresenter.this;
                            Intrinsics.checkNotNull(num);
                            int intValue = num.intValue();
                            PQueryComment comment5 = commentItem3.getComment();
                            Intrinsics.checkNotNull(comment5);
                            videoCommentViewPresenter3.likeComment(intValue, comment5, i);
                            return;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.comment.view.entity.CommentItem");
                    } else if (id == C3932R.C3937id.ll_item_comment_child_is_like) {
                        Intrinsics.checkNotNullExpressionValue(adapter, "adapter");
                        Object obj8 = adapter.getData().get(i);
                        if (obj8 != null) {
                            CommentChildItem commentChildItem = (CommentChildItem) obj8;
                            PQueryComment comment6 = commentChildItem.getComment();
                            if (comment6 != null) {
                                num = Integer.valueOf(comment6.getId());
                            }
                            VideoCommentViewPresenter videoCommentViewPresenter4 = VideoCommentViewPresenter.this;
                            Intrinsics.checkNotNull(num);
                            int intValue2 = num.intValue();
                            PQueryComment comment7 = commentChildItem.getComment();
                            Intrinsics.checkNotNull(comment7);
                            videoCommentViewPresenter4.likeComment(intValue2, comment7, i);
                            return;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.comment.view.entity.CommentChildItem");
                    }
                }
            }
        });
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @Nullable
    protected Observable<?> exePageRequest() {
        QQueryComment qQueryComment = new QQueryComment();
        qQueryComment.setId(Integer.valueOf(this.videoCommentId));
        qQueryComment.setBusinessType(this.videoType);
        qQueryComment.setVodId(Integer.valueOf(this.videoId));
        qQueryComment.setLastId(Integer.valueOf(this.requestLastVideoId));
        this.mPageEngine.setParam(qQueryComment);
        CommentModelServiceImpl commentModelServiceImpl = this.commentModelService;
        if (commentModelServiceImpl == null) {
            return null;
        }
        BasePageReq<QQueryComment> basePageReq = this.mPageEngine.getmPage();
        if (basePageReq != null) {
            return commentModelServiceImpl.queryComment(basePageReq);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commonservice.api.BasePageReq<com.seven.movie.commonservice.comment.bean.QQueryComment>");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public void loadPageEnd() {
        super.loadPageEnd();
        BaseQuickAdapter mAdapter = this.mAdapter;
        Intrinsics.checkNotNullExpressionValue(mAdapter, "mAdapter");
        if (mAdapter.getData().isEmpty()) {
            this.mStatusViewUse.showNoNextPage(4);
        } else {
            this.mStatusViewUse.showNoNextPage(5);
        }
        if (this.videoCommentId != 0) {
            this.mAdapter.expandAll();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Nullable
    public List<MultiItemEntity> convertPageData(@NotNull List<PQueryComment> l) {
        Intrinsics.checkNotNullParameter(l, "l");
        ArrayList arrayList = new ArrayList();
        if (l.isEmpty()) {
            this.showCommentInfo = true;
            ((VideoCommentContract.View) this.mRootView).showCommentInfo(0);
            return arrayList;
        }
        for (PQueryComment pQueryComment : l) {
            Set<Integer> set = this.addCommentSet;
            Boolean valueOf = set != null ? Boolean.valueOf(set.contains(Integer.valueOf(pQueryComment.getId()))) : null;
            Intrinsics.checkNotNull(valueOf);
            if (!valueOf.booleanValue()) {
                CommentItem commentItem = new CommentItem();
                commentItem.setComment(pQueryComment);
                PQueryComment comment = commentItem.getComment();
                if (comment != null) {
                    comment.setUp(this.isAuthor);
                }
                PQueryComment comment2 = commentItem.getComment();
                if (comment2 != null) {
                    comment2.setCommunityUserId(this.communityUserId);
                }
                PQueryComment childComment = pQueryComment.getChildComment();
                if (childComment != null) {
                    CommentChildItem commentChildItem = new CommentChildItem();
                    commentChildItem.setComment(childComment);
                    PQueryComment comment3 = commentChildItem.getComment();
                    if (comment3 != null) {
                        comment3.setUp(this.isAuthor);
                    }
                    PQueryComment comment4 = commentChildItem.getComment();
                    if (comment4 != null) {
                        comment4.setCommunityUserId(this.communityUserId);
                    }
                    commentItem.addSubItem(0, commentChildItem);
                }
                arrayList.add(commentItem);
                if (pQueryComment.getChildCommentCount() != 0) {
                    CommentExtends commentExtends = new CommentExtends();
                    commentExtends.setCommentExtendsCount(pQueryComment.getChildCommentCount());
                    if (childComment != null) {
                        commentExtends.setExtendsStatus(2);
                        commentExtends.setCurrentExpandCount(pQueryComment.getChildCommentCount());
                    }
                    QQueryComment qQueryComment = new QQueryComment();
                    qQueryComment.setId(Integer.valueOf(pQueryComment.getId()));
                    qQueryComment.setBusinessType(this.videoType);
                    qQueryComment.setVodId(Integer.valueOf(this.videoId));
                    commentExtends.setRequestData(qQueryComment);
                    arrayList.add(commentExtends);
                }
                this.requestLastVideoId = pQueryComment.getId();
                if (!this.showCommentInfo) {
                    this.showCommentInfo = true;
                    ((VideoCommentContract.View) this.mRootView).showCommentInfo(pQueryComment.getCommentCount());
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadChildComment(final CommentExtends commentExtends, final CommentItem commentItem, final int i) {
        commentExtends.setLoadingCommentStatus(1);
        this.mAdapter.notifyItemRangeChanged(i, 1);
        commentExtends.nextPage();
        CommentModelServiceImpl commentModelServiceImpl = this.commentModelService;
        if (commentModelServiceImpl != null) {
            BasePageReq<QQueryComment> request = commentExtends.getRequest();
            Intrinsics.checkNotNull(request);
            commentModelServiceImpl.queryChildComment(request, new NetModelCallback<List<PQueryComment>>() { // from class: com.seven.movie.comment.view.presenter.VideoCommentViewPresenter$loadChildComment$1
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onFail(String str, String str2) {
                    NetModelCallback.CC.$default$onFail(this, str, str2);
                }

                public void onSuccess(@Nullable List<PQueryComment> list) {
                    BaseQuickAdapter mAdapter;
                    BaseQuickAdapter baseQuickAdapter;
                    Set set;
                    int i2;
                    boolean z;
                    BaseQuickAdapter baseQuickAdapter2;
                    commentExtends.setLoadingCommentStatus(2);
                    if (ArrayUtils.isEmpty(list)) {
                        baseQuickAdapter2 = ((HLWBasePagePresenter) VideoCommentViewPresenter.this).mAdapter;
                        baseQuickAdapter2.notifyItemRangeChanged(i, 1);
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    Intrinsics.checkNotNull(list);
                    for (PQueryComment pQueryComment : list) {
                        set = VideoCommentViewPresenter.this.addCommentSet;
                        Boolean valueOf = set != null ? Boolean.valueOf(set.contains(Integer.valueOf(pQueryComment.getId()))) : null;
                        Intrinsics.checkNotNull(valueOf);
                        if (!valueOf.booleanValue()) {
                            i2 = VideoCommentViewPresenter.this.communityUserId;
                            pQueryComment.setCommunityUserId(i2);
                            z = VideoCommentViewPresenter.this.isAuthor;
                            pQueryComment.setUp(z);
                            CommentChildItem commentChildItem = new CommentChildItem();
                            commentChildItem.setComment(pQueryComment);
                            arrayList.add(commentChildItem);
                            commentItem.addSubItem(commentChildItem);
                            commentExtends.setLastVideoId(pQueryComment.getId());
                        }
                    }
                    if (!commentItem.isExpanded()) {
                        commentItem.setExpanded(true);
                    }
                    mAdapter = ((HLWBasePagePresenter) VideoCommentViewPresenter.this).mAdapter;
                    Intrinsics.checkNotNullExpressionValue(mAdapter, "mAdapter");
                    mAdapter.getData().addAll(i, arrayList);
                    commentExtends.addExpandCount(arrayList.size());
                    baseQuickAdapter = ((HLWBasePagePresenter) VideoCommentViewPresenter.this).mAdapter;
                    baseQuickAdapter.notifyDataSetChanged();
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(@Nullable String str) {
                    BaseQuickAdapter baseQuickAdapter;
                    commentExtends.setLoadingCommentStatus(1);
                    baseQuickAdapter = ((HLWBasePagePresenter) VideoCommentViewPresenter.this).mAdapter;
                    baseQuickAdapter.notifyItemRangeChanged(i, 1);
                }
            });
        }
    }

    private final void addReplyComment(int i, final String str, final int i2) {
        QSubmitComment qSubmitComment = new QSubmitComment();
        qSubmitComment.setBusinessType(this.videoType);
        qSubmitComment.setVodId(this.videoId);
        qSubmitComment.setId(i);
        qSubmitComment.setContent(str);
        PopupWindowService popupWindowService = this.mPopupWindowService;
        if (popupWindowService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPopupWindowService");
        }
        if (popupWindowService != null) {
            AppManager appManager = AppManager.getAppManager();
            Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
            popupWindowService.showLoading(appManager.getTopActivity());
        }
        CommentModelServiceImpl commentModelServiceImpl = this.commentModelService;
        if (commentModelServiceImpl != null) {
            commentModelServiceImpl.submitComment(qSubmitComment, new NetModelCallback<PSubmitComment>() { // from class: com.seven.movie.comment.view.presenter.VideoCommentViewPresenter$addReplyComment$1
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onFail(String str2, String str3) {
                    NetModelCallback.CC.$default$onFail(this, str2, str3);
                }

                public void onSuccess(@Nullable PSubmitComment pSubmitComment) {
                    Set set;
                    PopupWindowService access$getMPopupWindowService$p = VideoCommentViewPresenter.access$getMPopupWindowService$p(VideoCommentViewPresenter.this);
                    if (access$getMPopupWindowService$p != null) {
                        access$getMPopupWindowService$p.hiddenLoading();
                    }
                    VideoCommentViewPresenter videoCommentViewPresenter = VideoCommentViewPresenter.this;
                    String str2 = str;
                    Integer num = null;
                    Integer valueOf = pSubmitComment != null ? Integer.valueOf(pSubmitComment.getId()) : null;
                    Intrinsics.checkNotNull(valueOf);
                    videoCommentViewPresenter.notifyCommentUI(str2, valueOf.intValue(), i2);
                    set = VideoCommentViewPresenter.this.addCommentSet;
                    if (set != null) {
                        if (pSubmitComment != null) {
                            num = Integer.valueOf(pSubmitComment.getId());
                        }
                        Intrinsics.checkNotNull(num);
                        set.add(num);
                    }
                    VideoCommentViewPresenter.access$getMRootView$p(VideoCommentViewPresenter.this).showAddCommentResult(1);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(@Nullable String str2) {
                    PopupWindowService access$getMPopupWindowService$p = VideoCommentViewPresenter.access$getMPopupWindowService$p(VideoCommentViewPresenter.this);
                    if (access$getMPopupWindowService$p != null) {
                        access$getMPopupWindowService$p.hiddenLoading();
                    }
                    VideoCommentViewPresenter.access$getMRootView$p(VideoCommentViewPresenter.this).showAddCommentResult(2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyCommentUI(String str, int i, int i2) {
        PQueryComment comment;
        int i3 = this.addCommentType;
        if (i3 == 1) {
            CommentItem createReplyMainComment = createReplyMainComment(str, i);
            BaseQuickAdapter mAdapter = this.mAdapter;
            Intrinsics.checkNotNullExpressionValue(mAdapter, "mAdapter");
            if (mAdapter.getData().size() == 0) {
                BaseQuickAdapter mAdapter2 = this.mAdapter;
                Intrinsics.checkNotNullExpressionValue(mAdapter2, "mAdapter");
                mAdapter2.getData().add(0, createReplyMainComment);
                this.mAdapter.notifyDataSetChanged();
                ((VideoCommentContract.View) this.mRootView).hiddenLoading();
                return;
            }
            BaseQuickAdapter mAdapter3 = this.mAdapter;
            Intrinsics.checkNotNullExpressionValue(mAdapter3, "mAdapter");
            mAdapter3.getData().add(0, createReplyMainComment);
            BaseQuickAdapter mAdapter4 = this.mAdapter;
            Intrinsics.checkNotNullExpressionValue(mAdapter4, "mAdapter");
            mAdapter4.notifyItemRangeChanged(0, mAdapter4.getData().size());
        } else if (i3 == 2) {
            BaseQuickAdapter mAdapter5 = this.mAdapter;
            Intrinsics.checkNotNullExpressionValue(mAdapter5, "mAdapter");
            Object obj = mAdapter5.getData().get(i2);
            if (obj != null) {
                CommentItem commentItem = (CommentItem) obj;
                int size = commentItem.getSubItems().size();
                if (size == 0 && (comment = commentItem.getComment()) != null && comment.getChildCommentCount() == 0) {
                    CommentExtends commentExtends = new CommentExtends();
                    commentExtends.setCommentExtendsCount(0);
                    QQueryComment qQueryComment = new QQueryComment();
                    PQueryComment pQueryComment = this.replyData;
                    qQueryComment.setId(pQueryComment != null ? Integer.valueOf(pQueryComment.getId()) : null);
                    qQueryComment.setBusinessType(this.videoType);
                    qQueryComment.setVodId(Integer.valueOf(this.videoId));
                    commentExtends.setRequestData(qQueryComment);
                    BaseQuickAdapter mAdapter6 = this.mAdapter;
                    Intrinsics.checkNotNullExpressionValue(mAdapter6, "mAdapter");
                    int i4 = i2 + 1;
                    mAdapter6.getData().add(i4, commentExtends);
                    this.mAdapter.notifyItemRangeInserted(i4, 1);
                }
                int i5 = commentItem.isExpanded() ? size + i2 + 1 : i2 + 1;
                BaseQuickAdapter mAdapter7 = this.mAdapter;
                Intrinsics.checkNotNullExpressionValue(mAdapter7, "mAdapter");
                Object obj2 = mAdapter7.getData().get(i5);
                if (obj2 != null) {
                    CommentExtends commentExtends2 = (CommentExtends) obj2;
                    CommentChildItem createReplyChildComment = createReplyChildComment(str, i);
                    commentItem.addSubItem(0, createReplyChildComment);
                    commentExtends2.addReplyComment();
                    List<CommentChildItem> subItems = commentItem.getSubItems();
                    int size2 = subItems.size();
                    if (commentItem.isExpanded()) {
                        BaseQuickAdapter mAdapter8 = this.mAdapter;
                        Intrinsics.checkNotNullExpressionValue(mAdapter8, "mAdapter");
                        int i6 = i2 + 1;
                        mAdapter8.getData().add(i6, createReplyChildComment);
                        commentExtends2.showChildLine();
                        this.mAdapter.notifyItemRangeInserted(i6, 1);
                        return;
                    }
                    commentItem.setExpanded(true);
                    BaseQuickAdapter mAdapter9 = this.mAdapter;
                    Intrinsics.checkNotNullExpressionValue(mAdapter9, "mAdapter");
                    List data = mAdapter9.getData();
                    int i7 = i2 + 1;
                    Intrinsics.checkNotNullExpressionValue(subItems, "subItems");
                    data.addAll(i7, subItems);
                    commentExtends2.addExpandCount(size2);
                    this.mAdapter.notifyItemRangeInserted(i7, 1);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.comment.view.entity.CommentExtends");
            }
            throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.comment.view.entity.CommentItem");
        } else if (i3 == 3) {
            int i8 = i2 - 1;
            while (true) {
                if (i8 < 0) {
                    i8 = 0;
                    break;
                }
                BaseQuickAdapter mAdapter10 = this.mAdapter;
                Intrinsics.checkNotNullExpressionValue(mAdapter10, "mAdapter");
                if (mAdapter10.getData().get(i8) instanceof CommentItem) {
                    break;
                }
                i8--;
            }
            BaseQuickAdapter mAdapter11 = this.mAdapter;
            Intrinsics.checkNotNullExpressionValue(mAdapter11, "mAdapter");
            Object obj3 = mAdapter11.getData().get(i8);
            if (obj3 != null) {
                CommentItem commentItem2 = (CommentItem) obj3;
                CommentChildItem createReplyChildComment2 = createReplyChildComment(str, i);
                int size3 = commentItem2.getSubItems().size() + i8 + 1;
                BaseQuickAdapter mAdapter12 = this.mAdapter;
                Intrinsics.checkNotNullExpressionValue(mAdapter12, "mAdapter");
                Object obj4 = mAdapter12.getData().get(size3);
                if (obj4 != null) {
                    CommentExtends commentExtends3 = (CommentExtends) obj4;
                    commentItem2.addSubItem(createReplyChildComment2);
                    BaseQuickAdapter mAdapter13 = this.mAdapter;
                    Intrinsics.checkNotNullExpressionValue(mAdapter13, "mAdapter");
                    mAdapter13.getData().add(size3, createReplyChildComment2);
                    commentExtends3.addReplyComment();
                    commentExtends3.showChildLine();
                    this.mAdapter.notifyItemRangeChanged(size3, 1);
                    this.mAdapter.notifyItemRangeChanged(size3 + 1, 1);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.comment.view.entity.CommentExtends");
            }
            throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.comment.view.entity.CommentItem");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reportComment(int i) {
        CommentModelServiceImpl commentModelServiceImpl = this.commentModelService;
        if (commentModelServiceImpl != null) {
            commentModelServiceImpl.reportComment(i, new NetModelCallback<PReportComment>() { // from class: com.seven.movie.comment.view.presenter.VideoCommentViewPresenter$reportComment$1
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

                public void onSuccess(@Nullable PReportComment pReportComment) {
                    ToastUtils.showShort("举报成功");
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void likeComment(int i, final PQueryComment pQueryComment, final int i2) {
        pQueryComment.likeComment();
        this.mAdapter.notifyItemRangeChanged(i2, 1);
        CommentModelServiceImpl commentModelServiceImpl = this.commentModelService;
        if (commentModelServiceImpl != null) {
            commentModelServiceImpl.likeComment(i, new NetModelCallback<PLikeComment>() { // from class: com.seven.movie.comment.view.presenter.VideoCommentViewPresenter$likeComment$1
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onFail(String str, String str2) {
                    NetModelCallback.CC.$default$onFail(this, str, str2);
                }

                public void onSuccess(@Nullable PLikeComment pLikeComment) {
                    BaseQuickAdapter baseQuickAdapter;
                    Boolean valueOf = pLikeComment != null ? Boolean.valueOf(pLikeComment.isOperate()) : null;
                    Intrinsics.checkNotNull(valueOf);
                    if (!valueOf.booleanValue()) {
                        ToastUtils.showShort("该操作过于频繁！");
                        pQueryComment.likeComment();
                        baseQuickAdapter = ((HLWBasePagePresenter) VideoCommentViewPresenter.this).mAdapter;
                        baseQuickAdapter.notifyItemRangeChanged(i2, 1);
                    }
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(@Nullable String str) {
                    BaseQuickAdapter baseQuickAdapter;
                    pQueryComment.likeComment();
                    baseQuickAdapter = ((HLWBasePagePresenter) VideoCommentViewPresenter.this).mAdapter;
                    baseQuickAdapter.notifyItemRangeChanged(i2, 1);
                }
            });
        }
    }

    private final List<CommentChildItem> addChildItem() {
        ArrayList arrayList = new ArrayList();
        CommentChildItem commentChildItem = new CommentChildItem();
        commentChildItem.setComment(createContent("", "lisi", "提供视频服务接口", System.currentTimeMillis(), 20, 0));
        CommentChildItem commentChildItem2 = new CommentChildItem();
        commentChildItem2.setComment(createContent("", "wuangwu", "提供视频服务接口提供视频服务接口", System.currentTimeMillis(), 40, 0));
        arrayList.add(commentChildItem);
        arrayList.add(commentChildItem2);
        return arrayList;
    }

    private final CommentChildItem addSingleChildItem() {
        CommentChildItem commentChildItem = new CommentChildItem();
        commentChildItem.setComment(createContent("", "wuliu", "提供视频服务接口提供视频服务接口提供视频服务接口", System.currentTimeMillis(), 70, 0));
        return commentChildItem;
    }

    private final CommentChildItem addReplyChildItem() {
        CommentChildItem commentChildItem = new CommentChildItem();
        commentChildItem.setComment(createContent("", "qqqqq", "视频服务文档", System.currentTimeMillis(), 11, 0));
        return commentChildItem;
    }

    private final CommentChildItem addReplyChild2ChildItem() {
        CommentChildItem commentChildItem = new CommentChildItem();
        commentChildItem.setComment(createContent("", "aaaa", "视频服务视频服务视频服务", System.currentTimeMillis(), 22, 0));
        return commentChildItem;
    }

    private final PQueryComment createContent(String str, String str2, String str3, long j, int i, int i2) {
        PQueryComment pQueryComment = new PQueryComment();
        pQueryComment.setAvatarUrl(str);
        pQueryComment.setNickName(str2);
        pQueryComment.setContent(str3);
        pQueryComment.setCreateTime(j);
        pQueryComment.setLikeNum(i);
        pQueryComment.setCommentCount(i2);
        return pQueryComment;
    }

    private final PQueryComment createReplyComment(String str, int i) {
        String str2;
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        SessionUser sessionUser = sessionManager.getSessionUser();
        PQueryComment pQueryComment = new PQueryComment();
        String str3 = null;
        String avatarPath = sessionUser != null ? sessionUser.getAvatarPath() : null;
        Intrinsics.checkNotNull(avatarPath);
        pQueryComment.setAvatarUrl(avatarPath);
        if (sessionUser != null) {
            str3 = sessionUser.getNickName();
        }
        Intrinsics.checkNotNullExpressionValue(str3, "sessionUser?.nickName");
        pQueryComment.setNickName(str3);
        pQueryComment.setContent(str);
        pQueryComment.setCreateTime(System.currentTimeMillis());
        pQueryComment.setLikeNum(0);
        pQueryComment.setCommentCount(0);
        pQueryComment.setId(i);
        SessionManager sessionManager2 = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager2, "MMKVSessionManager.getDefault()");
        pQueryComment.setUserId(sessionManager2.getUserId());
        pQueryComment.setUp(this.isAuthor);
        pQueryComment.setCommunityUserId(this.communityUserId);
        if (this.addCommentType == 3) {
            PQueryComment pQueryComment2 = this.replyData;
            if (pQueryComment2 == null || (str2 = pQueryComment2.getNickName()) == null) {
                str2 = "";
            }
            pQueryComment.setToNickName(str2);
        }
        return pQueryComment;
    }

    private final CommentItem createReplyMainComment(String str, int i) {
        Integer vipType;
        CommentItem commentItem = new CommentItem();
        PQueryComment createReplyComment = createReplyComment(str, i);
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        SessionUser sessionUser = sessionManager.getSessionUser();
        createReplyComment.setVipType((sessionUser == null || (vipType = sessionUser.getVipType()) == null) ? -1 : vipType.intValue());
        commentItem.setComment(createReplyComment);
        return commentItem;
    }

    private final CommentChildItem createReplyChildComment(String str, int i) {
        CommentChildItem commentChildItem = new CommentChildItem();
        commentChildItem.setComment(createReplyComment(str, i));
        return commentChildItem;
    }

    public final void addComment(@NotNull String comment, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(comment, "comment");
        this.addCommentType = i;
        int i3 = 0;
        if (i == 1) {
            i2 = 0;
        } else {
            i3 = this.replyCommentId;
            i2 = this.replyCommentPosition;
        }
        addReplyComment(i3, comment, i2);
    }
}
