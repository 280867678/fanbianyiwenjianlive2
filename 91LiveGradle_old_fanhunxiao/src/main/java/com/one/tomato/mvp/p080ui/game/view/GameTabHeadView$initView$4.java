package com.one.tomato.mvp.p080ui.game.view;

import android.content.Context;
import android.view.View;
import com.one.tomato.entity.RegisterGiftBean;
import com.one.tomato.mvp.p080ui.login.view.RegisterActivity;
import com.one.tomato.utils.ToastUtil;
import kotlin.jvm.internal.Intrinsics;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.game.view.GameTabHeadView$initView$4 */
/* compiled from: GameTabHeadView.kt */
public final class GameTabHeadView$initView$4 implements View.OnClickListener {
    final /* synthetic */ GameTabHeadView this$0;

    GameTabHeadView$initView$4(GameTabHeadView gameTabHeadView) {
        this.this$0 = gameTabHeadView;
    }

    public final void onClick(View view) {
        if (this.this$0.registerGift == null) {
            RegisterActivity.Companion companion = RegisterActivity.Companion;
            Context context = this.this$0.getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            companion.startActivity(context);
        }
        RegisterGiftBean registerGiftBean = this.this$0.registerGift;
        if (registerGiftBean != null && registerGiftBean.isCanGetMoney()) {
            ToastUtil.showCenterToast("进入游戏后自动发放");
        }
    }
}
