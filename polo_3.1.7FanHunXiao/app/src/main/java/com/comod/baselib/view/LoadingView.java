package com.comod.baselib.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Handler;
import android.os.Message;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.view.View;
import com.comod.baselib.R$styleable;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public class LoadingView extends View {

    /* renamed from: b */
    public int f1546b;

    /* renamed from: c */
    public int f1547c;

    /* renamed from: d */
    public int f1548d;

    /* renamed from: e */
    public int f1549e;

    /* renamed from: f */
    public int f1550f;

    /* renamed from: g */
    public int f1551g;

    /* renamed from: h */
    public Paint f1552h;

    /* renamed from: i */
    public String f1553i;

    /* renamed from: j */
    public Handler f1554j;

    /* renamed from: k */
    public int f1555k;

    /* renamed from: com.comod.baselib.view.LoadingView$a */
    /* loaded from: classes.dex */
    public class HandlerC0893a extends Handler {
        public HandlerC0893a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            LoadingView.this.invalidate();
            sendEmptyMessageDelayed(1, LoadingView.this.f1555k);
        }
    }

    public LoadingView(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = this.f1550f;
        if (i < this.f1546b) {
            this.f1550f = i + 10;
        } else {
            this.f1550f = this.f1551g;
        }
        int i2 = 255 - ((this.f1550f * 255) / this.f1546b);
        if (i2 > 255) {
            i2 = 255;
        }
        if (i2 < 30) {
            i2 = 30;
        }
        String hexString = Integer.toHexString(i2);
        StringBuilder sb = new StringBuilder();
        sb.append("#");
        sb.append(hexString);
        String str = this.f1553i;
        sb.append(str.substring(1, str.length()));
        this.f1552h.setColor(Color.parseColor(sb.toString()));
        int i3 = this.f1546b;
        int i4 = this.f1550f;
        int i5 = this.f1549e;
        canvas.drawLine((i3 / 2) - (i4 / 2), i5 / 2, (i3 / 2) + (i4 / 2), i5 / 2, this.f1552h);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(m20143a(i, true), m20143a(i2, false));
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f1546b = i;
        this.f1547c = i2;
        if (this.f1546b >= this.f1550f) {
            this.f1552h.setStrokeWidth(this.f1547c);
            return;
        }
        throw new IllegalArgumentException("the progressWidth must less than mWidth");
    }

    public void setTimePeriod(int i) {
        if (this.f1555k > 0) {
            this.f1555k = i;
        }
    }

    public LoadingView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: a */
    public final int m20143a(int i, boolean z) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != Integer.MIN_VALUE) {
            return mode != 0 ? mode != 1073741824 ? z ? this.f1548d : this.f1549e : size : z ? this.f1548d : this.f1549e;
        }
        return Math.min(z ? this.f1548d : this.f1549e, size);
    }

    public LoadingView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1555k = 2;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.LoadingView);
        String string = obtainStyledAttributes.getString(R$styleable.LoadingView_progressColor);
        this.f1548d = (int) obtainStyledAttributes.getDimension(R$styleable.LoadingView_minWidth, 600.0f);
        this.f1549e = (int) obtainStyledAttributes.getDimension(R$styleable.LoadingView_minHeight, 5.0f);
        this.f1551g = (int) obtainStyledAttributes.getDimension(R$styleable.LoadingView_minProgressWidth, 100.0f);
        this.f1550f = this.f1551g;
        Pattern compile = Pattern.compile("^#[A-Fa-f0-9]{6}");
        if (string == null) {
            this.f1553i = "#808080";
        } else if (compile.matcher(string).matches()) {
            this.f1553i = string;
        } else {
            throw new IllegalArgumentException("wrong color string type!");
        }
        obtainStyledAttributes.recycle();
        this.f1552h = new Paint();
        this.f1552h.setStyle(Paint.Style.FILL_AND_STROKE);
        this.f1552h.setAntiAlias(true);
        this.f1554j = new HandlerC0893a();
        this.f1554j.sendEmptyMessageDelayed(1, this.f1555k);
    }
}
