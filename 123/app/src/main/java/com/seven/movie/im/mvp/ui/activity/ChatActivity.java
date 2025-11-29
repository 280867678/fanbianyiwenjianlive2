package com.seven.movie.im.mvp.ui.activity;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.widget.TextViewCompat;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.delayclick.HOnClickListener;
import com.facebook.common.util.UriUtil;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.base.HLWBasePageActivity;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.widget.marquee.MarqueeLayout;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.dialog.service.ChatMoreListener;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.im.R;
import com.seven.movie.im.mvp.contract.ChatContract;
import com.seven.movie.im.mvp.model.db.mrg.ChatMgr;
import com.seven.movie.im.mvp.model.entity.EnterChatResult;
import com.seven.movie.im.mvp.presenter.ChatPresenter;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = RouterHub.ChatComponent.CHAT_SESSION_ACTIVITY)
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000bJ\u000e\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000bJ\b\u0010\u0011\u001a\u00020\u0012H\u0014J\b\u0010\u0013\u001a\u00020\rH\u0002J\b\u0010\u0014\u001a\u00020\rH\u0014J\b\u0010\u0015\u001a\u00020\rH\u0014J\b\u0010\u0016\u001a\u00020\u0006H\u0016J\b\u0010\u0017\u001a\u00020\rH\u0014J\u0012\u0010\u0018\u001a\u00020\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0014J\u0010\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u0006H\u0016J\u0010\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\u0010\u0010 \u001a\u00020\r2\u0006\u0010!\u001a\u00020\u000bH\u0016J\u0010\u0010\"\u001a\u00020\r2\u0006\u0010#\u001a\u00020\u0012H\u0016J\u0010\u0010$\u001a\u00020\r2\u0006\u0010%\u001a\u00020\u000bH\u0016J\b\u0010&\u001a\u00020\rH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/seven/movie/im/mvp/ui/activity/ChatActivity;", "Lcom/seven/movie/common/base/HLWBasePageActivity;", "Lcom/seven/movie/im/mvp/presenter/ChatPresenter;", "Lcom/seven/movie/im/mvp/contract/ChatContract$View;", "()V", "isLf", "", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "mlNotice", "Lcom/seven/movie/commonres/widget/marquee/MarqueeLayout;", "", "clickSendComment", "", UriUtil.LOCAL_CONTENT_SCHEME, "dialogInputView", "hintText", "getLayoutId", "", "initReplyView", "initTitleBarView", "initWidget", "isChatActivity", "onDestroy", "onRightTitleClick", "rightView", "Landroid/view/View;", "setEndView", "show", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showChatNickname", "nickName", "showMsgListPosition", "msgPosition", "showNotice", "noticeMsg", "showPopupWindow", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes13.dex */
public final class ChatActivity extends HLWBasePageActivity<ChatPresenter> implements ChatContract.View {
    private HashMap _$_findViewCache;
    private boolean isLf;
    private PopupWindowService mPopupWindowService;
    private MarqueeLayout<String> mlNotice;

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

    @Override // com.seven.movie.common.base.HLWBaseActivity
    public boolean isChatActivity() {
        return true;
    }

