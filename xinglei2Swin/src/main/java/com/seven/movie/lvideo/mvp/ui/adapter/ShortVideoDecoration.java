package com.seven.movie.lvideo.mvp.ui.adapter;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.ItemDecoration;
import androidx.recyclerview.widget.RecyclerView.LayoutParams;
import androidx.recyclerview.widget.RecyclerView.State;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.mvp.model.adapter.MultiSearchItem;
import com.seven.movie.common.mvp.model.adapter.MultiSearchResultAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J(\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r"}, d2 = {"Lcom/seven/movie/lvideo/mvp/ui/adapter/ShortVideoDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "()V", "getItemOffsets", "", "outRect", "Landroid/graphics/Rect;", "view", "Landroid/view/View;", "parent", "Landroidx/recyclerview/widget/RecyclerView;", "state", "Landroidx/recyclerview/widget/RecyclerView$State;", "module_little_video_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ShortVideoDecoration extends ItemDecoration {
    public void getItemOffsets(@NotNull Rect rect, @NotNull View view, @NotNull RecyclerView recyclerView, @NotNull State state) {
        Intrinsics.checkNotNullParameter(rect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(recyclerView, "parent");
        Intrinsics.checkNotNullParameter(state, TransferTable.COLUMN_STATE);
        super.getItemOffsets(rect, view, recyclerView, state);
        state = (int) DeviceUtils.dpToPixel(view.getContext(), 1.0f);
        Adapter adapter = recyclerView.getAdapter();
        if (adapter != null) {
            MultiSearchItem multiSearchItem = (MultiSearchItem) ((MultiSearchResultAdapter) adapter).getItem(0);
            Object obj = (multiSearchItem == null || multiSearchItem.getItemType() != 0) ? null : 1;
            view = view.getLayoutParams();
            if (view != null) {
                view = ((LayoutParams) view).getViewLayoutPosition();
                if (obj != null) {
                    view--;
                }
                if (view >= null && (recyclerView.getLayoutManager() instanceof GridLayoutManager) != null) {
                    recyclerView = new Rect();
                    view %= 2;
                    if (view == null) {
                        recyclerView.set(0, 0, state, state);
                    } else if (view == 1) {
                        recyclerView.set(0, 0, 0, state);
                    }
                    rect.set(recyclerView);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        }
        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.common.mvp.model.adapter.MultiSearchResultAdapter");
    }
}
