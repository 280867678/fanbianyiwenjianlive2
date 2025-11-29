package com.seven.movie.home.mvp.p080ui.view;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.jess.arms.utils.ArmsUtils;
import timber.log.Timber;

/* renamed from: com.seven.movie.home.mvp.ui.view.MultiItemDecoration */
/* loaded from: classes12.dex */
public class MultiItemDecoration extends RecyclerView.ItemDecoration {
    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
        super.getItemOffsets(rect, view, recyclerView, state);
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        int itemCount = recyclerView.getAdapter().getItemCount();
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager != null) {
            if (layoutManager instanceof GridLayoutManager) {
                GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
                int spanSize = gridLayoutManager.getSpanSizeLookup().getSpanSize(childAdapterPosition);
                Timber.Tree tag = Timber.tag("HHH");
                tag.mo18i("GridLayoutManager spanSize: " + gridLayoutManager.getSpanSizeLookup().getSpanSize(childAdapterPosition), new Object[0]);
                setLinearOffset(rect, childAdapterPosition, itemCount, spanSize, view);
            } else if (layoutManager instanceof LinearLayoutManager) {
                Timber.Tree tag2 = Timber.tag("HHH");
                tag2.mo18i(" LinearLayoutManager orientation: " + ((LinearLayoutManager) layoutManager).getOrientation(), new Object[0]);
            }
            Timber.Tree tag3 = Timber.tag("HHH");
            tag3.mo18i("getItemOffsets childPosition: " + childAdapterPosition + " itemCount:" + itemCount, new Object[0]);
        }
    }

    private void setLinearOffset(Rect rect, int i, int i2, int i3, View view) {
        int dip2px = ArmsUtils.dip2px(view.getContext(), 12.0f);
        if (i3 == 12) {
            rect.left = dip2px;
            rect.right = dip2px;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDraw(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
        super.onDraw(canvas, recyclerView, state);
        Timber.tag("HHH").mo18i("onDraw", new Object[0]);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDrawOver(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
        super.onDrawOver(canvas, recyclerView, state);
        Timber.tag("HHH").mo18i("onDrawOver", new Object[0]);
    }
}
