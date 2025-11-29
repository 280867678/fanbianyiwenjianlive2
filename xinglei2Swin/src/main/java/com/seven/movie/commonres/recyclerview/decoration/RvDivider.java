package com.seven.movie.commonres.recyclerview.decoration;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ItemDecoration;
import androidx.recyclerview.widget.RecyclerView.LayoutParams;
import androidx.recyclerview.widget.RecyclerView.State;
import com.jess.arms.utils.DeviceUtils;

public class RvDivider extends ItemDecoration {
    private static final int DIVIDER_COLOR = -2236963;
    private static final DividerType DIVIDER_TYPE = DividerType.TYPE_WITHOUT_START_END;
    private static final float DIVIDER_WIDTH = 0.5f;
    private int mColor;
    private Context mCtx;
    private Paint mPaint;
    private DividerType mType;
    private int mWidthPx;

    public static class Builder {
        private int mColor = RvDivider.DIVIDER_COLOR;
        private Context mCtx;
        private DividerType mType = RvDivider.DIVIDER_TYPE;
        private float mWidthDp = RvDivider.DIVIDER_WIDTH;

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
            return new RvDivider();
        }
    }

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
        this.mPaint.setStyle(Style.FILL);
        this.mPaint.setColor(this.mColor);
        this.mPaint.setAntiAlias(true);
        this.mPaint.setStrokeWidth((float) this.mWidthPx);
    }

    public DividerType getType() {
        return this.mType;
    }

    public RvDivider setType(DividerType dividerType) {
        this.mType = dividerType;
        return this;
    }

    public float getWidthDp() {
        return DeviceUtils.pixelsToDp(this.mCtx, (float) this.mWidthPx);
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

    public void onDraw(Canvas canvas, RecyclerView recyclerView, State state) {
        super.onDraw(canvas, recyclerView, state);
        state = recyclerView.getLayoutManager();
        if ((state instanceof LinearLayoutManager) && !(state instanceof GridLayoutManager)) {
            state = ((LinearLayoutManager) state).getOrientation();
            if (state == 1) {
                drawVertical(canvas, recyclerView);
            } else if (state == null) {
                drawHorizontal(canvas, recyclerView);
            }
        } else if ((state instanceof GridLayoutManager) != null) {
            drawGrid(canvas, recyclerView);
        }
    }

    private void drawGrid(Canvas canvas, RecyclerView recyclerView) {
        RvDivider rvDivider = this;
        int childCount = recyclerView.getChildCount();
        int spanCount = ((GridLayoutManager) recyclerView.getLayoutManager()).getSpanCount();
        int i = childCount % spanCount;
        i = childCount / spanCount;
        for (i = 0; i < childCount; i++) {
            int top;
            View childAt = recyclerView.getChildAt(i);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            int left = childAt.getLeft() + layoutParams.leftMargin;
            int right = childAt.getRight() + layoutParams.rightMargin;
            if (i < spanCount) {
                top = childAt.getTop() - layoutParams.topMargin;
                int i2 = rvDivider.mWidthPx;
                top -= i2;
                canvas.drawRect((float) left, (float) top, (float) right, (float) (i2 + top), rvDivider.mPaint);
            }
            top = childAt.getBottom() + layoutParams.bottomMargin;
            canvas.drawRect((float) left, (float) top, (float) right, (float) (rvDivider.mWidthPx + top), rvDivider.mPaint);
            left = (childAt.getTop() - layoutParams.topMargin) - rvDivider.mWidthPx;
            right = (childAt.getBottom() + layoutParams.bottomMargin) + rvDivider.mWidthPx;
            if (i % spanCount == 0) {
                top = childAt.getLeft() - layoutParams.leftMargin;
                i2 = rvDivider.mWidthPx;
                top -= i2;
                canvas.drawRect((float) top, (float) left, (float) (i2 + top), (float) right, rvDivider.mPaint);
            }
            int right2 = childAt.getRight() + layoutParams.leftMargin;
            canvas.drawRect((float) right2, (float) left, (float) (rvDivider.mWidthPx + right2), (float) right, rvDivider.mPaint);
        }
    }

    private void drawHorizontal(Canvas canvas, RecyclerView recyclerView) {
        RvDivider rvDivider = this;
        int paddingTop = recyclerView.getPaddingTop();
        int height = recyclerView.getHeight() - recyclerView.getPaddingBottom();
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (i == 0) {
                int left = childAt.getLeft() - layoutParams.leftMargin;
                int i2 = rvDivider.mWidthPx;
                left -= i2;
                canvas.drawRect((float) left, (float) paddingTop, (float) (i2 + left), (float) height, rvDivider.mPaint);
            }
            int right = childAt.getRight() + layoutParams.rightMargin;
            canvas.drawRect((float) right, (float) paddingTop, (float) (rvDivider.mWidthPx + right), (float) height, rvDivider.mPaint);
        }
    }

    private void drawVertical(Canvas canvas, RecyclerView recyclerView) {
        RvDivider rvDivider = this;
        int paddingLeft = recyclerView.getPaddingLeft();
        int width = recyclerView.getWidth() - recyclerView.getPaddingRight();
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (i == 0) {
                int top = childAt.getTop() - layoutParams.topMargin;
                int i2 = rvDivider.mWidthPx;
                top -= i2;
                canvas.drawRect((float) paddingLeft, (float) top, (float) width, (float) (i2 + top), rvDivider.mPaint);
            }
            int bottom = childAt.getBottom() + layoutParams.bottomMargin;
            canvas.drawRect((float) paddingLeft, (float) bottom, (float) width, (float) (rvDivider.mWidthPx + bottom), rvDivider.mPaint);
        }
    }

    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, State state) {
        if (recyclerView.getAdapter() != null) {
            state = recyclerView.getLayoutManager();
            int itemCount = recyclerView.getAdapter().getItemCount();
            view = recyclerView.getChildAdapterPosition(view);
            if ((state instanceof LinearLayoutManager) != null && (state instanceof GridLayoutManager) == null) {
                recyclerView = ((LinearLayoutManager) state).getOrientation();
                state = this.mType;
                if (state == DividerType.TYPE_WITHOUT_START_END) {
                    itemCount--;
                    if (view < itemCount) {
                        if (recyclerView == 1) {
                            rect.set(0, 0, 0, this.mWidthPx);
                        } else if (recyclerView == null) {
                            state = rect.left;
                            int i = this.mWidthPx;
                            state += i / 2;
                            rect.left = state;
                            rect.set(state, 0, i - (i / 2), 0);
                        }
                    }
                    if (view == null && recyclerView == null) {
                        rect.left -= this.mWidthPx / 2;
                    }
                    if (view == itemCount && recyclerView == null) {
                        rect.left += this.mWidthPx / 2;
                        return;
                    }
                    return;
                } else if (recyclerView == 1) {
                    if (view == null && (state == DividerType.TYPE_WITH_START || state == DividerType.TYPE_WITH_START_END)) {
                        rect.top = this.mWidthPx;
                    }
                    if (view >= itemCount - 1) {
                        view = this.mType;
                        if (!(view == DividerType.TYPE_WITH_END || view == DividerType.TYPE_WITH_START_END)) {
                            return;
                        }
                    }
                    rect.bottom = this.mWidthPx;
                    return;
                } else if (recyclerView == null) {
                    if (view == null && (state == DividerType.TYPE_WITH_START || state == DividerType.TYPE_WITH_START_END)) {
                        rect.left = this.mWidthPx;
                    }
                    if (view >= itemCount - 1) {
                        view = this.mType;
                        if (!(view == DividerType.TYPE_WITH_END || view == DividerType.TYPE_WITH_START_END)) {
                            return;
                        }
                    }
                    rect.right = this.mWidthPx;
                    return;
                } else {
                    return;
                }
            } else if ((state instanceof GridLayoutManager) != null) {
                View spanCount = ((GridLayoutManager) state).getSpanCount();
                state = itemCount % spanCount;
                itemCount /= spanCount;
                if (state != null) {
                    itemCount++;
                }
                if (this.mType == DividerType.TYPE_WITH_START_END) {
                    if (view < spanCount) {
                        rect.top = this.mWidthPx / 2;
                    } else {
                        rect.top += this.mWidthPx / 2;
                    }
                    if (view % spanCount == null) {
                        rect.left = this.mWidthPx / 2;
                    } else {
                        rect.left += this.mWidthPx / 2;
                    }
                    view = this.mWidthPx;
                    rect.right = view - rect.left;
                    rect.bottom = view - rect.top;
                    return;
                }
                state = rect.left;
                int i2 = this.mWidthPx;
                rect.left = state + (i2 / 2);
                state = rect.left;
                rect.right = i2 - state;
                rect.bottom = i2;
                int i3 = view % spanCount;
                if (i3 == 0) {
                    rect.left = state - (i2 / 2);
                }
                if (i3 == spanCount - 1) {
                    rect.right = 0;
                }
                if (view >= spanCount * (itemCount - 1)) {
                    rect.bottom = 0;
                    return;
                }
                return;
            } else {
                return;
            }
        }
        throw new RuntimeException("You must set adapter for RecycleView before add ItemDecoration.");
    }
}
