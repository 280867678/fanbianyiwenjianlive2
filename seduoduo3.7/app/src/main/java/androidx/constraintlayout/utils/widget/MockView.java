package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.C0220R;

/* loaded from: classes.dex */
public class MockView extends View {

    /* renamed from: a */
    public Paint f2612a = new Paint();

    /* renamed from: b */
    public Paint f2613b = new Paint();

    /* renamed from: c */
    public Paint f2614c = new Paint();

    /* renamed from: d */
    public boolean f2615d = true;

    /* renamed from: e */
    public boolean f2616e = true;

    /* renamed from: f */
    public String f2617f = null;

    /* renamed from: g */
    public Rect f2618g = new Rect();

    /* renamed from: h */
    public int f2619h = Color.argb(255, 0, 0, 0);

    /* renamed from: i */
    public int f2620i = Color.argb(255, 200, 200, 200);

    /* renamed from: j */
    public int f2621j = Color.argb(255, 50, 50, 50);

    /* renamed from: k */
    public int f2622k = 4;

    public MockView(Context context) {
        super(context);
        m40558a(context, null);
    }

    /* renamed from: a */
    public final void m40558a(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0220R.styleable.MockView);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0220R.styleable.MockView_mock_label) {
                    this.f2617f = obtainStyledAttributes.getString(index);
                } else if (index == C0220R.styleable.MockView_mock_showDiagonals) {
                    this.f2615d = obtainStyledAttributes.getBoolean(index, this.f2615d);
                } else if (index == C0220R.styleable.MockView_mock_diagonalsColor) {
                    this.f2619h = obtainStyledAttributes.getColor(index, this.f2619h);
                } else if (index == C0220R.styleable.MockView_mock_labelBackgroundColor) {
                    this.f2621j = obtainStyledAttributes.getColor(index, this.f2621j);
                } else if (index == C0220R.styleable.MockView_mock_labelColor) {
                    this.f2620i = obtainStyledAttributes.getColor(index, this.f2620i);
                } else if (index == C0220R.styleable.MockView_mock_showLabel) {
                    this.f2616e = obtainStyledAttributes.getBoolean(index, this.f2616e);
                }
            }
        }
        if (this.f2617f == null) {
            try {
                this.f2617f = context.getResources().getResourceEntryName(getId());
            } catch (Exception unused) {
            }
        }
        this.f2612a.setColor(this.f2619h);
        this.f2612a.setAntiAlias(true);
        this.f2613b.setColor(this.f2620i);
        this.f2613b.setAntiAlias(true);
        this.f2614c.setColor(this.f2621j);
        this.f2622k = Math.round(this.f2622k * (getResources().getDisplayMetrics().xdpi / 160.0f));
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.f2615d) {
            width--;
            height--;
            float f = width;
            float f2 = height;
            canvas.drawLine(0.0f, 0.0f, f, f2, this.f2612a);
            canvas.drawLine(0.0f, f2, f, 0.0f, this.f2612a);
            canvas.drawLine(0.0f, 0.0f, f, 0.0f, this.f2612a);
            canvas.drawLine(f, 0.0f, f, f2, this.f2612a);
            canvas.drawLine(f, f2, 0.0f, f2, this.f2612a);
            canvas.drawLine(0.0f, f2, 0.0f, 0.0f, this.f2612a);
        }
        String str = this.f2617f;
        if (str != null && this.f2616e) {
            this.f2613b.getTextBounds(str, 0, str.length(), this.f2618g);
            float width2 = (width - this.f2618g.width()) / 2.0f;
            float height2 = ((height - this.f2618g.height()) / 2.0f) + this.f2618g.height();
            this.f2618g.offset((int) width2, (int) height2);
            Rect rect = this.f2618g;
            int i = rect.left;
            int i2 = this.f2622k;
            rect.set(i - i2, rect.top - i2, rect.right + i2, rect.bottom + i2);
            canvas.drawRect(this.f2618g, this.f2614c);
            canvas.drawText(this.f2617f, width2, height2, this.f2613b);
        }
    }

    public MockView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m40558a(context, attributeSet);
    }

    public MockView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m40558a(context, attributeSet);
    }
}
