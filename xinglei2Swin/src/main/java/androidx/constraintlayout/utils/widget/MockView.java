package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;

public class MockView extends View {
    private int mDiagonalsColor = Color.argb(255, 0, 0, 0);
    private boolean mDrawDiagonals = true;
    private boolean mDrawLabel = true;
    private int mMargin = 4;
    private Paint mPaintDiagonals = new Paint();
    private Paint mPaintText = new Paint();
    private Paint mPaintTextBackground = new Paint();
    protected String mText = null;
    private int mTextBackgroundColor = Color.argb(255, 50, 50, 50);
    private Rect mTextBounds = new Rect();
    private int mTextColor = Color.argb(255, 200, 200, 200);

    public MockView(Context context) {
        super(context);
        init(context, null);
    }

    public MockView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context, attributeSet);
    }

    public MockView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(context, attributeSet);
    }

    private void init(android.content.Context r5, android.util.AttributeSet r6) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r4 = this;
        if (r6 == 0) goto L_0x0061;
    L_0x0002:
        r0 = androidx.constraintlayout.widget.R.styleable.MockView;
        r6 = r5.obtainStyledAttributes(r6, r0);
        r0 = r6.getIndexCount();
        r1 = 0;
    L_0x000d:
        if (r1 >= r0) goto L_0x0061;
    L_0x000f:
        r2 = r6.getIndex(r1);
        r3 = androidx.constraintlayout.widget.R.styleable.MockView_mock_label;
        if (r2 != r3) goto L_0x001e;
    L_0x0017:
        r2 = r6.getString(r2);
        r4.mText = r2;
        goto L_0x005e;
    L_0x001e:
        r3 = androidx.constraintlayout.widget.R.styleable.MockView_mock_showDiagonals;
        if (r2 != r3) goto L_0x002b;
    L_0x0022:
        r3 = r4.mDrawDiagonals;
        r2 = r6.getBoolean(r2, r3);
        r4.mDrawDiagonals = r2;
        goto L_0x005e;
    L_0x002b:
        r3 = androidx.constraintlayout.widget.R.styleable.MockView_mock_diagonalsColor;
        if (r2 != r3) goto L_0x0038;
    L_0x002f:
        r3 = r4.mDiagonalsColor;
        r2 = r6.getColor(r2, r3);
        r4.mDiagonalsColor = r2;
        goto L_0x005e;
    L_0x0038:
        r3 = androidx.constraintlayout.widget.R.styleable.MockView_mock_labelBackgroundColor;
        if (r2 != r3) goto L_0x0045;
    L_0x003c:
        r3 = r4.mTextBackgroundColor;
        r2 = r6.getColor(r2, r3);
        r4.mTextBackgroundColor = r2;
        goto L_0x005e;
    L_0x0045:
        r3 = androidx.constraintlayout.widget.R.styleable.MockView_mock_labelColor;
        if (r2 != r3) goto L_0x0052;
    L_0x0049:
        r3 = r4.mTextColor;
        r2 = r6.getColor(r2, r3);
        r4.mTextColor = r2;
        goto L_0x005e;
    L_0x0052:
        r3 = androidx.constraintlayout.widget.R.styleable.MockView_mock_showLabel;
        if (r2 != r3) goto L_0x005e;
    L_0x0056:
        r3 = r4.mDrawLabel;
        r2 = r6.getBoolean(r2, r3);
        r4.mDrawLabel = r2;
    L_0x005e:
        r1 = r1 + 1;
        goto L_0x000d;
    L_0x0061:
        r6 = r4.mText;
        if (r6 != 0) goto L_0x0073;
    L_0x0065:
        r5 = r5.getResources();	 Catch:{ Exception -> 0x0073 }
        r6 = r4.getId();	 Catch:{ Exception -> 0x0073 }
        r5 = r5.getResourceEntryName(r6);	 Catch:{ Exception -> 0x0073 }
        r4.mText = r5;	 Catch:{ Exception -> 0x0073 }
    L_0x0073:
        r5 = r4.mPaintDiagonals;
        r6 = r4.mDiagonalsColor;
        r5.setColor(r6);
        r5 = r4.mPaintDiagonals;
        r6 = 1;
        r5.setAntiAlias(r6);
        r5 = r4.mPaintText;
        r0 = r4.mTextColor;
        r5.setColor(r0);
        r5 = r4.mPaintText;
        r5.setAntiAlias(r6);
        r5 = r4.mPaintTextBackground;
        r6 = r4.mTextBackgroundColor;
        r5.setColor(r6);
        r5 = r4.mMargin;
        r5 = (float) r5;
        r6 = r4.getResources();
        r6 = r6.getDisplayMetrics();
        r6 = r6.xdpi;
        r0 = 1126170624; // 0x43200000 float:160.0 double:5.564022167E-315;
        r6 = r6 / r0;
        r5 = r5 * r6;
        r5 = java.lang.Math.round(r5);
        r4.mMargin = r5;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.utils.widget.MockView.init(android.content.Context, android.util.AttributeSet):void");
    }

    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.mDrawDiagonals) {
            width--;
            height--;
            float f = (float) width;
            float f2 = (float) height;
            canvas.drawLine(0.0f, 0.0f, f, f2, this.mPaintDiagonals);
            Canvas canvas2 = canvas;
            float f3 = f;
            canvas2.drawLine(0.0f, f2, f3, 0.0f, this.mPaintDiagonals);
            canvas2.drawLine(0.0f, 0.0f, f3, 0.0f, this.mPaintDiagonals);
            float f4 = f;
            float f5 = f2;
            canvas2.drawLine(f4, 0.0f, f3, f5, this.mPaintDiagonals);
            float f6 = f2;
            canvas2.drawLine(f4, f6, 0.0f, f5, this.mPaintDiagonals);
            canvas2.drawLine(0.0f, f6, 0.0f, 0.0f, this.mPaintDiagonals);
        }
        String str = this.mText;
        if (str != null && this.mDrawLabel) {
            this.mPaintText.getTextBounds(str, 0, str.length(), this.mTextBounds);
            float width2 = ((float) (width - this.mTextBounds.width())) / 2.0f;
            float height2 = (((float) (height - this.mTextBounds.height())) / 2.0f) + ((float) this.mTextBounds.height());
            this.mTextBounds.offset((int) width2, (int) height2);
            Rect rect = this.mTextBounds;
            int i = rect.left;
            int i2 = this.mMargin;
            rect.set(i - i2, rect.top - i2, rect.right + i2, rect.bottom + i2);
            canvas.drawRect(this.mTextBounds, this.mPaintTextBackground);
            canvas.drawText(this.mText, width2, height2, this.mPaintText);
        }
    }
}
