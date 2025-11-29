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

/* compiled from: TextDrawable.java */
/* loaded from: classes2.dex */
public class c extends ShapeDrawable {
    private static final float k = 0.9f;

    /* renamed from: a  reason: collision with root package name */
    private final Paint f8305a;

    /* renamed from: b  reason: collision with root package name */
    private final Paint f8306b;

    /* renamed from: c  reason: collision with root package name */
    private final String f8307c;

    /* renamed from: d  reason: collision with root package name */
    private final int f8308d;
    private final RectShape e;
    private final int f;
    private final int g;
    private final int h;
    private final float i;
    private final int j;

    /* compiled from: TextDrawable.java */
    /* loaded from: classes2.dex */
    public static class b implements d, e, AbstractC0289c {

        /* renamed from: a  reason: collision with root package name */
        private String f8309a;

        /* renamed from: b  reason: collision with root package name */
        private int f8310b;

        /* renamed from: c  reason: collision with root package name */
        private int f8311c;

        /* renamed from: d  reason: collision with root package name */
        private int f8312d;
        private int e;
        private int f;
        private Typeface g;
        private RectShape h;
        public int i;
        private int j;
        private boolean k;
        private boolean l;
        public float m;

        @Override // com.niming.framework.widget.c.d
        public e a() {
            return this;
        }

        @Override // com.niming.framework.widget.c.e
        public d f() {
            return this;
        }

        private b() {
            this.f8309a = "";
            this.f8310b = -7829368;
            this.i = -1;
            this.f8311c = -1;
            this.f8312d = 0;
            this.e = -1;
            this.f = -1;
            this.h = new RectShape();
            this.g = Typeface.create("sans-serif-light", 0);
            this.j = -1;
            this.k = false;
            this.l = false;
        }

        @Override // com.niming.framework.widget.c.d
        public d a(int i) {
            this.f8312d = i;
            return this;
        }

        @Override // com.niming.framework.widget.c.d
        public d b(int i) {
            this.e = i;
            return this;
        }

        @Override // com.niming.framework.widget.c.d
        public d c() {
            this.k = true;
            return this;
        }

        @Override // com.niming.framework.widget.c.d
        public d d(int i) {
            this.j = i;
            return this;
        }

        @Override // com.niming.framework.widget.c.d
        public d e(int i) {
            this.f = i;
            return this;
        }

        @Override // com.niming.framework.widget.c.d
        public d f(int i) {
            this.i = i;
            return this;
        }

        public d g(int i) {
            this.f8311c = i;
            return this;
        }

        @Override // com.niming.framework.widget.c.d
        public d a(Typeface typeface) {
            this.g = typeface;
            return this;
        }

        @Override // com.niming.framework.widget.c.d
        public d b() {
            this.l = true;
            return this;
        }

        @Override // com.niming.framework.widget.c.e
        public AbstractC0289c c(int i) {
            float f = i;
            this.m = f;
            this.h = new RoundRectShape(new float[]{f, f, f, f, f, f, f, f}, null, null);
            return this;
        }

        @Override // com.niming.framework.widget.c.e
        public AbstractC0289c d() {
            this.h = new OvalShape();
            return this;
        }

        @Override // com.niming.framework.widget.c.e
        public AbstractC0289c e() {
            this.h = new RectShape();
            return this;
        }

        @Override // com.niming.framework.widget.c.e
        public c a(String str, int i) {
            e();
            return c(str, i);
        }

        @Override // com.niming.framework.widget.c.e
        public c b(String str, int i) {
            d();
            return c(str, i);
        }

        @Override // com.niming.framework.widget.c.AbstractC0289c
        public c c(String str, int i) {
            this.f8310b = i;
            this.f8309a = str;
            return new c(this);
        }

        @Override // com.niming.framework.widget.c.e
        public c a(String str, int i, int i2) {
            c(i2);
            return c(str, i);
        }
    }

    /* compiled from: TextDrawable.java */
    /* renamed from: com.niming.framework.widget.c$c  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public interface AbstractC0289c {
        c c(String str, int i);
    }

    /* compiled from: TextDrawable.java */
    /* loaded from: classes2.dex */
    public interface d {
        d a(int i);

        d a(Typeface typeface);

        e a();

        d b();

        d b(int i);

        d c();

        d d(int i);

        d e(int i);

        d f(int i);
    }

    /* compiled from: TextDrawable.java */
    /* loaded from: classes2.dex */
    public interface e {
        c a(String str, int i);

        c a(String str, int i, int i2);

        c b(String str, int i);

        AbstractC0289c c(int i);

        AbstractC0289c d();

        AbstractC0289c e();

        d f();
    }

    private int a(int i) {
        return Color.rgb((int) (Color.red(i) * k), (int) (Color.green(i) * k), (int) (Color.blue(i) * k));
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        super.draw(canvas);
        Rect bounds = getBounds();
        if (this.j > 0) {
            a(canvas);
        }
        int save = canvas.save();
        canvas.translate(bounds.left, bounds.top);
        int i = this.g;
        if (i < 0) {
            i = bounds.width();
        }
        int i2 = this.f;
        if (i2 < 0) {
            i2 = bounds.height();
        }
        int i3 = this.h;
        if (i3 < 0) {
            i3 = Math.min(i, i2) / 2;
        }
        this.f8305a.setTextSize(i3);
        canvas.drawText(this.f8307c, i / 2, (i2 / 2) - ((this.f8305a.descent() + this.f8305a.ascent()) / 2.0f), this.f8305a);
        canvas.restoreToCount(save);
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f;
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.g;
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f8305a.setAlpha(i);
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f8305a.setColorFilter(colorFilter);
    }

    private c(b bVar) {
        super(bVar.h);
        this.e = bVar.h;
        this.f = bVar.f;
        this.g = bVar.e;
        this.i = bVar.m;
        this.f8307c = bVar.l ? bVar.f8309a.toUpperCase() : bVar.f8309a;
        this.f8308d = bVar.f8310b;
        this.h = bVar.j;
        this.f8305a = new Paint();
        this.f8305a.setColor(bVar.i);
        this.f8305a.setAntiAlias(true);
        this.f8305a.setFakeBoldText(bVar.k);
        this.f8305a.setStyle(Paint.Style.FILL);
        this.f8305a.setTypeface(bVar.g);
        this.f8305a.setTextAlign(Paint.Align.CENTER);
        this.f8305a.setStrokeWidth(bVar.f8312d);
        this.j = bVar.f8312d;
        this.f8306b = new Paint();
        this.f8306b.setColor(bVar.f8311c);
        this.f8306b.setStyle(Paint.Style.STROKE);
        this.f8306b.setStrokeWidth(this.j);
        this.f8306b.setAntiAlias(true);
        getPaint().setColor(this.f8308d);
    }

    private void a(Canvas canvas) {
        RectF rectF = new RectF(getBounds());
        int i = this.j;
        rectF.inset(i / 2, i / 2);
        RectShape rectShape = this.e;
        if (rectShape instanceof OvalShape) {
            canvas.drawOval(rectF, this.f8306b);
        } else if (rectShape instanceof RoundRectShape) {
            float f = this.i;
            canvas.drawRoundRect(rectF, f, f, this.f8306b);
        } else {
            canvas.drawRect(rectF, this.f8306b);
        }
    }

    public static e a() {
        return new b();
    }
}
