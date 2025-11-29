package com.seven.movie.home.mvp.ui.fragment;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import com.seven.movie.common.adapter.multi.MultiTypePoster;
import com.seven.movie.common.adapter.multi.MultiTypePosterHelper;
import java.util.List;

class ColumnFragment$1 extends SpanSizeLookup {
    final /* synthetic */ ColumnFragment this$0;
    final /* synthetic */ LayoutManager val$layoutManager;

    ColumnFragment$1(ColumnFragment columnFragment, LayoutManager layoutManager) {
        this.this$0 = columnFragment;
        this.val$layoutManager = layoutManager;
    }

    public int getSpanSize(int i) {
        int spanCount = ((GridLayoutManager) this.val$layoutManager).getSpanCount();
        if (ColumnFragment.access$000(this.this$0) == null) {
            return spanCount;
        }
        List data = ColumnFragment.access$100(this.this$0).getData();
        if (data != null) {
            if (data.size() != 0) {
                MultiTypePoster multiTypePoster = (MultiTypePoster) data.get(i);
                if (multiTypePoster == null) {
                    return spanCount;
                }
                int posterType = multiTypePoster.getPosterType();
                if (posterType == 4) {
                    return MultiTypePosterHelper.getAvatarArrangement();
                }
                if (posterType != 3) {
                    return spanCount;
                }
                i = multiTypePoster.getPosterMovie();
                if (i == 0) {
                    return spanCount;
                }
                return MultiTypePosterHelper.getFilmArrangement(MultiTypePosterHelper.convertPosterType(i.getCoverType()));
            }
        }
        return spanCount;
    }
}
