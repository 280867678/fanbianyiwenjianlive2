package com.lxj.easyadapter;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0001H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "", "T", "layoutManager", "Landroidx/recyclerview/widget/GridLayoutManager;", "oldLookup", "Landroidx/recyclerview/widget/GridLayoutManager$SpanSizeLookup;", "position", "invoke"}, k = 3, mv = {1, 1, 13})
final class MultiItemTypeAdapter$onAttachedToRecyclerView$1 extends Lambda implements Function3<GridLayoutManager, SpanSizeLookup, Integer, Integer> {
    final /* synthetic */ MultiItemTypeAdapter this$0;

    MultiItemTypeAdapter$onAttachedToRecyclerView$1(MultiItemTypeAdapter multiItemTypeAdapter) {
        this.this$0 = multiItemTypeAdapter;
        super(3);
    }

    public final int invoke(@NotNull GridLayoutManager gridLayoutManager, @NotNull SpanSizeLookup spanSizeLookup, int i) {
        Intrinsics.checkParameterIsNotNull(gridLayoutManager, "layoutManager");
        Intrinsics.checkParameterIsNotNull(spanSizeLookup, "oldLookup");
        int itemViewType = this.this$0.getItemViewType(i);
        if (this.this$0.mHeaderViews.get(itemViewType) != null) {
            return gridLayoutManager.getSpanCount();
        }
        if (this.this$0.mFootViews.get(itemViewType) != null) {
            return gridLayoutManager.getSpanCount();
        }
        return spanSizeLookup.getSpanSize(i);
    }
}
