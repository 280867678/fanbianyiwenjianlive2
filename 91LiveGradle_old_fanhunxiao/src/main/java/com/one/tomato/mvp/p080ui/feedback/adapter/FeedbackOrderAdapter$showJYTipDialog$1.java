package com.one.tomato.mvp.p080ui.feedback.adapter;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import kotlin.jvm.internal.Ref$ObjectRef;

/* renamed from: com.one.tomato.mvp.ui.feedback.adapter.FeedbackOrderAdapter$showJYTipDialog$1 */
/* compiled from: FeedbackOrderAdapter.kt */
final class FeedbackOrderAdapter$showJYTipDialog$1 implements View.OnClickListener {
    final /* synthetic */ BaseQuickAdapter $adapter;
    final /* synthetic */ Ref$ObjectRef $dialog;
    final /* synthetic */ int $position;
    final /* synthetic */ View $view;
    final /* synthetic */ FeedbackOrderAdapter this$0;

    FeedbackOrderAdapter$showJYTipDialog$1(FeedbackOrderAdapter feedbackOrderAdapter, Ref$ObjectRef ref$ObjectRef, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        this.this$0 = feedbackOrderAdapter;
        this.$dialog = ref$ObjectRef;
        this.$adapter = baseQuickAdapter;
        this.$view = view;
        this.$position = i;
    }

    public final void onClick(View view) {
        this.$dialog.element.dismiss();
        this.this$0.getListener().onItemClick(this.$adapter, this.$view, this.$position);
    }
}
