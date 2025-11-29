package com.slzhibo.library.ui.view.divider.decoration;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import android.graphics.Rect;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ItemDecoration;
import androidx.recyclerview.widget.RecyclerView.LayoutParams;
import androidx.recyclerview.widget.RecyclerView.State;

public abstract class Y_DividerItemDecoration extends ItemDecoration {
    private Context context;
    private Paint mPaint = new Paint(1);

    @Nullable
    public abstract Y_Divider getDivider(int i);

    public Y_DividerItemDecoration(Context context) {
        this.context = context;
        this.mPaint.setStyle(Style.FILL);
    }

    public void onDraw(Canvas canvas, RecyclerView recyclerView, State state) {
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            Y_Divider divider = getDivider(((LayoutParams) childAt.getLayoutParams()).getViewLayoutPosition());
            if (divider == null) {
                super.onDraw(canvas, recyclerView, state);
                return;
            }
            if (divider.getLeftSideLine().isHave()) {
                int convert = Dp2Px.convert(this.context, divider.getLeftSideLine().getWidthDp());
                int convert2 = Dp2Px.convert(this.context, divider.getLeftSideLine().getStartPaddingDp());
                int convert3 = Dp2Px.convert(this.context, divider.getLeftSideLine().getEndPaddingDp());
                drawChildLeftVertical(childAt, canvas, recyclerView, divider.getLeftSideLine().getColor(), convert, convert2, convert3);
            }
            if (divider.getTopSideLine().isHave()) {
                convert = Dp2Px.convert(this.context, divider.getTopSideLine().getWidthDp());
                convert2 = Dp2Px.convert(this.context, divider.getTopSideLine().getStartPaddingDp());
                convert3 = Dp2Px.convert(this.context, divider.getTopSideLine().getEndPaddingDp());
                drawChildTopHorizontal(childAt, canvas, recyclerView, divider.topSideLine.getColor(), convert, convert2, convert3);
            }
            if (divider.getRightSideLine().isHave()) {
                convert = Dp2Px.convert(this.context, divider.getRightSideLine().getWidthDp());
                convert2 = Dp2Px.convert(this.context, divider.getRightSideLine().getStartPaddingDp());
                convert3 = Dp2Px.convert(this.context, divider.getRightSideLine().getEndPaddingDp());
                drawChildRightVertical(childAt, canvas, recyclerView, divider.getRightSideLine().getColor(), convert, convert2, convert3);
            }
            if (divider.getBottomSideLine().isHave()) {
                convert = Dp2Px.convert(this.context, divider.getBottomSideLine().getWidthDp());
                convert2 = Dp2Px.convert(this.context, divider.getBottomSideLine().getStartPaddingDp());
                convert3 = Dp2Px.convert(this.context, divider.getBottomSideLine().getEndPaddingDp());
                drawChildBottomHorizontal(childAt, canvas, recyclerView, divider.getBottomSideLine().getColor(), convert, convert2, convert3);
            }
        }
    }

    private void drawChildBottomHorizontal(View view, Canvas canvas, RecyclerView recyclerView, @ColorInt int i, int i2, int i3, int i4) {
        if (i3 <= 0) {
            i3 = -i2;
        }
        recyclerView = i4 <= 0 ? i2 : -i4;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int left = (view.getLeft() - layoutParams.leftMargin) + i3;
        i3 = (view.getRight() + layoutParams.rightMargin) + recyclerView;
        view = view.getBottom() + layoutParams.bottomMargin;
        i2 += view;
        this.mPaint.setColor(i);
        canvas.drawRect((float) left, (float) view, (float) i3, (float) i2, this.mPaint);
    }

    private void drawChildTopHorizontal(View view, Canvas canvas, RecyclerView recyclerView, @ColorInt int i, int i2, int i3, int i4) {
        if (i3 <= 0) {
            i3 = -i2;
        }
        recyclerView = i4 <= 0 ? i2 : -i4;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int left = (view.getLeft() - layoutParams.leftMargin) + i3;
        i3 = (view.getRight() + layoutParams.rightMargin) + recyclerView;
        view = view.getTop() - layoutParams.topMargin;
        recyclerView = view - i2;
        this.mPaint.setColor(i);
        canvas.drawRect((float) left, (float) recyclerView, (float) i3, (float) view, this.mPaint);
    }

    private void drawChildLeftVertical(View view, Canvas canvas, RecyclerView recyclerView, @ColorInt int i, int i2, int i3, int i4) {
        if (i3 <= 0) {
            i3 = -i2;
        }
        recyclerView = i4 <= 0 ? i2 : -i4;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int top = (view.getTop() - layoutParams.topMargin) + i3;
        i3 = (view.getBottom() + layoutParams.bottomMargin) + recyclerView;
        view = view.getLeft() - layoutParams.leftMargin;
        recyclerView = view - i2;
        this.mPaint.setColor(i);
        canvas.drawRect((float) recyclerView, (float) top, (float) view, (float) i3, this.mPaint);
    }

    private void drawChildRightVertical(View view, Canvas canvas, RecyclerView recyclerView, @ColorInt int i, int i2, int i3, int i4) {
        if (i3 <= 0) {
            i3 = -i2;
        }
        recyclerView = i4 <= 0 ? i2 : -i4;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int top = (view.getTop() - layoutParams.topMargin) + i3;
        i3 = (view.getBottom() + layoutParams.bottomMargin) + recyclerView;
        view = view.getRight() + layoutParams.rightMargin;
        i2 += view;
        this.mPaint.setColor(i);
        canvas.drawRect((float) view, (float) top, (float) i2, (float) i3, this.mPaint);
    }

    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, State state) {
        view = getDivider(((LayoutParams) view.getLayoutParams()).getViewLayoutPosition());
        if (view == null) {
            view = new Y_DividerBuilder().create();
        }
        state = null;
        recyclerView = view.getLeftSideLine().isHave() != null ? Dp2Px.convert(this.context, view.getLeftSideLine().getWidthDp()) : null;
        int convert = view.getTopSideLine().isHave() ? Dp2Px.convert(this.context, view.getTopSideLine().getWidthDp()) : 0;
        int convert2 = view.getRightSideLine().isHave() ? Dp2Px.convert(this.context, view.getRightSideLine().getWidthDp()) : 0;
        if (view.getBottomSideLine().isHave()) {
            state = Dp2Px.convert(this.context, view.getBottomSideLine().getWidthDp());
        }
        rect.set(recyclerView, convert, convert2, state);
    }
}
