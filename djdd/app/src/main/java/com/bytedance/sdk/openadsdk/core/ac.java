package com.bytedance.sdk.openadsdk.core;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import android.widget.ImageView;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.HashSet;

/* compiled from: WebViewTweaker.java */
/* loaded from: classes.dex */
public class ac {

    /* renamed from: a  reason: collision with root package name */
    private static final boolean f1932a;

    /* renamed from: b  reason: collision with root package name */
    private static final boolean f1933b;

    /* renamed from: c  reason: collision with root package name */
    private static int f1934c;

    /* renamed from: d  reason: collision with root package name */
    private static int f1935d;

    /* renamed from: e  reason: collision with root package name */
    private static int f1936e;

    /* renamed from: f  reason: collision with root package name */
    private static Handler f1937f;

    /* renamed from: g  reason: collision with root package name */
    private static final HashSet<String> f1938g;

    /* renamed from: h  reason: collision with root package name */
    private static final HashSet<String> f1939h;

    static {
        f1932a = Build.VERSION.SDK_INT >= 16 && aa.e();
        f1933b = a();
        f1934c = -1;
        f1935d = -1;
        f1936e = -1;
        f1937f = null;
        HashSet<String> hashSet = new HashSet<>();
        hashSet.add(m1257("\ue627쌴晍ﾨ\ue62a쌨昬ﾼ\ue657썙昽ￍ").intern());
        hashSet.add(m1257("\ue627쌴晍ﾨ\ue62a쌨昬ﾼ\ue657썙昽ￍ\ue62a").intern());
        hashSet.add(m1257("\ue627쌴晍ﾨ\ue62a쌨昬ﾼ\ue657썙显ￊ\ue62b").intern());
        hashSet.add(m1257("\ue627쌴晍ﾨ\ue62a쌨昬ﾪ\ue657썙显ￊ\ue62b").intern());
        hashSet.add(m1257("\ue627쌴晍ﾨ\ue62a쌨昬ﾼ\ue657썘昹ￏ\ue62b").intern());
        hashSet.add(m1257("\ue627쌴晍ﾨ\ue62a쌨昬ﾪ\ue657썘昹ￏ\ue62b").intern());
        f1938g = hashSet;
        HashSet<String> hashSet2 = new HashSet<>();
        hashSet2.add(m1257("\ue635쌵晉\uffdf\ue639썘昹ￊ").intern());
        hashSet2.add(m1257("\ue635쌵晉\uffdf\ue621썙昴ￎ\ue62a").intern());
        hashSet2.add(m1257("\ue635쌵晉\uffdf\ue621썙昴ￎ\ue629").intern());
        hashSet2.add(m1257("\ue635쌵晉\uffdf\ue621썙昴ￏ\ue628").intern());
        hashSet2.add(m1257("\ue635쌵晉\uffdf\ue621썙昴ￏ\ue629").intern());
        hashSet2.add(m1257("\ue635쌵晉\uffdf\ue639썙昴ￆ\ue629").intern());
        f1939h = hashSet2;
    }

    public static void a(Context context, WebView webView) {
        if (context != null && webView != null && (context instanceof Activity)) {
            Activity activity = (Activity) context;
            if (activity.isFinishing()) {
                try {
                    webView.loadUrl(m1257("\ue60e쌃晣ﾊ\ue61b썛普ﾓ\ue60e쌏晧").intern());
                    if (f1936e > 0) {
                        View rootView = webView.getRootView();
                        if (rootView instanceof ViewGroup) {
                            View childAt = ((ViewGroup) rootView).getChildAt(0);
                            childAt.setDrawingCacheEnabled(true);
                            Bitmap createBitmap = Bitmap.createBitmap(childAt.getDrawingCache());
                            childAt.setDrawingCacheEnabled(false);
                            ImageView imageView = new ImageView(activity);
                            imageView.setImageBitmap(createBitmap);
                            imageView.setVisibility(0);
                            ((ViewGroup) rootView).addView(imageView, new ViewGroup.LayoutParams(-1, -1));
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    /* renamed from: ًًًٌٌٌَُِّْٜٟٕٕٟٟٕٕٖٞٞٛٛٝ٘ٚٝٞٛٞٛٓٛٗٝٞٝٙ٘  reason: not valid java name and contains not printable characters */
    private static String m1257(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 58991));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 50017));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 26124));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًٌٍٍَُُُِّْْٕٖٜٖٟٟٟٟٟٙٛٝٛٚٞٚ٘٘ٗٓٔٝٚٙٔ  reason: not valid java name and contains not printable characters */
    private static int m1258(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1733013061;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    private static boolean a() {
        if (!f1932a) {
            if (Build.VERSION.SDK_INT == 16) {
                if (m1257("\ue635쌵晉\uffdf\ue621썔").intern().equals(Build.MODEL)) {
                }
            }
            return false;
        }
        return true;
    }

    public static void a(WebView webView) {
        if (webView != null) {
            webView.setWebChromeClient(null);
            webView.setWebViewClient(null);
            ViewParent parent = webView.getParent();
            if (parent != null && (parent instanceof ViewGroup)) {
                ((ViewGroup) parent).removeView(webView);
            }
            webView.removeAllViews();
            try {
                webView.destroy();
            } catch (Throwable unused) {
            }
        }
    }
}
