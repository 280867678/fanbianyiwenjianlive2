package com.seven.movie.player.mvp.p099ui.fragment;

import android.os.Bundle;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.integration.AppManager;
import com.seven.movie.comment.view.VideoCommentView;
import com.seven.movie.comment.view.presenter.VideoCommentViewPresenter;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.lvideo.service.OnInputCallBack;
import com.seven.movie.commonservice.utils.ARouterUtils;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.seven.movie.player.mvp.ui.fragment.CommentCtl */
/* loaded from: classes3.dex */
public class CommentCtl {
    private CommentListener commentListener;
    private PopupWindowService mPopupWindowService;
    private VideoCommentView mVideoCommentView;
    int addCommentType = 1;
    private int commentReplyCount = 0;

    /* renamed from: com.seven.movie.player.mvp.ui.fragment.CommentCtl$CommentListener */
    /* loaded from: classes3.dex */
    public interface CommentListener {
        void showCommentInfo(int i);
    }

    static /* synthetic */ int access$008(CommentCtl commentCtl) {
        int i = commentCtl.commentReplyCount;
        commentCtl.commentReplyCount = i + 1;
        return i;
    }

    public CommentCtl(VideoCommentView videoCommentView) {
        this.mVideoCommentView = videoCommentView;
        initView();
    }

    public void init() {
        this.commentReplyCount = 0;
    }

    private void initView() {
        this.mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);
        this.mVideoCommentView.setCommentViewListener(new VideoCommentView.OnCommentViewListener() { // from class: com.seven.movie.player.mvp.ui.fragment.CommentCtl.1
            @Override // com.seven.movie.comment.view.VideoCommentView.OnCommentViewListener
            public void showCommentInfo(int i) {
                CommentCtl.this.commentReplyCount = i;
                CommentCtl.this.showReplyCommentCount();
            }

            @Override // com.seven.movie.comment.view.VideoCommentView.OnCommentViewListener
            public void showInput(@NotNull String str, int i) {
                CommentCtl commentCtl = CommentCtl.this;
                commentCtl.addCommentType = i;
                commentCtl.dialogInputView(str);
                CommentCtl.this.showReplyCommentCount();
            }

            @Override // com.seven.movie.comment.view.VideoCommentView.OnCommentViewListener
            public void addCommentResult(int i) {
                if (i == 1) {
                    CommentCtl.access$008(CommentCtl.this);
                    CommentCtl.this.showReplyCommentCount();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showReplyCommentCount() {
        CommentListener commentListener = this.commentListener;
        if (commentListener != null) {
            commentListener.showCommentInfo(this.commentReplyCount);
        }
    }

    public void loadComment(int i, int i2, boolean z, int i3) {
        Bundle bundle = new Bundle();
        bundle.putInt("args_video_id", i);
        bundle.putInt("args_video_type", 2);
        bundle.putInt("args_video_comment_id", i2);
        bundle.putInt(VideoCommentViewPresenter.ARGS_VIDEO_COMMUNITY_USER_ID, i3);
        bundle.putBoolean(VideoCommentViewPresenter.ARGS_VIDEO_IS_AUTHOR, z);
        this.mVideoCommentView.initData(bundle);
    }

    public void dialogInputView(String str) {
        SessionUser sessionUser = SessionManager.getDefault().getSessionUser();
        if (sessionUser == null || sessionUser.getForbiddenState() != 1) {
            if (!StringUtils.isEmpty("")) {
                str = "";
            }
            this.mPopupWindowService.commentInput(AppManager.getAppManager().getTopActivity(), "", str, new OnInputCallBack() { // from class: com.seven.movie.player.mvp.ui.fragment.CommentCtl.2
                @Override // com.seven.movie.commonservice.lvideo.service.OnInputCallBack
                public /* synthetic */ void onAddFile() {
                    OnInputCallBack.CC.$default$onAddFile(this);
                }

                @Override // com.seven.movie.commonservice.lvideo.service.OnInputCallBack
                public void onCancel(String str2) {
                }

                @Override // com.seven.movie.commonservice.lvideo.service.OnInputCallBack
                public void onConfirm(String str2) {
                    CommentCtl.this.mVideoCommentView.addComment(str2, CommentCtl.this.addCommentType);
                }
            });
            return;
        }
        ToastUtils.showShort("已禁言，无法发表评论");
    }

    public void setCommentListener(CommentListener commentListener) {
        this.commentListener = commentListener;
    }
}
