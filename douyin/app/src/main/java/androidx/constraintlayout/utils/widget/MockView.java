package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.R;

/* loaded from: classes.dex */
public class MockView extends View {
    private Paint o0 = new Paint();
    private Paint p0 = new Paint();
    private Paint q0 = new Paint();
    private boolean r0 = true;
    private boolean s0 = true;
    protected String t0 = null;
    private Rect u0 = new Rect();
    private int v0 = Color.argb(255, 0, 0, 0);
    private int w0 = Color.argb(255, 200, 200, 200);
    private int x0 = Color.argb(255, 50, 50, 50);
    private int y0 = 4;

    public MockView(Context context) {
        super(context);
        a(context, null);
    }

    private void a(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MockView);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == R.styleable.MockView_mock_label) {
                    this.t0 = obtainStyledAttributes.getString(index);
                } else if (index == R.styleable.MockView_mock_showDiagonals) {
                    this.r0 = obtainStyledAttributes.getBoolean(index, this.r0);
                } else if (index == R.styleable.MockView_mock_diagonalsColor) {
                    this.v0 = obtainStyledAttributes.getColor(index, this.v0);
                } else if (index == R.styleable.MockView_mock_labelBackgroundColor) {
                    this.x0 = obtainStyledAttributes.getColor(index, this.x0);
                } else if (index == R.styleable.MockView_mock_labelColor) {
                    this.w0 = obtainStyledAttributes.getColor(index, this.w0);
                } else if (index == R.styleable.MockView_mock_showLabel) {
                    this.s0 = obtainStyledAttributes.getBoolean(index, this.s0);
                }
            }
            obtainStyledAttributes.recycle();
        }
        if (this.t0 == null) {
            try {
                this.t0 = context.getResources().getResourceEntryName(getId());
            } catch (Exception unused) {
            }
        }
        this.o0.setColor(this.v0);
        this.o0.setAntiAlias(true);
        this.p0.setColor(this.w0);
        this.p0.setAntiAlias(true);
        this.q0.setColor(this.x0);
        this.y0 = Math.round(this.y0 * (getResources().getDisplayMetrics().xdpi / 160.0f));
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.r0) {
            width--;
            height--;
            float f = width;
            float f2 = height;
            canvas.drawLine(0.0f, 0.0f, f, f2, this.o0);
            canvas.drawLine(0.0f, f2, f, 0.0f, this.o0);
            canvas.drawLine(0.0f, 0.0f, f, 0.0f, this.o0);
            canvas.drawLine(f, 0.0f, f, f2, this.o0);
            canvas.drawLine(f, f2, 0.0f, f2, this.o0);
            canvas.drawLine(0.0f, f2, 0.0f, 0.0f, this.o0);
        }
        String str = this.t0;
        if (str != null && this.s0) {
            this.p0.getTextBounds(str, 0, str.length(), this.u0);
            float width2 = (width - this.u0.width()) / 2.0f;
            float height2 = ((height - this.u0.height()) / 2.0f) + this.u0.height();
            this.u0.offset((int) width2, (int) height2);
            Rect rect = this.u0;
            int i = rect.left;
            int i2 = this.y0;
            rect.set(i - i2, rect.top - i2, rect.right + i2, rect.bottom + i2);
            canvas.drawRect(this.u0, this.q0);
            canvas.drawText(this.t0, width2, height2, this.p0);
        }
    }

    public MockView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context, attributeSet);
    }

    public MockView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a(context, attributeSet);
    }
}
