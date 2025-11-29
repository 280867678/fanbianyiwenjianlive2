package e.t.a.h.f.k.y.b;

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
import com.slzhibo.library.ui.view.widget.pop.util.log.PopupLog;
import e.t.a.h.f.k.y.c.b;

/* compiled from: BlurHelper.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static long f13788a;

    /* compiled from: BlurHelper.java */
    /* renamed from: e.t.a.h.f.k.y.b.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class RunnableC0159a implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ Context f13789b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ String f13790c;

        public RunnableC0159a(Context context, String str) {
            this.f13789b = context;
            this.f13790c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.b(this.f13789b, this.f13790c);
        }
    }

    public static Bitmap b(Context context, Bitmap bitmap, int i2, int i3, float f2) {
        Bitmap a2;
        if (bitmap == null || bitmap.isRecycled() || (a2 = b.a(bitmap, (int) a(f2, 0.0f, 20.0f), false)) == null || a2.isRecycled()) {
            return null;
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(a2, i2, i3, true);
        long currentTimeMillis = System.currentTimeMillis() - f13788a;
        if (PopupLog.b()) {
            b(context, "模糊用时：【" + currentTimeMillis + "ms】");
        }
        PopupLog.c("BlurHelper", "模糊用时：【" + currentTimeMillis + "ms】");
        return createScaledBitmap;
    }

    @TargetApi(17)
    public static Bitmap c(Context context, Bitmap bitmap, int i2, int i3, float f2) {
        ScriptIntrinsicBlur scriptIntrinsicBlur = null;
        if (bitmap == null || bitmap.isRecycled()) {
            return null;
        }
        RenderScript create = RenderScript.create(context.getApplicationContext());
        Allocation createFromBitmap = Allocation.createFromBitmap(create, bitmap);
        Allocation createTyped = Allocation.createTyped(create, createFromBitmap.getType());
        try {
            scriptIntrinsicBlur = ScriptIntrinsicBlur.create(create, createFromBitmap.getElement());
        } catch (RSIllegalArgumentException e2) {
            if (e2.getMessage().contains("Unsuported element type")) {
                scriptIntrinsicBlur = ScriptIntrinsicBlur.create(create, Element.U8_4(create));
            }
        }
        if (scriptIntrinsicBlur == null) {
            PopupLog.b("BlurHelper", "脚本模糊失败，转fastBlur");
            return b(context, bitmap, i2, i3, f2);
        }
        scriptIntrinsicBlur.setRadius(a(f2, 0.0f, 20.0f));
        scriptIntrinsicBlur.setInput(createFromBitmap);
        scriptIntrinsicBlur.forEach(createTyped);
        createTyped.copyTo(bitmap);
        create.destroy();
        createFromBitmap.destroy();
        createTyped.destroy();
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, i2, i3, true);
        bitmap.recycle();
        long currentTimeMillis = System.currentTimeMillis() - f13788a;
        if (PopupLog.b()) {
            b(context, "模糊用时：【" + currentTimeMillis + "ms】");
        }
        PopupLog.c("BlurHelper", "模糊用时：【" + currentTimeMillis + "ms】");
        return createScaledBitmap;
    }

    public static boolean a() {
        return Build.VERSION.SDK_INT > 17;
    }

    public static Bitmap a(Context context, View view, float f2, float f3, boolean z, int i2, int i3) {
        return a(context, a(view, f2, z, i2, i3), view.getWidth(), view.getHeight(), f3);
    }

    public static Bitmap a(Context context, Bitmap bitmap, int i2, int i3, float f2) {
        f13788a = System.currentTimeMillis();
        if (a()) {
            PopupLog.c("BlurHelper", "脚本模糊");
            return c(context, bitmap, i2, i3, f2);
        }
        PopupLog.c("BlurHelper", "快速模糊");
        return b(context, bitmap, i2, i3, f2);
    }

    public static void b(Context context, String str) {
        if (Looper.myLooper() != null && Looper.myLooper() == Looper.getMainLooper()) {
            Toast.makeText(context.getApplicationContext(), str, 0).show();
        } else if (context instanceof Activity) {
            ((Activity) context).runOnUiThread(new RunnableC0159a(context, str));
        }
    }

    public static Bitmap a(View view, float f2, boolean z, int i2, int i3) {
        Bitmap bitmap;
        if (view == null || view.getWidth() <= 0 || view.getHeight() <= 0) {
            PopupLog.b("getViewBitmap  >>  宽或者高为空", new Object[0]);
            return null;
        }
        int c2 = b.c();
        PopupLog.a((Object) ("模糊原始图像分辨率 [" + view.getWidth() + " x " + view.getHeight() + "]"));
        try {
            Bitmap createBitmap = Bitmap.createBitmap((int) (view.getWidth() * f2), (int) (view.getHeight() * f2), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            Matrix matrix = new Matrix();
            matrix.preScale(f2, f2);
            canvas.setMatrix(matrix);
            Drawable background = view.getBackground();
            if (background == null) {
                canvas.drawColor(Color.parseColor("#FAFAFA"));
            } else {
                background.draw(canvas);
            }
            if (z && c2 > 0 && Build.VERSION.SDK_INT >= 21 && (view.getContext() instanceof Activity)) {
                int statusBarColor = ((Activity) view.getContext()).getWindow().getStatusBarColor();
                Paint paint = new Paint(1);
                paint.setColor(statusBarColor);
                canvas.drawRect(new Rect(0, 0, view.getWidth(), c2), paint);
            }
            view.draw(canvas);
            PopupLog.a((Object) ("模糊缩放图像分辨率 [" + createBitmap.getWidth() + " x " + createBitmap.getHeight() + "]"));
            if (i2 <= 0 && i3 <= 0) {
                return createBitmap;
            }
            int i4 = (int) (i2 * f2);
            int i5 = (int) (i3 * f2);
            try {
                return Bitmap.createBitmap(createBitmap, i4, i5, createBitmap.getWidth() - i4, createBitmap.getHeight() - i5, (Matrix) null, false);
            } catch (Exception unused) {
                System.gc();
                return bitmap;
            }
        } catch (OutOfMemoryError unused2) {
            System.gc();
            return null;
        }
    }

    public static float a(float f2, float f3, float f4) {
        return Math.max(f3, Math.min(f2, f4));
    }
}
