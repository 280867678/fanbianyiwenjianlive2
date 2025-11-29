package com.blankj.utilcode.util;

import android.app.Activity;
import android.app.Application;
import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RequiresPermission;
import androidx.annotation.StringRes;
import androidx.core.app.NotificationCompat;
import com.blankj.utilcode.util.NotificationUtils;
import com.blankj.utilcode.util.g1;
import com.blankj.utilcode.util.y0;
import com.google.gson.e;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: UtilsBridge.java */
/* loaded from: classes.dex */
public class i1 {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UtilsBridge.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private String f3591a;

        /* renamed from: b  reason: collision with root package name */
        private LinkedHashMap<String, String> f3592b = new LinkedHashMap<>();

        /* renamed from: c  reason: collision with root package name */
        private LinkedHashMap<String, String> f3593c = new LinkedHashMap<>();

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(String str) {
            this.f3591a = str;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void a(String str, String str2) {
            a(this.f3592b, str, str2);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void b(String str, String str2) {
            a(this.f3593c, str, str2);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            String str = "************* " + this.f3591a + " Head ****************\n";
            sb.append(str);
            for (Map.Entry<String, String> entry : this.f3592b.entrySet()) {
                sb.append(entry.getKey());
                sb.append(": ");
                sb.append(entry.getValue());
                sb.append("\n");
            }
            sb.append("Rom Info           : ");
            sb.append(r0.c());
            sb.append("\n");
            sb.append("Device Manufacturer: ");
            sb.append(Build.MANUFACTURER);
            sb.append("\n");
            sb.append("Device Model       : ");
            sb.append(Build.MODEL);
            sb.append("\n");
            sb.append("Android Version    : ");
            sb.append(Build.VERSION.RELEASE);
            sb.append("\n");
            sb.append("Android SDK        : ");
            sb.append(Build.VERSION.SDK_INT);
            sb.append("\n");
            sb.append("App VersionName    : ");
            sb.append(c.n());
            sb.append("\n");
            sb.append("App VersionCode    : ");
            sb.append(c.m());
            sb.append("\n");
            sb.append(a());
            sb.append(str);
            sb.append("\n");
            return sb.toString();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void a(Map<String, String> map) {
            a(this.f3593c, map);
        }

        private void a(Map<String, String> map, Map<String, String> map2) {
            if (!(map2 == null || map2.isEmpty())) {
                for (Map.Entry<String, String> entry : map2.entrySet()) {
                    a(map, entry.getKey(), entry.getValue());
                }
            }
        }

        private void a(Map<String, String> map, String str, String str2) {
            int length;
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                if (19 - str.length() > 0) {
                    str = str + "                   ".substring(0, length);
                }
                map.put(str, str2);
            }
        }

        public String a() {
            StringBuilder sb = new StringBuilder();
            for (Map.Entry<String, String> entry : this.f3593c.entrySet()) {
                sb.append(entry.getKey());
                sb.append(": ");
                sb.append(entry.getValue());
                sb.append("\n");
            }
            return sb.toString();
        }
    }

    i1() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(Application application) {
        h1.u0.a(application);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(Application application) {
        h1.u0.b(application);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void c(Activity activity) {
        h1.u0.k(activity);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Application d() {
        return h1.u0.b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String e(byte[] bArr) {
        return t.e(bArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static JSONArray f(byte[] bArr) {
        return t.g(bArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static JSONObject g(byte[] bArr) {
        return t.h(bArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String h(String str) {
        return com.blankj.utilcode.util.a.a(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String i(byte[] bArr) {
        return t.k(bArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int j() {
        return e.c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Activity k() {
        return h1.u0.c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean l(@NonNull String str) {
        if (str != null) {
            return c.r(str);
        }
        throw new NullPointerException("Argument 'pkgName' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean m() {
        return h1.u0.d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RequiresApi(api = 23)
    public static boolean n() {
        return m0.f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static byte[] o(String str) {
        return t.e(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean p() {
        return o0.g();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean q() {
        return s0.h();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean r() {
        return r0.r();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void s() {
        a(b.b());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void t() {
        c.u();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void u() {
        com.blankj.utilcode.util.a.h();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void v() {
        ToastUtils.c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(g1.d dVar) {
        h1.u0.a(dVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(g1.d dVar) {
        h1.u0.b(dVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean c(File file) {
        return a0.c(file);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static File d(String str) {
        return a0.h(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long e(String str) {
        return a0.r(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long f(String str) {
        return a0.s(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean g(File file) {
        return a0.z(file);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int h() {
        return e.b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static byte[] i(File file) {
        return z.a(file);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static byte[] j(String str) {
        return t.c(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean k(String str) {
        return c.q(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean m(String str) {
        return w0.a(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean n(String str) {
        return a1.a(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean o() {
        return k1.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(g1.a aVar) {
        h1.u0.a(aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(g1.a aVar) {
        h1.u0.b(aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Bitmap c(byte[] bArr) {
        return ImageUtils.a(bArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean d(File file) {
        return a0.e(file);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String e() {
        return o0.b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Intent f(File file) {
        return e0.a(file);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static e g() {
        return d0.c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Object h(byte[] bArr) {
        return t.i(bArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Intent i(String str) {
        return e0.h(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean l() {
        return c.p();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(Activity activity, g1.a aVar) {
        h1.u0.a(activity, aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(Activity activity, g1.a aVar) {
        h1.u0.b(activity, aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Intent c(String str) {
        return e0.b(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Drawable d(byte[] bArr) {
        return ImageUtils.b(bArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Uri e(File file) {
        return f1.a(file);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String f() {
        return o0.f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Intent g(String str) {
        return e0.e(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void h(File file) {
        a0.C(file);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static u0 i() {
        return u0.i("Utils");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Activity a(Context context) {
        return com.blankj.utilcode.util.a.a(context);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static List<Activity> b() {
        return h1.u0.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int c() {
        return v0.b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int d(float f) {
        return z0.d(f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a() {
        com.blankj.utilcode.util.a.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean b(Activity activity) {
        return com.blankj.utilcode.util.a.d(activity);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int c(float f) {
        return z0.c(f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static byte[] a(JSONObject jSONObject) {
        return t.a(jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static byte[] b(InputStream inputStream) {
        return t.b(inputStream);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static byte[] a(JSONArray jSONArray) {
        return t.a(jSONArray);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static byte[] b(byte[] bArr) {
        return x.b(bArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static byte[] a(Parcelable parcelable) {
        return t.a(parcelable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean b(File file) {
        return a0.b(file);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> T a(byte[] bArr, Parcelable.Creator<T> creator) {
        return (T) t.a(bArr, creator);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static byte[] b(Drawable drawable) {
        return ImageUtils.b(drawable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static byte[] a(Serializable serializable) {
        return t.a(serializable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Drawable b(Bitmap bitmap) {
        return ImageUtils.b(bitmap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a(long j) {
        return t.a(j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RequiresPermission("android.permission.CALL_PHONE")
    public static Intent b(String str) {
        return e0.a(str);
    }

    static ByteArrayOutputStream a(InputStream inputStream) {
        return t.a(inputStream);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Intent b(String str, boolean z) {
        return e0.a(str, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static List<String> a(InputStream inputStream, String str) {
        return t.a(inputStream, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int b(float f) {
        return z0.b(f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a(@NonNull View view, long j) {
        if (view != null) {
            return v.a(view, j);
        }
        throw new NullPointerException("Argument 'view' of type View (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static File b(Uri uri) {
        return f1.c(uri);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static View b(@LayoutRes int i) {
        return k1.a(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static byte[] a(byte[] bArr) {
        return x.a(bArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static byte[] a(byte[] bArr, String str) {
        return y.a(bArr, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a(File file, byte[] bArr) {
        return z.a(file, bArr, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a(String str, String str2, boolean z) {
        return z.a(str, str2, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a(String str, InputStream inputStream) {
        return z.a(str, inputStream);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a(File file) {
        return a0.a(file);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a(Object obj) {
        return d0.a(obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> T a(String str, Type type) {
        return (T) d0.a(str, type);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static byte[] a(Bitmap bitmap) {
        return ImageUtils.a(bitmap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static byte[] a(Bitmap bitmap, Bitmap.CompressFormat compressFormat, int i) {
        return ImageUtils.a(bitmap, compressFormat, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static byte[] a(Drawable drawable, Bitmap.CompressFormat compressFormat, int i) {
        return ImageUtils.a(drawable, compressFormat, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Bitmap a(View view) {
        return ImageUtils.a(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Bitmap a(Drawable drawable) {
        return ImageUtils.a(drawable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a(Intent intent) {
        return e0.a(intent);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Intent a(Uri uri) {
        return e0.b(uri);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Intent a(String str, String str2) {
        return e0.b(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a(String str) {
        return f0.a(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(Activity activity) {
        KeyboardUtils.b(activity);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Notification a(NotificationUtils.a aVar, g1.b<NotificationCompat.e> bVar) {
        return NotificationUtils.a(aVar, bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a(String... strArr) {
        return m0.b(strArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static y0.b a(String str, boolean z) {
        return y0.a(str, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(float f) {
        return z0.a(f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a(CharSequence charSequence, CharSequence charSequence2) {
        return a1.a(charSequence, charSequence2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a(@StringRes int i) {
        return a1.a(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a(@StringRes int i, Object... objArr) {
        return a1.a(i, objArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a(@Nullable String str, Object... objArr) {
        return a1.a(str, objArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> g1.f<T> a(g1.f<T> fVar) {
        b1.d().execute(fVar);
        return fVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(Runnable runnable) {
        b1.a(runnable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(Runnable runnable, long j) {
        b1.a(runnable, j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a(Throwable th) {
        return c1.a(th);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a(long j, int i) {
        return d1.g(j, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(CharSequence charSequence) {
        ToastUtils.d(charSequence);
    }

    private static void a(Runnable... runnableArr) {
        for (Runnable runnable : runnableArr) {
            b1.d().execute(runnable);
        }
    }
}
