package com.seven.movie.im.mvp.ui.activity;

import android.widget.TextView;
import androidx.core.widget.TextViewCompat;
import com.common.use.util.StringUtils;
import com.facebook.common.util.UriUtil;
import com.seven.movie.commonservice.lvideo.service.OnInputCallBack;
import com.seven.movie.commonservice.lvideo.service.OnInputCallBack.-CC;
import com.seven.movie.im.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/seven/movie/im/mvp/ui/activity/OrderChatActivity$dialogInputView$1", "Lcom/seven/movie/commonservice/lvideo/service/OnInputCallBack;", "onCancel", "", "content", "", "onConfirm", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class OrderChatActivity$dialogInputView$1 implements OnInputCallBack {
    final /* synthetic */ OrderChatActivity this$0;

    public /* synthetic */ void onAddFile() {
        -CC.$default$onAddFile(this);
    }

    OrderChatActivity$dialogInputView$1(OrderChatActivity orderChatActivity) {
        this.this$0 = orderChatActivity;
    }

    public void onConfirm(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, UriUtil.LOCAL_CONTENT_SCHEME);
        OrderChatActivity.clickSendComment$default(this.this$0, str, 0, 2, null);
        TextView textView = (TextView) this.this$0._$_findCachedViewById(R.id.tv_chat_comment_reply_input);
        String str2 = "tv_chat_comment_reply_input";
        Intrinsics.checkNotNullExpressionValue(textView, str2);
        textView.setText("");
        textView = (TextView) this.this$0._$_findCachedViewById(R.id.tv_chat_comment_reply_input);
        Intrinsics.checkNotNullExpressionValue(textView, str2);
        textView.setHint("输入消息...");
        textView = (TextView) this.this$0._$_findCachedViewById(R.id.tv_chat_comment_reply_send);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_chat_comment_reply_send");
        textView.setSelected(false);
        TextViewCompat.setTextAppearance((TextView) this.this$0._$_findCachedViewById(R.id.tv_chat_comment_reply_send), R.style.text_main_12_regular);
    }

    public void onCancel(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, UriUtil.LOCAL_CONTENT_SCHEME);
        TextView textView = (TextView) this.this$0._$_findCachedViewById(R.id.tv_chat_comment_reply_input);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_chat_comment_reply_input");
        textView.setText(str);
        textView = (TextView) this.this$0._$_findCachedViewById(R.id.tv_chat_comment_reply_send);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_chat_comment_reply_send");
        textView.setSelected(StringUtils.isNotEmpty(str));
        TextViewCompat.setTextAppearance((TextView) this.this$0._$_findCachedViewById(R.id.tv_chat_comment_reply_send), StringUtils.isNotEmpty(str) != null ? R.style.text_btn_12_regular : R.style.text_main_12_regular);
    }
}
