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
    private static final float f26671c = 0.9f;

    /* renamed from: a */
    private final Paint f26672a;

    /* renamed from: b */
    private final Paint f26673b;

    /* renamed from: d */
    private final String f26674d;

    /* renamed from: e */
    private final int f26675e;

    /* renamed from: f */
    private final RectShape f26676f;

    /* renamed from: g */
    private final int f26677g;

    /* renamed from: h */
    private final int f26678h;

    /* renamed from: i */
    private final int f26679i;

    /* renamed from: j */
    private final float f26680j;

    /* renamed from: k */
    private final int f26681k;

    /* compiled from: TextDrawable.java */
    /* renamed from: com.niming.framework.widget.c$b */
    /* loaded from: classes2.dex */
    public interface AbstractC4768b {
        /* renamed from: c */
        TextDrawable mo9320c(String str, int i);
    }

    /* compiled from: TextDrawable.java */
    /* renamed from: com.niming.framework.widget.c$c */
    /* loaded from: classes2.dex */
    public interface AbstractC4769c {
        /* renamed from: a */
        AbstractC4769c mo9319a();

        /* renamed from: a */
        AbstractC4769c mo9318a(int i);

        /* renamed from: a */
        AbstractC4769c mo9317a(Typeface typeface);

        /* renamed from: b */
        AbstractC4769c mo9316b();

        /* renamed from: b */
        AbstractC4769c mo9315b(int i);

        /* renamed from: c */
        AbstractC4769c mo9314c(int i);

        /* renamed from: d */
        AbstractC4770d mo9313d();

        /* renamed from: e */
        AbstractC4769c mo9312e(int i);

        /* renamed from: f */
        AbstractC4769c mo9311f(int i);
    }

    /* compiled from: TextDrawable.java */
    /* renamed from: com.niming.framework.widget.c$d */
    /* loaded from: classes2.dex */
    public interface AbstractC4770d {
        /* renamed from: a */
        TextDrawable mo9310a(String str, int i);

        /* renamed from: a */
        TextDrawable mo9309a(String str, int i, int i2);

        /* renamed from: b */
        TextDrawable mo9308b(String str, int i);

        /* renamed from: c */
        AbstractC4769c mo9307c();

        /* renamed from: e */
        AbstractC4768b mo9306e();

        /* renamed from: f */
        AbstractC4768b mo9305f();

        /* renamed from: g */
        AbstractC4768b mo9304g(int i);
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    private TextDrawable(C4767a aVar) {
        super(aVar.f26691j);
        this.f26676f = aVar.f26691j;
        this.f26677g = aVar.f26689h;
        this.f26678h = aVar.f26688g;
        this.f26680j = aVar.f26683b;
        this.f26674d = aVar.f26694m ? aVar.f26684c.toUpperCase() : aVar.f26684c;
        this.f26675e = aVar.f26685d;
        this.f26679i = aVar.f26692k;
        this.f26672a = new Paint();
        this.f26672a.setColor(aVar.f26682a);
        this.f26672a.setAntiAlias(true);
        this.f26672a.setFakeBoldText(aVar.f26693l);
        this.f26672a.setStyle(Paint.Style.FILL);
        this.f26672a.setTypeface(aVar.f26690i);
        this.f26672a.setTextAlign(Paint.Align.CENTER);
        this.f26672a.setStrokeWidth(aVar.f26687f);
        this.f26681k = aVar.f26687f;
        this.f26673b = new Paint();
        this.f26673b.setColor(aVar.f26686e);
        this.f26673b.setStyle(Paint.Style.STROKE);
        this.f26673b.setStrokeWidth(this.f26681k);
        this.f26673b.setAntiAlias(true);
        getPaint().setColor(this.f26675e);
    }

    /* renamed from: a */
    private int m9334a(int i) {
        return Color.rgb((int) (Color.red(i) * f26671c), (int) (Color.green(i) * f26671c), (int) (Color.blue(i) * f26671c));
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        super.draw(canvas);
        Rect bounds = getBounds();
        if (this.f26681k > 0) {
            m9333a(canvas);
        }
        int save = canvas.save();
        canvas.translate(bounds.left, bounds.top);
        int i = this.f26678h;
        if (i < 0) {
            i = bounds.width();
        }
        int i2 = this.f26677g;
        if (i2 < 0) {
            i2 = bounds.height();
        }
        int i3 = this.f26679i;
        if (i3 < 0) {
            i3 = Math.min(i, i2) / 2;
        }
        this.f26672a.setTextSize(i3);
        canvas.drawText(this.f26674d, i / 2, (i2 / 2) - ((this.f26672a.descent() + this.f26672a.ascent()) / 2.0f), this.f26672a);
        canvas.restoreToCount(save);
    }

    /* renamed from: a */
    private void m9333a(Canvas canvas) {
        RectF rectF = new RectF(getBounds());
        int i = this.f26681k;
        rectF.inset(i / 2, i / 2);
        RectShape rectShape = this.f26676f;
        if (rectShape instanceof OvalShape) {
            canvas.drawOval(rectF, this.f26673b);
        } else if (rectShape instanceof RoundRectShape) {
            float f = this.f26680j;
            canvas.drawRoundRect(rectF, f, f, this.f26673b);
        } else {
            canvas.drawRect(rectF, this.f26673b);
        }
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f26672a.setAlpha(i);
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f26672a.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f26678h;
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f26677g;
    }

    /* renamed from: a */
    public static AbstractC4770d m9335a() {
        return new C4767a();
    }

    /* compiled from: TextDrawable.java */
    /* renamed from: com.niming.framework.widget.c$a */
    /* loaded from: classes2.dex */
    public static class C4767a implements AbstractC4768b, AbstractC4769c, AbstractC4770d {

        /* renamed from: a */
        public int f26682a;

        /* renamed from: b */
        public float f26683b;

        /* renamed from: c */
        private String f26684c;

        /* renamed from: d */
        private int f26685d;

        /* renamed from: e */
        private int f26686e;

        /* renamed from: f */
        private int f26687f;

        /* renamed from: g */
        private int f26688g;

        /* renamed from: h */
        private int f26689h;

        /* renamed from: i */
        private Typeface f26690i;

        /* renamed from: j */
        private RectShape f26691j;

        /* renamed from: k */
        private int f26692k;

        /* renamed from: l */
        private boolean f26693l;

        /* renamed from: m */
        private boolean f26694m;

        @Override // com.niming.framework.widget.TextDrawable.AbstractC4770d
        /* renamed from: c */
        public AbstractC4769c mo9307c() {
            return this;
        }

        @Override // com.niming.framework.widget.TextDrawable.AbstractC4769c
        /* renamed from: d */
        public AbstractC4770d mo9313d() {
            return this;
        }

        private C4767a() {
            this.f26684c = "";
            this.f26685d = -7829368;
            this.f26682a = -1;
            this.f26686e = -1;
            this.f26687f = 0;
            this.f26688g = -1;
            this.f26689h = -1;
            this.f26691j = new RectShape();
            this.f26690i = Typeface.create("sans-serif-light", 0);
            this.f26692k = -1;
            this.f26693l = false;
            this.f26694m = false;
        }

        @Override // com.niming.framework.widget.TextDrawable.AbstractC4769c
        /* renamed from: a */
        public AbstractC4769c mo9318a(int i) {
            this.f26688g = i;
            return this;
        }

        @Override // com.niming.framework.widget.TextDrawable.AbstractC4769c
        /* renamed from: b */
        public AbstractC4769c mo9315b(int i) {
            this.f26689h = i;
            return this;
        }

        @Override // com.niming.framework.widget.TextDrawable.AbstractC4769c
        /* renamed from: c */
        public AbstractC4769c mo9314c(int i) {
            this.f26682a = i;
            return this;
        }

        /* renamed from: d */
        public AbstractC4769c m9329d(int i) {
            this.f26686e = i;
            return this;
        }

        @Override // com.niming.framework.widget.TextDrawable.AbstractC4769c
        /* renamed from: e */
        public AbstractC4769c mo9312e(int i) {
            this.f26687f = i;
            return this;
        }

        @Override // com.niming.framework.widget.TextDrawable.AbstractC4769c
        /* renamed from: a */
        public AbstractC4769c mo9317a(Typeface typeface) {
            this.f26690i = typeface;
            return this;
        }

        @Override // com.niming.framework.widget.TextDrawable.AbstractC4769c
        /* renamed from: f */
        public AbstractC4769c mo9311f(int i) {
            this.f26692k = i;
            return this;
        }

        @Override // com.niming.framework.widget.TextDrawable.AbstractC4769c
        /* renamed from: a */
        public AbstractC4769c mo9319a() {
            this.f26693l = true;
            return this;
        }

        @Override // com.niming.framework.widget.TextDrawable.AbstractC4769c
        /* renamed from: b */
        public AbstractC4769c mo9316b() {
            this.f26694m = true;
            return this;
        }

        @Override // com.niming.framework.widget.TextDrawable.AbstractC4770d
        /* renamed from: e */
        public AbstractC4768b mo9306e() {
            this.f26691j = new RectShape();
            return this;
        }

        @Override // com.niming.framework.widget.TextDrawable.AbstractC4770d
        /* renamed from: f */
        public AbstractC4768b mo9305f() {
            this.f26691j = new OvalShape();
            return this;
        }

        @Override // com.niming.framework.widget.TextDrawable.AbstractC4770d
        /* renamed from: g */
        public AbstractC4768b mo9304g(int i) {
            float f = i;
            this.f26683b = f;
            this.f26691j = new RoundRectShape(new float[]{f, f, f, f, f, f, f, f}, null, null);
            return this;
        }

        @Override // com.niming.framework.widget.TextDrawable.AbstractC4770d
        /* renamed from: a */
        public TextDrawable mo9310a(String str, int i) {
            mo9306e();
            return mo9320c(str, i);
        }

        @Override // com.niming.framework.widget.TextDrawable.AbstractC4770d
        /* renamed from: a */
        public TextDrawable mo9309a(String str, int i, int i2) {
            mo9304g(i2);
            return mo9320c(str, i);
        }

        @Override // com.niming.framework.widget.TextDrawable.AbstractC4770d
        /* renamed from: b */
        public TextDrawable mo9308b(String str, int i) {
            mo9305f();
            return mo9320c(str, i);
        }

        @Override // com.niming.framework.widget.TextDrawable.AbstractC4768b
        /* renamed from: c */
        public TextDrawable mo9320c(String str, int i) {
            this.f26685d = i;
            this.f26684c = str;
            return new TextDrawable(this);
        }
    }
}
