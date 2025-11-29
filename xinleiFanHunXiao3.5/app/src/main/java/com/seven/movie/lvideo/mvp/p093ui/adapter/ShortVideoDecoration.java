package com.seven.movie.lvideo.mvp.p093ui.adapter;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.amazonaws.mobileconnectors.p024s3.transferutility.TransferTable;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.mvp.model.adapter.MultiSearchItem;
import com.seven.movie.common.mvp.model.adapter.MultiSearchResultAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J(\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r"}, m104d2 = {"Lcom/seven/movie/lvideo/mvp/ui/adapter/ShortVideoDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "()V", "getItemOffsets", "", "outRect", "Landroid/graphics/Rect;", "view", "Landroid/view/View;", "parent", "Landroidx/recyclerview/widget/RecyclerView;", TransferTable.COLUMN_STATE, "Landroidx/recyclerview/widget/RecyclerView$State;", "module_little_video_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.lvideo.mvp.ui.adapter.ShortVideoDecoration */
/* loaded from: classes14.dex */
public final class ShortVideoDecoration extends RecyclerView.ItemDecoration {
    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        super.getItemOffsets(outRect, view, parent, state);
        int dpToPixel = (int) DeviceUtils.dpToPixel(view.getContext(), 1.0f);
        RecyclerView.Adapter adapter = parent.getAdapter();
        if (adapter != null) {
            MultiSearchItem item = ((MultiSearchResultAdapter) adapter).getItem(0);
            boolean z = item != null && item.getItemType() == 0;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                int viewLayoutPosition = ((RecyclerView.LayoutParams) layoutParams).getViewLayoutPosition();
                if (z) {
                    viewLayoutPosition--;
                }
                if (viewLayoutPosition >= 0 && (parent.getLayoutManager() instanceof GridLayoutManager)) {
                    Rect rect = new Rect();
                    int i = viewLayoutPosition % 2;
                    if (i == 0) {
                        rect.set(0, 0, dpToPixel, dpToPixel);
                    } else if (i == 1) {
                        rect.set(0, 0, 0, dpToPixel);
                    }
                    outRect.set(rect);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        }
        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.common.mvp.model.adapter.MultiSearchResultAdapter");
    }
}
