package com.slzhibo.library.ui.view.widget.flexbox;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ItemDecoration;
import androidx.recyclerview.widget.RecyclerView.LayoutParams;
import androidx.recyclerview.widget.RecyclerView.State;
import java.util.List;

public class FlexboxItemDecoration extends ItemDecoration {
    public static final int BOTH = 3;
    public static final int HORIZONTAL = 1;
    private static final int[] LIST_DIVIDER_ATTRS = new int[]{16843284};
    public static final int VERTICAL = 2;
    private Drawable mDrawable;
    private int mOrientation;

    public FlexboxItemDecoration(Context context) {
        context = context.obtainStyledAttributes(LIST_DIVIDER_ATTRS);
        this.mDrawable = context.getDrawable(0);
        context.recycle();
        setOrientation(3);
    }

    public void setDrawable(Drawable drawable) {
        if (drawable != null) {
            this.mDrawable = drawable;
            return;
        }
        throw new IllegalArgumentException("Drawable cannot be null.");
    }

    public void setOrientation(int i) {
        this.mOrientation = i;
    }

    public void onDraw(Canvas canvas, RecyclerView recyclerView, State state) {
        drawHorizontalDecorations(canvas, recyclerView);
        drawVerticalDecorations(canvas, recyclerView);
    }

    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, State state) {
        view = recyclerView.getChildAdapterPosition(view);
        if (view != null) {
            if (needsHorizontalDecoration() == null && needsVerticalDecoration() == null) {
                rect.set(0, 0, 0, 0);
                return;
            }
            FlexboxLayoutManager flexboxLayoutManager = (FlexboxLayoutManager) recyclerView.getLayoutManager();
            state = flexboxLayoutManager.getFlexLines();
            setOffsetAlongMainAxis(rect, view, flexboxLayoutManager, state, flexboxLayoutManager.getFlexDirection());
            setOffsetAlongCrossAxis(rect, view, flexboxLayoutManager, state);
        }
    }

    private void setOffsetAlongCrossAxis(Rect rect, int i, FlexboxLayoutManager flexboxLayoutManager, List<FlexLine> list) {
        if (list.size() != null && flexboxLayoutManager.getPositionToFlexLineIndex(i) != 0) {
            if (flexboxLayoutManager.isMainAxisDirectionHorizontal() != 0) {
                if (needsHorizontalDecoration() == 0) {
                    rect.top = 0;
                    rect.bottom = 0;
                    return;
                }
                rect.top = this.mDrawable.getIntrinsicHeight();
                rect.bottom = 0;
            } else if (needsVerticalDecoration() != 0) {
                if (flexboxLayoutManager.isLayoutRtl() != 0) {
                    rect.right = this.mDrawable.getIntrinsicWidth();
                    rect.left = 0;
                } else {
                    rect.left = this.mDrawable.getIntrinsicWidth();
                    rect.right = 0;
                }
            }
        }
    }

    private void setOffsetAlongMainAxis(Rect rect, int i, FlexboxLayoutManager flexboxLayoutManager, List<FlexLine> list, int i2) {
        if (isFirstItemInLine(i, list, flexboxLayoutManager) == 0) {
            if (flexboxLayoutManager.isMainAxisDirectionHorizontal() != 0) {
                if (needsVerticalDecoration() == 0) {
                    rect.left = 0;
                    rect.right = 0;
                } else if (flexboxLayoutManager.isLayoutRtl() != 0) {
                    rect.right = this.mDrawable.getIntrinsicWidth();
                    rect.left = 0;
                } else {
                    rect.left = this.mDrawable.getIntrinsicWidth();
                    rect.right = 0;
                }
            } else if (needsHorizontalDecoration() == 0) {
                rect.top = 0;
                rect.bottom = 0;
            } else if (i2 == 3) {
                rect.bottom = this.mDrawable.getIntrinsicHeight();
                rect.top = 0;
            } else {
                rect.top = this.mDrawable.getIntrinsicHeight();
                rect.bottom = 0;
            }
        }
    }

    private void drawVerticalDecorations(Canvas canvas, RecyclerView recyclerView) {
        if (needsVerticalDecoration()) {
            FlexboxLayoutManager flexboxLayoutManager = (FlexboxLayoutManager) recyclerView.getLayoutManager();
            int top = recyclerView.getTop() - recyclerView.getPaddingTop();
            int bottom = recyclerView.getBottom() + recyclerView.getPaddingBottom();
            int childCount = recyclerView.getChildCount();
            int flexDirection = flexboxLayoutManager.getFlexDirection();
            for (int i = 0; i < childCount; i++) {
                int right;
                int intrinsicWidth;
                int top2;
                int bottom2;
                int i2;
                View childAt = recyclerView.getChildAt(i);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (flexboxLayoutManager.isLayoutRtl()) {
                    right = childAt.getRight() + layoutParams.rightMargin;
                    intrinsicWidth = this.mDrawable.getIntrinsicWidth() + right;
                } else {
                    intrinsicWidth = childAt.getLeft() - layoutParams.leftMargin;
                    right = intrinsicWidth - this.mDrawable.getIntrinsicWidth();
                }
                if (flexboxLayoutManager.isMainAxisDirectionHorizontal()) {
                    top2 = childAt.getTop() - layoutParams.topMargin;
                    bottom2 = childAt.getBottom();
                    i2 = layoutParams.bottomMargin;
                } else if (flexDirection == 3) {
                    int min = Math.min((childAt.getBottom() + layoutParams.bottomMargin) + this.mDrawable.getIntrinsicHeight(), bottom);
                    top2 = childAt.getTop() - layoutParams.topMargin;
                    bottom2 = min;
                    this.mDrawable.setBounds(right, top2, intrinsicWidth, bottom2);
                    this.mDrawable.draw(canvas);
                } else {
                    top2 = Math.max((childAt.getTop() - layoutParams.topMargin) - this.mDrawable.getIntrinsicHeight(), top);
                    bottom2 = childAt.getBottom();
                    i2 = layoutParams.bottomMargin;
                }
                bottom2 += i2;
                this.mDrawable.setBounds(right, top2, intrinsicWidth, bottom2);
                this.mDrawable.draw(canvas);
            }
        }
    }

    private void drawHorizontalDecorations(Canvas canvas, RecyclerView recyclerView) {
        if (needsHorizontalDecoration()) {
            FlexboxLayoutManager flexboxLayoutManager = (FlexboxLayoutManager) recyclerView.getLayoutManager();
            int flexDirection = flexboxLayoutManager.getFlexDirection();
            int left = recyclerView.getLeft() - recyclerView.getPaddingLeft();
            int right = recyclerView.getRight() + recyclerView.getPaddingRight();
            int childCount = recyclerView.getChildCount();
            for (int i = 0; i < childCount; i++) {
                int bottom;
                int intrinsicHeight;
                int left2;
                int right2;
                int i2;
                View childAt = recyclerView.getChildAt(i);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (flexDirection == 3) {
                    bottom = childAt.getBottom() + layoutParams.bottomMargin;
                    intrinsicHeight = this.mDrawable.getIntrinsicHeight() + bottom;
                } else {
                    intrinsicHeight = childAt.getTop() - layoutParams.topMargin;
                    bottom = intrinsicHeight - this.mDrawable.getIntrinsicHeight();
                }
                if (!flexboxLayoutManager.isMainAxisDirectionHorizontal()) {
                    left2 = childAt.getLeft() - layoutParams.leftMargin;
                    right2 = childAt.getRight();
                    i2 = layoutParams.rightMargin;
                } else if (flexboxLayoutManager.isLayoutRtl()) {
                    int min = Math.min((childAt.getRight() + layoutParams.rightMargin) + this.mDrawable.getIntrinsicWidth(), right);
                    left2 = childAt.getLeft() - layoutParams.leftMargin;
                    right2 = min;
                    this.mDrawable.setBounds(left2, bottom, right2, intrinsicHeight);
                    this.mDrawable.draw(canvas);
                } else {
                    left2 = Math.max((childAt.getLeft() - layoutParams.leftMargin) - this.mDrawable.getIntrinsicWidth(), left);
                    right2 = childAt.getRight();
                    i2 = layoutParams.rightMargin;
                }
                right2 += i2;
                this.mDrawable.setBounds(left2, bottom, right2, intrinsicHeight);
                this.mDrawable.draw(canvas);
            }
        }
    }

    private boolean needsHorizontalDecoration() {
        return (this.mOrientation & 1) > 0;
    }

    private boolean needsVerticalDecoration() {
        return (this.mOrientation & 2) > 0;
    }

    private boolean isFirstItemInLine(int i, List<FlexLine> list, FlexboxLayoutManager flexboxLayoutManager) {
        int positionToFlexLineIndex = flexboxLayoutManager.getPositionToFlexLineIndex(i);
        if ((positionToFlexLineIndex != -1 && positionToFlexLineIndex < flexboxLayoutManager.getFlexLinesInternal().size() && ((FlexLine) flexboxLayoutManager.getFlexLinesInternal().get(positionToFlexLineIndex)).mFirstIndex == i) || i == 0) {
            return true;
        }
        boolean z = false;
        if (list.size() == null) {
            return false;
        }
        if (((FlexLine) list.get(list.size() - 1)).mLastIndex == i - 1) {
            z = true;
        }
        return z;
    }
}
