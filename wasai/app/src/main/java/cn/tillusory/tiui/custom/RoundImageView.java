package cn.tillusory.tiui.custom;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.os.Build;
import android.support.p036v7.widget.AppCompatImageView;
import android.util.AttributeSet;
import cn.tillusory.tiui.C1559R;

/* loaded from: classes.dex */
public class RoundImageView extends AppCompatImageView {
    private float height;
    private Path path;
    private float radius;
    private float width;

    public RoundImageView(Context context) {
        this(context, null);
    }

    public RoundImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RoundImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        if (Build.VERSION.SDK_INT < 18) {
            setLayerType(1, null);
        }
        this.path = new Path();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1559R.styleable.TiRoundImageView);
        this.radius = obtainStyledAttributes.getDimension(C1559R.styleable.TiRoundImageView_riv_radius, 0.0f);
        obtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.width = getWidth();
        this.height = getHeight();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        float f = this.width;
        float f2 = this.radius;
        if (f > f2 * 2.0f && this.height > 2.0f * f2) {
            this.path.moveTo(f2, 0.0f);
            this.path.lineTo(this.width - this.radius, 0.0f);
            Path path = this.path;
            float f3 = this.width;
            path.quadTo(f3, 0.0f, f3, this.radius);
            this.path.lineTo(this.width, this.height - this.radius);
            Path path2 = this.path;
            float f4 = this.width;
            float f5 = this.height;
            path2.quadTo(f4, f5, f4 - this.radius, f5);
            this.path.lineTo(this.radius, this.height);
            Path path3 = this.path;
            float f6 = this.height;
            path3.quadTo(0.0f, f6, 0.0f, f6 - this.radius);
            this.path.lineTo(0.0f, this.radius);
            this.path.quadTo(0.0f, 0.0f, this.radius, 0.0f);
            canvas.clipPath(this.path);
        }
        super.onDraw(canvas);
    }
}
