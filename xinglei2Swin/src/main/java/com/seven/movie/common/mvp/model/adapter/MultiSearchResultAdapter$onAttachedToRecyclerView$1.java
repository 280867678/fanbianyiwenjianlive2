package com.seven.movie.common.mvp.model.adapter;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref.ObjectRef;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, d2 = {"com/seven/movie/common/mvp/model/adapter/MultiSearchResultAdapter$onAttachedToRecyclerView$1", "Landroidx/recyclerview/widget/GridLayoutManager$SpanSizeLookup;", "getSpanSize", "", "position", "Common_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class MultiSearchResultAdapter$onAttachedToRecyclerView$1 extends SpanSizeLookup {
    final /* synthetic */ ObjectRef $gridManager;
    final /* synthetic */ MultiSearchResultAdapter this$0;

    MultiSearchResultAdapter$onAttachedToRecyclerView$1(MultiSearchResultAdapter multiSearchResultAdapter, ObjectRef objectRef) {
        this.this$0 = multiSearchResultAdapter;
        this.$gridManager = objectRef;
    }

    public int getSpanSize(int i) {
        int spanCount = ((GridLayoutManager) this.$gridManager.element).getSpanCount();
        MultiSearchItem multiSearchItem = (MultiSearchItem) this.this$0.getItem(i);
        return (multiSearchItem == null || multiSearchItem.getItemType() != 2) ? spanCount : spanCount / 2;
    }
}
