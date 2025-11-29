package com.seven.movie.home.mvp.ui.view;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ItemDecoration;
import androidx.recyclerview.widget.RecyclerView.State;
import com.jess.arms.utils.ArmsUtils;
import timber.log.Timber;
import timber.log.Timber.Tree;

public class MultiItemDecoration extends ItemDecoration {
    public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull State state) {
        super.getItemOffsets(rect, view, recyclerView, state);
        state = recyclerView.getChildAdapterPosition(view);
        int itemCount = recyclerView.getAdapter().getItemCount();
        recyclerView = recyclerView.getLayoutManager();
        if (recyclerView != null) {
            String str = "HHH";
            if (recyclerView instanceof GridLayoutManager) {
                GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView;
                int spanSize = gridLayoutManager.getSpanSizeLookup().getSpanSize(state);
                Tree tag = Timber.tag(str);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("GridLayoutManager spanSize: ");
                stringBuilder.append(gridLayoutManager.getSpanSizeLookup().getSpanSize(state));
                tag.i(stringBuilder.toString(), new Object[0]);
                setLinearOffset(rect, state, itemCount, spanSize, view);
            } else if ((recyclerView instanceof LinearLayoutManager) != null) {
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView;
                rect = Timber.tag(str);
                view = new StringBuilder();
                view.append(" LinearLayoutManager orientation: ");
                view.append(linearLayoutManager.getOrientation());
                rect.i(view.toString(), new Object[0]);
            }
            rect = Timber.tag(str);
            view = new StringBuilder();
            view.append("getItemOffsets childPosition: ");
            view.append(state);
            view.append(" itemCount:");
            view.append(itemCount);
            rect.i(view.toString(), new Object[0]);
        }
    }

    private void setLinearOffset(Rect rect, int i, int i2, int i3, View view) {
        i = ArmsUtils.dip2px(view.getContext(), 1094713344);
        if (i3 == 12) {
            rect.left = i;
            rect.right = i;
        }
    }

    public void onDraw(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull State state) {
        super.onDraw(canvas, recyclerView, state);
        Timber.tag("HHH").i("onDraw", new Object[null]);
    }

    public void onDrawOver(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull State state) {
        super.onDrawOver(canvas, recyclerView, state);
        Timber.tag("HHH").i("onDrawOver", new Object[null]);
    }
}
