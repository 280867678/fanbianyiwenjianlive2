package com.seven.movie.player.mvp.ui.fragment;

import android.os.Bundle;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.integration.AppManager;
import com.seven.movie.comment.view.VideoCommentView;
import com.seven.movie.comment.view.VideoCommentView$OnCommentViewListener;
import com.seven.movie.comment.view.presenter.VideoCommentViewPresenter;
import com.seven.movie.commonsdk.core.RouterHub.DialogComponent;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.lvideo.service.OnInputCallBack;
import com.seven.movie.commonservice.lvideo.service.OnInputCallBack.-CC;
import com.seven.movie.commonservice.utils.ARouterUtils;
import org.jetbrains.annotations.NotNull;

public class CommentCtl {
    int addCommentType = 1;
    private CommentListener commentListener;
    private int commentReplyCount = 0;
    private PopupWindowService mPopupWindowService;
    private VideoCommentView mVideoCommentView;

    public interface CommentListener {
        void showCommentInfo(int i);
    }

    public CommentCtl(VideoCommentView videoCommentView) {
        this.mVideoCommentView = videoCommentView;
        initView();
    }

    public void init() {
        this.commentReplyCount = 0;
    }

    private void initView() {
        this.mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(DialogComponent.POPUP_WINDOW_SERVICE);
        this.mVideoCommentView.setCommentViewListener(new VideoCommentView$OnCommentViewListener() {
            public void showCommentInfo(int i) {
                CommentCtl.this.commentReplyCount = i;
                CommentCtl.this.showReplyCommentCount();
            }

            public void showInput(@NotNull String str, int i) {
                CommentCtl commentCtl = CommentCtl.this;
                commentCtl.addCommentType = i;
                commentCtl.dialogInputView(str);
                CommentCtl.this.showReplyCommentCount();
            }

            public void addCommentResult(int i) {
                if (i == 1) {
                    CommentCtl.this.commentReplyCount = CommentCtl.this.commentReplyCount + 1;
                    CommentCtl.this.showReplyCommentCount();
                }
            }
        });
    }

    private void showReplyCommentCount() {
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
            String str2 = "";
            if (!StringUtils.isEmpty(str2)) {
                str = str2;
            }
            this.mPopupWindowService.commentInput(AppManager.getAppManager().getTopActivity(), str2, str, new OnInputCallBack() {
                public /* synthetic */ void onAddFile() {
                    -CC.$default$onAddFile(this);
                }

                public void onCancel(String str) {
                }

                public void onConfirm(String str) {
                    CommentCtl.this.mVideoCommentView.addComment(str, CommentCtl.this.addCommentType);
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
