package com.seven.movie.lvideo.mvp.view.rangeseek;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;

/* loaded from: classes14.dex */
public class ThumbView extends View {
    private static final int EXTEND_TOUCH_SLOP = 15;
    private final int mExtendTouchSlop;
    private boolean mPressed;
    private Drawable mThumbDrawable;
    private int mThumbWidth;
    private int mTickIndex;

    public ThumbView(Context context, Drawable drawable, int i) {
        super(context);
        this.mThumbWidth = i;
        this.mThumbDrawable = drawable;
        this.mExtendTouchSlop = (int) TypedValue.applyDimension(1, 15.0f, context.getResources().getDisplayMetrics());
        setBackground(this.mThumbDrawable);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.mThumbWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
        this.mThumbDrawable.setBounds(0, 0, this.mThumbWidth, getMeasuredHeight());
    }

    public void setThumbWidth(int i) {
        this.mThumbWidth = i;
    }

    public void setThumbDrawable(Drawable drawable) {
        this.mThumbDrawable = drawable;
    }

    public boolean isInTarget(int i, int i2) {
        Rect rect = new Rect();
        getHitRect(rect);
        int i3 = rect.left;
        int i4 = this.mExtendTouchSlop;
        rect.left = i3 - i4;
        rect.right += i4;
        rect.top -= i4;
        rect.bottom += i4;
        return rect.contains(i, i2);
    }

    public int getRangeIndex() {
        return this.mTickIndex;
    }

    public void setTickIndex(int i) {
        this.mTickIndex = i;
    }

    @Override // android.view.View
    public boolean isPressed() {
        return this.mPressed;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        this.mPressed = z;
    }
}
