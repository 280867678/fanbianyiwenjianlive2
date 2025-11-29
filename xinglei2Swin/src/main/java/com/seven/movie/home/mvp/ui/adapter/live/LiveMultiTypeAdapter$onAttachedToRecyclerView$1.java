package com.seven.movie.home.mvp.ui.adapter.live;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import com.seven.movie.commonres.adapter.multihelper.MultiTypeItem;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, d2 = {"com/seven/movie/home/mvp/ui/adapter/live/LiveMultiTypeAdapter$onAttachedToRecyclerView$1", "Landroidx/recyclerview/widget/GridLayoutManager$SpanSizeLookup;", "getSpanSize", "", "position", "module_home_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class LiveMultiTypeAdapter$onAttachedToRecyclerView$1 extends SpanSizeLookup {
    final /* synthetic */ LayoutManager $layoutManager;
    final /* synthetic */ LiveMultiTypeAdapter this$0;

    LiveMultiTypeAdapter$onAttachedToRecyclerView$1(LiveMultiTypeAdapter liveMultiTypeAdapter, LayoutManager layoutManager) {
        this.this$0 = liveMultiTypeAdapter;
        this.$layoutManager = layoutManager;
    }

    public int getSpanSize(int i) {
        int spanCount = ((GridLayoutManager) this.$layoutManager).getSpanCount();
        MultiTypeItem multiTypeItem = (MultiTypeItem) this.this$0.getItem(i);
        i = multiTypeItem != null ? Integer.valueOf(multiTypeItem.getItemType()) : 0;
        if (i != 0) {
            if (i.intValue() == 2) {
                return spanCount;
            }
        }
        if (i != 0) {
            if (i.intValue() == 0) {
                return spanCount;
            }
        }
        if (i == 0) {
            return spanCount;
        }
        return i.intValue() == 1 ? spanCount / 2 : spanCount;
    }
}
