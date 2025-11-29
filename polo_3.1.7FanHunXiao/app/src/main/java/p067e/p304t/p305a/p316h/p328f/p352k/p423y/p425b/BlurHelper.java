package p067e.p304t.p305a.p316h.p328f.p352k.p423y.p425b;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RSIllegalArgumentException;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.view.View;
import android.widget.Toast;
import com.slzhibo.library.p018ui.view.widget.pop.util.log.PopupLog;
import p067e.p304t.p305a.p316h.p328f.p352k.p423y.p427c.PopupUiUtils;

/* renamed from: e.t.a.h.f.k.y.b.a */
/* loaded from: classes2.dex */
public class BlurHelper {

    /* renamed from: a */
    public static long f19978a;

    /* compiled from: BlurHelper.java */
    /* renamed from: e.t.a.h.f.k.y.b.a$a */
    /* loaded from: classes2.dex */
    public static class RunnableC5950a implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ Context f19979b;

        /* renamed from: c */
        public final /* synthetic */ String f19980c;

        public RunnableC5950a(Context context, String str) {
            this.f19979b = context;
            this.f19980c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            BlurHelper.m1715b(this.f19979b, this.f19980c);
        }
    }

    /* renamed from: b */
    public static Bitmap m1716b(Context context, Bitmap bitmap, int i, int i2, float f) {
        Bitmap a;
        if (bitmap == null || bitmap.isRecycled() || (a = FastBlur.m1713a(bitmap, (int) m1721a(f, 0.0f, 20.0f), false)) == null || a.isRecycled()) {
            return null;
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(a, i, i2, true);
        long currentTimeMillis = System.currentTimeMillis() - f19978a;
        if (PopupLog.m13480b()) {
            m1715b(context, "模糊用时：【" + currentTimeMillis + "ms】");
        }
        PopupLog.m13476c("BlurHelper", "模糊用时：【" + currentTimeMillis + "ms】");
        return createScaledBitmap;
    }

    @TargetApi(17)
    /* renamed from: c */
    public static Bitmap m1714c(Context context, Bitmap bitmap, int i, int i2, float f) {
        ScriptIntrinsicBlur scriptIntrinsicBlur = null;
        if (bitmap == null || bitmap.isRecycled()) {
            return null;
        }
        RenderScript create = RenderScript.create(context.getApplicationContext());
        Allocation createFromBitmap = Allocation.createFromBitmap(create, bitmap);
        Allocation createTyped = Allocation.createTyped(create, createFromBitmap.getType());
        try {
            scriptIntrinsicBlur = ScriptIntrinsicBlur.create(create, createFromBitmap.getElement());
        } catch (RSIllegalArgumentException e) {
            if (e.getMessage().contains("Unsuported element type")) {
                scriptIntrinsicBlur = ScriptIntrinsicBlur.create(create, Element.U8_4(create));
            }
        }
        if (scriptIntrinsicBlur == null) {
            PopupLog.m13478b("BlurHelper", "脚本模糊失败，转fastBlur");
            return m1716b(context, bitmap, i, i2, f);
        }
        scriptIntrinsicBlur.setRadius(m1721a(f, 0.0f, 20.0f));
        scriptIntrinsicBlur.setInput(createFromBitmap);
        scriptIntrinsicBlur.forEach(createTyped);
        createTyped.copyTo(bitmap);
        create.destroy();
        createFromBitmap.destroy();
        createTyped.destroy();
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, i, i2, true);
        bitmap.recycle();
        long currentTimeMillis = System.currentTimeMillis() - f19978a;
        if (PopupLog.m13480b()) {
            m1715b(context, "模糊用时：【" + currentTimeMillis + "ms】");
        }
        PopupLog.m13476c("BlurHelper", "模糊用时：【" + currentTimeMillis + "ms】");
        return createScaledBitmap;
    }

    /* renamed from: a */
    public static boolean m1722a() {
        return Build.VERSION.SDK_INT > 17;
    }

    /* renamed from: a */
    public static Bitmap m1719a(Context context, View view, float f, float f2, boolean z, int i, int i2) {
        return m1720a(context, m1717a(view, f, z, i, i2), view.getWidth(), view.getHeight(), f2);
    }

    /* renamed from: a */
    public static Bitmap m1720a(Context context, Bitmap bitmap, int i, int i2, float f) {
        f19978a = System.currentTimeMillis();
        if (m1722a()) {
            PopupLog.m13476c("BlurHelper", "脚本模糊");
            return m1714c(context, bitmap, i, i2, f);
        }
        PopupLog.m13476c("BlurHelper", "快速模糊");
        return m1716b(context, bitmap, i, i2, f);
    }

    /* renamed from: b */
    public static void m1715b(Context context, String str) {
        if (Looper.myLooper() != null && Looper.myLooper() == Looper.getMainLooper()) {
            Toast.makeText(context.getApplicationContext(), str, 0).show();
        } else if (context instanceof Activity) {
            ((Activity) context).runOnUiThread(new RunnableC5950a(context, str));
        }
    }

    /* renamed from: a */
    public static Bitmap m1717a(View view, float f, boolean z, int i, int i2) {
        Bitmap bitmap;
        if (view == null || view.getWidth() <= 0 || view.getHeight() <= 0) {
            PopupLog.m13478b("getViewBitmap  >>  宽或者高为空", new Object[0]);
            return null;
        }
        int c = PopupUiUtils.m1680c();
        PopupLog.m13485a((Object) ("模糊原始图像分辨率 [" + view.getWidth() + " x " + view.getHeight() + "]"));
        try {
            Bitmap createBitmap = Bitmap.createBitmap((int) (view.getWidth() * f), (int) (view.getHeight() * f), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            Matrix matrix = new Matrix();
            matrix.preScale(f, f);
            canvas.setMatrix(matrix);
            Drawable background = view.getBackground();
            if (background == null) {
                canvas.drawColor(Color.parseColor("#FAFAFA"));
            } else {
                background.draw(canvas);
            }
            if (z && c > 0 && Build.VERSION.SDK_INT >= 21 && (view.getContext() instanceof Activity)) {
                int statusBarColor = ((Activity) view.getContext()).getWindow().getStatusBarColor();
                Paint paint = new Paint(1);
                paint.setColor(statusBarColor);
                canvas.drawRect(new Rect(0, 0, view.getWidth(), c), paint);
            }
            view.draw(canvas);
            PopupLog.m13485a((Object) ("模糊缩放图像分辨率 [" + createBitmap.getWidth() + " x " + createBitmap.getHeight() + "]"));
            if (i <= 0 && i2 <= 0) {
                return createBitmap;
            }
            int i3 = (int) (i * f);
            int i4 = (int) (i2 * f);
            try {
                return Bitmap.createBitmap(createBitmap, i3, i4, createBitmap.getWidth() - i3, createBitmap.getHeight() - i4, (Matrix) null, false);
            } catch (Exception unused) {
                System.gc();
                return bitmap;
            }
        } catch (OutOfMemoryError unused2) {
            System.gc();
            return null;
        }
    }

    /* renamed from: a */
    public static float m1721a(float f, float f2, float f3) {
        return Math.max(f2, Math.min(f, f3));
    }
}
