package com.seven.movie.im.mvp.ui.activity;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.widget.TextViewCompat;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.facebook.common.util.UriUtil;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.base.HLWBasePageActivity;
import com.seven.movie.commonres.widget.marquee.MarqueeLayout;
import com.seven.movie.commonsdk.core.RouterHub.DialogComponent;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.entity.ISessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.im.R;
import com.seven.movie.im.mvp.contract.ChatContract$View;
import com.seven.movie.im.mvp.presenter.ChatPresenter;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000bJ\u000e\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000bJ\b\u0010\u0011\u001a\u00020\u0012H\u0014J\b\u0010\u0013\u001a\u00020\rH\u0002J\b\u0010\u0014\u001a\u00020\rH\u0014J\b\u0010\u0015\u001a\u00020\rH\u0014J\b\u0010\u0016\u001a\u00020\u0006H\u0016J\b\u0010\u0017\u001a\u00020\rH\u0014J\u0012\u0010\u0018\u001a\u00020\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0014J\u0010\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u0006H\u0016J\u0010\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\u0010\u0010 \u001a\u00020\r2\u0006\u0010!\u001a\u00020\u000bH\u0016J\u0010\u0010\"\u001a\u00020\r2\u0006\u0010#\u001a\u00020\u0012H\u0016J\u0010\u0010$\u001a\u00020\r2\u0006\u0010%\u001a\u00020\u000bH\u0016J\b\u0010&\u001a\u00020\rH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/seven/movie/im/mvp/ui/activity/ChatActivity;", "Lcom/seven/movie/common/base/HLWBasePageActivity;", "Lcom/seven/movie/im/mvp/presenter/ChatPresenter;", "Lcom/seven/movie/im/mvp/contract/ChatContract$View;", "()V", "isLf", "", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "mlNotice", "Lcom/seven/movie/commonres/widget/marquee/MarqueeLayout;", "", "clickSendComment", "", "content", "dialogInputView", "hintText", "getLayoutId", "", "initReplyView", "initTitleBarView", "initWidget", "isChatActivity", "onDestroy", "onRightTitleClick", "rightView", "Landroid/view/View;", "setEndView", "show", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showChatNickname", "nickName", "showMsgListPosition", "msgPosition", "showNotice", "noticeMsg", "showPopupWindow", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
@Route(path = "/chat/ChatActivity")
public final class ChatActivity extends HLWBasePageActivity<ChatPresenter> implements ChatContract$View {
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
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

