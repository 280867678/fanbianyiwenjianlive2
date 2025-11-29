package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.C0416f;

/* loaded from: classes.dex */
public class MockView extends View {

    /* renamed from: a */
    private Paint f1850a = new Paint();

    /* renamed from: b */
    private Paint f1851b = new Paint();

    /* renamed from: c */
    private Paint f1852c = new Paint();

    /* renamed from: d */
    private boolean f1853d = true;

    /* renamed from: e */
    private boolean f1854e = true;

    /* renamed from: f */
    protected String f1855f = null;

    /* renamed from: g */
    private Rect f1856g = new Rect();

    /* renamed from: h */
    private int f1857h = Color.argb(255, 0, 0, 0);

    /* renamed from: i */
    private int f1858i = Color.argb(255, 200, 200, 200);

    /* renamed from: j */
    private int f1859j = Color.argb(255, 50, 50, 50);

    /* renamed from: k */
    private int f1860k = 4;

    public MockView(Context context) {
        super(context);
        m25986a(context, null);
    }

    public MockView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m25986a(context, attributeSet);
    }

    public MockView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m25986a(context, attributeSet);
    }

    /* renamed from: a */
    private void m25986a(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0416f.f2534r6);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0416f.f2552t6) {
                    this.f1855f = obtainStyledAttributes.getString(index);
                } else if (index == C0416f.f2579w6) {
                    this.f1853d = obtainStyledAttributes.getBoolean(index, this.f1853d);
                } else if (index == C0416f.f2543s6) {
                    this.f1857h = obtainStyledAttributes.getColor(index, this.f1857h);
                } else if (index == C0416f.f2561u6) {
                    this.f1859j = obtainStyledAttributes.getColor(index, this.f1859j);
                } else if (index == C0416f.f2570v6) {
                    this.f1858i = obtainStyledAttributes.getColor(index, this.f1858i);
                } else if (index == C0416f.f2588x6) {
                    this.f1854e = obtainStyledAttributes.getBoolean(index, this.f1854e);
                }
            }
            obtainStyledAttributes.recycle();
        }
        if (this.f1855f == null) {
            try {
                this.f1855f = context.getResources().getResourceEntryName(getId());
            } catch (Exception unused) {
            }
        }
        this.f1850a.setColor(this.f1857h);
        this.f1850a.setAntiAlias(true);
        this.f1851b.setColor(this.f1858i);
        this.f1851b.setAntiAlias(true);
        this.f1852c.setColor(this.f1859j);
        this.f1860k = Math.round(this.f1860k * (getResources().getDisplayMetrics().xdpi / 160.0f));
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.f1853d) {
            width--;
            height--;
            float f = width;
            float f2 = height;
            canvas.drawLine(0.0f, 0.0f, f, f2, this.f1850a);
            canvas.drawLine(0.0f, f2, f, 0.0f, this.f1850a);
            canvas.drawLine(0.0f, 0.0f, f, 0.0f, this.f1850a);
            canvas.drawLine(f, 0.0f, f, f2, this.f1850a);
            canvas.drawLine(f, f2, 0.0f, f2, this.f1850a);
            canvas.drawLine(0.0f, f2, 0.0f, 0.0f, this.f1850a);
        }
        String str = this.f1855f;
        if (str == null || !this.f1854e) {
            return;
        }
        this.f1851b.getTextBounds(str, 0, str.length(), this.f1856g);
        float width2 = (width - this.f1856g.width()) / 2.0f;
        float height2 = ((height - this.f1856g.height()) / 2.0f) + this.f1856g.height();
        this.f1856g.offset((int) width2, (int) height2);
        Rect rect = this.f1856g;
        int i = rect.left;
        int i2 = this.f1860k;
        rect.set(i - i2, rect.top - i2, rect.right + i2, rect.bottom + i2);
        canvas.drawRect(this.f1856g, this.f1852c);
        canvas.drawText(this.f1855f, width2, height2, this.f1851b);
    }
}
