package p477jc.imui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.widget.AppCompatTextView;
import android.util.AttributeSet;
import co.tinode.tinodesdk.C1908R;

/* renamed from: jc.imui.view.RoundDateTextView */
/* loaded from: classes.dex */
public class RoundDateTextView extends AppCompatTextView {
    private int mBgColor;
    private int mCornerRadius;
    private Paint mPaint;

    public RoundDateTextView(Context context) {
        super(context);
        init(context, null);
    }

    public RoundDateTextView(Context context, @AbstractC0209ag AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context, attributeSet);
    }

    public RoundDateTextView(Context context, @AbstractC0209ag AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(context, attributeSet);
    }

    private void init(Context context, AttributeSet attributeSet) {
        try {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1908R.styleable.jccore_RoundTextView);
            this.mBgColor = obtainStyledAttributes.getColor(C1908R.styleable.jccore_RoundTextView_backgroundColor, getResources().getColor(C1908R.color.jccore_aurora_event_msg_bg_color));
            this.mCornerRadius = obtainStyledAttributes.getDimensionPixelSize(C1908R.styleable.jccore_RoundTextView_cornerRadius, getResources().getDimensionPixelSize(C1908R.dimen.jccore_aurora_event_bg_corner_radius));
            this.mPaint = new Paint(2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (getMeasuredWidth() > 0 && getMeasuredHeight() > 0) {
            this.mPaint.setAntiAlias(true);
            this.mPaint.setColor(this.mBgColor);
            RectF rectF = new RectF(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            int i = this.mCornerRadius;
            canvas.drawRoundRect(rectF, i, i, this.mPaint);
            super.onDraw(canvas);
        }
    }

    public void setBgCornerRadius(int i) {
        this.mCornerRadius = i;
        invalidate();
    }

    public void setBgColor(int i) {
        this.mBgColor = i;
        invalidate();
    }
}
