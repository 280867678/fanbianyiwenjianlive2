package androidx.cardview.widget;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.cardview.widget.C0293g;

/* renamed from: androidx.cardview.widget.a */
/* loaded from: classes.dex */
class C0285a extends C0288c {

    /* renamed from: androidx.cardview.widget.a$a */
    /* loaded from: classes.dex */
    class C0286a implements C0293g.AbstractC0294a {
        C0286a() {
        }

        @Override // androidx.cardview.widget.C0293g.AbstractC0294a
        /* renamed from: a */
        public void mo1981a(Canvas canvas, RectF rectF, float f, Paint paint) {
            canvas.drawRoundRect(rectF, f, f, paint);
        }
    }

    @Override // androidx.cardview.widget.C0288c, androidx.cardview.widget.AbstractC0291e
    /* renamed from: j */
    public void mo1980j() {
        C0293g.f1367b = new C0286a();
    }
}
