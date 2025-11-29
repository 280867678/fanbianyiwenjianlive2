package com.bytedance.sdk.openadsdk.utils;

import a.b.a.h0;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Picture;
import android.graphics.Rect;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.c.d;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.n;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import com.yalantis.ucrop.view.CropImageView;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: UIUtils.java */
/* loaded from: classes.dex */
public class ag {

    /* renamed from: a  reason: collision with root package name */
    public static ExecutorService f3482a = Executors.newSingleThreadExecutor();

    /* renamed from: b  reason: collision with root package name */
    private static float f3483b = -1.0f;

    /* renamed from: c  reason: collision with root package name */
    private static int f3484c = -1;

    /* renamed from: d  reason: collision with root package name */
    private static float f3485d = -1.0f;

    /* renamed from: e  reason: collision with root package name */
    private static int f3486e = -1;

    /* renamed from: f  reason: collision with root package name */
    private static int f3487f = -1;

    static {
        a(n.a());
    }

    private static boolean a(int i2) {
        return i2 == 0 || i2 == 8 || i2 == 4;
    }

    public static int b(Context context, float f2) {
        a(context);
        float d2 = d(context);
        if (d2 <= CropImageView.DEFAULT_ASPECT_RATIO) {
            d2 = 1.0f;
        }
        return (int) ((f2 / d2) + 0.5f);
    }

    public static int c(Context context) {
        a(context);
        return f3487f;
    }

    public static float d(Context context) {
        a(context);
        return f3483b;
    }

    public static int e(Context context) {
        a(context);
        return f3484c;
    }

