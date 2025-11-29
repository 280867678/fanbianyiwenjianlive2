package com.blankj.utilcode.util;

import android.graphics.drawable.Drawable;
import androidx.annotation.DrawableRes;
import androidx.annotation.RawRes;
import androidx.core.content.c;
import com.google.android.exoplayer2.text.ttml.b;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.Collections;
import java.util.List;

/* compiled from: ResourceUtils.java */
/* loaded from: classes.dex */
public final class q0 {

    /* renamed from: a  reason: collision with root package name */
    private static final int f3618a = 8192;

    private q0() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static Drawable a(@DrawableRes int i) {
        return c.c(g1.a(), i);
    }

    public static int b(String str) {
        return g1.a().getResources().getIdentifier(str, b.K, g1.a().getPackageName());
    }

    public static int c(String str) {
        return g1.a().getResources().getIdentifier(str, "dimen", g1.a().getPackageName());
    }

    public static int d(String str) {
        return g1.a().getResources().getIdentifier(str, "drawable", g1.a().getPackageName());
    }

    public static int e(String str) {
        return g1.a().getResources().getIdentifier(str, "id", g1.a().getPackageName());
    }

    public static int f(String str) {
        return g1.a().getResources().getIdentifier(str, b.u, g1.a().getPackageName());
    }

    public static int g(String str) {
        return g1.a().getResources().getIdentifier(str, "menu", g1.a().getPackageName());
    }

    public static int h(String str) {
        return g1.a().getResources().getIdentifier(str, "mipmap", g1.a().getPackageName());
    }

    public static int i(String str) {
        return g1.a().getResources().getIdentifier(str, "string", g1.a().getPackageName());
    }

    public static int j(String str) {
        return g1.a().getResources().getIdentifier(str, b.s, g1.a().getPackageName());
    }

    public static List<String> k(String str) {
        return b(str, "");
    }

    public static String l(String str) {
        return c(str, (String) null);
    }

    public static int a(String str) {
        return g1.a().getResources().getIdentifier(str, "anim", g1.a().getPackageName());
    }

    public static List<String> b(String str, String str2) {
        try {
            return i1.a(g1.a().getResources().getAssets().open(str), str2);
        } catch (IOException e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    public static String c(String str, String str2) {
        try {
            byte[] b2 = i1.b(g1.a().getAssets().open(str));
            if (b2 == null) {
                return "";
            }
            if (i1.n(str2)) {
                return new String(b2);
            }
            try {
                return new String(b2, str2);
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
                return "";
            }
        } catch (IOException e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public static boolean a(String str, String str2) {
        try {
            String[] list = g1.a().getAssets().list(str);
            if (list == null || list.length <= 0) {
                return i1.a(str2, g1.a().getAssets().open(str));
            }
            boolean z = true;
            for (String str3 : list) {
                z &= a(str + "/" + str3, str2 + "/" + str3);
            }
            return z;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static List<String> b(@RawRes int i) {
        return b(i, "");
    }

    public static List<String> b(@RawRes int i, String str) {
        return i1.a(g1.a().getResources().openRawResource(i), str);
    }

    public static String c(@RawRes int i) {
        return c(i, (String) null);
    }

    public static boolean a(@RawRes int i, String str) {
        return i1.a(str, g1.a().getResources().openRawResource(i));
    }

    public static String c(@RawRes int i, String str) {
        byte[] b2 = i1.b(g1.a().getResources().openRawResource(i));
        if (b2 == null) {
            return null;
        }
        if (i1.n(str)) {
            return new String(b2);
        }
        try {
            return new String(b2, str);
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return "";
        }
    }
}
