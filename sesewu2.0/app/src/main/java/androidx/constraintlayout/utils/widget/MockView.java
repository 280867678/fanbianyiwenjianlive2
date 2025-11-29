package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import tencent.p020a0.C0820f;

/* loaded from: classes.dex */
public class MockView extends View {

    /* renamed from: a */
    public Paint f658a = new Paint();

    /* renamed from: b */
    public Paint f659b = new Paint();

    /* renamed from: c */
    public Paint f660c = new Paint();

    /* renamed from: d */
    public boolean f661d = true;

    /* renamed from: e */
    public boolean f662e = true;

    /* renamed from: f */
    public String f663f = null;

    /* renamed from: g */
    public Rect f664g = new Rect();

    /* renamed from: h */
    public int f665h = Color.argb((int) NeuQuant.maxnetpos, 0, 0, 0);

    /* renamed from: i */
    public int f666i = Color.argb((int) NeuQuant.maxnetpos, 200, 200, 200);

    /* renamed from: j */
    public int f667j = Color.argb((int) NeuQuant.maxnetpos, 50, 50, 50);

    /* renamed from: k */
    public int f668k = 4;

    public MockView(Context context) {
        super(context);
        m12393a(context, null);
    }

    /* renamed from: a */
    public final void m12393a(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0820f.f5267m);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == 1) {
                    this.f663f = obtainStyledAttributes.getString(index);
                } else if (index == 4) {
                    this.f661d = obtainStyledAttributes.getBoolean(index, this.f661d);
                } else if (index == 0) {
                    this.f665h = obtainStyledAttributes.getColor(index, this.f665h);
                } else if (index == 2) {
                    this.f667j = obtainStyledAttributes.getColor(index, this.f667j);
                } else if (index == 3) {
                    this.f666i = obtainStyledAttributes.getColor(index, this.f666i);
                } else if (index == 5) {
                    this.f662e = obtainStyledAttributes.getBoolean(index, this.f662e);
                }
            }
        }
        if (this.f663f == null) {
            try {
                this.f663f = context.getResources().getResourceEntryName(getId());
            } catch (Exception unused) {
            }
        }
        this.f658a.setColor(this.f665h);
        this.f658a.setAntiAlias(true);
        this.f659b.setColor(this.f666i);
        this.f659b.setAntiAlias(true);
        this.f660c.setColor(this.f667j);
        this.f668k = Math.round((getResources().getDisplayMetrics().xdpi / 160.0f) * this.f668k);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.f661d) {
            width--;
            height--;
            float f = width;
            float f2 = height;
            canvas.drawLine(0.0f, 0.0f, f, f2, this.f658a);
            canvas.drawLine(0.0f, f2, f, 0.0f, this.f658a);
            canvas.drawLine(0.0f, 0.0f, f, 0.0f, this.f658a);
            canvas.drawLine(f, 0.0f, f, f2, this.f658a);
            canvas.drawLine(f, f2, 0.0f, f2, this.f658a);
            canvas.drawLine(0.0f, f2, 0.0f, 0.0f, this.f658a);
        }
        String str = this.f663f;
        if (str != null && this.f662e) {
            this.f659b.getTextBounds(str, 0, str.length(), this.f664g);
            float width2 = (width - this.f664g.width()) / 2.0f;
            float height2 = ((height - this.f664g.height()) / 2.0f) + this.f664g.height();
            this.f664g.offset((int) width2, (int) height2);
            Rect rect = this.f664g;
            int i = rect.left;
            int i2 = this.f668k;
            rect.set(i - i2, rect.top - i2, rect.right + i2, rect.bottom + i2);
            canvas.drawRect(this.f664g, this.f660c);
            canvas.drawText(this.f663f, width2, height2, this.f659b);
        }
    }

    public MockView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m12393a(context, attributeSet);
    }

    public MockView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m12393a(context, attributeSet);
    }
}
