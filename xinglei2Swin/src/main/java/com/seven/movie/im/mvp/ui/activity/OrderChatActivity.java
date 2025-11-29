package com.seven.movie.im.mvp.ui.activity;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.TextViewCompat;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.facebook.common.util.UriUtil;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.integration.AppManager;
import com.seven.movie.common.base.HLWBasePageActivity;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub.DialogComponent;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.im.R;
import com.seven.movie.im.mvp.contract.ChatOrderContract$View;
import com.seven.movie.im.mvp.model.entity.rep.IMOrderInfo;
import com.seven.movie.im.mvp.presenter.ChatOrderPresenter;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\nJ\b\u0010\u000f\u001a\u00020\fH\u0014J\b\u0010\u0010\u001a\u00020\bH\u0002J\b\u0010\u0011\u001a\u00020\bH\u0014J\b\u0010\u0012\u001a\u00020\bH\u0014J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\bH\u0016J\b\u0010\u0016\u001a\u00020\bH\u0014J\u0012\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0014J\u0010\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\bH\u0016J\u0010\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\fH\u0016J\u0010\u0010 \u001a\u00020\b2\u0006\u0010!\u001a\u00020\"H\u0016J\b\u0010#\u001a\u00020\bH\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/seven/movie/im/mvp/ui/activity/OrderChatActivity;", "Lcom/seven/movie/common/base/HLWBasePageActivity;", "Lcom/seven/movie/im/mvp/presenter/ChatOrderPresenter;", "Lcom/seven/movie/im/mvp/contract/ChatOrderContract$View;", "()V", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "clickSendComment", "", "content", "", "contentType", "", "dialogInputView", "hintText", "getLayoutId", "initReplyView", "initTitleBarView", "initWidget", "isOrderChatActivity", "", "onBackPressed", "onDestroy", "onRightTitleClick", "rightView", "Landroid/view/View;", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showFinishOrderView", "showMsgListPosition", "msgPosition", "showOrderInfo", "orderInfo", "Lcom/seven/movie/im/mvp/model/entity/rep/IMOrderInfo;", "showPopupWindow", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
@Route(path = "/chat/OrderChatActivity")
public final class OrderChatActivity extends HLWBasePageActivity<ChatOrderPresenter> implements ChatOrderContract$View {
    private HashMap _$_findViewCache;
    private PopupWindowService mPopupWindowService;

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

    public boolean isOrderChatActivity() {
        return true;
    }

    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        this.mPresenter = new ChatOrderPresenter(new OrderChatActivity$setupActivityComponent$1(), this);
    }

    protected int getLayoutId() {
        return R.layout.activity_chat_order;
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitleAndRTxt("官方客服", "发日志");
        this.mTitleBarView.chooseWhiteTheme();
    }

    protected void initWidget() {
        super.initWidget();
        this.mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(DialogComponent.POPUP_WINDOW_SERVICE);
        this.ptrRecyclerView.clipPaddingBottom(16);
        initReplyView();
    }

    protected void onRightTitleClick(@Nullable View view) {
        ChatOrderPresenter chatOrderPresenter = (ChatOrderPresenter) this.mPresenter;
        if (chatOrderPresenter != null) {
            chatOrderPresenter.uploadLogInfo();
        }
    }

    public void showOrderInfo(@NotNull IMOrderInfo iMOrderInfo) {
        Intrinsics.checkNotNullParameter(iMOrderInfo, "orderInfo");
        iMOrderInfo.getWorkStatus();
    }

    public void showMsgListPosition(int i) {
        this.ptrRecyclerView.scrollToPosition(i);
    }

    public void showFinishOrderView() {
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.ll_chat_comment_reply_container);
        Intrinsics.checkNotNullExpressionValue(linearLayout, "ll_chat_comment_reply_container");
        linearLayout.setVisibility(8);
        this.mTitleBarView.updateRightTxt("");
        this.mTitleBarView.showRightText(false);
    }

    private final void initReplyView() {
        ((TextView) _$_findCachedViewById(R.id.tv_chat_comment_reply_input)).setOnClickListener(new OrderChatActivity$initReplyView$1(this));
        ((TextView) _$_findCachedViewById(R.id.tv_chat_comment_reply_send)).setOnClickListener(new OrderChatActivity$initReplyView$2(this));
        ((ImageView) _$_findCachedViewById(R.id.iv_add_file)).setOnClickListener(new OrderChatActivity$initReplyView$3(this));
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
                popupWindowService.commentInput(this, obj2, str2, 200, false, false, new OrderChatActivity$dialogInputView$1(this));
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
        popupWindowService.commentInput(this, obj2, str2, 200, false, false, new OrderChatActivity$dialogInputView$1(this));
    }

    public static /* synthetic */ void clickSendComment$default(OrderChatActivity orderChatActivity, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        orderChatActivity.clickSendComment(str, i);
    }

    public final void clickSendComment(@NotNull String str, int i) {
        Intrinsics.checkNotNullParameter(str, UriUtil.LOCAL_CONTENT_SCHEME);
        ChatOrderPresenter chatOrderPresenter = (ChatOrderPresenter) this.mPresenter;
        if (chatOrderPresenter != null) {
            ChatOrderPresenter.replyMsg$default(chatOrderPresenter, str, i, null, 4, null);
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_chat_comment_reply_input);
        i = "tv_chat_comment_reply_input";
        Intrinsics.checkNotNullExpressionValue(textView, i);
        textView.setText("");
        textView = (TextView) _$_findCachedViewById(R.id.tv_chat_comment_reply_input);
        Intrinsics.checkNotNullExpressionValue(textView, i);
        textView.setHint("输入消息...");
        textView = (TextView) _$_findCachedViewById(R.id.tv_chat_comment_reply_send);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_chat_comment_reply_send");
        textView.setSelected(0);
        TextViewCompat.setTextAppearance((TextView) _$_findCachedViewById(R.id.tv_chat_comment_reply_send), R.style.text_main_12_regular);
    }

    private final void showPopupWindow() {
        PopupWindowService popupWindowService = this.mPopupWindowService;
        if (popupWindowService != null) {
            AppManager appManager = AppManager.getAppManager();
            Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
            popupWindowService.centerPopupChoose(appManager.getTopActivity(), "成为【超级VIP】即可发送私信", "去购买", OrderChatActivity$showPopupWindow$1.INSTANCE, "取消", null);
        }
    }

    protected void onDestroy() {
        super.onDestroy();
    }

    public void onBackPressed() {
        super.onBackPressed();
        EventBus.getDefault().post(Boolean.valueOf(true), EventBusHub.REFRESH_FEEDBACK_RED);
    }
}
