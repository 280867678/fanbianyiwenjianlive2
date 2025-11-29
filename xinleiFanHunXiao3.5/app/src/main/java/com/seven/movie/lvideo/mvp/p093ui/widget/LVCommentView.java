package com.seven.movie.lvideo.mvp.p093ui.widget;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.widget.TextViewCompat;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.facebook.common.util.UriUtil;
import com.lxj.xpopup.core.BottomPopupView;
import com.seven.movie.comment.view.VideoCommentView;
import com.seven.movie.comment.view.presenter.VideoCommentViewPresenter;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.lvideo.service.OnInputCallBack;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.lvideo.C4717R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!J\u000e\u0010\"\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020!J\b\u0010$\u001a\u00020\u0006H\u0014J\b\u0010%\u001a\u00020\u001fH\u0014J\b\u0010&\u001a\u00020\u001fH\u0002J\b\u0010'\u001a\u00020\u001fH\u0002J\b\u0010(\u001a\u00020\u001fH\u0002R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR\u001a\u0010\u000e\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\nR\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0018\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\b\"\u0004\b\u001a\u0010\nR\u001a\u0010\u001b\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\b\"\u0004\b\u001d\u0010\n¨\u0006)"}, m104d2 = {"Lcom/seven/movie/lvideo/mvp/ui/widget/LVCommentView;", "Lcom/lxj/xpopup/core/BottomPopupView;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "addCommentType", "", "getAddCommentType", "()I", "setAddCommentType", "(I)V", "authorUserId", "getAuthorUserId", "setAuthorUserId", "commentReplyCount", "getCommentReplyCount", "setCommentReplyCount", "isAuthor", "", "()Z", "setAuthor", "(Z)V", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "videoCommentId", "getVideoCommentId", "setVideoCommentId", "videoId", "getVideoId", "setVideoId", "clickSendComment", "", UriUtil.LOCAL_CONTENT_SCHEME, "", "dialogInputView", "hintText", "getImplLayoutId", "init", "initView", "loadComment", "showReplyCommentCount", "module_little_video_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.lvideo.mvp.ui.widget.LVCommentView */
/* loaded from: classes14.dex */
public final class LVCommentView extends BottomPopupView {
    private HashMap _$_findViewCache;
    private int commentReplyCount;
    private boolean isAuthor;
    private PopupWindowService mPopupWindowService;
    private int videoCommentId;
    private int videoId;
    private int authorUserId = -1;
    private int addCommentType = 1;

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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LVCommentView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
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

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return C4717R.C4724layout.view_comment_reply;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void init() {
        super.init();
        this.mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);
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
        ((VideoCommentView) _$_findCachedViewById(C4717R.C4722id.vcv_comment_container)).initData(bundle);
    }

    private final void initView() {
        showReplyCommentCount();
        ((ImageView) _$_findCachedViewById(C4717R.C4722id.iv_comment_reply_close)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.widget.LVCommentView$initView$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LVCommentView.this.dismiss();
            }
        });
        ((TextView) _$_findCachedViewById(C4717R.C4722id.tv_comment_reply_input)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.widget.LVCommentView$initView$2
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@NotNull View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                LVCommentView.this.setAddCommentType(1);
                LVCommentView lVCommentView = LVCommentView.this;
                String string = lVCommentView.getContext().getString(C4717R.string.comment_guide_tip);
                Intrinsics.checkNotNullExpressionValue(string, "context.getString(R.string.comment_guide_tip)");
                lVCommentView.dialogInputView(string);
            }
        });
        ((TextView) _$_findCachedViewById(C4717R.C4722id.tv_comment_reply_send)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.widget.LVCommentView$initView$3
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@Nullable View view) {
                TextView tv_comment_reply_input = (TextView) LVCommentView.this._$_findCachedViewById(C4717R.C4722id.tv_comment_reply_input);
                Intrinsics.checkNotNullExpressionValue(tv_comment_reply_input, "tv_comment_reply_input");
                LVCommentView.this.clickSendComment(tv_comment_reply_input.getText().toString());
            }
        });
        ((VideoCommentView) _$_findCachedViewById(C4717R.C4722id.vcv_comment_container)).setCommentViewListener(new VideoCommentView.OnCommentViewListener() { // from class: com.seven.movie.lvideo.mvp.ui.widget.LVCommentView$initView$4
            @Override // com.seven.movie.comment.view.VideoCommentView.OnCommentViewListener
            public void showCommentInfo(int i) {
                LVCommentView.this.setCommentReplyCount(i);
                LVCommentView.this.showReplyCommentCount();
            }

            @Override // com.seven.movie.comment.view.VideoCommentView.OnCommentViewListener
            public void showInput(@NotNull String hintText, int i) {
                Intrinsics.checkNotNullParameter(hintText, "hintText");
                LVCommentView.this.dialogInputView(hintText);
                LVCommentView.this.setAddCommentType(i);
            }

            @Override // com.seven.movie.comment.view.VideoCommentView.OnCommentViewListener
            public void addCommentResult(int i) {
                if (i == 1) {
                    LVCommentView lVCommentView = LVCommentView.this;
                    lVCommentView.setCommentReplyCount(lVCommentView.getCommentReplyCount() + 1);
                    LVCommentView.this.showReplyCommentCount();
                    TextView tv_comment_reply_input = (TextView) LVCommentView.this._$_findCachedViewById(C4717R.C4722id.tv_comment_reply_input);
                    Intrinsics.checkNotNullExpressionValue(tv_comment_reply_input, "tv_comment_reply_input");
                    tv_comment_reply_input.setText("");
                    TextView tv_comment_reply_input2 = (TextView) LVCommentView.this._$_findCachedViewById(C4717R.C4722id.tv_comment_reply_input);
                    Intrinsics.checkNotNullExpressionValue(tv_comment_reply_input2, "tv_comment_reply_input");
                    tv_comment_reply_input2.setHint(LVCommentView.this.getContext().getString(C4717R.string.comment_guide_tip));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showReplyCommentCount() {
        TextView tv_comment_reply_count = (TextView) _$_findCachedViewById(C4717R.C4722id.tv_comment_reply_count);
        Intrinsics.checkNotNullExpressionValue(tv_comment_reply_count, "tv_comment_reply_count");
        tv_comment_reply_count.setText(this.commentReplyCount + "条评论");
        EventBus.getDefault().post(Integer.valueOf(this.commentReplyCount), EventBusHub.SVIDEO.LVIDEO_COMMENT_CHANGE);
    }

    public final void dialogInputView(@NotNull String hintText) {
        boolean isBlank;
        Intrinsics.checkNotNullParameter(hintText, "hintText");
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        SessionUser sessionUser = sessionManager.getSessionUser();
        boolean z = true;
        if (sessionUser == null || sessionUser.getForbiddenState() != 1) {
            TextView tv_comment_reply_input = (TextView) _$_findCachedViewById(C4717R.C4722id.tv_comment_reply_input);
            Intrinsics.checkNotNullExpressionValue(tv_comment_reply_input, "tv_comment_reply_input");
            String obj = tv_comment_reply_input.getText().toString();
            if (obj != null) {
                isBlank = StringsKt__StringsJVMKt.isBlank(obj);
                if (!isBlank) {
                    z = false;
                }
            }
            if (z) {
                TextView tv_comment_reply_input2 = (TextView) _$_findCachedViewById(C4717R.C4722id.tv_comment_reply_input);
                Intrinsics.checkNotNullExpressionValue(tv_comment_reply_input2, "tv_comment_reply_input");
                tv_comment_reply_input2.setHint(hintText);
            } else {
                hintText = "";
            }
            PopupWindowService popupWindowService = this.mPopupWindowService;
            Intrinsics.checkNotNull(popupWindowService);
            popupWindowService.commentInput(getContext(), obj, hintText, new OnInputCallBack() { // from class: com.seven.movie.lvideo.mvp.ui.widget.LVCommentView$dialogInputView$1
                @Override // com.seven.movie.commonservice.lvideo.service.OnInputCallBack
                public /* synthetic */ void onAddFile() {
                    OnInputCallBack.CC.$default$onAddFile(this);
                }

                @Override // com.seven.movie.commonservice.lvideo.service.OnInputCallBack
                public void onConfirm(@NotNull String content) {
                    Intrinsics.checkNotNullParameter(content, "content");
                    LVCommentView.this.clickSendComment(content);
                }

                @Override // com.seven.movie.commonservice.lvideo.service.OnInputCallBack
                public void onCancel(@NotNull String content) {
                    Intrinsics.checkNotNullParameter(content, "content");
                    TextView tv_comment_reply_input3 = (TextView) LVCommentView.this._$_findCachedViewById(C4717R.C4722id.tv_comment_reply_input);
                    Intrinsics.checkNotNullExpressionValue(tv_comment_reply_input3, "tv_comment_reply_input");
                    tv_comment_reply_input3.setText(content);
                    TextView tv_comment_reply_send = (TextView) LVCommentView.this._$_findCachedViewById(C4717R.C4722id.tv_comment_reply_send);
                    Intrinsics.checkNotNullExpressionValue(tv_comment_reply_send, "tv_comment_reply_send");
                    tv_comment_reply_send.setSelected(StringUtils.isNotEmpty(content));
                    TextViewCompat.setTextAppearance((TextView) LVCommentView.this._$_findCachedViewById(C4717R.C4722id.tv_comment_reply_send), StringUtils.isNotEmpty(content) ? C4717R.C4726style.text_btn_12_regular : C4717R.C4726style.text_main_12_regular);
                }
            });
            return;
        }
        ToastUtils.showShort("已禁言，无法发表评论");
    }

    public final void clickSendComment(@NotNull String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        ((VideoCommentView) _$_findCachedViewById(C4717R.C4722id.vcv_comment_container)).addComment(content, this.addCommentType);
    }
}
