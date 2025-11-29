package com.seven.movie.commonres.recyclerview.decoration;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.jess.arms.utils.DeviceUtils;

/* loaded from: classes10.dex */
public class RvDivider extends RecyclerView.ItemDecoration {
    private static final int DIVIDER_COLOR = -2236963;
    private static final DividerType DIVIDER_TYPE = DividerType.TYPE_WITHOUT_START_END;
    private static final float DIVIDER_WIDTH = 0.5f;
    private int mColor;
    private Context mCtx;
    private Paint mPaint;
    private DividerType mType;
    private int mWidthPx;

    /* loaded from: classes10.dex */
    public enum DividerType {
        TYPE_WITHOUT_START_END,
        TYPE_WITH_START_END,
        TYPE_WITH_START,
        TYPE_WITH_END
    }

    private RvDivider(Builder builder) {
        this.mCtx = builder.mCtx;
        this.mColor = builder.mColor;
        this.mWidthPx = (int) DeviceUtils.dpToPixel(this.mCtx, builder.mWidthDp);
        this.mType = builder.mType;
        this.mPaint = new Paint();
        this.mPaint.setStyle(Paint.Style.FILL);
        this.mPaint.setColor(this.mColor);
        this.mPaint.setAntiAlias(true);
        this.mPaint.setStrokeWidth(this.mWidthPx);
    }

    public DividerType getType() {
        return this.mType;
    }

    public RvDivider setType(DividerType dividerType) {
        this.mType = dividerType;
        return this;
    }

    public float getWidthDp() {
        return DeviceUtils.pixelsToDp(this.mCtx, this.mWidthPx);
    }

    public RvDivider setWidthDp(float f) {
        this.mWidthPx = (int) DeviceUtils.dpToPixel(this.mCtx, f);
        return this;
    }

    public int getColor() {
        return this.mColor;
    }

    public RvDivider setColor(int i) {
        this.mColor = i;
        return this;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        super.onDraw(canvas, recyclerView, state);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if ((layoutManager instanceof LinearLayoutManager) && !(layoutManager instanceof GridLayoutManager)) {
            int orientation = ((LinearLayoutManager) layoutManager).getOrientation();
            if (orientation == 1) {
                drawVertical(canvas, recyclerView);
            } else if (orientation == 0) {
                drawHorizontal(canvas, recyclerView);
            }
        } else if (layoutManager instanceof GridLayoutManager) {
            drawGrid(canvas, recyclerView);
        }
    }

