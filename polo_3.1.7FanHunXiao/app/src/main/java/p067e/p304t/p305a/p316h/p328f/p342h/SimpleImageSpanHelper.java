package p067e.p304t.p305a.p316h.p328f.p342h;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.style.DynamicDrawableSpan;
import com.slzhibo.library.p018ui.view.span.ImageSpanHelper;
import java.lang.ref.WeakReference;

/* renamed from: e.t.a.h.f.h.c */
/* loaded from: classes2.dex */
public class SimpleImageSpanHelper implements ImageSpanHelper {

    /* renamed from: b */
    public final DynamicDrawableSpan f18990b;

    /* renamed from: c */
    public WeakReference<Drawable> f18991c;

    /* renamed from: d */
    public int f18992d;

    public SimpleImageSpanHelper(DynamicDrawableSpan dynamicDrawableSpan) {
        ImageSpanHelper.VerticalAlignType verticalAlignType = ImageSpanHelper.VerticalAlignType.ALIGN_BOTTOM;
        this.f18990b = dynamicDrawableSpan;
    }

    /* renamed from: a */
    public void m2944a(int i) {
        this.f18992d = i;
    }

    /* renamed from: b */
    public void m2940b() {
        WeakReference<Drawable> weakReference = this.f18991c;
        if (weakReference != null) {
            weakReference.clear();
            this.f18991c = null;
        }
        this.f18991c = new WeakReference<>(this.f18990b.getDrawable());
    }

    /* renamed from: a */
    public void m2941a(Drawable drawable) {
        if (drawable != null && this.f18992d > 0) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i = this.f18992d;
            drawable.setBounds(0, 0, (intrinsicWidth * i) / intrinsicHeight, i);
        }
    }

    /* renamed from: a */
    public void m2943a(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        try {
            Drawable a = m2945a();
            canvas.save();
            canvas.translate(f, (((i5 - i3) - a.getBounds().bottom) / 2) + i3);
            a.draw(canvas);
            canvas.restore();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public int m2942a(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Rect bounds = m2945a().getBounds();
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
            int i3 = fontMetricsInt2.bottom - fontMetricsInt2.top;
            int i4 = (bounds.bottom - bounds.top) / 2;
            int i5 = i3 / 4;
            int i6 = i4 - i5;
            int i7 = -(i4 + i5);
            fontMetricsInt.ascent = i7;
            fontMetricsInt.top = i7;
            fontMetricsInt.bottom = i6;
            fontMetricsInt.descent = i6;
        }
        return bounds.right;
    }

    /* renamed from: a */
    public final Drawable m2945a() {
        WeakReference<Drawable> weakReference = this.f18991c;
        Drawable drawable = weakReference != null ? weakReference.get() : null;
        if (drawable != null) {
            return drawable;
        }
        Drawable drawable2 = this.f18990b.getDrawable();
        this.f18991c = new WeakReference<>(drawable2);
        return drawable2;
    }
}
