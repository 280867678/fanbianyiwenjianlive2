package com.seven.movie.p084im.mvp.p087ui.activity;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.TextViewCompat;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.StringUtils;
import com.facebook.common.util.UriUtil;
import com.jess.arms.integration.AppManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBasePageActivity;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.lvideo.service.OnInputCallBack;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.p084im.C4615R;
import com.seven.movie.p084im.mvp.contract.ChatContract;
import com.seven.movie.p084im.mvp.contract.ChatOrderContract;
import com.seven.movie.p084im.mvp.model.entity.rep.IMOrderInfo;
import com.seven.movie.p084im.mvp.presenter.ChatOrderPresenter;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@Route(path = RouterHub.ChatComponent.CHAT_ORDER_SESSION_ACTIVITY)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\nJ\b\u0010\u000f\u001a\u00020\fH\u0014J\b\u0010\u0010\u001a\u00020\bH\u0002J\b\u0010\u0011\u001a\u00020\bH\u0014J\b\u0010\u0012\u001a\u00020\bH\u0014J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\bH\u0016J\b\u0010\u0016\u001a\u00020\bH\u0014J\u0012\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0014J\u0010\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\bH\u0016J\u0010\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\fH\u0016J\u0010\u0010 \u001a\u00020\b2\u0006\u0010!\u001a\u00020\"H\u0016J\b\u0010#\u001a\u00020\bH\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, m104d2 = {"Lcom/seven/movie/im/mvp/ui/activity/OrderChatActivity;", "Lcom/seven/movie/common/base/HLWBasePageActivity;", "Lcom/seven/movie/im/mvp/presenter/ChatOrderPresenter;", "Lcom/seven/movie/im/mvp/contract/ChatOrderContract$View;", "()V", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "clickSendComment", "", UriUtil.LOCAL_CONTENT_SCHEME, "", "contentType", "", "dialogInputView", "hintText", "getLayoutId", "initReplyView", "initTitleBarView", "initWidget", "isOrderChatActivity", "", "onBackPressed", "onDestroy", "onRightTitleClick", "rightView", "Landroid/view/View;", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showFinishOrderView", "showMsgListPosition", "msgPosition", "showOrderInfo", "orderInfo", "Lcom/seven/movie/im/mvp/model/entity/rep/IMOrderInfo;", "showPopupWindow", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.im.mvp.ui.activity.OrderChatActivity */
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
        return C4615R.C4622layout.activity_chat_order;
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

    @Override // com.seven.movie.p084im.mvp.contract.ChatOrderContract.View
    public void showOrderInfo(@NotNull IMOrderInfo orderInfo) {
        Intrinsics.checkNotNullParameter(orderInfo, "orderInfo");
        orderInfo.getWorkStatus();
    }

    @Override // com.seven.movie.p084im.mvp.contract.ChatOrderContract.View
    public void showMsgListPosition(int i) {
        this.ptrRecyclerView.scrollToPosition(i);
    }

    @Override // com.seven.movie.p084im.mvp.contract.ChatOrderContract.View
    public void showFinishOrderView() {
        LinearLayout ll_chat_comment_reply_container = (LinearLayout) _$_findCachedViewById(C4615R.C4620id.ll_chat_comment_reply_container);
        Intrinsics.checkNotNullExpressionValue(ll_chat_comment_reply_container, "ll_chat_comment_reply_container");
        ll_chat_comment_reply_container.setVisibility(8);
        this.mTitleBarView.updateRightTxt("");
        this.mTitleBarView.showRightText(false);
    }

    private final void initReplyView() {
        ((TextView) _$_findCachedViewById(C4615R.C4620id.tv_chat_comment_reply_input)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.im.mvp.ui.activity.OrderChatActivity$initReplyView$1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@NotNull View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                OrderChatActivity.this.dialogInputView("输入消息...");
            }
        });
        ((TextView) _$_findCachedViewById(C4615R.C4620id.tv_chat_comment_reply_send)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.im.mvp.ui.activity.OrderChatActivity$initReplyView$2
            /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
            /* JADX WARN: Removed duplicated region for block: B:9:0x0026 A[RETURN] */
            @Override // com.common.use.delayclick.HOnClickListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void onMultiClick(@Nullable View view) {
                boolean z;
                boolean isBlank;
                TextView tv_chat_comment_reply_input = (TextView) OrderChatActivity.this._$_findCachedViewById(C4615R.C4620id.tv_chat_comment_reply_input);
                Intrinsics.checkNotNullExpressionValue(tv_chat_comment_reply_input, "tv_chat_comment_reply_input");
                String obj = tv_chat_comment_reply_input.getText().toString();
                if (obj != null) {
                    isBlank = StringsKt__StringsJVMKt.isBlank(obj);
                    if (!isBlank) {
                        z = false;
                        if (z) {
                            OrderChatActivity.clickSendComment$default(OrderChatActivity.this, obj, 0, 2, null);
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
        ((ImageView) _$_findCachedViewById(C4615R.C4620id.iv_add_file)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.im.mvp.ui.activity.OrderChatActivity$initReplyView$3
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
                popupWindowService.commentInput(this, obj, hintText, 200, false, false, new OnInputCallBack() { // from class: com.seven.movie.im.mvp.ui.activity.OrderChatActivity$dialogInputView$1
                    @Override // com.seven.movie.commonservice.lvideo.service.OnInputCallBack
                    public /* synthetic */ void onAddFile() {
                        OnInputCallBack.CC.$default$onAddFile(this);
                    }

                    @Override // com.seven.movie.commonservice.lvideo.service.OnInputCallBack
                    public void onConfirm(@NotNull String content) {
                        Intrinsics.checkNotNullParameter(content, "content");
                        OrderChatActivity.clickSendComment$default(OrderChatActivity.this, content, 0, 2, null);
                        TextView tv_chat_comment_reply_input3 = (TextView) OrderChatActivity.this._$_findCachedViewById(C4615R.C4620id.tv_chat_comment_reply_input);
                        Intrinsics.checkNotNullExpressionValue(tv_chat_comment_reply_input3, "tv_chat_comment_reply_input");
                        tv_chat_comment_reply_input3.setText("");
                        TextView tv_chat_comment_reply_input4 = (TextView) OrderChatActivity.this._$_findCachedViewById(C4615R.C4620id.tv_chat_comment_reply_input);
                        Intrinsics.checkNotNullExpressionValue(tv_chat_comment_reply_input4, "tv_chat_comment_reply_input");
                        tv_chat_comment_reply_input4.setHint("输入消息...");
                        TextView tv_chat_comment_reply_send = (TextView) OrderChatActivity.this._$_findCachedViewById(C4615R.C4620id.tv_chat_comment_reply_send);
                        Intrinsics.checkNotNullExpressionValue(tv_chat_comment_reply_send, "tv_chat_comment_reply_send");
                        tv_chat_comment_reply_send.setSelected(false);
                        TextViewCompat.setTextAppearance((TextView) OrderChatActivity.this._$_findCachedViewById(C4615R.C4620id.tv_chat_comment_reply_send), C4615R.C4623style.text_main_12_regular);
                    }

                    @Override // com.seven.movie.commonservice.lvideo.service.OnInputCallBack
                    public void onCancel(@NotNull String content) {
                        Intrinsics.checkNotNullParameter(content, "content");
                        TextView tv_chat_comment_reply_input3 = (TextView) OrderChatActivity.this._$_findCachedViewById(C4615R.C4620id.tv_chat_comment_reply_input);
                        Intrinsics.checkNotNullExpressionValue(tv_chat_comment_reply_input3, "tv_chat_comment_reply_input");
                        tv_chat_comment_reply_input3.setText(content);
                        TextView tv_chat_comment_reply_send = (TextView) OrderChatActivity.this._$_findCachedViewById(C4615R.C4620id.tv_chat_comment_reply_send);
                        Intrinsics.checkNotNullExpressionValue(tv_chat_comment_reply_send, "tv_chat_comment_reply_send");
                        tv_chat_comment_reply_send.setSelected(StringUtils.isNotEmpty(content));
                        TextViewCompat.setTextAppearance((TextView) OrderChatActivity.this._$_findCachedViewById(C4615R.C4620id.tv_chat_comment_reply_send), StringUtils.isNotEmpty(content) ? C4615R.C4623style.text_btn_12_regular : C4615R.C4623style.text_main_12_regular);
                    }
                });
            }
        }
        z = true;
        if (!z) {
        }
        PopupWindowService popupWindowService2 = this.mPopupWindowService;
        Intrinsics.checkNotNull(popupWindowService2);
        popupWindowService2.commentInput(this, obj, hintText, 200, false, false, new OnInputCallBack() { // from class: com.seven.movie.im.mvp.ui.activity.OrderChatActivity$dialogInputView$1
            @Override // com.seven.movie.commonservice.lvideo.service.OnInputCallBack
            public /* synthetic */ void onAddFile() {
                OnInputCallBack.CC.$default$onAddFile(this);
            }

            @Override // com.seven.movie.commonservice.lvideo.service.OnInputCallBack
            public void onConfirm(@NotNull String content) {
                Intrinsics.checkNotNullParameter(content, "content");
                OrderChatActivity.clickSendComment$default(OrderChatActivity.this, content, 0, 2, null);
                TextView tv_chat_comment_reply_input3 = (TextView) OrderChatActivity.this._$_findCachedViewById(C4615R.C4620id.tv_chat_comment_reply_input);
                Intrinsics.checkNotNullExpressionValue(tv_chat_comment_reply_input3, "tv_chat_comment_reply_input");
                tv_chat_comment_reply_input3.setText("");
                TextView tv_chat_comment_reply_input4 = (TextView) OrderChatActivity.this._$_findCachedViewById(C4615R.C4620id.tv_chat_comment_reply_input);
                Intrinsics.checkNotNullExpressionValue(tv_chat_comment_reply_input4, "tv_chat_comment_reply_input");
                tv_chat_comment_reply_input4.setHint("输入消息...");
                TextView tv_chat_comment_reply_send = (TextView) OrderChatActivity.this._$_findCachedViewById(C4615R.C4620id.tv_chat_comment_reply_send);
                Intrinsics.checkNotNullExpressionValue(tv_chat_comment_reply_send, "tv_chat_comment_reply_send");
                tv_chat_comment_reply_send.setSelected(false);
                TextViewCompat.setTextAppearance((TextView) OrderChatActivity.this._$_findCachedViewById(C4615R.C4620id.tv_chat_comment_reply_send), C4615R.C4623style.text_main_12_regular);
            }

            @Override // com.seven.movie.commonservice.lvideo.service.OnInputCallBack
            public void onCancel(@NotNull String content) {
                Intrinsics.checkNotNullParameter(content, "content");
                TextView tv_chat_comment_reply_input3 = (TextView) OrderChatActivity.this._$_findCachedViewById(C4615R.C4620id.tv_chat_comment_reply_input);
                Intrinsics.checkNotNullExpressionValue(tv_chat_comment_reply_input3, "tv_chat_comment_reply_input");
                tv_chat_comment_reply_input3.setText(content);
                TextView tv_chat_comment_reply_send = (TextView) OrderChatActivity.this._$_findCachedViewById(C4615R.C4620id.tv_chat_comment_reply_send);
                Intrinsics.checkNotNullExpressionValue(tv_chat_comment_reply_send, "tv_chat_comment_reply_send");
                tv_chat_comment_reply_send.setSelected(StringUtils.isNotEmpty(content));
                TextViewCompat.setTextAppearance((TextView) OrderChatActivity.this._$_findCachedViewById(C4615R.C4620id.tv_chat_comment_reply_send), StringUtils.isNotEmpty(content) ? C4615R.C4623style.text_btn_12_regular : C4615R.C4623style.text_main_12_regular);
            }
        });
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
