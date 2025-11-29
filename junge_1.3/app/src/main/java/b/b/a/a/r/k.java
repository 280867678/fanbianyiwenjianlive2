package b.b.a.a.r;

import a.h.j.j;
import a.h.j.m;
import a.h.j.v;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import b.b.a.a.b;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class k extends FrameLayout {

    /* renamed from: b  reason: collision with root package name */
    public Drawable f2266b;

    /* renamed from: c  reason: collision with root package name */
    public Rect f2267c;

    /* renamed from: d  reason: collision with root package name */
    public Rect f2268d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f2269e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f2270f;

    /* loaded from: classes.dex */
    public class a implements j {
        public a() {
        }

        @Override // a.h.j.j
        public v a(View view, v vVar) {
            k kVar = k.this;
            if (kVar.f2267c == null) {
                kVar.f2267c = new Rect();
            }
            k.this.f2267c.set(vVar.b(), vVar.d(), vVar.c(), vVar.a());
            k.this.a(vVar);
            k kVar2 = k.this;
            int i = Build.VERSION.SDK_INT;
            boolean z = false;
            if (!(i >= 20 ? ((WindowInsets) vVar.f930a).hasSystemWindowInsets() : false) || k.this.f2266b == null) {
                z = true;
            }
            kVar2.setWillNotDraw(z);
            k kVar3 = k.this;
            WeakHashMap<View, String> weakHashMap = m.f910a;
            kVar3.postInvalidateOnAnimation();
            if (i >= 20) {
                return new v(((WindowInsets) vVar.f930a).consumeSystemWindowInsets());
            }
            return null;
        }
    }

    public k(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public k(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f2268d = new Rect();
        this.f2269e = true;
        this.f2270f = true;
        int[] iArr = b.u;
        o.a(context, attributeSet, i, 2131821171);
        o.b(context, attributeSet, iArr, i, 2131821171, new int[0]);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, 2131821171);
        this.f2266b = obtainStyledAttributes.getDrawable(0);
        obtainStyledAttributes.recycle();
        setWillNotDraw(true);
        m.A(this, new a());
    }

    public void a(v vVar) {
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.f2267c != null && this.f2266b != null) {
            int save = canvas.save();
            canvas.translate(getScrollX(), getScrollY());
            if (this.f2269e) {
                this.f2268d.set(0, 0, width, this.f2267c.top);
                this.f2266b.setBounds(this.f2268d);
                this.f2266b.draw(canvas);
            }
            if (this.f2270f) {
                this.f2268d.set(0, height - this.f2267c.bottom, width, height);
                this.f2266b.setBounds(this.f2268d);
                this.f2266b.draw(canvas);
            }
            Rect rect = this.f2268d;
            Rect rect2 = this.f2267c;
            rect.set(0, rect2.top, rect2.left, height - rect2.bottom);
            this.f2266b.setBounds(this.f2268d);
            this.f2266b.draw(canvas);
            Rect rect3 = this.f2268d;
            Rect rect4 = this.f2267c;
            rect3.set(width - rect4.right, rect4.top, width, height - rect4.bottom);
            this.f2266b.setBounds(this.f2268d);
            this.f2266b.draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = this.f2266b;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Drawable drawable = this.f2266b;
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public void setDrawBottomInsetForeground(boolean z) {
        this.f2270f = z;
    }

    public void setDrawTopInsetForeground(boolean z) {
        this.f2269e = z;
    }

    public void setScrimInsetForeground(Drawable drawable) {
        this.f2266b = drawable;
    }
}
