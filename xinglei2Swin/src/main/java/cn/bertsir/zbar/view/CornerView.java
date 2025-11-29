package cn.bertsir.zbar.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.gen.mh.webapp_extensions.R;

public class CornerView extends View {
    private static final int LEFT_BOTTOM = 1;
    private static final int LEFT_TOP = 0;
    private static final int RIGHT_BOTTOM = 3;
    private static final int RIGHT_TOP = 2;
    private static final String TAG = "CornerView";
    private Canvas canvas;
    private int cornerColor;
    private int cornerGravity;
    private int cornerWidth;
    private int height = 0;
    private Paint paint;
    private int width = 0;

    public CornerView(Context context) {
        super(context, null);
    }

    public CornerView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        context = context.obtainStyledAttributes(attributeSet, R.styleable.SDK_CornerView);
        this.cornerColor = context.getColor(R.styleable.SDK_CornerView_corner_color, getResources().getColor(R.color.web_sdk_common_color));
        this.cornerWidth = (int) context.getDimension(R.styleable.SDK_CornerView_corner_width, 10.0f);
        this.cornerGravity = context.getInt(R.styleable.SDK_CornerView_corner_gravity, 1);
        context.recycle();
        this.paint = new Paint();
        this.canvas = new Canvas();
        this.paint.setStyle(Style.FILL);
        this.paint.setStrokeWidth((float) this.cornerWidth);
        this.paint.setColor(this.cornerColor);
        this.paint.setAntiAlias(true);
    }

    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.width = getMeasuredWidth();
        this.height = getMeasuredHeight();
    }

    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = this.cornerGravity;
        if (i == 0) {
            canvas.drawLine(0.0f, 0.0f, (float) this.width, 0.0f, this.paint);
            canvas.drawLine(0.0f, 0.0f, 0.0f, (float) this.height, this.paint);
        } else if (i == 1) {
            canvas.drawLine(0.0f, 0.0f, 0.0f, (float) this.height, this.paint);
            i = this.height;
            canvas.drawLine(0.0f, (float) i, (float) this.width, (float) i, this.paint);
        } else if (i == 2) {
            canvas.drawLine(0.0f, 0.0f, (float) this.width, 0.0f, this.paint);
            i = this.width;
            canvas.drawLine((float) i, 0.0f, (float) i, (float) this.height, this.paint);
        } else if (i == 3) {
            i = this.width;
            canvas.drawLine((float) i, 0.0f, (float) i, (float) this.height, this.paint);
            i = this.height;
            canvas.drawLine(0.0f, (float) i, (float) this.width, (float) i, this.paint);
        }
    }

    public void setColor(int i) {
        this.cornerColor = i;
        this.paint.setColor(this.cornerColor);
        invalidate();
    }

    public void setLineWidth(int i) {
        this.cornerWidth = dip2px(i);
        this.paint.setStrokeWidth((float) this.cornerWidth);
        invalidate();
    }

    public int dip2px(int i) {
        double d = (double) (((float) i) * getContext().getResources().getDisplayMetrics().density);
        Double.isNaN(d);
        return (int) (d + 0.5d);
    }
}
