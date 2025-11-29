package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.C0416R;

/* loaded from: classes.dex */
public class MockView extends View {

    /* renamed from: b */
    private Paint f3414b = new Paint();

    /* renamed from: c */
    private Paint f3415c = new Paint();

    /* renamed from: d */
    private Paint f3416d = new Paint();

    /* renamed from: e */
    private boolean f3417e = true;

    /* renamed from: f */
    private boolean f3418f = true;

    /* renamed from: a */
    protected String f3413a = null;

    /* renamed from: g */
    private Rect f3419g = new Rect();

    /* renamed from: h */
    private int f3420h = Color.argb(255, 0, 0, 0);

    /* renamed from: i */
    private int f3421i = Color.argb(255, 200, 200, 200);

    /* renamed from: j */
    private int f3422j = Color.argb(255, 50, 50, 50);

    /* renamed from: k */
    private int f3423k = 4;

    public MockView(Context context) {
        super(context);
        m40732a(context, null);
    }

    public MockView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m40732a(context, attributeSet);
    }

    public MockView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m40732a(context, attributeSet);
    }

    /* renamed from: a */
    private void m40732a(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0416R.styleable.MockView);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0416R.styleable.MockView_mock_label) {
                    this.f3413a = obtainStyledAttributes.getString(index);
                } else if (index == C0416R.styleable.MockView_mock_showDiagonals) {
                    this.f3417e = obtainStyledAttributes.getBoolean(index, this.f3417e);
                } else if (index == C0416R.styleable.MockView_mock_diagonalsColor) {
                    this.f3420h = obtainStyledAttributes.getColor(index, this.f3420h);
                } else if (index == C0416R.styleable.MockView_mock_labelBackgroundColor) {
                    this.f3422j = obtainStyledAttributes.getColor(index, this.f3422j);
                } else if (index == C0416R.styleable.MockView_mock_labelColor) {
                    this.f3421i = obtainStyledAttributes.getColor(index, this.f3421i);
                } else if (index == C0416R.styleable.MockView_mock_showLabel) {
                    this.f3418f = obtainStyledAttributes.getBoolean(index, this.f3418f);
                }
            }
            obtainStyledAttributes.recycle();
        }
        if (this.f3413a == null) {
            try {
                this.f3413a = context.getResources().getResourceEntryName(getId());
            } catch (Exception unused) {
            }
        }
        this.f3414b.setColor(this.f3420h);
        this.f3414b.setAntiAlias(true);
        this.f3415c.setColor(this.f3421i);
        this.f3415c.setAntiAlias(true);
        this.f3416d.setColor(this.f3422j);
        this.f3423k = Math.round(this.f3423k * (getResources().getDisplayMetrics().xdpi / 160.0f));
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.f3417e) {
            width--;
            height--;
            float f = width;
            float f2 = height;
            canvas.drawLine(0.0f, 0.0f, f, f2, this.f3414b);
            canvas.drawLine(0.0f, f2, f, 0.0f, this.f3414b);
            canvas.drawLine(0.0f, 0.0f, f, 0.0f, this.f3414b);
            canvas.drawLine(f, 0.0f, f, f2, this.f3414b);
            canvas.drawLine(f, f2, 0.0f, f2, this.f3414b);
            canvas.drawLine(0.0f, f2, 0.0f, 0.0f, this.f3414b);
        }
        String str = this.f3413a;
        if (str != null && this.f3418f) {
            this.f3415c.getTextBounds(str, 0, str.length(), this.f3419g);
            float width2 = (width - this.f3419g.width()) / 2.0f;
            float height2 = ((height - this.f3419g.height()) / 2.0f) + this.f3419g.height();
            this.f3419g.offset((int) width2, (int) height2);
            Rect rect = this.f3419g;
            rect.set(rect.left - this.f3423k, this.f3419g.top - this.f3423k, this.f3419g.right + this.f3423k, this.f3419g.bottom + this.f3423k);
            canvas.drawRect(this.f3419g, this.f3416d);
            canvas.drawText(this.f3413a, width2, height2, this.f3415c);
        }
    }
}
