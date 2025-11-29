package e.t.a.h.f.h;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.style.DynamicDrawableSpan;
import com.slzhibo.library.ui.view.span.ImageSpanHelper;
import java.lang.ref.WeakReference;

/* compiled from: SimpleImageSpanHelper.java */
/* loaded from: classes2.dex */
public class c implements ImageSpanHelper {

    /* renamed from: b  reason: collision with root package name */
    public final DynamicDrawableSpan f13091b;

    /* renamed from: c  reason: collision with root package name */
    public WeakReference<Drawable> f13092c;

    /* renamed from: d  reason: collision with root package name */
    public int f13093d;

    public c(DynamicDrawableSpan dynamicDrawableSpan) {
        ImageSpanHelper.VerticalAlignType verticalAlignType = ImageSpanHelper.VerticalAlignType.ALIGN_BOTTOM;
        this.f13091b = dynamicDrawableSpan;
    }

    public void a(int i2) {
        this.f13093d = i2;
    }

    public void b() {
        WeakReference<Drawable> weakReference = this.f13092c;
        if (weakReference != null) {
            weakReference.clear();
            this.f13092c = null;
        }
        this.f13092c = new WeakReference<>(this.f13091b.getDrawable());
    }

    public void a(Drawable drawable) {
        if (drawable != null && this.f13093d > 0) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i2 = this.f13093d;
            drawable.setBounds(0, 0, (intrinsicWidth * i2) / intrinsicHeight, i2);
        }
    }

    public void a(Canvas canvas, CharSequence charSequence, int i2, int i3, float f2, int i4, int i5, int i6, Paint paint) {
        try {
            Drawable a2 = a();
            canvas.save();
            canvas.translate(f2, (((i6 - i4) - a2.getBounds().bottom) / 2) + i4);
            a2.draw(canvas);
            canvas.restore();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public int a(Paint paint, CharSequence charSequence, int i2, int i3, Paint.FontMetricsInt fontMetricsInt) {
        Rect bounds = a().getBounds();
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
            int i4 = fontMetricsInt2.bottom - fontMetricsInt2.top;
            int i5 = (bounds.bottom - bounds.top) / 2;
            int i6 = i4 / 4;
            int i7 = i5 - i6;
            int i8 = -(i5 + i6);
            fontMetricsInt.ascent = i8;
            fontMetricsInt.top = i8;
            fontMetricsInt.bottom = i7;
            fontMetricsInt.descent = i7;
        }
        return bounds.right;
    }

    public final Drawable a() {
        WeakReference<Drawable> weakReference = this.f13092c;
        Drawable drawable = weakReference != null ? weakReference.get() : null;
        if (drawable != null) {
            return drawable;
        }
        Drawable drawable2 = this.f13091b.getDrawable();
        this.f13092c = new WeakReference<>(drawable2);
        return drawable2;
    }
}
