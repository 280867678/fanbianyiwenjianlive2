package com.slzhibo.library.ui.view.widget.pop.blur;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build.VERSION;
import android.os.Looper;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RSIllegalArgumentException;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.view.View;
import android.widget.Toast;
import com.slzhibo.library.ui.view.widget.pop.util.log.PopupLog;

public class BlurHelper {
    private static final String TAG = "BlurHelper";
    private static long startTime;

    public static boolean renderScriptSupported() {
        return VERSION.SDK_INT > 17;
    }

    public static Bitmap blur(Context context, View view, float f, float f2) {
        return blur(context, view, f, f2, true);
    }

    public static Bitmap blur(Context context, View view, float f, float f2, boolean z) {
        return blur(context, view, f, f2, z, 0, 0);
    }

    public static Bitmap blur(Context context, View view, float f, float f2, boolean z, int i, int i2) {
        return blur(context, getViewBitmap(view, f, z, i, i2), view.getWidth(), view.getHeight(), f2);
    }

    public static Bitmap blur(Context context, Bitmap bitmap, int i, int i2, float f) {
        startTime = System.currentTimeMillis();
        boolean renderScriptSupported = renderScriptSupported();
        String str = TAG;
        if (renderScriptSupported) {
            PopupLog.i(str, "脚本模糊");
            return scriptBlur(context, bitmap, i, i2, f);
        }
        PopupLog.i(str, "快速模糊");
        return fastBlur(context, bitmap, i, i2, f);
    }

    @TargetApi(17)
    public static Bitmap scriptBlur(Context context, Bitmap bitmap, int i, int i2, float f) {
        ScriptIntrinsicBlur scriptIntrinsicBlur = null;
        if (bitmap != null) {
            if (!bitmap.isRecycled()) {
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
                String str = TAG;
                if (scriptIntrinsicBlur == null) {
                    PopupLog.e(str, "脚本模糊失败，转fastBlur");
                    return fastBlur(context, bitmap, i, i2, f);
                }
                scriptIntrinsicBlur.setRadius(range(f, 0.0f, 20.0f));
                scriptIntrinsicBlur.setInput(createFromBitmap);
                scriptIntrinsicBlur.forEach(createTyped);
                createTyped.copyTo(bitmap);
                create.destroy();
                createFromBitmap.destroy();
                createTyped.destroy();
                i = Bitmap.createScaledBitmap(bitmap, i, i2, true);
                bitmap.recycle();
                i2 = System.currentTimeMillis() - startTime;
                String str2 = "ms】";
                String str3 = "模糊用时：【";
                if (PopupLog.isOpenLog() != null) {
                    bitmap = new StringBuilder();
                    bitmap.append(str3);
                    bitmap.append(i2);
                    bitmap.append(str2);
                    toast(context, bitmap.toString());
                }
                context = new Object[1];
                bitmap = new StringBuilder();
                bitmap.append(str3);
                bitmap.append(i2);
                bitmap.append(str2);
                context[0] = bitmap.toString();
                PopupLog.i(str, context);
                return i;
            }
        }
        return null;
    }

    public static Bitmap fastBlur(Context context, Bitmap bitmap, int i, int i2, float f) {
        if (bitmap != null) {
            if (!bitmap.isRecycled()) {
                bitmap = FastBlur.doBlur(bitmap, (int) range(f, 0.0f, 20.0f), false);
                if (bitmap != null) {
                    if (bitmap.isRecycled() == null) {
                        bitmap = Bitmap.createScaledBitmap(bitmap, i, i2, true);
                        i = System.currentTimeMillis() - startTime;
                        String str = "ms】";
                        String str2 = "模糊用时：【";
                        if (PopupLog.isOpenLog()) {
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append(str2);
                            stringBuilder.append(i);
                            stringBuilder.append(str);
                            toast(context, stringBuilder.toString());
                        }
                        context = new Object[1];
                        f = new StringBuilder();
                        f.append(str2);
                        f.append(i);
                        f.append(str);
                        context[0] = f.toString();
                        PopupLog.i(TAG, context);
                        return bitmap;
                    }
                }
            }
        }
        return null;
    }

    public static Bitmap getViewBitmap(View view, boolean z) {
        return getViewBitmap(view, 1.0f, z, 0, 0);
    }

