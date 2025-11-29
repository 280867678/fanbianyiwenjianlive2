package com.one.tomato.mvp.p080ui.mine.view;

import android.view.View;
import com.one.tomato.mvp.p080ui.cinema.view.MyCinnemaCollectActivity;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.mine.view.MineTabFragment$addListener$7 */
/* compiled from: MineTabFragment.kt */
public final class MineTabFragment$addListener$7 implements View.OnClickListener {
    final /* synthetic */ MineTabFragment this$0;

    MineTabFragment$addListener$7(MineTabFragment mineTabFragment) {
        this.this$0 = mineTabFragment;
    }

    public final void onClick(View view) {
        MyCinnemaCollectActivity.Companion.startAct(this.this$0.getMContext());
    }
}
