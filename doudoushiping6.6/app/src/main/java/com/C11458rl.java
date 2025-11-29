package com;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.Base64;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.widget.TextView;
import arm.m9;
import com.amazonaws.services.p092s3.internal.Constants;
import com.android.volley.toolbox.C3132g;
import com.bumptech.glide.load.ImageHeaderParser;
import com.umeng.socialize.net.dplus.C16398a;
import com.umeng.socialize.net.utils.C16443b;
import com.umeng.socialize.p418c.C16310c;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.Signature;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.List;
import java.util.Locale;

/* compiled from: ۖۖۢۢۖۖۢۖۢۢۢۖۖۢۖۖۢۢۖۖۖۖۖۢۖۢۖۖۢۢ */
/* renamed from: com.rl */
/* loaded from: classes6.dex */
public final class C11458rl {

    /* renamed from: a */
    public static Method f39205a;

    /* renamed from: b */
    public static boolean f39206b;

    /* renamed from: c */
    public static Field f39207c;

    /* renamed from: d */
    public static boolean f39208d;

    /* renamed from: a */
    public static int m33513a(float f) {
        return (int) TypedValue.applyDimension(1, f, Resources.getSystem().getDisplayMetrics());
    }

    /* renamed from: a */
    public static int m33500a(List<ImageHeaderParser> list, InputStream inputStream, m9 m9Var) {
        if (inputStream == null) {
            return -1;
        }
        if (!inputStream.markSupported()) {
            inputStream = new C7709jB(inputStream, m9Var);
        }
        inputStream.mark(C16398a.f51302ai);
        int size = list.size();
        for (int i = 0; i < size; i++) {
            try {
                int a = ((AbstractC2027O) list.get(i)).mo55348a(inputStream, m9Var);
                if (a != -1) {
                    return a;
                }
            } finally {
                inputStream.reset();
            }
        }
        return -1;
    }

    /* renamed from: a */
    public static <T> T m33504a(T t) {
        if (t != null) {
            return t;
        }
        throw null;
    }

