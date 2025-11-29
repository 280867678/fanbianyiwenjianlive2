package com.seven.movie.pay.mvp.ui.activity;

import android.view.View;
import android.view.View.OnClickListener;
import com.seven.movie.common.utils.ChatUitls;
import com.seven.movie.commonservice.cache.session.SessionManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 4, 0})
final class PromotionMakeMoneyActivity$initTipsSeven$1 implements OnClickListener {
    public static final PromotionMakeMoneyActivity$initTipsSeven$1 INSTANCE = new PromotionMakeMoneyActivity$initTipsSeven$1();

    PromotionMakeMoneyActivity$initTipsSeven$1() {
    }

    public final void onClick(View view) {
        view = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(view, "MMKVSessionManager.getDefault()");
        view = view.getSessionUser();
        Intrinsics.checkNotNull(view);
        Intrinsics.checkNotNullExpressionValue(view, "MMKVSessionManager.getDefault().sessionUser!!");
        ChatUitls.setShowDialog(view.getCreatePotatoUrl());
    }
}