    private void drawGrid(Canvas canvas, RecyclerView recyclerView) {
        int childCount = recyclerView.getChildCount();
        int spanCount = ((GridLayoutManager) recyclerView.getLayoutManager()).getSpanCount();
        int i = childCount % spanCount;
        int i2 = childCount / spanCount;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = recyclerView.getChildAt(i3);
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) childAt.getLayoutParams();
            int left = childAt.getLeft() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
            int right = childAt.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            if (i3 < spanCount) {
                int top2 = childAt.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                int i4 = this.mWidthPx;
                int i5 = top2 - i4;
                canvas.drawRect(left, i5, right, i4 + i5, this.mPaint);
            }
            int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
            canvas.drawRect(left, bottom, right, this.mWidthPx + bottom, this.mPaint);
            int top3 = (childAt.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - this.mWidthPx;
            int bottom2 = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + this.mWidthPx;
            if (i3 % spanCount == 0) {
                int left2 = childAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                int i6 = this.mWidthPx;
                int i7 = left2 - i6;
                canvas.drawRect(i7, top3, i6 + i7, bottom2, this.mPaint);
            }
            int right2 = childAt.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
            canvas.drawRect(right2, top3, this.mWidthPx + right2, bottom2, this.mPaint);
        }
    }

    private void drawHorizontal(Canvas canvas, RecyclerView recyclerView) {
        int paddingTop = recyclerView.getPaddingTop();
        int height = recyclerView.getHeight() - recyclerView.getPaddingBottom();
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) childAt.getLayoutParams();
            if (i == 0) {
                int left = childAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                int i2 = this.mWidthPx;
                int i3 = left - i2;
                canvas.drawRect(i3, paddingTop, i2 + i3, height, this.mPaint);
            }
            int right = childAt.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            canvas.drawRect(right, paddingTop, this.mWidthPx + right, height, this.mPaint);
        }
    }

    private void drawVertical(Canvas canvas, RecyclerView recyclerView) {
        int paddingLeft = recyclerView.getPaddingLeft();
        int width = recyclerView.getWidth() - recyclerView.getPaddingRight();
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) childAt.getLayoutParams();
            if (i == 0) {
                int top2 = childAt.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                int i2 = this.mWidthPx;
                int i3 = top2 - i2;
                canvas.drawRect(paddingLeft, i3, width, i2 + i3, this.mPaint);
            }
            int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
            canvas.drawRect(paddingLeft, bottom, width, this.mWidthPx + bottom, this.mPaint);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        DividerType dividerType;
        DividerType dividerType2;
        if (recyclerView.getAdapter() != null) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            int itemCount = recyclerView.getAdapter().getItemCount();
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            if ((layoutManager instanceof LinearLayoutManager) && !(layoutManager instanceof GridLayoutManager)) {
                int orientation = ((LinearLayoutManager) layoutManager).getOrientation();
                DividerType dividerType3 = this.mType;
                if (dividerType3 == DividerType.TYPE_WITHOUT_START_END) {
                    int i = itemCount - 1;
                    if (childAdapterPosition < i) {
                        if (orientation == 1) {
                            rect.set(0, 0, 0, this.mWidthPx);
                        } else if (orientation == 0) {
                            int i2 = rect.left;
                            int i3 = this.mWidthPx;
                            int i4 = i2 + (i3 / 2);
                            rect.left = i4;
                            rect.set(i4, 0, i3 - (i3 / 2), 0);
                        }
                    }
                    if (childAdapterPosition == 0 && orientation == 0) {
                        rect.left -= this.mWidthPx / 2;
                    }
                    if (childAdapterPosition == i && orientation == 0) {
                        rect.left += this.mWidthPx / 2;
                    }
                } else if (orientation == 1) {
                    if (childAdapterPosition == 0 && (dividerType3 == DividerType.TYPE_WITH_START || dividerType3 == DividerType.TYPE_WITH_START_END)) {
                        rect.top = this.mWidthPx;
                    }
                    if (childAdapterPosition < itemCount - 1 || (dividerType2 = this.mType) == DividerType.TYPE_WITH_END || dividerType2 == DividerType.TYPE_WITH_START_END) {
                        rect.bottom = this.mWidthPx;
                    }
                } else if (orientation == 0) {
                    if (childAdapterPosition == 0 && (dividerType3 == DividerType.TYPE_WITH_START || dividerType3 == DividerType.TYPE_WITH_START_END)) {
                        rect.left = this.mWidthPx;
                    }
                    if (childAdapterPosition < itemCount - 1 || (dividerType = this.mType) == DividerType.TYPE_WITH_END || dividerType == DividerType.TYPE_WITH_START_END) {
                        rect.right = this.mWidthPx;
                    }
                }
            } else if (layoutManager instanceof GridLayoutManager) {
                int spanCount = ((GridLayoutManager) layoutManager).getSpanCount();
                int i5 = itemCount % spanCount;
                int i6 = itemCount / spanCount;
                if (i5 != 0) {
                    i6++;
                }
                if (this.mType == DividerType.TYPE_WITH_START_END) {
                    if (childAdapterPosition < spanCount) {
                        rect.top = this.mWidthPx / 2;
                    } else {
                        rect.top += this.mWidthPx / 2;
                    }
                    if (childAdapterPosition % spanCount == 0) {
                        rect.left = this.mWidthPx / 2;
                    } else {
                        rect.left += this.mWidthPx / 2;
                    }
                    int i7 = this.mWidthPx;
                    rect.right = i7 - rect.left;
                    rect.bottom = i7 - rect.top;
                    return;
                }
                int i8 = rect.left;
                int i9 = this.mWidthPx;
                rect.left = i8 + (i9 / 2);
                int i10 = rect.left;
                rect.right = i9 - i10;
                rect.bottom = i9;
                int i11 = childAdapterPosition % spanCount;
                if (i11 == 0) {
                    rect.left = i10 - (i9 / 2);
                }
                if (i11 == spanCount - 1) {
                    rect.right = 0;
                }
                if (childAdapterPosition >= spanCount * (i6 - 1)) {
                    rect.bottom = 0;
                }
            }
        } else {
            throw new RuntimeException("You must set adapter for RecycleView before add ItemDecoration.");
        }
    }

    /* loaded from: classes10.dex */
    public static class Builder {
        private Context mCtx;
        private DividerType mType = RvDivider.DIVIDER_TYPE;
        private float mWidthDp = RvDivider.DIVIDER_WIDTH;
        private int mColor = RvDivider.DIVIDER_COLOR;

        public Builder(Context context) {
            this.mCtx = context;
        }

        public Builder type(DividerType dividerType) {
            this.mType = dividerType;
            return this;
        }

        public Builder widthDp(float f) {
            this.mWidthDp = f;
            return this;
        }

        public Builder color(int i) {
            this.mColor = i;
            return this;
        }

        public RvDivider build() {
            return new RvDivider(this);
        }
    }
}
