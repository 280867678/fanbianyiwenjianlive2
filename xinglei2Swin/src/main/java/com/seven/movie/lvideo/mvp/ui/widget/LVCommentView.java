package com.seven.movie.lvideo.mvp.ui.widget;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.common.use.util.ToastUtils;
import com.facebook.common.util.UriUtil;
import com.lxj.xpopup.core.BottomPopupView;
import com.seven.movie.comment.view.VideoCommentView;
import com.seven.movie.comment.view.presenter.VideoCommentViewPresenter;
import com.seven.movie.commonsdk.core.EventBusHub.SVIDEO;
import com.seven.movie.commonsdk.core.RouterHub.DialogComponent;
import com.seven.movie.commonservice.cache.entity.ISessionUser;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.lvideo.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.simple.eventbus.EventBus;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!J\u000e\u0010\"\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020!J\b\u0010$\u001a\u00020\u0006H\u0014J\b\u0010%\u001a\u00020\u001fH\u0014J\b\u0010&\u001a\u00020\u001fH\u0002J\b\u0010'\u001a\u00020\u001fH\u0002J\b\u0010(\u001a\u00020\u001fH\u0002R\u001a\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR\u001a\u0010\u000e\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\nR\u001a\u0010\u0011\u001a\u00020\u0012X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0018\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\b\"\u0004\b\u001a\u0010\nR\u001a\u0010\u001b\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\b\"\u0004\b\u001d\u0010\n¨\u0006)"}, d2 = {"Lcom/seven/movie/lvideo/mvp/ui/widget/LVCommentView;", "Lcom/lxj/xpopup/core/BottomPopupView;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "addCommentType", "", "getAddCommentType", "()I", "setAddCommentType", "(I)V", "authorUserId", "getAuthorUserId", "setAuthorUserId", "commentReplyCount", "getCommentReplyCount", "setCommentReplyCount", "isAuthor", "", "()Z", "setAuthor", "(Z)V", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "videoCommentId", "getVideoCommentId", "setVideoCommentId", "videoId", "getVideoId", "setVideoId", "clickSendComment", "", "content", "", "dialogInputView", "hintText", "getImplLayoutId", "init", "initView", "loadComment", "showReplyCommentCount", "module_little_video_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class LVCommentView extends BottomPopupView {
    private HashMap _$_findViewCache;
    private int addCommentType = 1;
    private int authorUserId = -1;
    private int commentReplyCount;
    private boolean isAuthor;
    private PopupWindowService mPopupWindowService;
    private int videoCommentId;
    private int videoId;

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

    public LVCommentView(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context);
    }

    public final int getVideoId() {
        return this.videoId;
    }

    public final void setVideoId(int i) {
        this.videoId = i;
    }

    public final int getVideoCommentId() {
        return this.videoCommentId;
    }

    public final void setVideoCommentId(int i) {
        this.videoCommentId = i;
    }

    public final int getCommentReplyCount() {
        return this.commentReplyCount;
    }

    public final void setCommentReplyCount(int i) {
        this.commentReplyCount = i;
    }

    public final boolean isAuthor() {
        return this.isAuthor;
    }

    public final void setAuthor(boolean z) {
        this.isAuthor = z;
    }

    public final int getAuthorUserId() {
        return this.authorUserId;
    }

    public final void setAuthorUserId(int i) {
        this.authorUserId = i;
    }

    public final int getAddCommentType() {
        return this.addCommentType;
    }

    public final void setAddCommentType(int i) {
        this.addCommentType = i;
    }

    protected int getImplLayoutId() {
        return R.layout.view_comment_reply;
    }

    protected void init() {
        super.init();
        this.mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(DialogComponent.POPUP_WINDOW_SERVICE);
        loadComment();
        initView();
    }

    private final void loadComment() {
        Bundle bundle = new Bundle();
        bundle.putInt("args_video_id", this.videoId);
        bundle.putInt("args_video_type", 1);
        bundle.putInt("args_video_comment_id", this.videoCommentId);
        bundle.putInt(VideoCommentViewPresenter.ARGS_VIDEO_COMMUNITY_USER_ID, this.authorUserId);
        bundle.putBoolean(VideoCommentViewPresenter.ARGS_VIDEO_IS_AUTHOR, this.isAuthor);
        ((VideoCommentView) _$_findCachedViewById(R.id.vcv_comment_container)).initData(bundle);
    }

    private final void initView() {
        showReplyCommentCount();
        ((ImageView) _$_findCachedViewById(R.id.iv_comment_reply_close)).setOnClickListener(new LVCommentView$initView$1(this));
        ((TextView) _$_findCachedViewById(R.id.tv_comment_reply_input)).setOnClickListener(new LVCommentView$initView$2(this));
        ((TextView) _$_findCachedViewById(R.id.tv_comment_reply_send)).setOnClickListener(new LVCommentView$initView$3(this));
        ((VideoCommentView) _$_findCachedViewById(R.id.vcv_comment_container)).setCommentViewListener(new LVCommentView$initView$4(this));
    }

    private final void showReplyCommentCount() {
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_comment_reply_count);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_comment_reply_count");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.commentReplyCount);
        stringBuilder.append("条评论");
        textView.setText(stringBuilder.toString());
        EventBus.getDefault().post(Integer.valueOf(this.commentReplyCount), SVIDEO.LVIDEO_COMMENT_CHANGE);
    }

    public final void dialogInputView(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "hintText");
        ISessionUser iSessionUser = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(iSessionUser, "MMKVSessionManager.getDefault()");
        SessionUser sessionUser = iSessionUser.getSessionUser();
        Object obj = 1;
        if (sessionUser == null || sessionUser.getForbiddenState() != 1) {
            TextView textView = (TextView) _$_findCachedViewById(R.id.tv_comment_reply_input);
            String str2 = "tv_comment_reply_input";
            Intrinsics.checkNotNullExpressionValue(textView, str2);
            Object obj2 = textView.getText().toString();
            if (obj2 != null) {
                if (!StringsKt.isBlank(obj2)) {
                    obj = null;
                }
            }
            if (obj != null) {
                TextView textView2 = (TextView) _$_findCachedViewById(R.id.tv_comment_reply_input);
                Intrinsics.checkNotNullExpressionValue(textView2, str2);
                textView2.setHint(str);
            } else {
                str = "";
            }
            PopupWindowService popupWindowService = this.mPopupWindowService;
            Intrinsics.checkNotNull(popupWindowService);
            popupWindowService.commentInput(getContext(), obj2, str, new LVCommentView$dialogInputView$1(this));
            return;
        }
        ToastUtils.showShort("已禁言，无法发表评论");
    }

    public final void clickSendComment(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, UriUtil.LOCAL_CONTENT_SCHEME);
        ((VideoCommentView) _$_findCachedViewById(R.id.vcv_comment_container)).addComment(str, this.addCommentType);
    }
}