    public boolean isChatActivity() {
        return true;
    }

    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        this.mPresenter = new ChatPresenter(new ChatActivity$setupActivityComponent$1(), this);
    }

    protected int getLayoutId() {
        return R.layout.activity_chat;
    }

    protected void initTitleBarView() {
        this.isLf = getIntent().getBooleanExtra(ApiConstant.IS_LOUFENG, false);
        String str = "";
        if (this.isLf) {
            this.mTitleBarView.hasBackAndTitle(str);
            return;
        }
        this.mTitleBarView.hasBackAndTitleAndRTxt(str, ConstantUtils.PLACEHOLDER_STR_ONE);
        Drawable drawable = ContextCompat.getDrawable(this, R.mipmap.chat_more);
        int dpToPixel = (int) DeviceUtils.dpToPixel(this, 24.0f);
        Intrinsics.checkNotNull(drawable);
        drawable.setBounds(0, 0, dpToPixel, dpToPixel);
        this.mTitleBarView.setRightTxtDrawable2(drawable);
    }

    protected void initWidget() {
        super.initWidget();
        this.mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(DialogComponent.POPUP_WINDOW_SERVICE);
        this.mlNotice = (MarqueeLayout) findViewById(R.id.ml_chat_notice);
        initReplyView();
    }

    protected void onRightTitleClick(@Nullable View view) {
        super.onRightTitleClick(view);
        ChatPresenter chatPresenter = (ChatPresenter) this.mPresenter;
        boolean blackout = chatPresenter != null ? chatPresenter.getBlackout() : false;
        PopupWindowService popupWindowService = this.mPopupWindowService;
        if (popupWindowService != null) {
            popupWindowService.chatSettingView(this, blackout, view, new ChatActivity$onRightTitleClick$1(this));
        }
    }

    public void showNotice(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "noticeMsg");
        List arrayList = new ArrayList();
        arrayList.add(str);
        str = this.mlNotice;
        if (str != null) {
            str.setVisibility(0);
        }
        str = this.mlNotice;
        if (str != null) {
            str.setData(arrayList);
        }
        str = this.mlNotice;
        if (str != null) {
            str.setRightViewShow(true);
        }
    }

    public void setEndView(boolean z) {
        if (this.isLf) {
            TextView textView = (TextView) _$_findCachedViewById(R.id.tv_result);
            Intrinsics.checkNotNullExpressionValue(textView, "tv_result");
            int i = 0;
            textView.setVisibility(z ? 0 : 8);
            LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.ll_chat_comment_reply_container);
            Intrinsics.checkNotNullExpressionValue(linearLayout, "ll_chat_comment_reply_container");
            if (z) {
                i = 8;
            }
            linearLayout.setVisibility(i);
        }
    }

    public void showChatNickname(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "nickName");
        this.mTitleBarView.updateTitle(str);
    }

    public void showMsgListPosition(int i) {
        this.ptrRecyclerView.scrollToPosition(i);
    }

    private final void initReplyView() {
        ((TextView) _$_findCachedViewById(R.id.tv_chat_comment_reply_input)).setOnClickListener(new ChatActivity$initReplyView$1(this));
        ((TextView) _$_findCachedViewById(R.id.tv_chat_comment_reply_send)).setOnClickListener(new ChatActivity$initReplyView$2(this));
        ((ImageView) _$_findCachedViewById(R.id.iv_add_file)).setOnClickListener(new ChatActivity$initReplyView$3(this));
    }

    public final void dialogInputView(@NotNull String str) {
        Object obj;
        String str2;
        PopupWindowService popupWindowService;
        Intrinsics.checkNotNullParameter(str, "hintText");
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_chat_comment_reply_input);
        String str3 = "tv_chat_comment_reply_input";
        Intrinsics.checkNotNullExpressionValue(textView, str3);
        Object obj2 = textView.getText().toString();
        if (obj2 != null) {
            if (!StringsKt.isBlank(obj2)) {
                obj = null;
                if (obj == null) {
                    textView = (TextView) _$_findCachedViewById(R.id.tv_chat_comment_reply_input);
                    Intrinsics.checkNotNullExpressionValue(textView, str3);
                    textView.setHint(str);
                } else {
                    str = "";
                }
                str2 = str;
                popupWindowService = this.mPopupWindowService;
                Intrinsics.checkNotNull(popupWindowService);
                popupWindowService.commentInput(this, obj2, str2, 200, false, new ChatActivity$dialogInputView$1(this));
            }
        }
        obj = 1;
        if (obj == null) {
            str = "";
        } else {
            textView = (TextView) _$_findCachedViewById(R.id.tv_chat_comment_reply_input);
            Intrinsics.checkNotNullExpressionValue(textView, str3);
            textView.setHint(str);
        }
        str2 = str;
        popupWindowService = this.mPopupWindowService;
        Intrinsics.checkNotNull(popupWindowService);
        popupWindowService.commentInput(this, obj2, str2, 200, false, new ChatActivity$dialogInputView$1(this));
    }

    public final void clickSendComment(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, UriUtil.LOCAL_CONTENT_SCHEME);
        ISessionUser iSessionUser = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(iSessionUser, "MMKVSessionManager.getDefault()");
        if (iSessionUser.isSVIPUP()) {
            ChatPresenter chatPresenter = (ChatPresenter) this.mPresenter;
            if (chatPresenter != null) {
                ChatPresenter.replyMsg$default(chatPresenter, str, 20, null, 4, null);
            }
            TextView textView = (TextView) _$_findCachedViewById(R.id.tv_chat_comment_reply_input);
            String str2 = "tv_chat_comment_reply_input";
            Intrinsics.checkNotNullExpressionValue(textView, str2);
            textView.setText("");
            textView = (TextView) _$_findCachedViewById(R.id.tv_chat_comment_reply_input);
            Intrinsics.checkNotNullExpressionValue(textView, str2);
            textView.setHint("输入消息...");
            textView = (TextView) _$_findCachedViewById(R.id.tv_chat_comment_reply_send);
            Intrinsics.checkNotNullExpressionValue(textView, "tv_chat_comment_reply_send");
            textView.setSelected(false);
            TextViewCompat.setTextAppearance((TextView) _$_findCachedViewById(R.id.tv_chat_comment_reply_send), R.style.text_main_12_regular);
            return;
        }
        showPopupWindow();
    }

    private final void showPopupWindow() {
        PopupWindowService popupWindowService = this.mPopupWindowService;
        if (popupWindowService != null) {
            popupWindowService.centerPopupChoose(this, "成为【超级VIP】即可发送私信", "去购买", ChatActivity$showPopupWindow$1.INSTANCE, "取消", null);
        }
    }

    protected void onDestroy() {
        super.onDestroy();
        MarqueeLayout marqueeLayout = this.mlNotice;
        if (marqueeLayout != null) {
            marqueeLayout.release();
        }
    }
}