    public static android.graphics.Bitmap getViewBitmap(android.view.View r19, float r20, boolean r21, int r22, int r23) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = r19;
        r1 = r20;
        r2 = r22;
        r3 = r23;
        r4 = 0;
        r5 = 0;
        if (r0 == 0) goto L_0x0107;
    L_0x000c:
        r6 = r19.getWidth();
        if (r6 <= 0) goto L_0x0107;
    L_0x0012:
        r6 = r19.getHeight();
        if (r6 > 0) goto L_0x001a;
    L_0x0018:
        goto L_0x0107;
    L_0x001a:
        r6 = com.slzhibo.library.ui.view.widget.pop.util.PopupUiUtils.getStatusBarHeight();
        r7 = new java.lang.StringBuilder;
        r7.<init>();
        r8 = "模糊原始图像分辨率 [";
        r7.append(r8);
        r8 = r19.getWidth();
        r7.append(r8);
        r8 = " x ";
        r7.append(r8);
        r9 = r19.getHeight();
        r7.append(r9);
        r9 = "]";
        r7.append(r9);
        r7 = r7.toString();
        com.slzhibo.library.ui.view.widget.pop.util.log.PopupLog.i(r7);
        r7 = r19.getWidth();	 Catch:{ OutOfMemoryError -> 0x0103 }
        r7 = (float) r7;	 Catch:{ OutOfMemoryError -> 0x0103 }
        r7 = r7 * r1;	 Catch:{ OutOfMemoryError -> 0x0103 }
        r7 = (int) r7;	 Catch:{ OutOfMemoryError -> 0x0103 }
        r10 = r19.getHeight();	 Catch:{ OutOfMemoryError -> 0x0103 }
        r10 = (float) r10;	 Catch:{ OutOfMemoryError -> 0x0103 }
        r10 = r10 * r1;	 Catch:{ OutOfMemoryError -> 0x0103 }
        r10 = (int) r10;	 Catch:{ OutOfMemoryError -> 0x0103 }
        r11 = android.graphics.Bitmap.Config.ARGB_8888;	 Catch:{ OutOfMemoryError -> 0x0103 }
        r4 = android.graphics.Bitmap.createBitmap(r7, r10, r11);	 Catch:{ OutOfMemoryError -> 0x0103 }
        r7 = new android.graphics.Canvas;
        r7.<init>(r4);
        r10 = new android.graphics.Matrix;
        r10.<init>();
        r10.preScale(r1, r1);
        r7.setMatrix(r10);
        r10 = r19.getBackground();
        if (r10 != 0) goto L_0x007d;
    L_0x0073:
        r10 = "#FAFAFA";
        r10 = android.graphics.Color.parseColor(r10);
        r7.drawColor(r10);
        goto L_0x0080;
    L_0x007d:
        r10.draw(r7);
    L_0x0080:
        if (r21 == 0) goto L_0x00b5;
    L_0x0082:
        if (r6 <= 0) goto L_0x00b5;
    L_0x0084:
        r10 = android.os.Build.VERSION.SDK_INT;
        r11 = 21;
        if (r10 < r11) goto L_0x00b5;
    L_0x008a:
        r10 = r19.getContext();
        r10 = r10 instanceof android.app.Activity;
        if (r10 == 0) goto L_0x00b5;
    L_0x0092:
        r10 = r19.getContext();
        r10 = (android.app.Activity) r10;
        r10 = r10.getWindow();
        r10 = r10.getStatusBarColor();
        r11 = new android.graphics.Paint;
        r12 = 1;
        r11.<init>(r12);
        r11.setColor(r10);
        r10 = new android.graphics.Rect;
        r12 = r19.getWidth();
        r10.<init>(r5, r5, r12, r6);
        r7.drawRect(r10, r11);
    L_0x00b5:
        r0.draw(r7);
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r5 = "模糊缩放图像分辨率 [";
        r0.append(r5);
        r5 = r4.getWidth();
        r0.append(r5);
        r0.append(r8);
        r5 = r4.getHeight();
        r0.append(r5);
        r0.append(r9);
        r0 = r0.toString();
        com.slzhibo.library.ui.view.widget.pop.util.log.PopupLog.i(r0);
        if (r2 > 0) goto L_0x00e1;
    L_0x00df:
        if (r3 <= 0) goto L_0x0102;
    L_0x00e1:
        r0 = (float) r2;
        r0 = r0 * r1;
        r13 = (int) r0;
        r0 = (float) r3;
        r0 = r0 * r1;
        r14 = (int) r0;
        r0 = r4.getWidth();	 Catch:{ Exception -> 0x00ff }
        r15 = r0 - r13;	 Catch:{ Exception -> 0x00ff }
        r0 = r4.getHeight();	 Catch:{ Exception -> 0x00ff }
        r16 = r0 - r14;	 Catch:{ Exception -> 0x00ff }
        r17 = 0;	 Catch:{ Exception -> 0x00ff }
        r18 = 0;	 Catch:{ Exception -> 0x00ff }
        r12 = r4;	 Catch:{ Exception -> 0x00ff }
        r4 = android.graphics.Bitmap.createBitmap(r12, r13, r14, r15, r16, r17, r18);	 Catch:{ Exception -> 0x00ff }
        goto L_0x0102;
    L_0x00ff:
        java.lang.System.gc();
    L_0x0102:
        return r4;
    L_0x0103:
        java.lang.System.gc();
        return r4;
    L_0x0107:
        r0 = new java.lang.Object[r5];
        r1 = "getViewBitmap  >>  宽或者高为空";
        com.slzhibo.library.ui.view.widget.pop.util.log.PopupLog.e(r1, r0);
        return r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.pop.blur.BlurHelper.getViewBitmap(android.view.View, float, boolean, int, int):android.graphics.Bitmap");
    }

    public static float range(float f, float f2, float f3) {
        return Math.max(f2, Math.min(f, f3));
    }

    private static void toast(final Context context, final String str) {
        if (Looper.myLooper() != null) {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                Toast.makeText(context.getApplicationContext(), str, 0).show();
                return;
            }
        }
        if (context instanceof Activity) {
            ((Activity) context).runOnUiThread(new Runnable() {
                public void run() {
                    BlurHelper.toast(context, str);
                }
            });
        }
    }
}
