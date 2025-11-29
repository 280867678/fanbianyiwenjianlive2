package com.one.tomato.mvp.p080ui.mine.view;

import android.view.View;
import android.widget.TextView;
import com.one.tomato.R$id;
import com.one.tomato.mvp.base.BaseApplication;
import com.one.tomato.p083ui.messge.p084ui.MessageEnterActivity;
import kotlin.jvm.internal.Intrinsics;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.mine.view.MineTabFragment$addListener$6 */
/* compiled from: MineTabFragment.kt */
public final class MineTabFragment$addListener$6 implements View.OnClickListener {
    final /* synthetic */ MineTabFragment this$0;

    MineTabFragment$addListener$6(MineTabFragment mineTabFragment) {
        this.this$0 = mineTabFragment;
    }

    public final void onClick(View view) {
        TextView textView = (TextView) this.this$0._$_findCachedViewById(R$id.tv_message_tip);
        Intrinsics.checkExpressionValueIsNotNull(textView, "tv_message_tip");
        textView.setVisibility(8);
        BaseApplication.setIsMyMessageHave(0);
        MessageEnterActivity.startActivity(this.this$0.getMContext());
    }
}
