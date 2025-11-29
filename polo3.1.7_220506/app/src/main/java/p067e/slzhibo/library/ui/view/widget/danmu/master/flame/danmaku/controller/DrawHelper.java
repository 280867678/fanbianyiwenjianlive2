package p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.controller;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;

/* renamed from: e.t.a.h.f.k.n.a.a.a.a.d */
/* loaded from: classes2.dex */
public class DrawHelper {

    /* renamed from: b */
    public static Paint f19278b = null;

    /* renamed from: d */
    public static boolean f19280d = true;

    /* renamed from: e */
    public static boolean f19281e = true;

    /* renamed from: a */
    public static Paint f19277a = new Paint();

    /* renamed from: c */
    public static RectF f19279c = new RectF();

    static {
        f19277a.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        f19277a.setColor(0);
    }

    /* renamed from: a */
    public static void m2519a(boolean z, boolean z2) {
        f19280d = z;
        f19281e = z2;
    }

    /* renamed from: a */
    public static void m2520a(Canvas canvas, String str) {
        if (f19278b == null) {
            f19278b = new Paint();
            f19278b.setColor(-65536);
            f19278b.setTextSize(30.0f);
        }
        int height = canvas.getHeight() - 50;
        m2522a(canvas, 10.0f, height - 50, (int) (f19278b.measureText(str) + 20.0f), canvas.getHeight());
        canvas.drawText(str, 10.0f, height, f19278b);
    }

    /* renamed from: a */
    public static void m2523a(Canvas canvas) {
        if (!f19280d) {
            f19279c.set(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
            m2521a(canvas, f19279c);
        } else if (f19281e) {
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
        } else {
            canvas.drawColor(0);
        }
    }

    /* renamed from: a */
    public static void m2522a(Canvas canvas, float f, float f2, float f3, float f4) {
        f19279c.set(f, f2, f3, f4);
        m2521a(canvas, f19279c);
    }

    /* renamed from: a */
    public static void m2521a(Canvas canvas, RectF rectF) {
        if (rectF.width() > 0.0f && rectF.height() > 0.0f) {
            canvas.drawRect(rectF, f19277a);
        }
    }
}
