package com.seven.movie.commonres.widget;

import android.content.Context;
import androidx.recyclerview.widget.GridLayoutManager;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, d2 = {"com/seven/movie/commonres/widget/SelectView$initRecyclerView$1", "Landroidx/recyclerview/widget/GridLayoutManager;", "canScrollHorizontally", "", "canScrollVertically", "CommonRes_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class SelectView$initRecyclerView$1 extends GridLayoutManager {
    final /* synthetic */ SelectView this$0;

    public boolean canScrollHorizontally() {
        return false;
    }

    public boolean canScrollVertically() {
        return false;
    }

    SelectView$initRecyclerView$1(SelectView selectView, Context context, int i) {
        this.this$0 = selectView;
        super(context, i);
    }
}
