package com.niming.framework.widget;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.graphics.drawable.shapes.RectShape;
import android.graphics.drawable.shapes.RoundRectShape;

/* renamed from: com.niming.framework.widget.c */
/* loaded from: classes2.dex */
public class TextDrawable extends ShapeDrawable {

    /* renamed from: c */
    private static final float f28881c = 0.9f;

    /* renamed from: a */
    private final Paint f28882a;

    /* renamed from: b */
    private final Paint f28883b;

    /* renamed from: d */
    private final String f28884d;

    /* renamed from: e */
    private final int f28885e;

    /* renamed from: f */
    private final RectShape f28886f;

    /* renamed from: g */
    private final int f28887g;

    /* renamed from: h */
    private final int f28888h;

    /* renamed from: i */
    private final int f28889i;

    /* renamed from: j */
    private final float f28890j;

    /* renamed from: k */
    private final int f28891k;

    /* compiled from: TextDrawable.java */
    /* renamed from: com.niming.framework.widget.c$b */
    /* loaded from: classes2.dex */
    public interface AbstractC5166b {
        /* renamed from: c */
        TextDrawable mo11700c(String str, int i);
    }

    /* compiled from: TextDrawable.java */
    /* renamed from: com.niming.framework.widget.c$c */
    /* loaded from: classes2.dex */
    public interface AbstractC5167c {
        /* renamed from: a */
        AbstractC5167c mo11699a();

        /* renamed from: a */
        AbstractC5167c mo11698a(int i);

        /* renamed from: a */
        AbstractC5167c mo11697a(Typeface typeface);

        /* renamed from: b */
        AbstractC5167c mo11696b();

        /* renamed from: b */
        AbstractC5167c mo11695b(int i);

        /* renamed from: c */
        AbstractC5167c mo11694c(int i);

        /* renamed from: d */
        AbstractC5168d mo11693d();

        /* renamed from: e */
        AbstractC5167c mo11692e(int i);

        /* renamed from: f */
        AbstractC5167c mo11691f(int i);
    }

    /* compiled from: TextDrawable.java */
    /* renamed from: com.niming.framework.widget.c$d */
    /* loaded from: classes2.dex */
    public interface AbstractC5168d {
        /* renamed from: a */
        TextDrawable mo11690a(String str, int i);

        /* renamed from: a */
        TextDrawable mo11689a(String str, int i, int i2);

        /* renamed from: b */
        TextDrawable mo11688b(String str, int i);

        /* renamed from: c */
        AbstractC5167c mo11687c();

        /* renamed from: e */
        AbstractC5166b mo11686e();

        /* renamed from: f */
        AbstractC5166b mo11685f();

        /* renamed from: g */
        AbstractC5166b mo11684g(int i);
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    private TextDrawable(C5165a aVar) {
        super(aVar.f28901j);
        this.f28886f = aVar.f28901j;
        this.f28887g = aVar.f28899h;
        this.f28888h = aVar.f28898g;
        this.f28890j = aVar.f28893b;
        this.f28884d = aVar.f28904m ? aVar.f28894c.toUpperCase() : aVar.f28894c;
        this.f28885e = aVar.f28895d;
        this.f28889i = aVar.f28902k;
        this.f28882a = new Paint();
        this.f28882a.setColor(aVar.f28892a);
        this.f28882a.setAntiAlias(true);
        this.f28882a.setFakeBoldText(aVar.f28903l);
        this.f28882a.setStyle(Paint.Style.FILL);
        this.f28882a.setTypeface(aVar.f28900i);
        this.f28882a.setTextAlign(Paint.Align.CENTER);
        this.f28882a.setStrokeWidth(aVar.f28897f);
        this.f28891k = aVar.f28897f;
        this.f28883b = new Paint();
        this.f28883b.setColor(aVar.f28896e);
        this.f28883b.setStyle(Paint.Style.STROKE);
        this.f28883b.setStrokeWidth(this.f28891k);
        this.f28883b.setAntiAlias(true);
        getPaint().setColor(this.f28885e);
    }

    /* renamed from: a */
    private int m11714a(int i) {
        return Color.rgb((int) (Color.red(i) * f28881c), (int) (Color.green(i) * f28881c), (int) (Color.blue(i) * f28881c));
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        super.draw(canvas);
        Rect bounds = getBounds();
        if (this.f28891k > 0) {
            m11713a(canvas);
        }
        int save = canvas.save();
        canvas.translate(bounds.left, bounds.top);
        int i = this.f28888h;
        if (i < 0) {
            i = bounds.width();
        }
        int i2 = this.f28887g;
        if (i2 < 0) {
            i2 = bounds.height();
        }
        int i3 = this.f28889i;
        if (i3 < 0) {
            i3 = Math.min(i, i2) / 2;
        }
        this.f28882a.setTextSize(i3);
        canvas.drawText(this.f28884d, i / 2, (i2 / 2) - ((this.f28882a.descent() + this.f28882a.ascent()) / 2.0f), this.f28882a);
        canvas.restoreToCount(save);
    }

    /* renamed from: a */
    private void m11713a(Canvas canvas) {
        RectF rectF = new RectF(getBounds());
        int i = this.f28891k;
        rectF.inset(i / 2, i / 2);
        RectShape rectShape = this.f28886f;
        if (rectShape instanceof OvalShape) {
            canvas.drawOval(rectF, this.f28883b);
        } else if (rectShape instanceof RoundRectShape) {
            float f = this.f28890j;
            canvas.drawRoundRect(rectF, f, f, this.f28883b);
        } else {
            canvas.drawRect(rectF, this.f28883b);
        }
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f28882a.setAlpha(i);
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f28882a.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f28888h;
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f28887g;
    }

