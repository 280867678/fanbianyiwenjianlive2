package com.slzhibo.library.ui.view.widget.drawabletext;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.LinearGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.support.p004v7.widget.AppCompatTextView;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.slzhibo.library.R$styleable;
import java.util.HashMap;
import p067e.slzhibo.library.ui.view.widget.drawabletext.DrawableCompatHelper;

/* renamed from: com.slzhibo.library.ui.view.widget.drawabletext.DrawableTextView */
/* loaded from: classes2.dex */
public class DrawableTextView extends AppCompatTextView {

    /* renamed from: b */
    public boolean f8536b;

    /* renamed from: c */
    public Drawable f8537c;

    /* renamed from: d */
    public HashMap<String, C2889b> f8538d = new HashMap<>();

    /* renamed from: e */
    public Runnable f8539e = new RunnableC2888a();

    /* renamed from: com.slzhibo.library.ui.view.widget.drawabletext.DrawableTextView$a */
    /* loaded from: classes2.dex */
    public class RunnableC2888a implements Runnable {
        public RunnableC2888a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (DrawableTextView.this.f8537c == null) {
                return;
            }
            if ((DrawableTextView.this.f8537c instanceof GradientDrawable) || (DrawableTextView.this.f8537c instanceof StateListDrawable)) {
                DrawableTextView.this.m14049a();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.drawabletext.DrawableTextView$b */
    /* loaded from: classes2.dex */
    public final class C2889b {

        /* renamed from: a */
        public Shader f8541a;

        /* renamed from: b */
        public int f8542b;

        public C2889b(DrawableTextView drawableTextView, Shader shader, int i) {
            this.f8541a = shader;
            this.f8542b = i;
        }

        /* renamed from: a */
        public Shader m14045a(int i) {
            if (i != this.f8542b) {
                return null;
            }
            return this.f8541a;
        }
    }

    public DrawableTextView(Context context) {
        super(context);
        new RectF();
        setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
    }

    private Shader getCachedShader() {
        C2889b bVar = this.f8538d.get(this.f8537c.getClass().getName());
        if (this.f8537c == null || bVar == null) {
            return null;
        }
        return bVar.m14045a(getMeasuredWidth());
    }

    private void setGradientColor(GradientDrawable gradientDrawable) {
        int[] a = DrawableCompatHelper.m2218a(gradientDrawable);
        boolean z = false;
        if (getMeasuredWidth() == 0) {
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            measure(makeMeasureSpec, makeMeasureSpec);
        }
        if (getMeasuredWidth() != 0 && a != null && a.length > 0) {
            int[] iArr = a.length == 1 ? new int[]{a[0], a[0]} : a;
            TextPaint paint = getPaint();
            float measuredWidth = getMeasuredWidth();
            if (iArr.length == 3) {
                z = true;
            }
            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, measuredWidth, 0.0f, iArr, DrawableCompatHelper.m2217a(gradientDrawable, z), Shader.TileMode.CLAMP);
            paint.setShader(linearGradient);
            this.f8538d.put(gradientDrawable.getClass().getName(), new C2889b(this, linearGradient, getMeasuredWidth()));
        }
    }

    private void setTextDrawableInner(Drawable drawable) {
        this.f8537c = drawable;
        Drawable drawable2 = this.f8537c;
        if (drawable2 instanceof StateListDrawable) {
            drawable2.setState(getDrawableState());
            Drawable current = this.f8537c.getCurrent();
            Shader cachedShader = getCachedShader();
            if (cachedShader != null) {
                setTextColor(-16777216);
                getPaint().setShader(cachedShader);
            } else if (current instanceof ColorDrawable) {
                getPaint().setShader(null);
                setTextColor(((ColorDrawable) current).getColor());
            } else if (current instanceof GradientDrawable) {
                setTextColor(-16777216);
                setGradientColor((GradientDrawable) current);
            } else if (current instanceof BitmapDrawable) {
                setTextColor(-16777216);
                TextPaint paint = getPaint();
                Shader a = m14048a((BitmapDrawable) current);
                paint.setShader(a);
                this.f8538d.put(current.getClass().getName(), new C2889b(this, a, getMeasuredWidth()));
            }
        } else if (drawable2 instanceof GradientDrawable) {
            setTextColor(-16777216);
            Shader cachedShader2 = getCachedShader();
            if (cachedShader2 != null) {
                getPaint().setShader(cachedShader2);
            } else {
                setGradientColor((GradientDrawable) this.f8537c);
            }
        } else if (drawable2 instanceof BitmapDrawable) {
            this.f8538d.put(this.f8537c.getClass().getName(), new C2889b(this, m14048a((BitmapDrawable) drawable2), getMeasuredWidth()));
        }
    }

    @Override // android.support.p004v7.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (getMeasuredWidth() != 0 && !this.f8536b && this.f8537c != null) {
            m14049a();
            this.f8536b = true;
        }
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        boolean isPressed = isPressed();
        super.setPressed(z);
        if (isPressed != z) {
            m14049a();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void setSelected(boolean z) {
        boolean isSelected = isSelected();
        super.setSelected(z);
        if (isSelected != z) {
            m14049a();
        }
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        post(this.f8539e);
    }

    public void setTextDrawable(Drawable drawable) {
        this.f8537c = drawable;
        this.f8538d.clear();
        setTextDrawableInner(drawable);
    }

    /* renamed from: a */
    public final void m14049a() {
        setTextDrawableInner(this.f8537c);
    }

    /* renamed from: a */
    public final Shader m14048a(BitmapDrawable bitmapDrawable) {
        setTextColor(-16777216);
        TextPaint paint = getPaint();
        Bitmap bitmap = bitmapDrawable.getBitmap();
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        paint.setShader(bitmapShader);
        return bitmapShader;
    }

    public DrawableTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        new RectF();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.DrawableTextView);
            this.f8537c = obtainStyledAttributes.getDrawable(R$styleable.DrawableTextView_textDrawable);
            obtainStyledAttributes.recycle();
        }
    }
}