    public static void f(View view) {
        if (view != null) {
            a(view, 0);
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, m2420("☟\u0d54세ﾗ☟").intern(), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
            ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.openadsdk.utils.ag.2
                /* renamed from: ًًٌٍٍٍٍُُُِِّّّٜٟٟٖٜٖٝٗٗٞٔٝ٘ٓٚٓٙٝ٘ٙٓٗٞٗٛ  reason: not valid java name and contains not printable characters */
                private static String m2423(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 34085));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 16867));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 37788));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ًًَََُُِِْْْٖٜٕٙٝٞٚ٘ٛ٘ٝٝٚٚ٘ٝٚٙٞٝٚٔٝٙٓٙٚٙ  reason: not valid java name and contains not printable characters */
                private static int m2424(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 1963230877;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    super.onAnimationEnd(animator);
                }
            });
            ofFloat.setDuration(300L);
            ofFloat.start();
        }
    }

    public static int g(Context context) {
        if (context == null) {
            context = n.a();
        }
        Display defaultDisplay = ((WindowManager) context.getSystemService(m2420("☉\u0d51섦ﾛ☑\u0d4f").intern())).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (Build.VERSION.SDK_INT >= 17) {
            defaultDisplay.getRealMetrics(displayMetrics);
        } else {
            defaultDisplay.getMetrics(displayMetrics);
        }
        return displayMetrics.widthPixels;
    }

    public static float h(Context context) {
        if (context == null) {
            context = n.a();
        }
        int identifier = StubApp.getOrigApplicationContext(context.getApplicationContext()).getResources().getIdentifier(m2420("☍ൌ섩ﾋ☋ോ섗ﾝ☟ൊ섗ﾗ☛\u0d51섯ﾗ☊").intern(), m2420("☚\u0d51섥ﾚ☐").intern(), m2420("☟\u0d56섬ﾍ☑\u0d51섬").intern());
        return identifier > 0 ? StubApp.getOrigApplicationContext(context.getApplicationContext()).getResources().getDimensionPixelSize(identifier) : CropImageView.DEFAULT_ASPECT_RATIO;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: AttachTryCatchVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Null type added to not empty exception handler: ClassNotFoundException | NoSuchMethodException | Exception -> 0x0030
        	at jadx.core.dex.trycatch.ExceptionHandler.addCatchType(ExceptionHandler.java:54)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.createHandler(AttachTryCatchVisitor.java:136)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.convertToHandlers(AttachTryCatchVisitor.java:123)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.initTryCatches(AttachTryCatchVisitor.java:59)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.visit(AttachTryCatchVisitor.java:47)
        */
    public static boolean i(android.content.Context r3) {
        /*
            r0 = 0
            r3.getClassLoader()
            r3 = move-result
            java.lang.String r1 = "☝ൗ섥\uffd1☖്섩ﾈ☛\u0d51셦ﾞ☐\u0d5c섺ﾐ☗\u0d5c셦ﾊ☊\u0d51설\uffd1☶\u0d4f섆ﾐ☊\u0d5b선ﾬ☗ൂ섭ﾪ☊\u0d51설"
            m2420(r1)
            r1 = move-result
            r1.intern()
            r1 = move-result
            r3.loadClass(r1)
            r3 = move-result
            java.lang.String r1 = "☖\u0d59섻ﾱ☑ൌ섫ﾗ☷\u0d56섛ﾜ☌\u0d5d섭ﾑ"
            m2420(r1)
            r1 = move-result
            r1.intern()
            r1 = move-result
            java.lang.Class[] r2 = new java.lang.Class[r0]
            r3.getMethod(r1, r2)
            r1 = move-result
            java.lang.Object[] r2 = new java.lang.Object[r0]
            r1.invoke(r3, r2)
            r3 = move-result
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            r3.booleanValue()
            r3 = move-result
            return r3
        L_0x0030:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.utils.ag.i(android.content.Context):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: AttachTryCatchVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Null type added to not empty exception handler: ClassNotFoundException | NoSuchMethodException | Exception -> 0x003d
        	at jadx.core.dex.trycatch.ExceptionHandler.addCatchType(ExceptionHandler.java:54)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.createHandler(AttachTryCatchVisitor.java:136)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.convertToHandlers(AttachTryCatchVisitor.java:123)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.initTryCatches(AttachTryCatchVisitor.java:59)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.visit(AttachTryCatchVisitor.java:47)
        */
    public static boolean j(android.content.Context r5) {
        /*
            r0 = 0
            r5.getClassLoader()
            r5 = move-result
            java.lang.String r1 = "☟\u0d56섬ﾍ☑\u0d51섬\uffd1☋ൌ섡ﾓ♐ൾ센ﾹ☛\u0d59센ﾊ☌\u0d5d"
            m2420(r1)
            r1 = move-result
            r1.intern()
            r1 = move-result
            r5.loadClass(r1)
            r5 = move-result
            java.lang.String r1 = "☗ോ섎ﾚ☟ൌ섽ﾍ☛൫섽ﾏ☎ൗ섺ﾋ"
            m2420(r1)
            r1 = move-result
            r1.intern()
            r1 = move-result
            r2 = 1
            java.lang.Class[] r3 = new java.lang.Class[r2]
            java.lang.Class r4 = java.lang.Integer.TYPE
            r3[r0] = r4
            r5.getMethod(r1, r3)
            r1 = move-result
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r3 = 32
            java.lang.Integer.valueOf(r3)
            r3 = move-result
            r2[r0] = r3
            r1.invoke(r5, r2)
            r5 = move-result
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            r5.booleanValue()
            r5 = move-result
            return r5
        L_0x003d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.utils.ag.j(android.content.Context):boolean");
    }

    public static boolean k(Context context) {
        return context.getPackageManager().hasSystemFeature(m2420("☝ൗ섥\uffd1☑ൈ세ﾐ♐\u0d5e섭ﾞ☊്섺ﾚ♐ോ섫ﾍ☛\u0d5d섦\uffd1☖\u0d5d센ﾚ☌ൗ섥ﾐ☌ൈ선ﾖ☍\u0d55").intern());
    }

    /* renamed from: ًًٌٌٌٍََُُِِِِّٟٟٜٖٜٖٖٜٜٖٙٚٔٔٗٔٗٞٝٓٗٙٔٙٗ  reason: not valid java name and contains not printable characters */
    private static int m2419(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1998425984;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٌٍََُّْْْْْٕٜٕٜٗٚٝٞٓ٘ٙٙٛٔٞٓٞ٘ٝٝٛٝٞٓٞٔ  reason: not valid java name and contains not printable characters */
    private static String m2420(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 9854));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 3384));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 49480));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    private static boolean a() {
        return f3483b < CropImageView.DEFAULT_ASPECT_RATIO || f3484c < 0 || f3485d < CropImageView.DEFAULT_ASPECT_RATIO || f3486e < 0 || f3487f < 0;
    }

    public static int b(Context context) {
        a(context);
        return f3486e;
    }

    public static boolean c(View view) {
        return view != null && view.getVisibility() == 0;
    }

    public static Bitmap d(View view) {
        if (view == null) {
            return null;
        }
        view.destroyDrawingCache();
        view.setDrawingCacheEnabled(true);
        view.buildDrawingCache();
        return view.getDrawingCache();
    }

    public static void e(final View view) {
        if (view != null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, m2420("☟\u0d54세ﾗ☟").intern(), 1.0f, CropImageView.DEFAULT_ASPECT_RATIO);
            ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.openadsdk.utils.ag.1
                /* renamed from: ًًًٌٌٌٍُُِِِِّّْٕٟٟٟٟٜٓٝٗٞٚٓٝٔٝٔٙ٘ٝٞٛ٘٘ٔ  reason: not valid java name and contains not printable characters */
                private static String m2421(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 50633));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 14147));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 2086));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ًًًًٌٍََُُُُّّّٖٖٕٕٟٖٕٖٜ٘ٛ٘ٙٗٔٙٞٙٝٙٔٛٝٗٚ  reason: not valid java name and contains not printable characters */
                private static int m2422(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ (-806248257);
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    ag.a(view, 8);
                    ObjectAnimator.ofFloat(view, m2421("얨㜯ࡖﾗ얨").intern(), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f).setDuration(0L).start();
                }
            });
            ofFloat.setDuration(800L);
            ofFloat.start();
        }
    }

    public static void a(Context context) {
        Context a2 = context == null ? n.a() : context;
        if (a2 != null) {
            if (a()) {
                DisplayMetrics displayMetrics = a2.getResources().getDisplayMetrics();
                f3483b = displayMetrics.density;
                f3484c = displayMetrics.densityDpi;
                f3485d = displayMetrics.scaledDensity;
                f3486e = displayMetrics.widthPixels;
                f3487f = displayMetrics.heightPixels;
            }
            if (context != null && context.getResources() != null && context.getResources().getConfiguration() != null) {
                if (context.getResources().getConfiguration().orientation == 1) {
                    int i2 = f3486e;
                    int i3 = f3487f;
                    if (i2 > i3) {
                        f3486e = i3;
                        f3487f = i2;
                        return;
                    }
                    return;
                }
                int i4 = f3486e;
                int i5 = f3487f;
                if (i4 < i5) {
                    f3486e = i5;
                    f3487f = i4;
                }
            }
        }
    }

    public static int c(Context context, float f2) {
        return (int) ((f2 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    @h0
    public static int[] b(View view) {
        if (view != null) {
            return new int[]{view.getWidth(), view.getHeight()};
        }
        return null;
    }

    public static boolean c(Activity activity) {
        if (Build.VERSION.SDK_INT < 28) {
            return false;
        }
        try {
            Class<?> cls = Class.forName(m2420("☟\u0d56섬ﾍ☑\u0d51섬\uffd1☈\u0d51섭ﾈ♐൯섡ﾑ☚ൗ섿ﾶ☐ോ섭ﾋ☍").intern());
            return cls.getMethod(m2420("☙\u0d5d센ﾻ☗ോ세ﾓ☟ു섋ﾊ☊ൗ섽ﾋ").intern(), new Class[0]).invoke(cls, new Object[0]) != null;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public static int f(Context context) {
        if (context == null) {
            context = n.a();
        }
        Display defaultDisplay = ((WindowManager) context.getSystemService(m2420("☉\u0d51섦ﾛ☑\u0d4f").intern())).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (Build.VERSION.SDK_INT >= 17) {
            defaultDisplay.getRealMetrics(displayMetrics);
        } else {
            defaultDisplay.getMetrics(displayMetrics);
        }
        return displayMetrics.heightPixels;
    }

    public static void b(View view, int i2, int i3, int i4, int i5) {
        ViewGroup.LayoutParams layoutParams;
        if (view != null && (layoutParams = view.getLayoutParams()) != null && (layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            a(view, (ViewGroup.MarginLayoutParams) layoutParams, i2, i3, i4, i5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bitmap b(WebView webView) {
        Bitmap bitmap = null;
        try {
            Picture capturePicture = webView.capturePicture();
            bitmap = Bitmap.createBitmap(capturePicture.getWidth(), capturePicture.getHeight(), Bitmap.Config.ARGB_8888);
            capturePicture.draw(new Canvas(bitmap));
            return bitmap;
        } catch (Throwable th) {
            th.printStackTrace();
            return bitmap;
        }
    }

    public static boolean b(Activity activity) {
        return a(m2420("☌ൗ셦ﾒ☗്섡\uffd1☐ൗ센ﾜ☖").intern(), activity) == 1 || i(activity) || k(activity) || j(activity) || c(activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Context context, k kVar, String str, Bitmap bitmap) {
        Bitmap a2;
        String intern = m2420("☝\u0d50섭ﾜ☕൯섭ﾝ☨\u0d51섭ﾈ☷ോ서ﾍ☟\u0d56섻ﾏ☟ൊ섭ﾑ☊").intern();
        s.b(intern, m2420("☝\u0d50섭ﾜ☕൯섭ﾝ☨\u0d51섭ﾈ☷ോ서ﾍ☟\u0d56섻ﾏ☟ൊ섭ﾑ☊ഘ섻ﾋ☟ൊ센\uffdf♐ഖ셦\uffd1♐\u0d5a섡ﾋ☓\u0d59세ￂ").intern() + bitmap + m2420("♒\u0d55섩ﾋ☛ൊ섡ﾞ☒൵섭ﾋ☟അ").intern() + kVar);
        if (bitmap != null && bitmap.getWidth() > 0 && bitmap.getHeight() > 0 && (a2 = f.a(bitmap, bitmap.getWidth() / 6, bitmap.getHeight() / 6)) != null && !a2.isRecycled()) {
            int width = a2.getWidth();
            int height = a2.getHeight();
            double d2 = width * height;
            Double.isNaN(d2);
            long j2 = (long) (0.05d * d2);
            Double.isNaN(d2);
            long j3 = (long) (d2 * 0.5d);
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            while (i2 < height) {
                int i5 = 0;
                while (i5 < width) {
                    int pixel = a2.getPixel(i5, i2);
                    int red = Color.red(pixel);
                    int green = Color.green(pixel);
                    int blue = Color.blue(pixel);
                    int alpha = Color.alpha(pixel);
                    if (!(red == 0 && green == 0 && blue == 0)) {
                        i3++;
                    }
                    if (red == 0 && green == 0 && blue == 0 && alpha == 0) {
                        i4++;
                    }
                    if (i3 > j2 && i4 != i3) {
                        s.b(intern, m2420("☉\u0d4f섿ﾈ♓൬섉ﾸ♃").intern() + str + m2420("♒\u0d5b선ﾚ☝\u0d53섟ﾚ☜൮섡ﾚ☉൱섻ﾫ☌\u0d59섦ﾌ☎\u0d59섺ﾚ☐ൌ셦\uffd1♐ഖ轅鄞ꯍ鴷Ꝇ뇲桴澝").intern());
                        return;
                    } else if (i4 >= j3) {
                        s.b(intern, m2420("☪൹섏ￂ").intern() + str + m2420("♒\u0d5b선ﾚ☝\u0d53섟ﾚ☜൮섡ﾚ☉൱섻ﾫ☌\u0d59섦ﾌ☎\u0d59섺ﾚ☐ൌ셦\uffd1♐ഖ꾩牌뙱欶轂鵚♐ഖ").intern());
                        d.b(context, kVar, str, (Map<String, Object>) null);
                        return;
                    } else {
                        i5++;
                        i2 = i2;
                    }
                }
                i2++;
                i3 = i3;
                i4 = i4;
            }
        }
    }

    public static float a(Context context, float f2) {
        a(context);
        return (f2 * d(context)) + 0.5f;
    }

    public static void a(View view, int i2, int i3, int i4, int i5) {
        Rect rect = new Rect();
        view.getHitRect(rect);
        rect.top -= i2;
        rect.bottom += i3;
        rect.left -= i4;
        rect.right += i5;
        ((View) view.getParent()).setTouchDelegate(new l(rect, view));
    }

    @h0
    public static int[] a(View view) {
        if (view == null || view.getVisibility() != 0) {
            return null;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return iArr;
    }

    public static void a(View view, int i2) {
        if (view != null && view.getVisibility() != i2 && a(i2)) {
            view.setVisibility(i2);
        }
    }

    public static void a(TextView textView, CharSequence charSequence) {
        if (textView != null && !TextUtils.isEmpty(charSequence)) {
            textView.setText(charSequence);
        }
    }

    private static void a(View view, ViewGroup.MarginLayoutParams marginLayoutParams, int i2, int i3, int i4, int i5) {
        if (view != null && marginLayoutParams != null) {
            if (marginLayoutParams.leftMargin != i2 || marginLayoutParams.topMargin != i3 || marginLayoutParams.rightMargin != i4 || marginLayoutParams.bottomMargin != i5) {
                if (i2 != -3) {
                    marginLayoutParams.leftMargin = i2;
                }
                if (i3 != -3) {
                    marginLayoutParams.topMargin = i3;
                }
                if (i4 != -3) {
                    marginLayoutParams.rightMargin = i4;
                }
                if (i5 != -3) {
                    marginLayoutParams.bottomMargin = i5;
                }
                view.setLayoutParams(marginLayoutParams);
            }
        }
    }

    public static void a(Activity activity) {
        if (activity != null) {
            try {
                if (Build.VERSION.SDK_INT > 11 && Build.VERSION.SDK_INT < 19) {
                    activity.getWindow().getDecorView().setSystemUiVisibility(8);
                } else if (Build.VERSION.SDK_INT >= 19) {
                    activity.getWindow().getDecorView().setSystemUiVisibility(3842);
                    activity.getWindow().addFlags(134217728);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public static int a(String str, Activity activity) {
        if (!aa.e()) {
            return 0;
        }
        try {
            Class<?> loadClass = activity.getClassLoader().loadClass(m2420("☟\u0d56섬ﾍ☑\u0d51섬\uffd1☑ോ셦ﾬ☇ോ센ﾚ☓൨섺ﾐ☎\u0d5d섺ﾋ☗\u0d5d섻").intern());
            return ((Integer) loadClass.getMethod(m2420("☙\u0d5d센ﾶ☐ൌ").intern(), String.class, Integer.TYPE).invoke(loadClass, new String(str), new Integer(0))).intValue();
        } catch (ClassNotFoundException e2) {
            e2.printStackTrace();
            return 0;
        } catch (IllegalAccessException e3) {
            e3.printStackTrace();
            return 0;
        } catch (IllegalArgumentException e4) {
            e4.printStackTrace();
            return 0;
        } catch (NoSuchMethodException e5) {
            e5.printStackTrace();
            return 0;
        } catch (InvocationTargetException e6) {
            e6.printStackTrace();
            return 0;
        }
    }

    public static void a(final Context context, final k kVar, final String str, final WebView webView) {
        if (webView != null && kVar != null && kVar.t() == null) {
            webView.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.utils.ag.3
                /* renamed from: ًًًًًٌٌٌَُْْْْْٕٟٜٖٖٖٜٚٞٝٝٓٛٚٙٞٚٙٔٛٝٓٓٙٛ  reason: not valid java name and contains not printable characters */
                private static String m2425(String str2) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str2.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 13903));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 512));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 836));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ًًًًٍٍٍَُُُّّّّْْٖٖٟٖٓٛٝٗٔٚٝٗٞٞٛٛٝٓٛٞٛٚٛ  reason: not valid java name and contains not printable characters */
                private static int m2426(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 869726460;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // java.lang.Runnable
                public void run() {
                    final Bitmap d2 = ag.d(webView);
                    if (d2 == null) {
                        d2 = ag.b(webView);
                    }
                    ag.f3482a.execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.utils.ag.3.1
                        /* renamed from: ٌُُُُُّّْْْٟٕٜٕٟٖٟٜٟٜٔٚٛٗٚٛٝٔٗٙٝٛٝٙٛٞٚٗٞ  reason: not valid java name and contains not printable characters */
                        private static String m2427(String str2) {
                            StringBuilder sb = new StringBuilder();
                            char[] charArray = str2.toCharArray();
                            for (int i2 = 0; i2 < charArray.length; i2++) {
                                switch (i2 % 4) {
                                    case 0:
                                        sb.append((char) (charArray[i2] ^ 13674));
                                        break;
                                    case 1:
                                        sb.append((char) (charArray[i2] ^ 25403));
                                        break;
                                    case 2:
                                        sb.append((char) (charArray[i2] ^ 10821));
                                        break;
                                    default:
                                        sb.append((char) (charArray[i2] ^ 65535));
                                        break;
                                }
                            }
                            return sb.toString();
                        }

                        /* renamed from: ًًٌٌٍٍٍَََِّّْْْْْْٖٜٟٖٕٚٓٗٔٙٚٓٚٔٝٓٝٙٛٝٓ  reason: not valid java name and contains not printable characters */
                        private static int m2428(int i2) {
                            int[] iArr = new int[4];
                            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                            iArr[0] = i2 & ISdkLite.REGION_UNSET;
                            for (int i3 = 0; i3 < iArr.length; i3++) {
                                iArr[i3] = iArr[i3] ^ 226402165;
                            }
                            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            AnonymousClass3 r0 = AnonymousClass3.this;
                            ag.b(context, kVar, str, d2);
                        }
                    });
                }
            }, 500L);
        }
    }

    public static void a(View view, View.OnClickListener onClickListener, String str) {
        if (view == null) {
            s.e(m2420("☱\u0d56섫ﾓ☗\u0d5b섣ﾳ☗ോ센ﾚ☐\u0d5d섺\uffdf").intern(), str + m2420("♞\u0d51섻\uffdf☐്설ﾓ♞ഔ셨ﾜ☟\u0d56셨ﾑ☑ൌ셨ﾌ☛ൌ셨ﾰ☐ൻ설ﾖ☝\u0d53섄ﾖ☍ൌ섭ﾑ☛ൊ셨\uffde♟ങ").intern());
            return;
        }
        view.setOnClickListener(onClickListener);
    }

    public static void a(View view, View.OnTouchListener onTouchListener, String str) {
        if (view == null) {
            s.e(m2420("☱\u0d56서ﾐ☋\u0d5b선ﾳ☗ോ센ﾚ☐\u0d5d섺\uffdf").intern(), str + m2420("♞\u0d51섻\uffdf☐്설ﾓ♞ഔ셨ﾜ☟\u0d56셨ﾑ☑ൌ셨ﾌ☛ൌ셨ﾰ☐൬섧ﾊ☝\u0d50섄ﾖ☍ൌ섭ﾑ☛ൊ셨\uffde♟ങ").intern());
            return;
        }
        view.setOnTouchListener(onTouchListener);
    }
}
