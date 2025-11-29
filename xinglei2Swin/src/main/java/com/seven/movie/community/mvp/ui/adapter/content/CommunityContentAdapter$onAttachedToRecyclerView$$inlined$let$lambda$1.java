package com.seven.movie.community.mvp.ui.adapter.content;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup;
import com.seven.movie.commonres.adapter.multihelper.MultiTypeItem;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005¸\u0006\u0000"}, d2 = {"com/seven/movie/community/mvp/ui/adapter/content/CommunityContentAdapter$onAttachedToRecyclerView$1$1", "Landroidx/recyclerview/widget/GridLayoutManager$SpanSizeLookup;", "getSpanSize", "", "position", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class CommunityContentAdapter$onAttachedToRecyclerView$$inlined$let$lambda$1 extends SpanSizeLookup {
    final /* synthetic */ GridLayoutManager $it;
    final /* synthetic */ CommunityContentAdapter this$0;

    CommunityContentAdapter$onAttachedToRecyclerView$$inlined$let$lambda$1(GridLayoutManager gridLayoutManager, CommunityContentAdapter communityContentAdapter) {
        this.$it = gridLayoutManager;
        this.this$0 = communityContentAdapter;
    }

    public int getSpanSize(int i) {
        int spanCount = this.$it.getSpanCount();
        MultiTypeItem multiTypeItem = (MultiTypeItem) this.this$0.getItem(i);
        i = multiTypeItem != null ? Integer.valueOf(multiTypeItem.getItemType()) : 0;
        if (i != 0) {
            if (i.intValue() == 0) {
                return spanCount;
            }
        }
        if (i != 0) {
            if (i.intValue() == 2) {
                return spanCount / 2;
            }
        }
        if (i != 0) {
            if (i.intValue() == 3) {
                return spanCount;
            }
        }
        if (i == 0) {
            return spanCount;
        }
        return i.intValue() == 1 ? spanCount / 3 : spanCount;
    }
}
