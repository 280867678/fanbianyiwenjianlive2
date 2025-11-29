package com.seven.movie.im.mvp.ui.adapter;

import android.content.Context;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref.ObjectRef;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 4, 0})
final class WorkOrderHeaderAdapter$convert$1 implements OnClickListener {
    final /* synthetic */ HLWBaseViewHolder $holder;
    final /* synthetic */ ObjectRef $imageView;
    final /* synthetic */ WorkOrderHeaderAdapter this$0;

    WorkOrderHeaderAdapter$convert$1(WorkOrderHeaderAdapter workOrderHeaderAdapter, ObjectRef objectRef, HLWBaseViewHolder hLWBaseViewHolder) {
        this.this$0 = workOrderHeaderAdapter;
        this.$imageView = objectRef;
        this.$holder = hLWBaseViewHolder;
    }

    public final void onClick(View view) {
        PopupWindowService mPopupWindowService = this.this$0.getMPopupWindowService();
        Context access$getMContext$p = WorkOrderHeaderAdapter.access$getMContext$p(this.this$0);
        ImageView imageView = (ImageView) this.$imageView.element;
        view = this.$holder;
        mPopupWindowService.largeImageViewerPopupView(access$getMContext$p, imageView, view != null ? view.getLayoutPosition() : 0, this.this$0.getData(), true, new WorkOrderHeaderAdapter$convert$1$1(this));
    }
}
