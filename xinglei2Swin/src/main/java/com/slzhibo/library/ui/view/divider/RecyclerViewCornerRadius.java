package com.slzhibo.library.ui.view.divider;

import android.graphics.Canvas;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Path;
import android.graphics.Path.Direction;
import android.graphics.RectF;
import android.graphics.Region.Op;
import android.os.Build.VERSION;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ItemDecoration;
import androidx.recyclerview.widget.RecyclerView.State;

public class RecyclerViewCornerRadius extends ItemDecoration {
    public static final String TAG = "RecyclerViewCornerRadius";
    private int bottomLeftRadius = 0;
    private int bottomRightRadius = 0;
    private Path path;
    private RectF rectF;
    private int topLeftRadius = 0;
    private int topRightRadius = 0;

    public void setRecyclerViewRoundRect(final RecyclerView recyclerView) {
        recyclerView.getViewTreeObserver().addOnGlobalLayoutListener(new OnGlobalLayoutListener() {
            public void onGlobalLayout() {
                RecyclerViewCornerRadius.this.rectF = new RectF(0.0f, 0.0f, (float) recyclerView.getMeasuredWidth(), (float) recyclerView.getMeasuredHeight());
                RecyclerViewCornerRadius.this.path = new Path();
                RecyclerViewCornerRadius.this.path.reset();
                RecyclerViewCornerRadius.this.path.addRoundRect(RecyclerViewCornerRadius.this.rectF, new float[]{(float) RecyclerViewCornerRadius.this.topLeftRadius, (float) RecyclerViewCornerRadius.this.topLeftRadius, (float) RecyclerViewCornerRadius.this.topRightRadius, (float) RecyclerViewCornerRadius.this.topRightRadius, (float) RecyclerViewCornerRadius.this.bottomLeftRadius, (float) RecyclerViewCornerRadius.this.bottomLeftRadius, 0.0f, 0.0f}, Direction.CCW);
                recyclerView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        });
    }

    public void setRecyclerViewAllRoundRect(final RecyclerView recyclerView) {
        recyclerView.getViewTreeObserver().addOnGlobalLayoutListener(new OnGlobalLayoutListener() {
            public void onGlobalLayout() {
                RecyclerViewCornerRadius.this.rectF = new RectF(0.0f, 0.0f, (float) recyclerView.getMeasuredWidth(), (float) recyclerView.getMeasuredHeight());
                RecyclerViewCornerRadius.this.path = new Path();
                RecyclerViewCornerRadius.this.path.reset();
                RecyclerViewCornerRadius.this.path.addRoundRect(RecyclerViewCornerRadius.this.rectF, new float[]{(float) RecyclerViewCornerRadius.this.topLeftRadius, (float) RecyclerViewCornerRadius.this.topLeftRadius, (float) RecyclerViewCornerRadius.this.topRightRadius, (float) RecyclerViewCornerRadius.this.topRightRadius, (float) RecyclerViewCornerRadius.this.bottomLeftRadius, (float) RecyclerViewCornerRadius.this.bottomLeftRadius, (float) RecyclerViewCornerRadius.this.bottomRightRadius, (float) RecyclerViewCornerRadius.this.bottomRightRadius}, Direction.CCW);
                recyclerView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        });
    }

    public void setCornerRadius(int i) {
        this.topLeftRadius = i;
        this.topRightRadius = i;
        this.bottomLeftRadius = i;
        this.bottomRightRadius = i;
    }

    public void setCornerRadius(int i, int i2, int i3, int i4) {
        this.topLeftRadius = i;
        this.topRightRadius = i2;
        this.bottomLeftRadius = i3;
        this.bottomRightRadius = i4;
    }

    public void onDraw(Canvas canvas, RecyclerView recyclerView, State state) {
        canvas.setDrawFilter(new PaintFlagsDrawFilter(null, 3));
        canvas.clipRect(this.rectF);
        if (VERSION.SDK_INT >= 28) {
            canvas.clipPath(this.path);
        } else {
            canvas.clipPath(this.path, Op.REPLACE);
        }
    }
}
