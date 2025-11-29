package com.blankj.utilcode.util;

import android.graphics.drawable.Drawable;
import androidx.annotation.DrawableRes;
import androidx.annotation.RawRes;
import androidx.core.content.ContextCompat;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.Collections;
import java.util.List;

/* renamed from: com.blankj.utilcode.util.ap */
/* loaded from: classes.dex */
public final class ResourceUtils {

    /* renamed from: a */
    private static final int f12622a = 8192;

    private ResourceUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static Drawable m30554a(@DrawableRes int i) {
        return ContextCompat.m39737a(C1973bg.m29992a(), i);
    }

    /* renamed from: a */
    public static int m30552a(String str) {
        return C1973bg.m29992a().getResources().getIdentifier(str, "id", C1973bg.m29992a().getPackageName());
    }

    /* renamed from: b */
    public static int m30548b(String str) {
        return C1973bg.m29992a().getResources().getIdentifier(str, "string", C1973bg.m29992a().getPackageName());
    }

    /* renamed from: c */
    public static int m30544c(String str) {
        return C1973bg.m29992a().getResources().getIdentifier(str, TtmlNode.f19485z, C1973bg.m29992a().getPackageName());
    }

    /* renamed from: d */
    public static int m30542d(String str) {
        return C1973bg.m29992a().getResources().getIdentifier(str, "dimen", C1973bg.m29992a().getPackageName());
    }

    /* renamed from: e */
    public static int m30541e(String str) {
        return C1973bg.m29992a().getResources().getIdentifier(str, "drawable", C1973bg.m29992a().getPackageName());
    }

    /* renamed from: f */
    public static int m30540f(String str) {
        return C1973bg.m29992a().getResources().getIdentifier(str, "mipmap", C1973bg.m29992a().getPackageName());
    }

    /* renamed from: g */
    public static int m30539g(String str) {
        return C1973bg.m29992a().getResources().getIdentifier(str, TtmlNode.f19469j, C1973bg.m29992a().getPackageName());
    }

    /* renamed from: h */
    public static int m30538h(String str) {
        return C1973bg.m29992a().getResources().getIdentifier(str, TtmlNode.f19467h, C1973bg.m29992a().getPackageName());
    }

    /* renamed from: i */
    public static int m30537i(String str) {
        return C1973bg.m29992a().getResources().getIdentifier(str, "anim", C1973bg.m29992a().getPackageName());
    }

    /* renamed from: j */
    public static int m30536j(String str) {
        return C1973bg.m29992a().getResources().getIdentifier(str, "menu", C1973bg.m29992a().getPackageName());
    }

    /* renamed from: a */
    public static boolean m30551a(String str, String str2) {
        try {
            String[] list = C1973bg.m29992a().getAssets().list(str);
            if (list == null || list.length <= 0) {
                return UtilsBridge.m29923a(str2, C1973bg.m29992a().getAssets().open(str));
            }
            boolean z = true;
            for (String str3 : list) {
                z &= m30551a(str + "/" + str3, str2 + "/" + str3);
            }
            return z;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: k */
    public static String m30535k(String str) {
        return m30547b(str, (String) null);
    }

    /* renamed from: b */
    public static String m30547b(String str, String str2) {
        try {
            byte[] a = UtilsBridge.m29932a(C1973bg.m29992a().getAssets().open(str));
            if (a == null) {
                return "";
            }
            if (UtilsBridge.m29853o(str2)) {
                return new String(a);
            }
            try {
                return new String(a, str2);
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
                return "";
            }
        } catch (IOException e2) {
            e2.printStackTrace();
            return "";
        }
    }

    /* renamed from: l */
    public static List<String> m30534l(String str) {
        return m30543c(str, "");
    }

    /* renamed from: c */
    public static List<String> m30543c(String str, String str2) {
        try {
            return UtilsBridge.m29931a(C1973bg.m29992a().getResources().getAssets().open(str), str2);
        } catch (IOException e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    /* renamed from: a */
    public static boolean m30553a(@RawRes int i, String str) {
        return UtilsBridge.m29923a(str, C1973bg.m29992a().getResources().openRawResource(i));
    }

    /* renamed from: b */
    public static String m30550b(@RawRes int i) {
        return m30549b(i, (String) null);
    }

    /* renamed from: b */
    public static String m30549b(@RawRes int i, String str) {
        byte[] a = UtilsBridge.m29932a(C1973bg.m29992a().getResources().openRawResource(i));
        if (a == null) {
            return null;
        }
        if (UtilsBridge.m29853o(str)) {
            return new String(a);
        }
        try {
            return new String(a, str);
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: c */
    public static List<String> m30546c(@RawRes int i) {
        return m30545c(i, "");
    }

    /* renamed from: c */
    public static List<String> m30545c(@RawRes int i, String str) {
        return UtilsBridge.m29931a(C1973bg.m29992a().getResources().openRawResource(i), str);
    }
}
