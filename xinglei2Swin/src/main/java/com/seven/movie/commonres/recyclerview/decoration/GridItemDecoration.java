package com.seven.movie.commonres.recyclerview.decoration;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ItemDecoration;
import androidx.recyclerview.widget.RecyclerView.LayoutParams;
import androidx.recyclerview.widget.RecyclerView.State;

public class GridItemDecoration extends ItemDecoration {
    private Drawable dividerDrawable;
    private int orientation = 1;

    public GridItemDecoration(Drawable drawable) {
        this.dividerDrawable = drawable;
    }

    public GridItemDecoration(Context context, int i) {
        this.dividerDrawable = context.getResources().getDrawable(i);
    }

    public GridItemDecoration(Context context, int i, int i2) {
        this.dividerDrawable = context.getResources().getDrawable(i);
        this.orientation = i2;
    }

    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, State state) {
        if (this.dividerDrawable != null && recyclerView.getChildLayoutPosition(view) >= 1) {
            view = this.orientation;
            if (view == 1) {
                rect.top = this.dividerDrawable.getIntrinsicHeight();
            } else if (view == null) {
                rect.left = this.dividerDrawable.getIntrinsicWidth();
            }
        }
    }

    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, State state) {
        if (this.dividerDrawable != null) {
            state = recyclerView.getChildCount();
            int width = recyclerView.getWidth();
            for (int i = 0; i < state; i++) {
                View childAt = recyclerView.getChildAt(i);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int paddingLeft = recyclerView.getPaddingLeft() + childAt.getPaddingLeft();
                int top = childAt.getTop() - layoutParams.topMargin;
                int intrinsicHeight = top - this.dividerDrawable.getIntrinsicHeight();
                int top2 = childAt.getTop() + layoutParams.topMargin;
                int bottom = childAt.getBottom() + layoutParams.bottomMargin;
                int left = childAt.getLeft() - layoutParams.leftMargin;
                this.dividerDrawable.setBounds(left - this.dividerDrawable.getIntrinsicWidth(), top2, left, bottom);
                this.dividerDrawable.draw(canvas);
                this.dividerDrawable.setBounds(paddingLeft, intrinsicHeight, width, top);
                this.dividerDrawable.draw(canvas);
            }
        }
    }
}
