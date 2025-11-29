package com.one.tomato.mvp.p080ui.mine.view;

import android.view.View;
import com.one.tomato.mvp.p080ui.feedback.view.FeedbackEnterActivity;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.mine.view.MineTabFragment$addListener$8 */
/* compiled from: MineTabFragment.kt */
public final class MineTabFragment$addListener$8 implements View.OnClickListener {
    final /* synthetic */ MineTabFragment this$0;

    MineTabFragment$addListener$8(MineTabFragment mineTabFragment) {
        this.this$0 = mineTabFragment;
    }

    public final void onClick(View view) {
        FeedbackEnterActivity.startActivity(this.this$0.getMContext());
    }
}
