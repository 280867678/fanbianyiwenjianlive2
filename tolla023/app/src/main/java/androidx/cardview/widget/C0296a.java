package androidx.cardview.widget;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.cardview.widget.C0304g;

/* renamed from: androidx.cardview.widget.a */
/* loaded from: classes.dex */
class C0296a extends C0299c {

    /* renamed from: androidx.cardview.widget.a$a */
    /* loaded from: classes.dex */
    class C0297a implements C0304g.AbstractC0305a {
        C0297a() {
        }

        @Override // androidx.cardview.widget.C0304g.AbstractC0305a
        /* renamed from: a */
        public void mo26415a(Canvas canvas, RectF rectF, float f, Paint paint) {
            canvas.drawRoundRect(rectF, f, f, paint);
        }
    }

    @Override // androidx.cardview.widget.C0299c, androidx.cardview.widget.AbstractC0302e
    /* renamed from: j */
    public void mo26450j() {
        C0304g.f1367b = new C0297a();
    }
}
