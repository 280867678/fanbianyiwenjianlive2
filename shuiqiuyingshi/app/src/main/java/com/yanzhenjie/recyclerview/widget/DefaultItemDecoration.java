package com.yanzhenjie.recyclerview.widget;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

/* loaded from: classes6.dex */
public class DefaultItemDecoration extends RecyclerView.ItemDecoration {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final Drawer mDrawer;
    private final int mHeight;
    private final int mWidth;

    public DefaultItemDecoration(int i) {
        this(i, 4, 4);
    }

    public DefaultItemDecoration(int i, int i2, int i3) {
        int round = Math.round(i2 / 2.0f);
        this.mWidth = round;
        int round2 = Math.round(i3 / 2.0f);
        this.mHeight = round2;
        this.mDrawer = new ColorDrawer(i, round, round2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            int orientation = getOrientation(layoutManager);
            int childLayoutPosition = recyclerView.getChildLayoutPosition(view);
            int spanCount = getSpanCount(layoutManager);
            int itemCount = layoutManager.getItemCount();
            if (orientation == 1) {
                offsetVertical(rect, childLayoutPosition, spanCount, itemCount);
            } else {
                offsetHorizontal(rect, childLayoutPosition, spanCount, itemCount);
            }
        } else if (!(layoutManager instanceof StaggeredGridLayoutManager)) {
        } else {
            int i = this.mWidth;
            int i2 = this.mHeight;
            rect.set(i, i2, i, i2);
        }
    }

    private void offsetHorizontal(Rect rect, int i, int i2, int i3) {
        boolean isFirstRaw = isFirstRaw(0, i, i2, i3);
        boolean isLastRaw = isLastRaw(0, i, i2, i3);
        boolean isFirstColumn = isFirstColumn(0, i, i2, i3);
        boolean isLastColumn = isLastColumn(0, i, i2, i3);
        if (i2 == 1) {
            if (isFirstColumn && isLastColumn) {
                rect.set(0, 0, 0, 0);
            } else if (isFirstColumn) {
                rect.set(0, 0, this.mWidth, 0);
            } else if (isLastColumn) {
                rect.set(this.mWidth, 0, 0, 0);
            } else {
                int i4 = this.mWidth;
                rect.set(i4, 0, i4, 0);
            }
        } else if (isFirstColumn && isFirstRaw) {
            rect.set(0, 0, this.mWidth, this.mHeight);
        } else if (isFirstColumn && isLastRaw) {
            rect.set(0, this.mHeight, this.mWidth, 0);
        } else if (isLastColumn && isFirstRaw) {
            rect.set(this.mWidth, 0, 0, this.mHeight);
        } else if (isLastColumn && isLastRaw) {
            rect.set(this.mWidth, this.mHeight, 0, 0);
        } else if (isFirstColumn) {
            int i5 = this.mHeight;
            rect.set(0, i5, this.mWidth, i5);
        } else if (isLastColumn) {
            int i6 = this.mWidth;
            int i7 = this.mHeight;
            rect.set(i6, i7, 0, i7);
        } else if (isFirstRaw) {
            int i8 = this.mWidth;
            rect.set(i8, 0, i8, this.mHeight);
        } else if (isLastRaw) {
            int i9 = this.mWidth;
            rect.set(i9, this.mHeight, i9, 0);
        } else {
            int i10 = this.mWidth;
            int i11 = this.mHeight;
            rect.set(i10, i11, i10, i11);
        }
    }

    private void offsetVertical(Rect rect, int i, int i2, int i3) {
        boolean isFirstRaw = isFirstRaw(1, i, i2, i3);
        boolean isLastRaw = isLastRaw(1, i, i2, i3);
        boolean isFirstColumn = isFirstColumn(1, i, i2, i3);
        boolean isLastColumn = isLastColumn(1, i, i2, i3);
        if (i2 == 1) {
            if (isFirstRaw && isLastRaw) {
                rect.set(0, 0, 0, 0);
            } else if (isFirstRaw) {
                rect.set(0, 0, 0, this.mHeight);
            } else if (isLastRaw) {
                rect.set(0, this.mHeight, 0, 0);
            } else {
                int i4 = this.mHeight;
                rect.set(0, i4, 0, i4);
            }
        } else if (isFirstRaw && isFirstColumn) {
            rect.set(0, 0, this.mWidth, this.mHeight);
        } else if (isFirstRaw && isLastColumn) {
            rect.set(this.mWidth, 0, 0, this.mHeight);
        } else if (isLastRaw && isFirstColumn) {
            rect.set(0, this.mHeight, this.mWidth, 0);
        } else if (isLastRaw && isLastColumn) {
            rect.set(this.mWidth, this.mHeight, 0, 0);
        } else if (isFirstRaw) {
            int i5 = this.mWidth;
            rect.set(i5, 0, i5, this.mHeight);
        } else if (isLastRaw) {
            int i6 = this.mWidth;
            rect.set(i6, this.mHeight, i6, 0);
        } else if (isFirstColumn) {
            int i7 = this.mHeight;
            rect.set(0, i7, this.mWidth, i7);
        } else if (isLastColumn) {
            int i8 = this.mWidth;
            int i9 = this.mHeight;
            rect.set(i8, i9, 0, i9);
        } else {
            int i10 = this.mWidth;
            int i11 = this.mHeight;
            rect.set(i10, i11, i10, i11);
        }
    }

