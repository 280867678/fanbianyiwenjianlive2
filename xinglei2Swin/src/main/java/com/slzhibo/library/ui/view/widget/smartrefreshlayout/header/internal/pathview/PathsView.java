package com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.internal.pathview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;

public class PathsView extends View {
    protected PathsDrawable mPathsDrawable;

    public PathsView(Context context) {
        this(context, null);
    }

    public PathsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mPathsDrawable = new PathsDrawable();
    }

    protected void onFinishInflate() {
        super.onFinishInflate();
        if (getTag() instanceof String) {
            parserPaths(getTag().toString());
        }
    }

    protected void onMeasure(int i, int i2) {
        Drawable drawable = this.mPathsDrawable;
        super.setMeasuredDimension(View.resolveSize((drawable.getBounds().width() + getPaddingLeft()) + getPaddingRight(), i), View.resolveSize((drawable.getBounds().height() + getPaddingTop()) + getPaddingBottom(), i2));
    }

    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.mPathsDrawable.setBounds(getPaddingLeft(), getPaddingTop(), Math.max((i3 - i) - getPaddingRight(), getPaddingLeft()), Math.max((i4 - i2) - getPaddingTop(), getPaddingTop()));
    }

    protected void onDraw(Canvas canvas) {
        this.mPathsDrawable.draw(canvas);
    }

    public boolean parserPaths(String... strArr) {
        return this.mPathsDrawable.parserPaths(strArr);
    }

    public void parserColors(int... iArr) {
        this.mPathsDrawable.parserColors(iArr);
    }
}
