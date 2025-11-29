package com.one.tomato.mvp.base.view;

import android.view.View;
import com.one.tomato.widget.EmptyViewLayout;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MvpBaseRecyclerViewActivity.kt */
final class MvpBaseRecyclerViewActivity$emptyOnClick$1 implements EmptyViewLayout.ButtonClickListener {
    final /* synthetic */ MvpBaseRecyclerViewActivity this$0;

    MvpBaseRecyclerViewActivity$emptyOnClick$1(MvpBaseRecyclerViewActivity mvpBaseRecyclerViewActivity) {
        this.this$0 = mvpBaseRecyclerViewActivity;
    }

    @Override // com.one.tomato.widget.EmptyViewLayout.ButtonClickListener
    public final void buttonClickListener(View view, int i) {
        MvpBaseRecyclerViewActivity mvpBaseRecyclerViewActivity = this.this$0;
        Intrinsics.checkExpressionValueIsNotNull(view, "view");
        mvpBaseRecyclerViewActivity.onEmptyRefresh(view, i);
    }
}
