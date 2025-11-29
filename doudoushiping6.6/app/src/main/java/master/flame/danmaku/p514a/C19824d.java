package master.flame.danmaku.p514a;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.support.p019v4.internal.view.SupportMenu;

/* renamed from: master.flame.danmaku.a.d */
/* loaded from: classes.dex */
public class C19824d {

    /* renamed from: b */
    public static Paint f60574b = null;

    /* renamed from: d */
    private static boolean f60576d = true;

    /* renamed from: e */
    private static boolean f60577e = true;

    /* renamed from: a */
    public static Paint f60573a = new Paint();

    /* renamed from: c */
    public static RectF f60575c = new RectF();

    static {
        f60573a.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        f60573a.setColor(0);
    }

    /* renamed from: a */
    public static void m9200a(boolean z, boolean z2) {
        f60576d = z;
        f60577e = z2;
    }

    /* renamed from: a */
    public static void m9201a(Canvas canvas, String str) {
        if (f60574b == null) {
            f60574b = new Paint();
            f60574b.setColor(SupportMenu.CATEGORY_MASK);
            f60574b.setTextSize(30.0f);
        }
        int height = canvas.getHeight() - 50;
        m9203a(canvas, 10.0f, height - 50, (int) (f60574b.measureText(str) + 20.0f), canvas.getHeight());
        canvas.drawText(str, 10.0f, height, f60574b);
    }

    /* renamed from: a */
    public static void m9204a(Canvas canvas) {
        if (!f60576d) {
            f60575c.set(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
            m9202a(canvas, f60575c);
        } else if (f60577e) {
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
        } else {
            canvas.drawColor(0);
        }
    }

    /* renamed from: b */
    public static void m9199b(Canvas canvas) {
        canvas.drawColor(0, PorterDuff.Mode.CLEAR);
    }

    /* renamed from: a */
    public static void m9203a(Canvas canvas, float f, float f2, float f3, float f4) {
        f60575c.set(f, f2, f3, f4);
        m9202a(canvas, f60575c);
    }

    /* renamed from: a */
    private static void m9202a(Canvas canvas, RectF rectF) {
        if (rectF.width() > 0.0f && rectF.height() > 0.0f) {
            canvas.drawRect(rectF, f60573a);
        }
    }
}
