package e.t.a.h.f.h;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.style.DynamicDrawableSpan;
import android.view.View;
import com.slzhibo.library.ui.view.span.ImageSpanHelper;
import java.lang.ref.WeakReference;

/* compiled from: FDynamicDrawableSpan.java */
/* loaded from: classes2.dex */
public abstract class a extends DynamicDrawableSpan implements ImageSpanHelper {

    /* renamed from: b  reason: collision with root package name */
    public final WeakReference<View> f13086b;

    /* renamed from: c  reason: collision with root package name */
    public c f13087c;

    public a(View view) {
        this.f13086b = new WeakReference<>(view);
    }

    public Context a() {
        View d2 = d();
        if (d2 == null) {
            return null;
        }
        return d2.getContext();
    }

    public abstract int b();

    public final c c() {
        if (this.f13087c == null) {
            this.f13087c = new c(this);
        }
        return this.f13087c;
    }

    public View d() {
        return this.f13086b.get();
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i2, int i3, float f2, int i4, int i5, int i6, Paint paint) {
        c().a(canvas, charSequence, i2, i3, f2, i4, i5, i6, paint);
    }

    public abstract Drawable e();

    public void f() {
        this.f13087c.b();
    }

    @Override // android.text.style.DynamicDrawableSpan
    public Drawable getDrawable() {
        Drawable e2 = e();
        int b2 = b();
        if (e2 == null) {
            try {
                e2 = new BitmapDrawable(a().getResources(), a().getResources().openRawResource(b2));
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
        e2.setBounds(0, 0, e2.getIntrinsicWidth(), e2.getIntrinsicHeight());
        c().a(e2);
        return e2;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i2, int i3, Paint.FontMetricsInt fontMetricsInt) {
        return c().a(paint, charSequence, i2, i3, fontMetricsInt);
    }

    public void a(int i2) {
        c().a(i2);
    }
}
