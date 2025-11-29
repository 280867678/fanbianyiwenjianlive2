package co.tinode.tindroid.widgets;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;

/* loaded from: classes2.dex */
public class GridDivider extends RecyclerView.ItemDecoration {
    public final int[] ATRRS;
    public Paint mColorPaint;
    public Drawable mDividerDarwable;
    public int mDividerHight;

    public GridDivider(Context context) {
        this.mDividerHight = 1;
        int[] iArr = {16843284};
        this.ATRRS = iArr;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(iArr);
        this.mDividerDarwable = obtainStyledAttributes.getDrawable(0);
        obtainStyledAttributes.recycle();
    }

    public GridDivider(Context context, int i, int i2) {
        this(context);
        this.mDividerHight = i;
        Paint paint = new Paint();
        this.mColorPaint = paint;
        paint.setColor(i2);
    }

    public GridDivider(Context context, int i, Drawable drawable) {
        this(context);
        this.mDividerHight = i;
        this.mDividerDarwable = drawable;
    }

    public void drawHorizontalDivider(Canvas canvas, RecyclerView recyclerView) {
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) childAt.getLayoutParams();
            int left = (childAt.getLeft() - layoutParams.leftMargin) - this.mDividerHight;
            int right = childAt.getRight() + layoutParams.rightMargin;
            if (i / 3 == 0) {
                int top2 = childAt.getTop();
                int i2 = this.mDividerHight + top2;
                this.mDividerDarwable.setBounds(left, top2, right, i2);
                this.mDividerDarwable.draw(canvas);
                Paint paint = this.mColorPaint;
                if (paint != null) {
                    canvas.drawRect(left, top2, right, i2, paint);
                }
            }
            int bottom = childAt.getBottom() + layoutParams.bottomMargin;
            int i3 = this.mDividerHight + bottom;
            this.mDividerDarwable.setBounds(left, bottom, right, i3);
            this.mDividerDarwable.draw(canvas);
            Paint paint2 = this.mColorPaint;
            if (paint2 != null) {
                canvas.drawRect(left, bottom, right, i3, paint2);
            }
        }
    }

    public void drawVerticalDivider(Canvas canvas, RecyclerView recyclerView) {
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) childAt.getLayoutParams();
            int top2 = childAt.getTop() - layoutParams.topMargin;
            int bottom = childAt.getBottom() + layoutParams.bottomMargin;
            if (i % 3 == 0) {
                int left = childAt.getLeft();
                int i2 = this.mDividerHight + left;
                this.mDividerDarwable.setBounds(left, top2, i2, bottom);
                this.mDividerDarwable.draw(canvas);
                Paint paint = this.mColorPaint;
                if (paint != null) {
                    canvas.drawRect(left, top2, i2, bottom, paint);
                }
            }
            int right = childAt.getRight() + layoutParams.rightMargin;
            int i3 = this.mDividerHight;
            int i4 = right - i3;
            int i5 = i3 + i4;
            this.mDividerDarwable.setBounds(i4, top2, i5, bottom);
            this.mDividerDarwable.draw(canvas);
            Paint paint2 = this.mColorPaint;
            if (paint2 != null) {
                canvas.drawRect(i4, top2, i5, bottom, paint2);
            }
        }
    }

    @Override // android.support.p022v7.widget.RecyclerView.ItemDecoration
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        super.onDraw(canvas, recyclerView, state);
        drawHorizontalDivider(canvas, recyclerView);
        drawVerticalDivider(canvas, recyclerView);
    }
}
