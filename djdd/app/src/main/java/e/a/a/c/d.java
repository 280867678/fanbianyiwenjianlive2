package e.a.a.c;

import a.b.v.f.a.a;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import com.yalantis.ucrop.view.CropImageView;

/* compiled from: DrawHelper.java */
/* loaded from: classes.dex */
public class d {
    public static Paint PAINT_FPS = null;

    /* renamed from: a  reason: collision with root package name */
    private static boolean f11179a = true;

    /* renamed from: b  reason: collision with root package name */
    private static boolean f11180b = true;
    public static Paint PAINT = new Paint();
    public static RectF RECT = new RectF();

    static {
        PAINT.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        PAINT.setColor(0);
    }

    public static void a(boolean z, boolean z2) {
        f11179a = z;
        f11180b = z2;
    }

    public static void b(Canvas canvas) {
        canvas.drawColor(0, PorterDuff.Mode.CLEAR);
    }

    public static void a(Canvas canvas, String str) {
        if (PAINT_FPS == null) {
            PAINT_FPS = new Paint();
            PAINT_FPS.setColor(a.CATEGORY_MASK);
            PAINT_FPS.setTextSize(30.0f);
        }
        int height = canvas.getHeight() - 50;
        a(canvas, 10.0f, height - 50, (int) (PAINT_FPS.measureText(str) + 20.0f), canvas.getHeight());
        canvas.drawText(str, 10.0f, height, PAINT_FPS);
    }

    public static void a(Canvas canvas) {
        if (!f11179a) {
            RECT.set(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, canvas.getWidth(), canvas.getHeight());
            a(canvas, RECT);
        } else if (f11180b) {
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
        } else {
            canvas.drawColor(0);
        }
    }

    public static void a(Canvas canvas, float f2, float f3, float f4, float f5) {
        RECT.set(f2, f3, f4, f5);
        a(canvas, RECT);
    }

    private static void a(Canvas canvas, RectF rectF) {
        if (rectF.width() > CropImageView.DEFAULT_ASPECT_RATIO && rectF.height() > CropImageView.DEFAULT_ASPECT_RATIO) {
            canvas.drawRect(rectF, PAINT);
        }
    }
}
