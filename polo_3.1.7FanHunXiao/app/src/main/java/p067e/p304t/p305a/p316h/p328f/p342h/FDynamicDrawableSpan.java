package p067e.p304t.p305a.p316h.p328f.p342h;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.style.DynamicDrawableSpan;
import android.view.View;
import com.slzhibo.library.p018ui.view.span.ImageSpanHelper;
import java.lang.ref.WeakReference;

/* renamed from: e.t.a.h.f.h.a */
/* loaded from: classes2.dex */
public abstract class FDynamicDrawableSpan extends DynamicDrawableSpan implements ImageSpanHelper {

    /* renamed from: b */
    public final WeakReference<View> f18985b;

    /* renamed from: c */
    public SimpleImageSpanHelper f18986c;

    public FDynamicDrawableSpan(View view) {
        this.f18985b = new WeakReference<>(view);
    }

    /* renamed from: a */
    public Context m2956a() {
        View d = m2953d();
        if (d == null) {
            return null;
        }
        return d.getContext();
    }

    /* renamed from: b */
    public abstract int mo2949b();

    /* renamed from: c */
    public final SimpleImageSpanHelper m2954c() {
        if (this.f18986c == null) {
            this.f18986c = new SimpleImageSpanHelper(this);
        }
        return this.f18986c;
    }

    /* renamed from: d */
    public View m2953d() {
        return this.f18985b.get();
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        m2954c().m2943a(canvas, charSequence, i, i2, f, i3, i4, i5, paint);
    }

    /* renamed from: e */
    public abstract Drawable mo2948e();

    /* renamed from: f */
    public void m2952f() {
        this.f18986c.m2940b();
    }

    @Override // android.text.style.DynamicDrawableSpan
    public Drawable getDrawable() {
        Drawable e = mo2948e();
        int b = mo2949b();
        if (e == null) {
            try {
                e = new BitmapDrawable(m2956a().getResources(), m2956a().getResources().openRawResource(b));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        e.setBounds(0, 0, e.getIntrinsicWidth(), e.getIntrinsicHeight());
        m2954c().m2941a(e);
        return e;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return m2954c().m2942a(paint, charSequence, i, i2, fontMetricsInt);
    }

    /* renamed from: a */
    public void m2955a(int i) {
        m2954c().m2944a(i);
    }
}
