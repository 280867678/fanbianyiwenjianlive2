package com.one.tomato.mvp.p080ui.mine.view;

import android.view.View;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.mine.view.MineTabFragment$addListener$11 */
/* compiled from: MineTabFragment.kt */
public final class MineTabFragment$addListener$11 implements View.OnClickListener {
    final /* synthetic */ MineTabFragment this$0;

    MineTabFragment$addListener$11(MineTabFragment mineTabFragment) {
        this.this$0 = mineTabFragment;
    }

    public final void onClick(View view) {
        MyExchangeActivity.startActivity(this.this$0.getMContext());
    }
}
