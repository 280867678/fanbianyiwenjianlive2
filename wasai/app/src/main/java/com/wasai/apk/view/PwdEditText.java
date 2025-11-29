package com.wasai.apk.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.support.p036v7.widget.AppCompatEditText;
import android.util.AttributeSet;
import com.wasai.apk.R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class PwdEditText extends AppCompatEditText {

    /* renamed from: a */
    private Paint f23295a;

    /* renamed from: b */
    private Paint f23296b;

    /* renamed from: c */
    private Context f23297c;

    /* renamed from: d */
    private int f23298d;

    /* renamed from: e */
    private int f23299e;

    /* renamed from: f */
    private String f23300f;

    /* renamed from: g */
    private int f23301g;

    /* renamed from: h */
    private List<RectF> f23302h;

    /* renamed from: i */
    private AbstractC6104a f23303i;

    /* renamed from: com.wasai.apk.view.PwdEditText$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6104a {
        /* renamed from: a */
        void mo3629a(String str);
    }

    public PwdEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f23297c = context;
        m3630b();
    }

    public void setOnTextChangeListeven(AbstractC6104a aVar) {
        this.f23303i = aVar;
    }

    /* renamed from: a */
    public void m3632a() {
        setText("");
        setInputType(2);
    }

    /* renamed from: b */
    private void m3630b() {
        setTextColor(16777215);
        setInputType(2);
        this.f23298d = m3631a(4.0f);
        this.f23299e = m3631a(52.0f);
        this.f23295a = new Paint();
        this.f23295a.setAntiAlias(true);
        this.f23295a.setStyle(Paint.Style.FILL);
        this.f23295a.setColor(getResources().getColor(R.color.pink_FFD4DB));
        this.f23296b = new Paint();
        this.f23296b.setAntiAlias(true);
        this.f23296b.setTextSize(18.0f);
        this.f23296b.setStyle(Paint.Style.FILL);
        this.f23296b.setColor(getResources().getColor(R.color.black_333333));
        this.f23302h = new ArrayList();
        this.f23300f = "";
        this.f23301g = 4;
        setBackgroundDrawable(null);
        setLongClickable(false);
        setTextIsSelectable(false);
        setCursorVisible(false);
    }

    @Override // android.widget.TextView
    protected void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        if (this.f23300f != null) {
            if (charSequence.toString().length() <= this.f23301g) {
                this.f23300f = charSequence.toString();
            } else {
                setText(this.f23300f);
                setSelection(getText().toString().length());
                setInputType(2);
            }
            AbstractC6104a aVar = this.f23303i;
            if (aVar != null) {
                aVar.mo3629a(this.f23300f);
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int i3 = this.f23299e;
        setMeasuredDimension((i3 + this.f23298d) * 4, i3 + 20);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        for (int i = 0; i < this.f23301g; i++) {
            int i2 = this.f23299e;
            RectF rectF = new RectF((i * i2) + this.f23298d, 0.0f, (i * i2) + i2, i2);
            canvas.drawRoundRect(rectF, 9.0f, 9.0f, this.f23295a);
            this.f23302h.add(rectF);
        }
        for (int i3 = 0; i3 < this.f23300f.length(); i3++) {
            canvas.drawCircle(this.f23302h.get(i3).centerX(), this.f23302h.get(i3).centerY(), m3631a(7.0f), this.f23296b);
        }
    }

    /* renamed from: a */
    private int m3631a(float f) {
        return (int) ((f * this.f23297c.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