    public static final /* synthetic */ ChatPresenter access$getMPresenter$p(ChatActivity chatActivity) {
        return (ChatPresenter) chatActivity.mPresenter;
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        this.mPresenter = new ChatPresenter(new ChatContract.Model() { // from class: com.seven.movie.im.mvp.ui.activity.ChatActivity$setupActivityComponent$1
            @Override // com.jess.arms.mvp.IModel
            public void onDestroy() {
            }
        }, this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return R.layout.activity_chat;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.isLf = getIntent().getBooleanExtra(ApiConstant.IS_LOUFENG, false);
        if (this.isLf) {
            this.mTitleBarView.hasBackAndTitle("");
            return;
        }
        this.mTitleBarView.hasBackAndTitleAndRTxt("", ConstantUtils.PLACEHOLDER_STR_ONE);
        Drawable drawable = ContextCompat.getDrawable(this, R.mipmap.chat_more);
        int dpToPixel = (int) DeviceUtils.dpToPixel(this, 24.0f);
        Intrinsics.checkNotNull(drawable);
        drawable.setBounds(0, 0, dpToPixel, dpToPixel);
        this.mTitleBarView.setRightTxtDrawable2(drawable);
    }

    @Override // com.seven.movie.common.base.HLWBasePageActivity, com.seven.movie.common.base.HLWBaseActivity
    protected void initWidget() {
        super.initWidget();
        this.mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);
        this.mlNotice = (MarqueeLayout) findViewById(R.id.ml_chat_notice);
        initReplyView();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void onRightTitleClick(@Nullable View view) {
        super.onRightTitleClick(view);
        ChatPresenter chatPresenter = (ChatPresenter) this.mPresenter;
        boolean blackout = chatPresenter != null ? chatPresenter.getBlackout() : false;
        PopupWindowService popupWindowService = this.mPopupWindowService;
        if (popupWindowService != null) {
            popupWindowService.chatSettingView(this, blackout, view, new ChatMoreListener() { // from class: com.seven.movie.im.mvp.ui.activity.ChatActivity$onRightTitleClick$1
                @Override // com.seven.movie.commonservice.dialog.service.ChatMoreListener
                public void viewUser() {
                    ChatMgr mChatMgr;
                    EnterChatResult enterChatResult;
                    ChatMgr mChatMgr2;
                    EnterChatResult enterChatResult2;
                    ChatMgr mChatMgr3;
                    EnterChatResult enterChatResult3;
                    Bundle bundle = new Bundle();
                    ChatPresenter access$getMPresenter$p = ChatActivity.access$getMPresenter$p(ChatActivity.this);
                    String str = null;
                    String avatarUrl = (access$getMPresenter$p == null || (mChatMgr3 = access$getMPresenter$p.getMChatMgr()) == null || (enterChatResult3 = mChatMgr3.getEnterChatResult()) == null) ? null : enterChatResult3.getAvatarUrl();
                    ChatPresenter access$getMPresenter$p2 = ChatActivity.access$getMPresenter$p(ChatActivity.this);
                    int otherUid = (access$getMPresenter$p2 == null || (mChatMgr2 = access$getMPresenter$p2.getMChatMgr()) == null || (enterChatResult2 = mChatMgr2.getEnterChatResult()) == null) ? 0 : enterChatResult2.getOtherUid();
                    ChatPresenter access$getMPresenter$p3 = ChatActivity.access$getMPresenter$p(ChatActivity.this);
                    if (!(access$getMPresenter$p3 == null || (mChatMgr = access$getMPresenter$p3.getMChatMgr()) == null || (enterChatResult = mChatMgr.getEnterChatResult()) == null)) {
                        str = enterChatResult.getNickName();
                    }
                    bundle.putParcelable(ApiConstant.DATA, new ShortAuthorRep(avatarUrl, otherUid, str));
                    bundle.putInt("type", 1);
                    StartActivityUtils.upInfo(bundle);
                }

                @Override // com.seven.movie.commonservice.dialog.service.ChatMoreListener
                public void toBlackoutUser(boolean z) {
                    ChatPresenter access$getMPresenter$p = ChatActivity.access$getMPresenter$p(ChatActivity.this);
                    if (access$getMPresenter$p != null) {
                        access$getMPresenter$p.blackout(z);
                    }
                }

                @Override // com.seven.movie.commonservice.dialog.service.ChatMoreListener
                public void reportUser() {
                    ChatMgr mChatMgr;
                    EnterChatResult enterChatResult;
                    ChatMgr mChatMgr2;
                    EnterChatResult enterChatResult2;
                    Bundle bundle = new Bundle();
                    ChatPresenter access$getMPresenter$p = ChatActivity.access$getMPresenter$p(ChatActivity.this);
                    int otherUid = (access$getMPresenter$p == null || (mChatMgr2 = access$getMPresenter$p.getMChatMgr()) == null || (enterChatResult2 = mChatMgr2.getEnterChatResult()) == null) ? 0 : enterChatResult2.getOtherUid();
                    ChatPresenter access$getMPresenter$p2 = ChatActivity.access$getMPresenter$p(ChatActivity.this);
                    String nickName = (access$getMPresenter$p2 == null || (mChatMgr = access$getMPresenter$p2.getMChatMgr()) == null || (enterChatResult = mChatMgr.getEnterChatResult()) == null) ? null : enterChatResult.getNickName();
                    bundle.putInt(ApiConstant.DATA, otherUid);
                    bundle.putString("title", nickName);
                    AppManager appManager = AppManager.getAppManager();
                    Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
                    Utils.navigation(appManager.getTopActivity(), RouterHub.LVideo.LVIDEO_REPORT_ACTIVITY, bundle);
                }
            });
        }
    }

    @Override // com.seven.movie.im.mvp.contract.ChatContract.View
    public void showNotice(@NotNull String noticeMsg) {
        Intrinsics.checkNotNullParameter(noticeMsg, "noticeMsg");
        ArrayList arrayList = new ArrayList();
        arrayList.add(noticeMsg);
        MarqueeLayout<String> marqueeLayout = this.mlNotice;
        if (marqueeLayout != null) {
            marqueeLayout.setVisibility(0);
        }
        MarqueeLayout<String> marqueeLayout2 = this.mlNotice;
        if (marqueeLayout2 != null) {
            marqueeLayout2.setData(arrayList);
        }
        MarqueeLayout<String> marqueeLayout3 = this.mlNotice;
        if (marqueeLayout3 != null) {
            marqueeLayout3.setRightViewShow(true);
        }
    }

    @Override // com.seven.movie.im.mvp.contract.ChatContract.View
    public void setEndView(boolean z) {
        if (this.isLf) {
            TextView tv_result = (TextView) _$_findCachedViewById(R.id.tv_result);
            Intrinsics.checkNotNullExpressionValue(tv_result, "tv_result");
            int i = 0;
            tv_result.setVisibility(z ? 0 : 8);
            LinearLayout ll_chat_comment_reply_container = (LinearLayout) _$_findCachedViewById(R.id.ll_chat_comment_reply_container);
            Intrinsics.checkNotNullExpressionValue(ll_chat_comment_reply_container, "ll_chat_comment_reply_container");
            if (z) {
                i = 8;
            }
            ll_chat_comment_reply_container.setVisibility(i);
        }
    }

    @Override // com.seven.movie.im.mvp.contract.ChatContract.View
    public void showChatNickname(@NotNull String nickName) {
        Intrinsics.checkNotNullParameter(nickName, "nickName");
        this.mTitleBarView.updateTitle(nickName);
    }

    @Override // com.seven.movie.im.mvp.contract.ChatContract.View
    public void showMsgListPosition(int i) {
        this.ptrRecyclerView.scrollToPosition(i);
    }

    private final void initReplyView() {
        ((TextView) _$_findCachedViewById(R.id.tv_chat_comment_reply_input)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.im.mvp.ui.activity.ChatActivity$initReplyView$1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@NotNull View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                ChatActivity.this.dialogInputView("输入消息...");
            }
        });
        ((TextView) _$_findCachedViewById(R.id.tv_chat_comment_reply_send)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.im.mvp.ui.activity.ChatActivity$initReplyView$2
            /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
            /* JADX WARN: Removed duplicated region for block: B:9:0x0025 A[RETURN] */
            @Override // com.common.use.delayclick.HOnClickListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void onMultiClick(@org.jetbrains.annotations.Nullable android.view.View r2) {
                /*
                    r1 = this;
                    com.seven.movie.im.mvp.ui.activity.ChatActivity r2 = com.seven.movie.im.mvp.ui.activity.ChatActivity.this
                    int r0 = com.seven.movie.im.R.id.tv_chat_comment_reply_input
                    android.view.View r2 = r2._$_findCachedViewById(r0)
                    android.widget.TextView r2 = (android.widget.TextView) r2
                    java.lang.String r0 = "tv_chat_comment_reply_input"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
                    java.lang.CharSequence r2 = r2.getText()
                    java.lang.String r2 = r2.toString()
                    if (r2 == 0) goto L_0x0022
                    boolean r0 = kotlin.text.StringsKt.isBlank(r2)
                    if (r0 == 0) goto L_0x0020
                    goto L_0x0022
                L_0x0020:
                    r0 = 0
                    goto L_0x0023
                L_0x0022:
                    r0 = 1
                L_0x0023:
                    if (r0 == 0) goto L_0x0026
                    return
                L_0x0026:
                    com.seven.movie.im.mvp.ui.activity.ChatActivity r0 = com.seven.movie.im.mvp.ui.activity.ChatActivity.this
                    r0.clickSendComment(r2)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.im.mvp.ui.activity.ChatActivity$initReplyView$2.onMultiClick(android.view.View):void");
            }
        });
        ((ImageView) _$_findCachedViewById(R.id.iv_add_file)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.im.mvp.ui.activity.ChatActivity$initReplyView$3
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@Nullable View view) {
                ChatPresenter access$getMPresenter$p = ChatActivity.access$getMPresenter$p(ChatActivity.this);
                if (access$getMPresenter$p != null) {
                    access$getMPresenter$p.sendPicOrVideo();
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void dialogInputView(@org.jetbrains.annotations.NotNull java.lang.String r10) {
        /*
            r9 = this;
            java.lang.String r0 = "hintText"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            int r0 = com.seven.movie.im.R.id.tv_chat_comment_reply_input
            android.view.View r0 = r9._$_findCachedViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            java.lang.String r1 = "tv_chat_comment_reply_input"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            java.lang.CharSequence r0 = r0.getText()
            java.lang.String r4 = r0.toString()
            if (r4 == 0) goto L_0x0025
            boolean r0 = kotlin.text.StringsKt.isBlank(r4)
            if (r0 == 0) goto L_0x0023
            goto L_0x0025
        L_0x0023:
            r0 = 0
            goto L_0x0026
        L_0x0025:
            r0 = 1
        L_0x0026:
            if (r0 == 0) goto L_0x0037
            int r0 = com.seven.movie.im.R.id.tv_chat_comment_reply_input
            android.view.View r0 = r9._$_findCachedViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            r0.setHint(r10)
            goto L_0x0039
        L_0x0037:
            java.lang.String r10 = ""
        L_0x0039:
            r5 = r10
            com.seven.movie.commonservice.dialog.service.PopupWindowService r2 = r9.mPopupWindowService
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            r6 = 200(0xc8, float:2.8E-43)
            r7 = 0
            com.seven.movie.im.mvp.ui.activity.ChatActivity$dialogInputView$1 r8 = new com.seven.movie.im.mvp.ui.activity.ChatActivity$dialogInputView$1
            r8.<init>()
            r3 = r9
            r2.commentInput(r3, r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.im.mvp.ui.activity.ChatActivity.dialogInputView(java.lang.String):void");
    }

    public final void clickSendComment(@NotNull String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        if (!sessionManager.isSVIPUP()) {
            showPopupWindow();
            return;
        }
        ChatPresenter chatPresenter = (ChatPresenter) this.mPresenter;
        if (chatPresenter != null) {
            ChatPresenter.replyMsg$default(chatPresenter, content, 20, null, 4, null);
        }
        TextView tv_chat_comment_reply_input = (TextView) _$_findCachedViewById(R.id.tv_chat_comment_reply_input);
        Intrinsics.checkNotNullExpressionValue(tv_chat_comment_reply_input, "tv_chat_comment_reply_input");
        tv_chat_comment_reply_input.setText("");
        TextView tv_chat_comment_reply_input2 = (TextView) _$_findCachedViewById(R.id.tv_chat_comment_reply_input);
        Intrinsics.checkNotNullExpressionValue(tv_chat_comment_reply_input2, "tv_chat_comment_reply_input");
        tv_chat_comment_reply_input2.setHint("输入消息...");
        TextView tv_chat_comment_reply_send = (TextView) _$_findCachedViewById(R.id.tv_chat_comment_reply_send);
        Intrinsics.checkNotNullExpressionValue(tv_chat_comment_reply_send, "tv_chat_comment_reply_send");
        tv_chat_comment_reply_send.setSelected(false);
        TextViewCompat.setTextAppearance((TextView) _$_findCachedViewById(R.id.tv_chat_comment_reply_send), R.style.text_main_12_regular);
    }

    private final void showPopupWindow() {
        PopupWindowService popupWindowService = this.mPopupWindowService;
        if (popupWindowService != null) {
            popupWindowService.centerPopupChoose(this, "成为【超级VIP】即可发送私信", "去购买", ChatActivity$showPopupWindow$1.INSTANCE, "取消", null);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        MarqueeLayout<String> marqueeLayout = this.mlNotice;
        if (marqueeLayout != null) {
            marqueeLayout.release();
        }
    }
}
