package com.one.tomato.mvp.p080ui.mine.view;

import android.view.View;
import com.one.tomato.p083ui.mine.PersonInfoActivity;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.mine.view.MineTabFragment$addListener$4 */
/* compiled from: MineTabFragment.kt */
public final class MineTabFragment$addListener$4 implements View.OnClickListener {
    final /* synthetic */ MineTabFragment this$0;

    MineTabFragment$addListener$4(MineTabFragment mineTabFragment) {
        this.this$0 = mineTabFragment;
    }

    public final void onClick(View view) {
        if (!this.this$0.startLoginActivity()) {
            PersonInfoActivity.startActivity(this.this$0.getMContext(), "mine");
        }
    }
}
