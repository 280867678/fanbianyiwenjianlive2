package e.a.a.d.b.s;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import com.yalantis.ucrop.view.CropImageView;
import e.a.a.d.b.d;
import java.lang.ref.SoftReference;

/* compiled from: SpannedCacheStuffer.java */
/* loaded from: classes.dex */
public class k extends j {
    @Override // e.a.a.d.b.s.j, e.a.a.d.b.s.b
    public void a(d dVar, TextPaint textPaint, boolean z) {
        CharSequence charSequence = dVar.f11211c;
        if (!(charSequence instanceof Spanned) || charSequence == null) {
            super.a(dVar, textPaint, z);
            return;
        }
        StaticLayout staticLayout = new StaticLayout(charSequence, textPaint, (int) Math.ceil(StaticLayout.getDesiredWidth(charSequence, textPaint)), Layout.Alignment.ALIGN_NORMAL, 1.0f, CropImageView.DEFAULT_ASPECT_RATIO, true);
        dVar.p = staticLayout.getWidth();
        dVar.q = staticLayout.getHeight();
        dVar.f11213e = new SoftReference(staticLayout);
    }

    @Override // e.a.a.d.b.s.b
    public void b(d dVar) {
        a(dVar);
        super.b(dVar);
    }

    @Override // e.a.a.d.b.s.j
    public void a(d dVar, String str, Canvas canvas, float f2, float f3, Paint paint) {
        if (dVar.f11213e == null) {
            super.a(dVar, str, canvas, f2, f3, paint);
        }
    }

    @Override // e.a.a.d.b.s.j
    public void a(d dVar, String str, Canvas canvas, float f2, float f3, TextPaint textPaint, boolean z) {
        Object obj = dVar.f11213e;
        if (obj == null) {
            super.a(dVar, str, canvas, f2, f3, textPaint, z);
            return;
        }
        StaticLayout staticLayout = (StaticLayout) ((SoftReference) obj).get();
        boolean z2 = true;
        boolean z3 = (dVar.J & 1) != 0;
        boolean z4 = (dVar.J & 2) != 0;
        if (z4 || staticLayout == null) {
            if (z4) {
                dVar.J &= -3;
            }
            CharSequence charSequence = dVar.f11211c;
            if (charSequence != null) {
                if (z3) {
                    staticLayout = new StaticLayout(charSequence, textPaint, (int) Math.ceil(StaticLayout.getDesiredWidth(charSequence, textPaint)), Layout.Alignment.ALIGN_NORMAL, 1.0f, CropImageView.DEFAULT_ASPECT_RATIO, true);
                    dVar.p = staticLayout.getWidth();
                    dVar.q = staticLayout.getHeight();
                    dVar.J &= -2;
                } else {
                    staticLayout = new StaticLayout(charSequence, textPaint, (int) dVar.p, Layout.Alignment.ALIGN_NORMAL, 1.0f, CropImageView.DEFAULT_ASPECT_RATIO, true);
                }
                dVar.f11213e = new SoftReference(staticLayout);
            } else {
                return;
            }
        }
        if (f2 == CropImageView.DEFAULT_ASPECT_RATIO || f3 == CropImageView.DEFAULT_ASPECT_RATIO) {
            z2 = false;
        } else {
            canvas.save();
            canvas.translate(f2, f3 + textPaint.ascent());
        }
        staticLayout.draw(canvas);
        if (z2) {
            canvas.restore();
        }
    }

    @Override // e.a.a.d.b.s.j, e.a.a.d.b.s.b
    public void a() {
        super.a();
        System.gc();
    }

    @Override // e.a.a.d.b.s.b
    public void a(d dVar) {
        super.a(dVar);
        Object obj = dVar.f11213e;
        if (obj instanceof SoftReference) {
            ((SoftReference) obj).clear();
        }
    }
}
