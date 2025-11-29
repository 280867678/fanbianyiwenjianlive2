package p477jc.imui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.shapes.RoundRectShape;
import android.graphics.drawable.shapes.Shape;
import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.widget.AppCompatImageView;
import android.util.AttributeSet;
import co.tinode.tinodesdk.C1908R;
import java.util.Arrays;

/* renamed from: jc.imui.view.ShapeImageView */
/* loaded from: classes.dex */
public class ShapeImageView extends AppCompatImageView {
    private Paint mPaint;
    private float mRadius;
    private Shape mShape;

    public ShapeImageView(Context context) {
        super(context);
    }

    public ShapeImageView(Context context, @AbstractC0209ag AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context, attributeSet);
    }

    public ShapeImageView(Context context, @AbstractC0209ag AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(context, attributeSet);
    }

    private void init(Context context, AttributeSet attributeSet) {
        setLayerType(2, null);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C1908R.styleable.jccore_MessageList);
            this.mRadius = obtainStyledAttributes.getDimensionPixelSize(C1908R.styleable.jccore_MessageList_photoMessageRadius, context.getResources().getDimensionPixelSize(C1908R.dimen.jccore_aurora_radius_photo_message));
            obtainStyledAttributes.recycle();
        }
        this.mPaint = new Paint();
        this.mPaint.setAntiAlias(true);
        this.mPaint.setFilterBitmap(true);
        this.mPaint.setColor(-16777216);
        this.mPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.mShape == null) {
            float[] fArr = new float[8];
            Arrays.fill(fArr, this.mRadius);
            this.mShape = new RoundRectShape(fArr, null, null);
        }
        this.mShape.resize(getWidth(), getHeight());
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        int saveCount = canvas.getSaveCount();
        canvas.save();
        super.onDraw(canvas);
        Shape shape = this.mShape;
        if (shape != null) {
            shape.draw(canvas, this.mPaint);
        }
        canvas.restoreToCount(saveCount);
    }

    public void setBorderRadius(int i) {
        this.mRadius = i;
        invalidate();
    }
}