    private int getOrientation(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager instanceof LinearLayoutManager) {
            return ((LinearLayoutManager) layoutManager).getOrientation();
        }
        if (!(layoutManager instanceof StaggeredGridLayoutManager)) {
            return 1;
        }
        return ((StaggeredGridLayoutManager) layoutManager).getOrientation();
    }

    private int getSpanCount(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager instanceof GridLayoutManager) {
            return ((GridLayoutManager) layoutManager).getSpanCount();
        }
        if (!(layoutManager instanceof StaggeredGridLayoutManager)) {
            return 1;
        }
        return ((StaggeredGridLayoutManager) layoutManager).getSpanCount();
    }

    private boolean isFirstRaw(int i, int i2, int i3, int i4) {
        return i == 1 ? i2 < i3 : i3 == 1 || i2 % i3 == 0;
    }

    private boolean isLastRaw(int i, int i2, int i3, int i4) {
        if (i != 1) {
            return i3 == 1 || (i2 + 1) % i3 == 0;
        } else if (i3 == 1) {
            return i2 + 1 == i4;
        } else {
            int i5 = i4 % i3;
            int i6 = ((i4 - i5) / i3) + (i5 > 0 ? 1 : 0);
            int i7 = i2 + 1;
            int i8 = i7 % i3;
            return i8 == 0 ? i6 == i7 / i3 : i6 == ((i7 - i8) / i3) + 1;
        }
    }

    private boolean isFirstColumn(int i, int i2, int i3, int i4) {
        return i == 1 ? i3 == 1 || i2 % i3 == 0 : i2 < i3;
    }

    private boolean isLastColumn(int i, int i2, int i3, int i4) {
        if (i == 1) {
            return i3 == 1 || (i2 + 1) % i3 == 0;
        } else if (i3 == 1) {
            return i2 + 1 == i4;
        } else {
            int i5 = i4 % i3;
            int i6 = ((i4 - i5) / i3) + (i5 > 0 ? 1 : 0);
            int i7 = i2 + 1;
            int i8 = i7 % i3;
            return i8 == 0 ? i6 == i7 / i3 : i6 == ((i7 - i8) / i3) + 1;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        int orientation = getOrientation(layoutManager);
        int spanCount = getSpanCount(layoutManager);
        int childCount = layoutManager.getChildCount();
        if (layoutManager instanceof LinearLayoutManager) {
            canvas.save();
            for (int i = 0; i < childCount; i++) {
                View childAt = layoutManager.getChildAt(i);
                int childLayoutPosition = recyclerView.getChildLayoutPosition(childAt);
                if (orientation == 1) {
                    drawVertical(canvas, childAt, childLayoutPosition, spanCount, childCount);
                } else {
                    drawHorizontal(canvas, childAt, childLayoutPosition, spanCount, childCount);
                }
            }
            canvas.restore();
        } else if (layoutManager instanceof StaggeredGridLayoutManager) {
            canvas.save();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt2 = layoutManager.getChildAt(i2);
                this.mDrawer.drawLeft(childAt2, canvas);
                this.mDrawer.drawTop(childAt2, canvas);
                this.mDrawer.drawRight(childAt2, canvas);
                this.mDrawer.drawBottom(childAt2, canvas);
            }
            canvas.restore();
        }
    }

    private void drawHorizontal(Canvas canvas, View view, int i, int i2, int i3) {
        boolean isFirstRaw = isFirstRaw(0, i, i2, i3);
        boolean isLastRaw = isLastRaw(0, i, i2, i3);
        boolean isFirstColumn = isFirstColumn(0, i, i2, i3);
        boolean isLastColumn = isLastColumn(0, i, i2, i3);
        if (i2 == 1) {
            if (isFirstRaw && isLastColumn) {
                return;
            }
            if (isFirstColumn) {
                this.mDrawer.drawRight(view, canvas);
            } else if (isLastColumn) {
                this.mDrawer.drawLeft(view, canvas);
            } else {
                this.mDrawer.drawLeft(view, canvas);
                this.mDrawer.drawRight(view, canvas);
            }
        } else if (isFirstColumn && isFirstRaw) {
            this.mDrawer.drawRight(view, canvas);
            this.mDrawer.drawBottom(view, canvas);
        } else if (isFirstColumn && isLastRaw) {
            this.mDrawer.drawTop(view, canvas);
            this.mDrawer.drawRight(view, canvas);
        } else if (isLastColumn && isFirstRaw) {
            this.mDrawer.drawLeft(view, canvas);
            this.mDrawer.drawBottom(view, canvas);
        } else if (isLastColumn && isLastRaw) {
            this.mDrawer.drawLeft(view, canvas);
            this.mDrawer.drawTop(view, canvas);
        } else if (isFirstColumn) {
            this.mDrawer.drawTop(view, canvas);
            this.mDrawer.drawRight(view, canvas);
            this.mDrawer.drawBottom(view, canvas);
        } else if (isLastColumn) {
            this.mDrawer.drawLeft(view, canvas);
            this.mDrawer.drawTop(view, canvas);
            this.mDrawer.drawBottom(view, canvas);
        } else if (isFirstRaw) {
            this.mDrawer.drawLeft(view, canvas);
            this.mDrawer.drawRight(view, canvas);
            this.mDrawer.drawBottom(view, canvas);
        } else if (isLastRaw) {
            this.mDrawer.drawLeft(view, canvas);
            this.mDrawer.drawTop(view, canvas);
            this.mDrawer.drawRight(view, canvas);
        } else {
            this.mDrawer.drawLeft(view, canvas);
            this.mDrawer.drawTop(view, canvas);
            this.mDrawer.drawRight(view, canvas);
            this.mDrawer.drawBottom(view, canvas);
        }
    }

    private void drawVertical(Canvas canvas, View view, int i, int i2, int i3) {
        boolean isFirstRaw = isFirstRaw(1, i, i2, i3);
        boolean isLastRaw = isLastRaw(1, i, i2, i3);
        boolean isFirstColumn = isFirstColumn(1, i, i2, i3);
        boolean isLastColumn = isLastColumn(1, i, i2, i3);
        if (i2 == 1) {
            if (isFirstRaw && isLastRaw) {
                return;
            }
            if (isFirstRaw) {
                this.mDrawer.drawBottom(view, canvas);
            } else if (isLastRaw) {
                this.mDrawer.drawTop(view, canvas);
            } else {
                this.mDrawer.drawTop(view, canvas);
                this.mDrawer.drawBottom(view, canvas);
            }
        } else if (isFirstRaw && isFirstColumn) {
            this.mDrawer.drawRight(view, canvas);
            this.mDrawer.drawBottom(view, canvas);
        } else if (isFirstRaw && isLastColumn) {
            this.mDrawer.drawLeft(view, canvas);
            this.mDrawer.drawBottom(view, canvas);
        } else if (isLastRaw && isFirstColumn) {
            this.mDrawer.drawTop(view, canvas);
            this.mDrawer.drawRight(view, canvas);
        } else if (isLastRaw && isLastColumn) {
            this.mDrawer.drawLeft(view, canvas);
            this.mDrawer.drawTop(view, canvas);
        } else if (isFirstRaw) {
            this.mDrawer.drawLeft(view, canvas);
            this.mDrawer.drawRight(view, canvas);
            this.mDrawer.drawBottom(view, canvas);
        } else if (isLastRaw) {
            this.mDrawer.drawLeft(view, canvas);
            this.mDrawer.drawTop(view, canvas);
            this.mDrawer.drawRight(view, canvas);
        } else if (isFirstColumn) {
            this.mDrawer.drawTop(view, canvas);
            this.mDrawer.drawRight(view, canvas);
            this.mDrawer.drawBottom(view, canvas);
        } else if (isLastColumn) {
            this.mDrawer.drawLeft(view, canvas);
            this.mDrawer.drawTop(view, canvas);
            this.mDrawer.drawBottom(view, canvas);
        } else {
            this.mDrawer.drawLeft(view, canvas);
            this.mDrawer.drawTop(view, canvas);
            this.mDrawer.drawRight(view, canvas);
            this.mDrawer.drawBottom(view, canvas);
        }
    }
}
