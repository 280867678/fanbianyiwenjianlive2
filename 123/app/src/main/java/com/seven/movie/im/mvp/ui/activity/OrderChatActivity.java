package com.seven.movie.im.mvp.ui.activity;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.TextViewCompat;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.delayclick.HOnClickListener;
import com.facebook.common.util.UriUtil;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.integration.AppManager;
import com.seven.movie.common.base.HLWBasePageActivity;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.im.R;
import com.seven.movie.im.mvp.contract.ChatContract;
import com.seven.movie.im.mvp.contract.ChatOrderContract;
import com.seven.movie.im.mvp.model.entity.rep.IMOrderInfo;
import com.seven.movie.im.mvp.presenter.ChatOrderPresenter;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.cms.CMSAttributeTableGenerator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@Route(path = RouterHub.ChatComponent.CHAT_ORDER_SESSION_ACTIVITY)
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\nJ\b\u0010\u000f\u001a\u00020\fH\u0014J\b\u0010\u0010\u001a\u00020\bH\u0002J\b\u0010\u0011\u001a\u00020\bH\u0014J\b\u0010\u0012\u001a\u00020\bH\u0014J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\bH\u0016J\b\u0010\u0016\u001a\u00020\bH\u0014J\u0012\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0014J\u0010\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\bH\u0016J\u0010\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\fH\u0016J\u0010\u0010 \u001a\u00020\b2\u0006\u0010!\u001a\u00020\"H\u0016J\b\u0010#\u001a\u00020\bH\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/seven/movie/im/mvp/ui/activity/OrderChatActivity;", "Lcom/seven/movie/common/base/HLWBasePageActivity;", "Lcom/seven/movie/im/mvp/presenter/ChatOrderPresenter;", "Lcom/seven/movie/im/mvp/contract/ChatOrderContract$View;", "()V", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "clickSendComment", "", UriUtil.LOCAL_CONTENT_SCHEME, "", CMSAttributeTableGenerator.CONTENT_TYPE, "", "dialogInputView", "hintText", "getLayoutId", "initReplyView", "initTitleBarView", "initWidget", "isOrderChatActivity", "", "onBackPressed", "onDestroy", "onRightTitleClick", "rightView", "Landroid/view/View;", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showFinishOrderView", "showMsgListPosition", "msgPosition", "showOrderInfo", "orderInfo", "Lcom/seven/movie/im/mvp/model/entity/rep/IMOrderInfo;", "showPopupWindow", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes13.dex */
public final class OrderChatActivity extends HLWBasePageActivity<ChatOrderPresenter> implements ChatOrderContract.View {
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
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    public boolean isOrderChatActivity() {
        return true;
    }

