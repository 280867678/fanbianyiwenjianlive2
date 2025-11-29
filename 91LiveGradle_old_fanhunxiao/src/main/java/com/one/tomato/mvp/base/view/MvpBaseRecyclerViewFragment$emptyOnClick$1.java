package com.one.tomato.mvp.base.view;

import android.view.View;
import com.one.tomato.widget.EmptyViewLayout;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MvpBaseRecyclerViewFragment.kt */
final class MvpBaseRecyclerViewFragment$emptyOnClick$1 implements EmptyViewLayout.ButtonClickListener {
    final /* synthetic */ MvpBaseRecyclerViewFragment this$0;

    MvpBaseRecyclerViewFragment$emptyOnClick$1(MvpBaseRecyclerViewFragment mvpBaseRecyclerViewFragment) {
        this.this$0 = mvpBaseRecyclerViewFragment;
    }

    @Override // com.one.tomato.widget.EmptyViewLayout.ButtonClickListener
    public final void buttonClickListener(View view, int i) {
        MvpBaseRecyclerViewFragment mvpBaseRecyclerViewFragment = this.this$0;
        Intrinsics.checkExpressionValueIsNotNull(view, "view");
        mvpBaseRecyclerViewFragment.onEmptyRefresh(view, i);
    }
}
