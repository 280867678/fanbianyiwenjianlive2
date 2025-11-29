package com.cicada.player.utils.ass;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.widget.TextView;

/* loaded from: classes3.dex */
public class AssTextView extends TextView {
    public Paint mPaint;
    public Path mPath = new Path();

    public AssTextView(Context context) {
        super(context);
        init();
    }

    private void init() {
        setLayerType(1, null);
        this.mPaint = new Paint(1);
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    public AssTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    public AssTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init();
    }
}
