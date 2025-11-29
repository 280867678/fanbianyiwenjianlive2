package razerdp.blur;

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
import razerdp.basepopup.BasePopupWindow;
import razerdp.util.log.PopupLog;

/* renamed from: razerdp.blur.a */
/* loaded from: classes.dex */
public class C21681a {

    /* renamed from: a */
    private static final String f67340a = "BlurHelper";

    /* renamed from: b */
    private static int f67341b;

    /* renamed from: c */
    private static long f67342c;

    /* renamed from: a */
    public static boolean m522a() {
        return Build.VERSION.SDK_INT > 17;
    }

    /* renamed from: a */
    public static Bitmap m518a(Context context, View view, float f, float f2) {
        return m517a(context, view, f, f2, true);
    }

    /* renamed from: a */
    public static Bitmap m517a(Context context, View view, float f, float f2, boolean z) {
        return m519a(context, m515a(view, f, z), view.getWidth(), view.getHeight(), f2);
    }

    /* renamed from: a */
    public static Bitmap m519a(Context context, Bitmap bitmap, int i, int i2, float f) {
        f67342c = System.currentTimeMillis();
        if (m522a()) {
            PopupLog.m444a(f67340a, "脚本模糊");
            return m513b(context, bitmap, i, i2, f);
        }
        PopupLog.m444a(f67340a, "快速模糊");
        return m511c(context, bitmap, i, i2, f);
    }

    @TargetApi(17)
    /* renamed from: b */
    public static Bitmap m513b(Context context, Bitmap bitmap, int i, int i2, float f) {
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
            PopupLog.m434c(f67340a, "脚本模糊失败，转fastBlur");
            return m511c(context, bitmap, i, i2, f);
        }
        scriptIntrinsicBlur.setRadius(m521a(f, 0.0f, 20.0f));
        scriptIntrinsicBlur.setInput(createFromBitmap);
        scriptIntrinsicBlur.forEach(createTyped);
        createTyped.copyTo(bitmap);
        create.destroy();
        createFromBitmap.destroy();
        createTyped.destroy();
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, i, i2, true);
        bitmap.recycle();
        long currentTimeMillis = System.currentTimeMillis() - f67342c;
        if (BasePopupWindow.DEBUG) {
            m512b(context, "模糊用时：【" + currentTimeMillis + "ms】");
        }
        PopupLog.m444a(f67340a, "模糊用时：【" + currentTimeMillis + "ms】");
        return createScaledBitmap;
    }

    /* renamed from: c */
    public static Bitmap m511c(Context context, Bitmap bitmap, int i, int i2, float f) {
        Bitmap a;
        if (bitmap == null || bitmap.isRecycled() || (a = C21684b.m508a(bitmap, (int) m521a(f, 0.0f, 20.0f), false)) == null || a.isRecycled()) {
            return null;
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(a, i, i2, true);
        long currentTimeMillis = System.currentTimeMillis() - f67342c;
        if (BasePopupWindow.DEBUG) {
            m512b(context, "模糊用时：【" + currentTimeMillis + "ms】");
        }
        PopupLog.m444a(f67340a, "模糊用时：【" + currentTimeMillis + "ms】");
        return createScaledBitmap;
    }

    /* renamed from: a */
    public static Bitmap m514a(View view, boolean z) {
        return m515a(view, 1.0f, z);
    }

    /* renamed from: a */
    public static Bitmap m515a(View view, float f, boolean z) {
        if (view == null || view.getWidth() <= 0 || view.getHeight() <= 0) {
            PopupLog.m434c("getViewBitmap  >>  宽或者高为空", new Object[0]);
            return null;
        }
        if (f67341b <= 0) {
            f67341b = m520a(view.getContext());
        }
        PopupLog.m446a((Object) ("模糊原始图像分辨率 [" + view.getWidth() + " x " + view.getHeight() + "]"));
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
            if (z && f67341b > 0 && Build.VERSION.SDK_INT >= 21 && (view.getContext() instanceof Activity)) {
                int statusBarColor = ((Activity) view.getContext()).getWindow().getStatusBarColor();
                Paint paint = new Paint(1);
                paint.setColor(statusBarColor);
                canvas.drawRect(new Rect(0, 0, view.getWidth(), f67341b), paint);
            }
            view.draw(canvas);
            PopupLog.m446a((Object) ("模糊缩放图像分辨率 [" + createBitmap.getWidth() + " x " + createBitmap.getHeight() + "]"));
            return createBitmap;
        } catch (OutOfMemoryError unused) {
            System.gc();
            return null;
        }
    }

    /* renamed from: a */
    public static float m521a(float f, float f2, float f3) {
        return Math.max(f2, Math.min(f, f3));
    }

    /* renamed from: a */
    private static int m520a(Context context) {
        int identifier;
        if (context != null && (identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android")) > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m512b(final Context context, final String str) {
        if (Looper.myLooper() != null && Looper.myLooper() == Looper.getMainLooper()) {
            Toast.makeText(context.getApplicationContext(), str, 0).show();
        } else if (context instanceof Activity) {
            ((Activity) context).runOnUiThread(new Runnable() { // from class: razerdp.blur.a.1
                @Override // java.lang.Runnable
                public void run() {
                    C21681a.m512b(context, str);
                }
            });
        }
    }
}