    /* renamed from: a */
    public static <T> T m33503a(T t, String str) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(str);
    }

    @SuppressLint({"NewApi", "MissingPermission", "HardwareIds"})
    /* renamed from: a */
    public static String m33511a(Context context) {
        String str = Build.SERIAL;
        if (m33501a(str)) {
            str = Settings.Secure.getString(context.getContentResolver(), C16443b.f51489a);
        }
        if (m33501a(str) && Build.VERSION.SDK_INT != 29) {
            str = Build.getSerial();
        }
        return (!m33501a(str) || Build.VERSION.SDK_INT == 29) ? str : ((TelephonyManager) context.getSystemService("phone")).getImei();
    }

    /* renamed from: a */
    public static String m33506a(C4490dd ddVar) {
        String b = ddVar.m55565b();
        String d = ddVar.m55562d();
        if (d == null) {
            return b;
        }
        return b + '?' + d;
    }

    /* renamed from: a */
    public static String m33499a(Locale locale) {
        return "zh".equals(locale.getLanguage()) ? "确定" : "Confirm";
    }

    /* renamed from: a */
    public static void m33508a(LayoutInflater layoutInflater, LayoutInflater.Factory2 factory2) {
        if (!f39208d) {
            try {
                Field declaredField = LayoutInflater.class.getDeclaredField("mFactory2");
                f39207c = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            f39208d = true;
        }
        Field field = f39207c;
        if (field != null) {
            try {
                field.set(layoutInflater, factory2);
            } catch (IllegalAccessException unused2) {
                String str = "forceSetFactory2 could not set the Factory2 on LayoutInflater " + layoutInflater + "; inflation may have unexpected results.";
            }
        }
    }

    /* renamed from: a */
    public static void m33507a(TextView textView, int i) {
        if (Build.VERSION.SDK_INT >= 23) {
            textView.setTextAppearance(i);
        } else {
            textView.setTextAppearance(textView.getContext(), i);
        }
    }

    /* renamed from: a */
    public static void m33502a(Object obj, StringBuilder sb) {
        String hexString;
        int lastIndexOf;
        if (obj == null) {
            hexString = Constants.f8361n;
        } else {
            String simpleName = obj.getClass().getSimpleName();
            if (simpleName.length() <= 0 && (lastIndexOf = (simpleName = obj.getClass().getName()).lastIndexOf(46)) > 0) {
                simpleName = simpleName.substring(lastIndexOf + 1);
            }
            sb.append(simpleName);
            sb.append('{');
            hexString = Integer.toHexString(System.identityHashCode(obj));
        }
        sb.append(hexString);
    }

    /* renamed from: a */
    public static void m33498a(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }

    /* renamed from: a */
    public static void m33497a(boolean z, String str) {
        if (!z) {
            throw new IllegalArgumentException(str);
        }
    }

    /* renamed from: a */
    public static boolean m33512a(int i, int i2) {
        return i != Integer.MIN_VALUE && i2 != Integer.MIN_VALUE && i <= 512 && i2 <= 384;
    }

    /* renamed from: a */
    public static boolean m33510a(Drawable drawable, int i) {
        if (Build.VERSION.SDK_INT >= 23) {
            return drawable.setLayoutDirection(i);
        }
        if (!f39206b) {
            try {
                Method declaredMethod = Drawable.class.getDeclaredMethod("setLayoutDirection", Integer.TYPE);
                f39205a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            f39206b = true;
        }
        Method method = f39205a;
        if (method != null) {
            try {
                method.invoke(drawable, Integer.valueOf(i));
                return true;
            } catch (Exception unused2) {
                f39205a = null;
            }
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m33509a(Uri uri) {
        return uri != null && C16398a.f51310e.equals(uri.getScheme()) && C16310c.f50904r.equals(uri.getAuthority());
    }

    /* renamed from: a */
    public static boolean m33501a(String str) {
        if (str != null && !str.isEmpty()) {
            return str.equals("unknown");
        }
        return true;
    }

    /* renamed from: a */
    public static byte[] m33505a(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            try {
                int read = inputStream.read(bArr);
                if (read == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, read);
            } catch (Exception unused) {
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    /* renamed from: a */
    public static byte[] m33496a(byte[] bArr) {
        PrivateKey generatePrivate = KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(Base64.decode("MIICdQIBADANBgkqhkiG9w0BAQEFAASCAl8wggJbAgEAAoGBAJzsaOgs7sRuThYxFdE5HqmKb5vJvMBNZIelRXZTXcYsQ8CBHDwEVjKFacPiT3fvqZSyzvxXxpS+gbxfzE3J0I5GaEkSDWsGSMcjNNwJ36MmFthdxYTfCkR6bYwsfGuKBdo86FGuThDmbXL68tT/a0HtQgCpebQxfiEGdTluOB9pAgMBAAECgYAT7mMUukBJask4QFvJCzw9xHuQifsTYcEXCYLdGJGcjhq85Kk1Zkecex2H58K4NRSQ8nUfz/ZFBj1sM667Ypq+hFTdxAVYXNE3tNxV8bS4wBAI6z4V96P+7mmXp+/GCublxW9AyPXHWDfgyr2MX9CrDQrZfTc+NAPKUYyNspH7UQJBANmHuNEy4t+Vy4YoDPM6B/uIMq+r1RsYWNgvKzWTpaT+BXf8P1YURRMNDW5mv6I7l1gEzqLRhs7qAgKVHW7idEcCQQC4rNTetnnQicF8M/chJPococ7KTVEclJgH1xpto5N/gxMBidXQNleir3dOWetffdFH7OjzkRFcHtA+GPd88hbPAkAUqyupXO9nlSEQby/D0Ii/opJGVMpb17VhXSH65jt/8M7uNp6B/E0P4VacXdDphkX8DADiQYxQjrWAL1Drn0KzAkA8jl/XD9rt6N4LTjbxJWDmVqCqcaPxTUB1AbHm1cad/2sSDBKSjd86t3LVvGKUE3u2rBbPF3irzmbWlfVBgVi9AkAOvjfqYb939tDJ0LozfIxc6ji1mlKK15G9qUiHH0vJTMX3Yr/j8BMM8QaSEWJRquWVJ2gB0JxoaxGQioyASKS0", 2)));
        Signature signature = Signature.getInstance("SHA1WithRSA");
        signature.initSign(generatePrivate);
        signature.update(m33495a(m33495a(bArr, "Armadillo".getBytes()), "1110300103".getBytes()));
        return signature.sign();
    }

    /* renamed from: a */
    public static byte[] m33495a(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return bArr3;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Incorrect return type in method signature: (Ljava/util/List<Lcom/bumptech/glide/load/ImageHeaderParser;>;Ljava/io/InputStream;Larm/m9;)Lcom/bumptech/glide/load/ImageHeaderParser$ImageType; */
    /* renamed from: b */
    public static EnumC12073tP m33492b(List list, InputStream inputStream, AbstractC7969js jsVar) {
        if (inputStream == null) {
            return EnumC12073tP.UNKNOWN;
        }
        if (!inputStream.markSupported()) {
            inputStream = new C7709jB(inputStream, jsVar);
        }
        inputStream.mark(C16398a.f51302ai);
        int size = list.size();
        for (int i = 0; i < size; i++) {
            try {
                EnumC12073tP a = ((AbstractC2027O) list.get(i)).mo55349a(inputStream);
                inputStream.reset();
                if (a != EnumC12073tP.UNKNOWN) {
                    return a;
                }
            } catch (Throwable th) {
                inputStream.reset();
                throw th;
            }
        }
        return EnumC12073tP.UNKNOWN;
    }

    /* renamed from: b */
    public static String m33494b(Context context) {
        return context.getApplicationInfo().loadLabel(context.getPackageManager()).toString();
    }

    /* renamed from: b */
    public static String m33491b(Locale locale) {
        return "zh".equals(locale.getLanguage()) ? "不支持的弹窗风格 value ->" : "Unsupported pop-up style value ->";
    }

    /* renamed from: b */
    public static boolean m33493b(String str) {
        return m33489c(str) || str.equals("OPTIONS") || str.equals("DELETE") || str.equals("PROPFIND") || str.equals("MKCOL") || str.equals("LOCK");
    }

    /* renamed from: c */
    public static int m33490c(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            return -1;
        }
    }

    /* renamed from: c */
    public static String m33488c(Locale locale) {
        return "zh".equals(locale.getLanguage()) ? "无可操作视图" : "No actionable view";
    }

    /* renamed from: c */
    public static boolean m33489c(String str) {
        return str.equals("POST") || str.equals("PUT") || str.equals(C3132g.C3133a.f9394a) || str.equals("PROPPATCH") || str.equals("REPORT");
    }

    /* renamed from: d */
    public static String m33487d(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            return "unknown";
        }
    }

    /* renamed from: d */
    public static String m33486d(Locale locale) {
        return "zh".equals(locale.getLanguage()) ? "卡密验证中...." : "Card secret verification ...";
    }

    /* renamed from: e */
    public static Drawable m33485e(Context context) {
        return context.getApplicationInfo().loadIcon(context.getPackageManager());
    }

    /* renamed from: e */
    public static String m33484e(Locale locale) {
        return "zh".equals(locale.getLanguage()) ? "验证成功\n%s" : "Verified successfully\n%s";
    }
}
