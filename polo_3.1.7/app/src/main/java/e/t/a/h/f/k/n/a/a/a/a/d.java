package e.t.a.h.f.k.n.a.a.a.a;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;

/* compiled from: DrawHelper.java */
/* loaded from: classes2.dex */
public class d {

    /* renamed from: b  reason: collision with root package name */
    public static Paint f13328b = null;

    /* renamed from: d  reason: collision with root package name */
    public static boolean f13330d = true;

    /* renamed from: e  reason: collision with root package name */
    public static boolean f13331e = true;

    /* renamed from: a  reason: collision with root package name */
    public static Paint f13327a = new Paint();

    /* renamed from: c  reason: collision with root package name */
    public static RectF f13329c = new RectF();

    static {
        f13327a.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        f13327a.setColor(0);
    }

    public static void a(boolean z, boolean z2) {
        f13330d = z;
        f13331e = z2;
    }

    public static void a(Canvas canvas, String str) {
        if (f13328b == null) {
            f13328b = new Paint();
            f13328b.setColor(-65536);
            f13328b.setTextSize(30.0f);
        }
        int height = canvas.getHeight() - 50;
        a(canvas, 10.0f, height - 50, (int) (f13328b.measureText(str) + 20.0f), canvas.getHeight());
        canvas.drawText(str, 10.0f, height, f13328b);
    }

    public static void a(Canvas canvas) {
        if (!f13330d) {
            f13329c.set(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
            a(canvas, f13329c);
        } else if (f13331e) {
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
        } else {
            canvas.drawColor(0);
        }
    }

    public static void a(Canvas canvas, float f2, float f3, float f4, float f5) {
        f13329c.set(f2, f3, f4, f5);
        a(canvas, f13329c);
    }

    public static void a(Canvas canvas, RectF rectF) {
        if (rectF.width() > 0.0f && rectF.height() > 0.0f) {
            canvas.drawRect(rectF, f13327a);
        }
    }
}
