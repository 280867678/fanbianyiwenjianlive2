package com.wasai.apk.gift;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.support.p036v7.widget.AppCompatTextView;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.Pair;
import com.wasai.apk.C4605a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* loaded from: classes2.dex */
public class MagicTextView extends AppCompatTextView {

    /* renamed from: b */
    private ArrayList<C6008a> f22963b;

    /* renamed from: c */
    private ArrayList<C6008a> f22964c;

    /* renamed from: d */
    private WeakHashMap<String, Pair<Canvas, Bitmap>> f22965d;

    /* renamed from: e */
    private Canvas f22966e;

    /* renamed from: f */
    private Bitmap f22967f;

    /* renamed from: g */
    private Drawable f22968g;

    /* renamed from: h */
    private float f22969h;

    /* renamed from: i */
    private Integer f22970i;

    /* renamed from: j */
    private Paint.Join f22971j;

    /* renamed from: k */
    private float f22972k;

    /* renamed from: l */
    private int[] f22973l;

    /* renamed from: m */
    private boolean f22974m = false;

    public MagicTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m4002a(attributeSet);
    }

    /* renamed from: a */
    public void m4002a(AttributeSet attributeSet) {
        this.f22963b = new ArrayList<>();
        this.f22964c = new ArrayList<>();
        if (this.f22965d == null) {
            this.f22965d = new WeakHashMap<>();
        }
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C4605a.C4606a.MagicTextView);
            String string = obtainStyledAttributes.getString(13);
            if (string != null) {
                setTypeface(Typeface.createFromAsset(getContext().getAssets(), String.format("fonts/%s.ttf", string)));
            }
            if (obtainStyledAttributes.hasValue(0)) {
                Drawable drawable = obtainStyledAttributes.getDrawable(0);
                if (drawable != null) {
                    setForegroundDrawable(drawable);
                } else {
                    setTextColor(obtainStyledAttributes.getColor(0, -16777216));
                }
            }
            if (obtainStyledAttributes.hasValue(1)) {
                m4000b(obtainStyledAttributes.getFloat(4, 0.0f), obtainStyledAttributes.getFloat(2, 0.0f), obtainStyledAttributes.getFloat(3, 0.0f), obtainStyledAttributes.getColor(1, -16777216));
            }
            if (obtainStyledAttributes.hasValue(5)) {
                m4004a(obtainStyledAttributes.getFloat(8, 0.0f), obtainStyledAttributes.getFloat(6, 0.0f), obtainStyledAttributes.getFloat(7, 0.0f), obtainStyledAttributes.getColor(5, -16777216));
            }
            if (obtainStyledAttributes.hasValue(9)) {
                float f = obtainStyledAttributes.getFloat(12, 1.0f);
                int color = obtainStyledAttributes.getColor(9, -16777216);
                float f2 = obtainStyledAttributes.getFloat(11, 10.0f);
                switch (obtainStyledAttributes.getInt(10, 0)) {
                    case 0:
                        this.f22971j = Paint.Join.MITER;
                        break;
                    case 1:
                        this.f22971j = Paint.Join.BEVEL;
                        break;
                    case 2:
                        this.f22971j = Paint.Join.ROUND;
                        break;
                }
                m4003a(f, color, this.f22971j, f2);
            }
        }
    }

    /* renamed from: a */
    public void m4003a(float f, int i, Paint.Join join, float f2) {
        this.f22969h = f;
        this.f22970i = Integer.valueOf(i);
        this.f22971j = join;
        this.f22972k = f2;
    }

    /* renamed from: a */
    public void m4004a(float f, float f2, float f3, int i) {
        if (f == 0.0f) {
            f = 1.0E-4f;
        }
        this.f22963b.add(new C6008a(f, f2, f3, i));
    }

    /* renamed from: b */
    public void m4000b(float f, float f2, float f3, int i) {
        if (f == 0.0f) {
            f = 1.0E-4f;
        }
        this.f22964c.add(new C6008a(f, f2, f3, i));
    }

    public void setForegroundDrawable(Drawable drawable) {
        this.f22968g = drawable;
    }

    @Override // android.view.View
    public Drawable getForeground() {
        Drawable drawable = this.f22968g;
        return drawable == null ? drawable : new ColorDrawable(getCurrentTextColor());
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        m4005a();
        Drawable background = getBackground();
        Drawable[] compoundDrawables = getCompoundDrawables();
        int currentTextColor = getCurrentTextColor();
        setCompoundDrawables(null, null, null, null);
        Iterator<C6008a> it2 = this.f22963b.iterator();
        while (it2.hasNext()) {
            C6008a next = it2.next();
            setShadowLayer(next.f22975a, next.f22976b, next.f22977c, next.f22978d);
            super.onDraw(canvas);
        }
        setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        setTextColor(currentTextColor);
        Drawable drawable = this.f22968g;
        if (drawable != null && (drawable instanceof BitmapDrawable)) {
            m3999c();
            super.onDraw(this.f22966e);
            ((BitmapDrawable) this.f22968g).getPaint().setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP));
            this.f22968g.setBounds(canvas.getClipBounds());
            this.f22968g.draw(this.f22966e);
            canvas.drawBitmap(this.f22967f, 0.0f, 0.0f, (Paint) null);
            this.f22966e.drawColor(0, PorterDuff.Mode.CLEAR);
        }
        if (this.f22970i != null) {
            TextPaint paint = getPaint();
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeJoin(this.f22971j);
            paint.setStrokeMiter(this.f22972k);
            setTextColor(this.f22970i.intValue());
            paint.setStrokeWidth(this.f22969h);
            super.onDraw(canvas);
            paint.setStyle(Paint.Style.FILL);
            setTextColor(currentTextColor);
        }
        if (this.f22964c.size() > 0) {
            m3999c();
            TextPaint paint2 = getPaint();
            Iterator<C6008a> it3 = this.f22964c.iterator();
            while (it3.hasNext()) {
                C6008a next2 = it3.next();
                setTextColor(next2.f22978d);
                super.onDraw(this.f22966e);
                setTextColor(-16777216);
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                paint2.setMaskFilter(new BlurMaskFilter(next2.f22975a, BlurMaskFilter.Blur.NORMAL));
                this.f22966e.save();
                this.f22966e.translate(next2.f22976b, next2.f22977c);
                super.onDraw(this.f22966e);
                this.f22966e.restore();
                canvas.drawBitmap(this.f22967f, 0.0f, 0.0f, (Paint) null);
                this.f22966e.drawColor(0, PorterDuff.Mode.CLEAR);
                paint2.setXfermode(null);
                paint2.setMaskFilter(null);
                setTextColor(currentTextColor);
                setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            }
        }
        if (compoundDrawables != null) {
            setCompoundDrawablesWithIntrinsicBounds(compoundDrawables[0], compoundDrawables[1], compoundDrawables[2], compoundDrawables[3]);
        }
        setBackgroundDrawable(background);
        setTextColor(currentTextColor);
        m4001b();
    }

    /* renamed from: c */
    private void m3999c() {
        String format = String.format("%dx%d", Integer.valueOf(getWidth()), Integer.valueOf(getHeight()));
        Pair<Canvas, Bitmap> pair = this.f22965d.get(format);
        if (pair != null) {
            this.f22966e = (Canvas) pair.first;
            this.f22967f = (Bitmap) pair.second;
            return;
        }
        this.f22966e = new Canvas();
        this.f22967f = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
        this.f22966e.setBitmap(this.f22967f);
        this.f22965d.put(format, new Pair<>(this.f22966e, this.f22967f));
    }

    /* renamed from: a */
    public void m4005a() {
        this.f22973l = new int[]{getCompoundPaddingLeft(), getCompoundPaddingRight(), getCompoundPaddingTop(), getCompoundPaddingBottom()};
        this.f22974m = true;
    }

    /* renamed from: b */
    public void m4001b() {
        this.f22974m = false;
    }

    @Override // android.view.View
    public void requestLayout() {
        if (!this.f22974m) {
            super.requestLayout();
        }
    }

    @Override // android.view.View
    public void postInvalidate() {
        if (!this.f22974m) {
            super.postInvalidate();
        }
    }

    @Override // android.view.View
    public void postInvalidate(int i, int i2, int i3, int i4) {
        if (!this.f22974m) {
            super.postInvalidate(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void invalidate() {
        if (!this.f22974m) {
            super.invalidate();
        }
    }

    @Override // android.view.View
    public void invalidate(Rect rect) {
        if (!this.f22974m) {
            super.invalidate(rect);
        }
    }

    @Override // android.view.View
    public void invalidate(int i, int i2, int i3, int i4) {
        if (!this.f22974m) {
            super.invalidate(i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView
    public int getCompoundPaddingLeft() {
        return !this.f22974m ? super.getCompoundPaddingLeft() : this.f22973l[0];
    }

    @Override // android.widget.TextView
    public int getCompoundPaddingRight() {
        return !this.f22974m ? super.getCompoundPaddingRight() : this.f22973l[1];
    }

    @Override // android.widget.TextView
    public int getCompoundPaddingTop() {
        return !this.f22974m ? super.getCompoundPaddingTop() : this.f22973l[2];
    }

    @Override // android.widget.TextView
    public int getCompoundPaddingBottom() {
        return !this.f22974m ? super.getCompoundPaddingBottom() : this.f22973l[3];
    }

    /* renamed from: com.wasai.apk.gift.MagicTextView$a */
    /* loaded from: classes2.dex */
    public static class C6008a {

        /* renamed from: a */
        float f22975a;

        /* renamed from: b */
        float f22976b;

        /* renamed from: c */
        float f22977c;

        /* renamed from: d */
        int f22978d;

        public C6008a(float f, float f2, float f3, int i) {
            this.f22975a = f;
            this.f22976b = f2;
            this.f22977c = f3;
            this.f22978d = i;
        }
    }
}
