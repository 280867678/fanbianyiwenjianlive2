package com.seven.movie.im.mvp.ui.activity;

import android.view.View;
import android.widget.TextView;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.im.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/seven/movie/im/mvp/ui/activity/OrderChatActivity$initReplyView$2", "Lcom/common/use/delayclick/HOnClickListener;", "onMultiClick", "", "p0", "Landroid/view/View;", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class OrderChatActivity$initReplyView$2 extends HOnClickListener {
    final /* synthetic */ OrderChatActivity this$0;

    OrderChatActivity$initReplyView$2(OrderChatActivity orderChatActivity) {
        this.this$0 = orderChatActivity;
    }

    public void onMultiClick(@Nullable View view) {
        Object obj;
        TextView textView = (TextView) this.this$0._$_findCachedViewById(R.id.tv_chat_comment_reply_input);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_chat_comment_reply_input");
        view = textView.getText().toString();
        if (view != null) {
            if (!StringsKt.isBlank(view)) {
                obj = null;
                if (obj != null) {
                    OrderChatActivity.clickSendComment$default(this.this$0, view, 0, 2, null);
                }
            }
        }
        obj = 1;
        if (obj != null) {
            OrderChatActivity.clickSendComment$default(this.this$0, view, 0, 2, null);
        }
    }
}
