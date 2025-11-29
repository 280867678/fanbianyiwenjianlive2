package tencent.p155e8;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import tencent.p155e8.CircularRevealWidget;
import tencent.p682v7.AnimatorSetCompat;

/* renamed from: tencent.e8.b */
/* loaded from: classes.dex */
public class CircularRevealHelper {

    /* renamed from: a */
    public final AbstractC1726a f8434a;

    /* renamed from: b */
    public final View f8435b;

    /* renamed from: c */
    public final Path f8436c = new Path();

    /* renamed from: d */
    public final Paint f8437d = new Paint(7);

    /* renamed from: e */
    public final Paint f8438e;

    /* renamed from: f */
    public CircularRevealWidget.C1731e f8439f;

    /* renamed from: g */
    public Drawable f8440g;

    /* compiled from: CircularRevealHelper.java */
    /* renamed from: tencent.e8.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC1726a {
        /* renamed from: b */
        void mo8895b(Canvas canvas);

        /* renamed from: e */
        boolean mo8894e();
    }

    public CircularRevealHelper(AbstractC1726a aVar) {
        this.f8434a = aVar;
        View view = (View) aVar;
        this.f8435b = view;
        view.setWillNotDraw(false);
        Paint paint = new Paint(1);
        this.f8438e = paint;
        paint.setColor(0);
    }

    /* renamed from: a */
    public void m8903a(Canvas canvas) {
        if (m8897g()) {
            this.f8434a.mo8895b(canvas);
            if (m8896h()) {
                canvas.drawRect(0.0f, 0.0f, this.f8435b.getWidth(), this.f8435b.getHeight(), this.f8438e);
            }
        } else {
            this.f8434a.mo8895b(canvas);
            if (m8896h()) {
                canvas.drawRect(0.0f, 0.0f, this.f8435b.getWidth(), this.f8435b.getHeight(), this.f8438e);
            }
        }
        Drawable drawable = this.f8440g;
        if ((drawable == null || this.f8439f == null) ? false : true) {
            Rect bounds = drawable.getBounds();
            float width = this.f8439f.f8445a - (bounds.width() / 2.0f);
            float height = this.f8439f.f8446b - (bounds.height() / 2.0f);
            canvas.translate(width, height);
            this.f8440g.draw(canvas);
            canvas.translate(-width, -height);
        }
    }

    /* renamed from: b */
    public int m8902b() {
        return this.f8438e.getColor();
    }

    /* renamed from: c */
    public final float m8901c(CircularRevealWidget.C1731e eVar) {
        return AnimatorSetCompat.m2306y(eVar.f8445a, eVar.f8446b, 0.0f, 0.0f, this.f8435b.getWidth(), this.f8435b.getHeight());
    }

    /* renamed from: d */
    public CircularRevealWidget.C1731e m8900d() {
        CircularRevealWidget.C1731e eVar = this.f8439f;
        if (eVar == null) {
            return null;
        }
        CircularRevealWidget.C1731e eVar2 = new CircularRevealWidget.C1731e(eVar.f8445a, eVar.f8446b, eVar.f8447c);
        if (eVar2.f8447c == Float.MAX_VALUE) {
            eVar2.f8447c = m8901c(eVar2);
        }
        return eVar2;
    }

    /* renamed from: e */
    public boolean m8899e() {
        return this.f8434a.mo8894e() && !m8897g();
    }

    /* renamed from: f */
    public void m8898f(CircularRevealWidget.C1731e eVar) {
        if (eVar == null) {
            this.f8439f = null;
        } else {
            CircularRevealWidget.C1731e eVar2 = this.f8439f;
            if (eVar2 == null) {
                this.f8439f = new CircularRevealWidget.C1731e(eVar.f8445a, eVar.f8446b, eVar.f8447c);
            } else {
                float f = eVar.f8445a;
                float f2 = eVar.f8446b;
                float f3 = eVar.f8447c;
                eVar2.f8445a = f;
                eVar2.f8446b = f2;
                eVar2.f8447c = f3;
            }
            if (eVar.f8447c + 1.0E-4f >= m8901c(eVar)) {
                this.f8439f.f8447c = Float.MAX_VALUE;
            }
        }
        this.f8435b.invalidate();
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0012, code lost:
        if ((r0.f8447c == Float.MAX_VALUE) != false) goto L9;
     */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m8897g() {
        /*
            r4 = this;
            tencent.e8.c$e r0 = r4.f8439f
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L14
            float r0 = r0.f8447c
            r3 = 2139095039(0x7f7fffff, float:3.4028235E38)
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 != 0) goto L11
            r0 = r1
            goto L12
        L11:
            r0 = r2
        L12:
            if (r0 == 0) goto L15
        L14:
            r2 = r1
        L15:
            r0 = r2 ^ 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p155e8.CircularRevealHelper.m8897g():boolean");
    }

    /* renamed from: h */
    public final boolean m8896h() {
        return Color.alpha(this.f8438e.getColor()) != 0;
    }
}
