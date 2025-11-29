package com.seven.movie.pay.mvp.ui.activity;

import android.text.TextUtils;
import android.view.View;
import android.view.View.OnClickListener;
import com.seven.movie.common.utils.ChatUitls;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 4, 0})
final class PromotionMakeMoneyActivity$initListener$3 implements OnClickListener {
    final /* synthetic */ PromotionMakeMoneyActivity this$0;

    PromotionMakeMoneyActivity$initListener$3(PromotionMakeMoneyActivity promotionMakeMoneyActivity) {
        this.this$0 = promotionMakeMoneyActivity;
    }

    public final void onClick(View view) {
        if (TextUtils.isEmpty(PromotionMakeMoneyActivity.access$getPt$p(this.this$0)) != null) {
            this.this$0.showMessage("功能即将开放，敬请期待");
        } else {
            ChatUitls.setShowDialog(PromotionMakeMoneyActivity.access$getPt$p(this.this$0));
        }
    }
}
