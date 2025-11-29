package com.lxj.easyadapter;

import androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, d2 = {"com/lxj/easyadapter/WrapperUtils$onAttachedToRecyclerView$1", "Landroidx/recyclerview/widget/GridLayoutManager$SpanSizeLookup;", "getSpanSize", "", "position", "easy-adapter_release"}, k = 1, mv = {1, 1, 13})
public final class WrapperUtils$onAttachedToRecyclerView$1 extends SpanSizeLookup {
    final /* synthetic */ Function3 $fn;
    final /* synthetic */ LayoutManager $layoutManager;
    final /* synthetic */ SpanSizeLookup $spanSizeLookup;

    WrapperUtils$onAttachedToRecyclerView$1(Function3 function3, LayoutManager layoutManager, SpanSizeLookup spanSizeLookup) {
        this.$fn = function3;
        this.$layoutManager = layoutManager;
        this.$spanSizeLookup = spanSizeLookup;
    }

    public int getSpanSize(int i) {
        Function3 function3 = this.$fn;
        LayoutManager layoutManager = this.$layoutManager;
        SpanSizeLookup spanSizeLookup = this.$spanSizeLookup;
        Intrinsics.checkExpressionValueIsNotNull(spanSizeLookup, "spanSizeLookup");
        return ((Number) function3.invoke(layoutManager, spanSizeLookup, Integer.valueOf(i))).intValue();
    }
}