    /* renamed from: a */
    public static AbstractC5168d m11715a() {
        return new C5165a();
    }

    /* compiled from: TextDrawable.java */
    /* renamed from: com.niming.framework.widget.c$a */
    /* loaded from: classes2.dex */
    public static class C5165a implements AbstractC5166b, AbstractC5167c, AbstractC5168d {

        /* renamed from: a */
        public int f28892a;

        /* renamed from: b */
        public float f28893b;

        /* renamed from: c */
        private String f28894c;

        /* renamed from: d */
        private int f28895d;

        /* renamed from: e */
        private int f28896e;

        /* renamed from: f */
        private int f28897f;

        /* renamed from: g */
        private int f28898g;

        /* renamed from: h */
        private int f28899h;

        /* renamed from: i */
        private Typeface f28900i;

        /* renamed from: j */
        private RectShape f28901j;

        /* renamed from: k */
        private int f28902k;

        /* renamed from: l */
        private boolean f28903l;

        /* renamed from: m */
        private boolean f28904m;

        @Override // com.niming.framework.widget.TextDrawable.AbstractC5168d
        /* renamed from: c */
        public AbstractC5167c mo11687c() {
            return this;
        }

        @Override // com.niming.framework.widget.TextDrawable.AbstractC5167c
        /* renamed from: d */
        public AbstractC5168d mo11693d() {
            return this;
        }

        private C5165a() {
            this.f28894c = "";
            this.f28895d = -7829368;
            this.f28892a = -1;
            this.f28896e = -1;
            this.f28897f = 0;
            this.f28898g = -1;
            this.f28899h = -1;
            this.f28901j = new RectShape();
            this.f28900i = Typeface.create("sans-serif-light", 0);
            this.f28902k = -1;
            this.f28903l = false;
            this.f28904m = false;
        }

        @Override // com.niming.framework.widget.TextDrawable.AbstractC5167c
        /* renamed from: a */
        public AbstractC5167c mo11698a(int i) {
            this.f28898g = i;
            return this;
        }

        @Override // com.niming.framework.widget.TextDrawable.AbstractC5167c
        /* renamed from: b */
        public AbstractC5167c mo11695b(int i) {
            this.f28899h = i;
            return this;
        }

        @Override // com.niming.framework.widget.TextDrawable.AbstractC5167c
        /* renamed from: c */
        public AbstractC5167c mo11694c(int i) {
            this.f28892a = i;
            return this;
        }

        /* renamed from: d */
        public AbstractC5167c m11709d(int i) {
            this.f28896e = i;
            return this;
        }

        @Override // com.niming.framework.widget.TextDrawable.AbstractC5167c
        /* renamed from: e */
        public AbstractC5167c mo11692e(int i) {
            this.f28897f = i;
            return this;
        }

        @Override // com.niming.framework.widget.TextDrawable.AbstractC5167c
        /* renamed from: a */
        public AbstractC5167c mo11697a(Typeface typeface) {
            this.f28900i = typeface;
            return this;
        }

        @Override // com.niming.framework.widget.TextDrawable.AbstractC5167c
        /* renamed from: f */
        public AbstractC5167c mo11691f(int i) {
            this.f28902k = i;
            return this;
        }

        @Override // com.niming.framework.widget.TextDrawable.AbstractC5167c
        /* renamed from: a */
        public AbstractC5167c mo11699a() {
            this.f28903l = true;
            return this;
        }

        @Override // com.niming.framework.widget.TextDrawable.AbstractC5167c
        /* renamed from: b */
        public AbstractC5167c mo11696b() {
            this.f28904m = true;
            return this;
        }

        @Override // com.niming.framework.widget.TextDrawable.AbstractC5168d
        /* renamed from: e */
        public AbstractC5166b mo11686e() {
            this.f28901j = new RectShape();
            return this;
        }

        @Override // com.niming.framework.widget.TextDrawable.AbstractC5168d
        /* renamed from: f */
        public AbstractC5166b mo11685f() {
            this.f28901j = new OvalShape();
            return this;
        }

        @Override // com.niming.framework.widget.TextDrawable.AbstractC5168d
        /* renamed from: g */
        public AbstractC5166b mo11684g(int i) {
            float f = i;
            this.f28893b = f;
            this.f28901j = new RoundRectShape(new float[]{f, f, f, f, f, f, f, f}, null, null);
            return this;
        }

        @Override // com.niming.framework.widget.TextDrawable.AbstractC5168d
        /* renamed from: a */
        public TextDrawable mo11690a(String str, int i) {
            mo11686e();
            return mo11700c(str, i);
        }

        @Override // com.niming.framework.widget.TextDrawable.AbstractC5168d
        /* renamed from: a */
        public TextDrawable mo11689a(String str, int i, int i2) {
            mo11684g(i2);
            return mo11700c(str, i);
        }

        @Override // com.niming.framework.widget.TextDrawable.AbstractC5168d
        /* renamed from: b */
        public TextDrawable mo11688b(String str, int i) {
            mo11685f();
            return mo11700c(str, i);
        }

        @Override // com.niming.framework.widget.TextDrawable.AbstractC5166b
        /* renamed from: c */
        public TextDrawable mo11700c(String str, int i) {
            this.f28895d = i;
            this.f28894c = str;
            return new TextDrawable(this);
        }
    }
}
