package com.one.tomato.mvp.p080ui.start.view;

import android.support.p005v7.widget.LinearLayoutManager;
import android.support.p005v7.widget.RecyclerView;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.start.view.LauncherActivity$setListener$1 */
/* compiled from: LauncherActivity.kt */
public final class LauncherActivity$setListener$1 extends RecyclerView.OnScrollListener {
    final /* synthetic */ LauncherActivity this$0;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    LauncherActivity$setListener$1(LauncherActivity launcherActivity) {
        this.this$0 = launcherActivity;
    }

    @Override // android.support.p005v7.widget.RecyclerView.OnScrollListener
    public void onScrollStateChanged(RecyclerView recyclerView, int i) {
        Intrinsics.checkParameterIsNotNull(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager != null) {
                LauncherActivity.access$updateIndex(this.this$0, ((LinearLayoutManager) layoutManager).findFirstCompletelyVisibleItemPosition());
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.support.v7.widget.LinearLayoutManager");
        }
    }
}
