package com.seven.movie.p084im.mvp.p087ui.activity;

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
import com.common.use.util.StringUtils;
import com.facebook.common.util.UriUtil;
import com.jess.arms.integration.AppManager;
import com.jess.arms.p047di.component.AppComponent;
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
import com.seven.movie.commonservice.lvideo.service.OnInputCallBack;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.p084im.C4615R;
import com.seven.movie.p084im.mvp.contract.ChatContract;
import com.seven.movie.p084im.mvp.model.entity.EnterChatResult;
import com.seven.movie.p084im.mvp.model.p086db.mrg.ChatMgr;
import com.seven.movie.p084im.mvp.presenter.ChatPresenter;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = RouterHub.ChatComponent.CHAT_SESSION_ACTIVITY)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000bJ\u000e\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000bJ\b\u0010\u0011\u001a\u00020\u0012H\u0014J\b\u0010\u0013\u001a\u00020\rH\u0002J\b\u0010\u0014\u001a\u00020\rH\u0014J\b\u0010\u0015\u001a\u00020\rH\u0014J\b\u0010\u0016\u001a\u00020\u0006H\u0016J\b\u0010\u0017\u001a\u00020\rH\u0014J\u0012\u0010\u0018\u001a\u00020\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0014J\u0010\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u0006H\u0016J\u0010\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\u0010\u0010 \u001a\u00020\r2\u0006\u0010!\u001a\u00020\u000bH\u0016J\u0010\u0010\"\u001a\u00020\r2\u0006\u0010#\u001a\u00020\u0012H\u0016J\u0010\u0010$\u001a\u00020\r2\u0006\u0010%\u001a\u00020\u000bH\u0016J\b\u0010&\u001a\u00020\rH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, m104d2 = {"Lcom/seven/movie/im/mvp/ui/activity/ChatActivity;", "Lcom/seven/movie/common/base/HLWBasePageActivity;", "Lcom/seven/movie/im/mvp/presenter/ChatPresenter;", "Lcom/seven/movie/im/mvp/contract/ChatContract$View;", "()V", "isLf", "", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "mlNotice", "Lcom/seven/movie/commonres/widget/marquee/MarqueeLayout;", "", "clickSendComment", "", UriUtil.LOCAL_CONTENT_SCHEME, "dialogInputView", "hintText", "getLayoutId", "", "initReplyView", "initTitleBarView", "initWidget", "isChatActivity", "onDestroy", "onRightTitleClick", "rightView", "Landroid/view/View;", "setEndView", "show", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showChatNickname", "nickName", "showMsgListPosition", "msgPosition", "showNotice", "noticeMsg", "showPopupWindow", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.im.mvp.ui.activity.ChatActivity */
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
        return C4615R.C4622layout.activity_chat;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.isLf = getIntent().getBooleanExtra(ApiConstant.IS_LOUFENG, false);
        if (this.isLf) {
            this.mTitleBarView.hasBackAndTitle("");
            return;
        }
        this.mTitleBarView.hasBackAndTitleAndRTxt("", ConstantUtils.PLACEHOLDER_STR_ONE);
        Drawable drawable = ContextCompat.getDrawable(this, C4615R.mipmap.chat_more);
        int dpToPixel = (int) DeviceUtils.dpToPixel(this, 24.0f);
        Intrinsics.checkNotNull(drawable);
        drawable.setBounds(0, 0, dpToPixel, dpToPixel);
        this.mTitleBarView.setRightTxtDrawable2(drawable);
    }

    @Override // com.seven.movie.common.base.HLWBasePageActivity, com.seven.movie.common.base.HLWBaseActivity
    protected void initWidget() {
        super.initWidget();
        this.mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);
        this.mlNotice = (MarqueeLayout) findViewById(C4615R.C4620id.ml_chat_notice);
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
                    bundle.putBoolean(ApiConstant.IS_JUMP_ACTIVITY, false);
                    bundle.putBoolean(ApiConstant.IS_VIDEO, false);
                    AppManager appManager = AppManager.getAppManager();
                    Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
                    Utils.navigation(appManager.getTopActivity(), RouterHub.LVideo.LVIDEO_REPORT_ACTIVITY, bundle);
                }
            });
        }
    }

    @Override // com.seven.movie.p084im.mvp.contract.ChatContract.View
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

    @Override // com.seven.movie.p084im.mvp.contract.ChatContract.View
    public void setEndView(boolean z) {
        if (this.isLf) {
            TextView tv_result = (TextView) _$_findCachedViewById(C4615R.C4620id.tv_result);
            Intrinsics.checkNotNullExpressionValue(tv_result, "tv_result");
            int i = 0;
            tv_result.setVisibility(z ? 0 : 8);
            LinearLayout ll_chat_comment_reply_container = (LinearLayout) _$_findCachedViewById(C4615R.C4620id.ll_chat_comment_reply_container);
            Intrinsics.checkNotNullExpressionValue(ll_chat_comment_reply_container, "ll_chat_comment_reply_container");
            if (z) {
                i = 8;
            }
            ll_chat_comment_reply_container.setVisibility(i);
        }
    }

    @Override // com.seven.movie.p084im.mvp.contract.ChatContract.View
    public void showChatNickname(@NotNull String nickName) {
        Intrinsics.checkNotNullParameter(nickName, "nickName");
        this.mTitleBarView.updateTitle(nickName);
    }

    @Override // com.seven.movie.p084im.mvp.contract.ChatContract.View
    public void showMsgListPosition(int i) {
        this.ptrRecyclerView.scrollToPosition(i);
    }

    private final void initReplyView() {
        ((TextView) _$_findCachedViewById(C4615R.C4620id.tv_chat_comment_reply_input)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.im.mvp.ui.activity.ChatActivity$initReplyView$1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@NotNull View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                ChatActivity.this.dialogInputView("输入消息...");
            }
        });
        ((TextView) _$_findCachedViewById(C4615R.C4620id.tv_chat_comment_reply_send)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.im.mvp.ui.activity.ChatActivity$initReplyView$2
            /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
            /* JADX WARN: Removed duplicated region for block: B:9:0x0025 A[RETURN] */
            @Override // com.common.use.delayclick.HOnClickListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void onMultiClick(@Nullable View view) {
                boolean z;
                boolean isBlank;
                TextView tv_chat_comment_reply_input = (TextView) ChatActivity.this._$_findCachedViewById(C4615R.C4620id.tv_chat_comment_reply_input);
                Intrinsics.checkNotNullExpressionValue(tv_chat_comment_reply_input, "tv_chat_comment_reply_input");
                String obj = tv_chat_comment_reply_input.getText().toString();
                if (obj != null) {
                    isBlank = StringsKt__StringsJVMKt.isBlank(obj);
                    if (!isBlank) {
                        z = false;
                        if (z) {
                            ChatActivity.this.clickSendComment(obj);
                            return;
                        }
                        return;
                    }
                }
                z = true;
                if (z) {
                }
            }
        });
        ((ImageView) _$_findCachedViewById(C4615R.C4620id.iv_add_file)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.im.mvp.ui.activity.ChatActivity$initReplyView$3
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
    */
    public final void dialogInputView(@NotNull String hintText) {
        boolean z;
        boolean isBlank;
        Intrinsics.checkNotNullParameter(hintText, "hintText");
        TextView tv_chat_comment_reply_input = (TextView) _$_findCachedViewById(C4615R.C4620id.tv_chat_comment_reply_input);
        Intrinsics.checkNotNullExpressionValue(tv_chat_comment_reply_input, "tv_chat_comment_reply_input");
        String obj = tv_chat_comment_reply_input.getText().toString();
        if (obj != null) {
            isBlank = StringsKt__StringsJVMKt.isBlank(obj);
            if (!isBlank) {
                z = false;
                if (!z) {
                    TextView tv_chat_comment_reply_input2 = (TextView) _$_findCachedViewById(C4615R.C4620id.tv_chat_comment_reply_input);
                    Intrinsics.checkNotNullExpressionValue(tv_chat_comment_reply_input2, "tv_chat_comment_reply_input");
                    tv_chat_comment_reply_input2.setHint(hintText);
                } else {
                    hintText = "";
                }
                PopupWindowService popupWindowService = this.mPopupWindowService;
                Intrinsics.checkNotNull(popupWindowService);
                popupWindowService.commentInput(this, obj, hintText, 200, false, new OnInputCallBack() { // from class: com.seven.movie.im.mvp.ui.activity.ChatActivity$dialogInputView$1
                    @Override // com.seven.movie.commonservice.lvideo.service.OnInputCallBack
                    public /* synthetic */ void onAddFile() {
                        OnInputCallBack.CC.$default$onAddFile(this);
                    }

                    @Override // com.seven.movie.commonservice.lvideo.service.OnInputCallBack
                    public void onConfirm(@NotNull String content) {
                        Intrinsics.checkNotNullParameter(content, "content");
                        ChatActivity.this.clickSendComment(content);
                        TextView tv_chat_comment_reply_input3 = (TextView) ChatActivity.this._$_findCachedViewById(C4615R.C4620id.tv_chat_comment_reply_input);
                        Intrinsics.checkNotNullExpressionValue(tv_chat_comment_reply_input3, "tv_chat_comment_reply_input");
                        tv_chat_comment_reply_input3.setText("");
                        TextView tv_chat_comment_reply_input4 = (TextView) ChatActivity.this._$_findCachedViewById(C4615R.C4620id.tv_chat_comment_reply_input);
                        Intrinsics.checkNotNullExpressionValue(tv_chat_comment_reply_input4, "tv_chat_comment_reply_input");
                        tv_chat_comment_reply_input4.setHint("输入消息...");
                        TextView tv_chat_comment_reply_send = (TextView) ChatActivity.this._$_findCachedViewById(C4615R.C4620id.tv_chat_comment_reply_send);
                        Intrinsics.checkNotNullExpressionValue(tv_chat_comment_reply_send, "tv_chat_comment_reply_send");
                        tv_chat_comment_reply_send.setSelected(false);
                        TextViewCompat.setTextAppearance((TextView) ChatActivity.this._$_findCachedViewById(C4615R.C4620id.tv_chat_comment_reply_send), C4615R.C4623style.text_main_12_regular);
                    }

                    @Override // com.seven.movie.commonservice.lvideo.service.OnInputCallBack
                    public void onCancel(@NotNull String content) {
                        Intrinsics.checkNotNullParameter(content, "content");
                        TextView tv_chat_comment_reply_input3 = (TextView) ChatActivity.this._$_findCachedViewById(C4615R.C4620id.tv_chat_comment_reply_input);
                        Intrinsics.checkNotNullExpressionValue(tv_chat_comment_reply_input3, "tv_chat_comment_reply_input");
                        tv_chat_comment_reply_input3.setText(content);
                        TextView tv_chat_comment_reply_send = (TextView) ChatActivity.this._$_findCachedViewById(C4615R.C4620id.tv_chat_comment_reply_send);
                        Intrinsics.checkNotNullExpressionValue(tv_chat_comment_reply_send, "tv_chat_comment_reply_send");
                        tv_chat_comment_reply_send.setSelected(StringUtils.isNotEmpty(content));
                        TextViewCompat.setTextAppearance((TextView) ChatActivity.this._$_findCachedViewById(C4615R.C4620id.tv_chat_comment_reply_send), StringUtils.isNotEmpty(content) ? C4615R.C4623style.text_btn_12_regular : C4615R.C4623style.text_main_12_regular);
                    }
                });
            }
        }
        z = true;
        if (!z) {
        }
        PopupWindowService popupWindowService2 = this.mPopupWindowService;
        Intrinsics.checkNotNull(popupWindowService2);
        popupWindowService2.commentInput(this, obj, hintText, 200, false, new OnInputCallBack() { // from class: com.seven.movie.im.mvp.ui.activity.ChatActivity$dialogInputView$1
            @Override // com.seven.movie.commonservice.lvideo.service.OnInputCallBack
            public /* synthetic */ void onAddFile() {
                OnInputCallBack.CC.$default$onAddFile(this);
            }

            @Override // com.seven.movie.commonservice.lvideo.service.OnInputCallBack
            public void onConfirm(@NotNull String content) {
                Intrinsics.checkNotNullParameter(content, "content");
                ChatActivity.this.clickSendComment(content);
                TextView tv_chat_comment_reply_input3 = (TextView) ChatActivity.this._$_findCachedViewById(C4615R.C4620id.tv_chat_comment_reply_input);
                Intrinsics.checkNotNullExpressionValue(tv_chat_comment_reply_input3, "tv_chat_comment_reply_input");
                tv_chat_comment_reply_input3.setText("");
                TextView tv_chat_comment_reply_input4 = (TextView) ChatActivity.this._$_findCachedViewById(C4615R.C4620id.tv_chat_comment_reply_input);
                Intrinsics.checkNotNullExpressionValue(tv_chat_comment_reply_input4, "tv_chat_comment_reply_input");
                tv_chat_comment_reply_input4.setHint("输入消息...");
                TextView tv_chat_comment_reply_send = (TextView) ChatActivity.this._$_findCachedViewById(C4615R.C4620id.tv_chat_comment_reply_send);
                Intrinsics.checkNotNullExpressionValue(tv_chat_comment_reply_send, "tv_chat_comment_reply_send");
                tv_chat_comment_reply_send.setSelected(false);
                TextViewCompat.setTextAppearance((TextView) ChatActivity.this._$_findCachedViewById(C4615R.C4620id.tv_chat_comment_reply_send), C4615R.C4623style.text_main_12_regular);
            }

            @Override // com.seven.movie.commonservice.lvideo.service.OnInputCallBack
            public void onCancel(@NotNull String content) {
                Intrinsics.checkNotNullParameter(content, "content");
                TextView tv_chat_comment_reply_input3 = (TextView) ChatActivity.this._$_findCachedViewById(C4615R.C4620id.tv_chat_comment_reply_input);
                Intrinsics.checkNotNullExpressionValue(tv_chat_comment_reply_input3, "tv_chat_comment_reply_input");
                tv_chat_comment_reply_input3.setText(content);
                TextView tv_chat_comment_reply_send = (TextView) ChatActivity.this._$_findCachedViewById(C4615R.C4620id.tv_chat_comment_reply_send);
                Intrinsics.checkNotNullExpressionValue(tv_chat_comment_reply_send, "tv_chat_comment_reply_send");
                tv_chat_comment_reply_send.setSelected(StringUtils.isNotEmpty(content));
                TextViewCompat.setTextAppearance((TextView) ChatActivity.this._$_findCachedViewById(C4615R.C4620id.tv_chat_comment_reply_send), StringUtils.isNotEmpty(content) ? C4615R.C4623style.text_btn_12_regular : C4615R.C4623style.text_main_12_regular);
            }
        });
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
        TextView tv_chat_comment_reply_input = (TextView) _$_findCachedViewById(C4615R.C4620id.tv_chat_comment_reply_input);
        Intrinsics.checkNotNullExpressionValue(tv_chat_comment_reply_input, "tv_chat_comment_reply_input");
        tv_chat_comment_reply_input.setText("");
        TextView tv_chat_comment_reply_input2 = (TextView) _$_findCachedViewById(C4615R.C4620id.tv_chat_comment_reply_input);
        Intrinsics.checkNotNullExpressionValue(tv_chat_comment_reply_input2, "tv_chat_comment_reply_input");
        tv_chat_comment_reply_input2.setHint("输入消息...");
        TextView tv_chat_comment_reply_send = (TextView) _$_findCachedViewById(C4615R.C4620id.tv_chat_comment_reply_send);
        Intrinsics.checkNotNullExpressionValue(tv_chat_comment_reply_send, "tv_chat_comment_reply_send");
        tv_chat_comment_reply_send.setSelected(false);
        TextViewCompat.setTextAppearance((TextView) _$_findCachedViewById(C4615R.C4620id.tv_chat_comment_reply_send), C4615R.C4623style.text_main_12_regular);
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