    public static final /* synthetic */ ChatOrderPresenter access$getMPresenter$p(OrderChatActivity orderChatActivity) {
        return (ChatOrderPresenter) orderChatActivity.mPresenter;
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        this.mPresenter = new ChatOrderPresenter(new ChatContract.Model() { // from class: com.seven.movie.im.mvp.ui.activity.OrderChatActivity$setupActivityComponent$1
            @Override // com.jess.arms.mvp.IModel
            public void onDestroy() {
            }
        }, this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return R.layout.activity_chat_order;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitleAndRTxt("官方客服", "发日志");
        this.mTitleBarView.chooseWhiteTheme();
    }

    @Override // com.seven.movie.common.base.HLWBasePageActivity, com.seven.movie.common.base.HLWBaseActivity
    protected void initWidget() {
        super.initWidget();
        this.mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);
        this.ptrRecyclerView.clipPaddingBottom(16);
        initReplyView();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void onRightTitleClick(@Nullable View view) {
        ChatOrderPresenter chatOrderPresenter = (ChatOrderPresenter) this.mPresenter;
        if (chatOrderPresenter != null) {
            chatOrderPresenter.uploadLogInfo();
        }
    }

    @Override // com.seven.movie.im.mvp.contract.ChatOrderContract.View
    public void showOrderInfo(@NotNull IMOrderInfo orderInfo) {
        Intrinsics.checkNotNullParameter(orderInfo, "orderInfo");
        orderInfo.getWorkStatus();
    }

    @Override // com.seven.movie.im.mvp.contract.ChatOrderContract.View
    public void showMsgListPosition(int i) {
        this.ptrRecyclerView.scrollToPosition(i);
    }

    @Override // com.seven.movie.im.mvp.contract.ChatOrderContract.View
    public void showFinishOrderView() {
        LinearLayout ll_chat_comment_reply_container = (LinearLayout) _$_findCachedViewById(R.id.ll_chat_comment_reply_container);
        Intrinsics.checkNotNullExpressionValue(ll_chat_comment_reply_container, "ll_chat_comment_reply_container");
        ll_chat_comment_reply_container.setVisibility(8);
        this.mTitleBarView.updateRightTxt("");
        this.mTitleBarView.showRightText(false);
    }

    private final void initReplyView() {
        ((TextView) _$_findCachedViewById(R.id.tv_chat_comment_reply_input)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.im.mvp.ui.activity.OrderChatActivity$initReplyView$1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@NotNull View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                OrderChatActivity.this.dialogInputView("输入消息...");
            }
        });
        ((TextView) _$_findCachedViewById(R.id.tv_chat_comment_reply_send)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.im.mvp.ui.activity.OrderChatActivity$initReplyView$2
            /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
            /* JADX WARN: Removed duplicated region for block: B:9:0x0026 A[RETURN] */
            @Override // com.common.use.delayclick.HOnClickListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void onMultiClick(@org.jetbrains.annotations.Nullable android.view.View r5) {
                /*
                    r4 = this;
                    com.seven.movie.im.mvp.ui.activity.OrderChatActivity r5 = com.seven.movie.im.mvp.ui.activity.OrderChatActivity.this
                    int r0 = com.seven.movie.im.R.id.tv_chat_comment_reply_input
                    android.view.View r5 = r5._$_findCachedViewById(r0)
                    android.widget.TextView r5 = (android.widget.TextView) r5
                    java.lang.String r0 = "tv_chat_comment_reply_input"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
                    java.lang.CharSequence r5 = r5.getText()
                    java.lang.String r5 = r5.toString()
                    r0 = 0
                    if (r5 == 0) goto L_0x0023
                    boolean r1 = kotlin.text.StringsKt.isBlank(r5)
                    if (r1 == 0) goto L_0x0021
                    goto L_0x0023
                L_0x0021:
                    r1 = 0
                    goto L_0x0024
                L_0x0023:
                    r1 = 1
                L_0x0024:
                    if (r1 == 0) goto L_0x0027
                    return
                L_0x0027:
                    com.seven.movie.im.mvp.ui.activity.OrderChatActivity r1 = com.seven.movie.im.mvp.ui.activity.OrderChatActivity.this
                    r2 = 2
                    r3 = 0
                    com.seven.movie.im.mvp.ui.activity.OrderChatActivity.clickSendComment$default(r1, r5, r0, r2, r3)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.im.mvp.ui.activity.OrderChatActivity$initReplyView$2.onMultiClick(android.view.View):void");
            }
        });
        ((ImageView) _$_findCachedViewById(R.id.iv_add_file)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.im.mvp.ui.activity.OrderChatActivity$initReplyView$3
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@Nullable View view) {
                ChatOrderPresenter access$getMPresenter$p = OrderChatActivity.access$getMPresenter$p(OrderChatActivity.this);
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
    public final void dialogInputView(@org.jetbrains.annotations.NotNull java.lang.String r11) {
        /*
            r10 = this;
            java.lang.String r0 = "hintText"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            int r0 = com.seven.movie.im.R.id.tv_chat_comment_reply_input
            android.view.View r0 = r10._$_findCachedViewById(r0)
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
            android.view.View r0 = r10._$_findCachedViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            r0.setHint(r11)
            goto L_0x0039
        L_0x0037:
            java.lang.String r11 = ""
        L_0x0039:
            r5 = r11
            com.seven.movie.commonservice.dialog.service.PopupWindowService r2 = r10.mPopupWindowService
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            r6 = 200(0xc8, float:2.8E-43)
            r7 = 0
            r8 = 0
            com.seven.movie.im.mvp.ui.activity.OrderChatActivity$dialogInputView$1 r9 = new com.seven.movie.im.mvp.ui.activity.OrderChatActivity$dialogInputView$1
            r9.<init>()
            r3 = r10
            r2.commentInput(r3, r4, r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.im.mvp.ui.activity.OrderChatActivity.dialogInputView(java.lang.String):void");
    }

    public static /* synthetic */ void clickSendComment$default(OrderChatActivity orderChatActivity, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        orderChatActivity.clickSendComment(str, i);
    }

    public final void clickSendComment(@NotNull String content, int i) {
        Intrinsics.checkNotNullParameter(content, "content");
        ChatOrderPresenter chatOrderPresenter = (ChatOrderPresenter) this.mPresenter;
        if (chatOrderPresenter != null) {
            ChatOrderPresenter.replyMsg$default(chatOrderPresenter, content, i, null, 4, null);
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
            AppManager appManager = AppManager.getAppManager();
            Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
            popupWindowService.centerPopupChoose(appManager.getTopActivity(), "成为【超级VIP】即可发送私信", "去购买", OrderChatActivity$showPopupWindow$1.INSTANCE, "取消", null);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        EventBus.getDefault().post(true, EventBusHub.REFRESH_FEEDBACK_RED);
    }
}
