package tencent.p670uq;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import tencent.p703vs.C5964j;
import tencent.p732wq.ICacheManager;
import tencent.p768y0.ActivityC6903p;
import tencent.p825zq.IPlayerManager;

/* renamed from: tencent.uq.d */
/* loaded from: classes.dex */
public final class C5659d {

    /* renamed from: a */
    public static Class<? extends ICacheManager> f21570a;

    /* renamed from: b */
    public static Class<? extends IPlayerManager> f21571b;

    /* renamed from: a */
    public static Bitmap m3003a(File file, int i, int i2) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        int i3 = 1;
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(file.getAbsolutePath(), options);
        int i4 = options.outHeight;
        int i5 = options.outWidth;
        if (i4 > i2 || i5 > i) {
            int i6 = i4 / 2;
            int i7 = i5 / 2;
            while (i6 / i3 >= i2 && i7 / i3 >= i) {
                i3 *= 2;
            }
        }
        options.inSampleSize = i3;
        options.inJustDecodeBounds = false;
        Bitmap decodeFile = BitmapFactory.decodeFile(file.getAbsolutePath(), options);
        int attributeInt = new ExifInterface(file.getAbsolutePath()).getAttributeInt("Orientation", 0);
        Matrix matrix = new Matrix();
        if (attributeInt == 6) {
            matrix.postRotate(90.0f);
        } else if (attributeInt == 3) {
            matrix.postRotate(180.0f);
        } else if (attributeInt == 8) {
            matrix.postRotate(270.0f);
        }
        return Bitmap.createBitmap(decodeFile, 0, 0, decodeFile.getWidth(), decodeFile.getHeight(), matrix, true);
    }

    /* renamed from: b */
    public static final int m3002b(Context context, String str) {
        return context.getResources().getDimensionPixelSize(context.getResources().getIdentifier(str, "dimen", "android"));
    }

    /* renamed from: c */
    public static final List<View> m3001c(View view) {
        C5964j.m2152f(view, "$this$children");
        ArrayList arrayList = new ArrayList();
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                arrayList.add(childAt);
                C5964j.m2156b(childAt, "child");
                arrayList.addAll(m3001c(childAt));
            }
        }
        return arrayList;
    }

    /* renamed from: d */
    public static final ViewGroup m3000d(ActivityC6903p pVar) {
        C5964j.m2152f(pVar, "$this$contentView");
        C5964j.m2152f(pVar, "$this$decorView");
        Window window = pVar.getWindow();
        ViewGroup viewGroup = (ViewGroup) (window != null ? window.getDecorView() : null);
        if (viewGroup != null) {
            return (ViewGroup) viewGroup.findViewById(16908290);
        }
        return null;
    }

    /* renamed from: e */
    public static final int m2999e(int i) {
        Resources system = Resources.getSystem();
        C5964j.m2154d(system, "Resources.getSystem()");
        return (int) TypedValue.applyDimension(1, i, system.getDisplayMetrics());
    }

    /* renamed from: f */
    public static final boolean m2998f(Context context) {
        C5964j.m2152f(context, "$this$landscape");
        Resources resources = context.getResources();
        C5964j.m2156b(resources, "resources");
        return resources.getConfiguration().orientation == 2;
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0054: MOVE  (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:20:0x0054 */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0057 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.String m2997g(java.lang.String r4) {
        /*
            r0 = 0
            java.lang.Runtime r1 = java.lang.Runtime.getRuntime()     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L43
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L43
            r2.<init>()     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L43
            java.lang.String r3 = "getprop "
            r2.append(r3)     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L43
            r2.append(r4)     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L43
            java.lang.String r4 = r2.toString()     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L43
            java.lang.Process r4 = r1.exec(r4)     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L43
            java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L43
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L43
            java.lang.String r3 = "p"
            tencent.p703vs.C5964j.m2156b(r4, r3)     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L43
            java.io.InputStream r4 = r4.getInputStream()     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L43
            r2.<init>(r4)     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L43
            r4 = 1024(0x400, float:1.435E-42)
            r1.<init>(r2, r4)     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L43
            java.lang.String r4 = r1.readLine()     // Catch: java.io.IOException -> L3f java.lang.Throwable -> L53
            r1.close()     // Catch: java.io.IOException -> L3f java.lang.Throwable -> L53
            r1.close()     // Catch: java.io.IOException -> L3a
            goto L3e
        L3a:
            r0 = move-exception
            r0.printStackTrace()
        L3e:
            return r4
        L3f:
            r4 = move-exception
            goto L45
        L41:
            r4 = move-exception
            goto L55
        L43:
            r4 = move-exception
            r1 = r0
        L45:
            r4.printStackTrace()     // Catch: java.lang.Throwable -> L53
            if (r1 == 0) goto L52
            r1.close()     // Catch: java.io.IOException -> L4e
            goto L52
        L4e:
            r4 = move-exception
            r4.printStackTrace()
        L52:
            return r0
        L53:
            r4 = move-exception
            r0 = r1
        L55:
            if (r0 == 0) goto L5f
            r0.close()     // Catch: java.io.IOException -> L5b
            goto L5f
        L5b:
            r0 = move-exception
            r0.printStackTrace()
        L5f:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p670uq.C5659d.m2997g(java.lang.String):java.lang.String");
    }

    /* renamed from: h */
    public static final View m2996h(ActivityC6903p pVar) {
        C5964j.m2152f(pVar, "$this$rootView");
        ViewGroup d = m3000d(pVar);
        if (d != null) {
            return d.getChildAt(0);
        }
        return null;
    }

    /* renamed from: i */
    public static final void m2995i(ActivityC6903p pVar, boolean z) {
        View decorView;
        C5964j.m2152f(pVar, "$this$setStatusBarSystemUiFlagWithLight");
        Window window = pVar.getWindow();
        if (window != null && (decorView = window.getDecorView()) != null) {
            decorView.setSystemUiVisibility(z ? 9472 : 1280);
        }
    }

    /* renamed from: j */
    public static final void m2994j(ActivityC6903p pVar, boolean z, boolean z2) {
        View decorView;
        C5964j.m2152f(pVar, "$this$setSystemUiFlagWithLight");
        Window window = pVar.getWindow();
        if (window != null && (decorView = window.getDecorView()) != null) {
            int i = z ? 9984 : 1792;
            if (z2) {
                i |= 16;
            }
            decorView.setSystemUiVisibility(i);
        }
    }

    /* renamed from: k */
    public static final void m2993k(ActivityC6903p pVar) {
        C5964j.m2152f(pVar, "$this$statusBarTransparent");
        if (Build.VERSION.SDK_INT >= 29) {
            Window window = pVar.getWindow();
            C5964j.m2156b(window, "window");
            window.setStatusBarContrastEnforced(false);
        }
        Window window2 = pVar.getWindow();
        C5964j.m2156b(window2, "window");
        window2.setStatusBarColor(0);
    }
}
