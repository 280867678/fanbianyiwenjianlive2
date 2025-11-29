package com.blankj.utilcode.util;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Parcelable;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RequiresPermission;
import com.blankj.utilcode.util.C1973bg;
import com.blankj.utilcode.util.ShellUtils;
import com.google.gson.Gson;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.blankj.utilcode.util.bi */
/* loaded from: classes.dex */
public class UtilsBridge {
    UtilsBridge() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m29946a(Application application) {
        UtilsActivityLifecycleImpl.f12788a.m29972a(application);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static void m29906b(Application application) {
        UtilsActivityLifecycleImpl.f12788a.m29964b(application);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m29952a() {
        m29912a(AdaptScreenUtils.m30284a());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static Activity m29910b() {
        return UtilsActivityLifecycleImpl.f12788a.m29977a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m29936a(C1973bg.AbstractC1977d dVar) {
        UtilsActivityLifecycleImpl.f12788a.m29971a(dVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static void m29902b(C1973bg.AbstractC1977d dVar) {
        UtilsActivityLifecycleImpl.f12788a.m29963b(dVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m29947a(Activity activity, C1973bg.C1974a aVar) {
        UtilsActivityLifecycleImpl.f12788a.m29974a(activity, aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m29948a(Activity activity) {
        UtilsActivityLifecycleImpl.f12788a.m29976a(activity);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static void m29907b(Activity activity, C1973bg.C1974a aVar) {
        UtilsActivityLifecycleImpl.f12788a.m29966b(activity, aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static List<Activity> m29896c() {
        return UtilsActivityLifecycleImpl.f12788a.m29968b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static Application m29890d() {
        return UtilsActivityLifecycleImpl.f12788a.m29961c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static boolean m29908b(Activity activity) {
        return ActivityUtils.m31005b(activity);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static String m29884e() {
        return ActivityUtils.m30986d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m29924a(String str) {
        return ActivityUtils.m30996b(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Activity m29945a(Context context) {
        return ActivityUtils.m31072a(context);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public static void m29880f() {
        ActivityUtils.m31106a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public static void m29876g() {
        ActivityUtils.m30976g();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public static Context m29872h() {
        if (!AppUtils.m29801d()) {
            return C1973bg.m29992a();
        }
        Activity b = m29910b();
        return b == null ? C1973bg.m29992a() : b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static boolean m29899b(@NonNull String str) {
        if (str != null) {
            return AppUtils.m29794g(str);
        }
        throw new NullPointerException("Argument 'pkgName' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static boolean m29892c(String str) {
        return AppUtils.m29802c(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public static String m29868i() {
        return AppUtils.m29783m();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public static int m29864j() {
        return AppUtils.m29781n();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public static boolean m29862k() {
        return AppUtils.m29807b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public static int m29860l() {
        return BarUtils.m29550a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public static int m29858m() {
        return BarUtils.m29523c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m29915a(byte[] bArr) {
        return ConvertUtils.m29052c(bArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static byte[] m29886d(String str) {
        return ConvertUtils.m29054c(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static byte[] m29882e(String str) {
        return ConvertUtils.m29049d(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static String m29897b(byte[] bArr) {
        return ConvertUtils.m29048d(bArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static byte[] m29916a(JSONObject jSONObject) {
        return ConvertUtils.m29073a(jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static JSONObject m29891c(byte[] bArr) {
        return ConvertUtils.m29045e(bArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static byte[] m29917a(JSONArray jSONArray) {
        return ConvertUtils.m29074a(jSONArray);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static JSONArray m29885d(byte[] bArr) {
        return ConvertUtils.m29043f(bArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static byte[] m29938a(Parcelable parcelable) {
        return ConvertUtils.m29083a(parcelable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static <T> T m29914a(byte[] bArr, Parcelable.Creator<T> creator) {
        return (T) ConvertUtils.m29071a(bArr, creator);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static byte[] m29930a(Serializable serializable) {
        return ConvertUtils.m29077a(serializable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static Object m29881e(byte[] bArr) {
        return ConvertUtils.m29042g(bArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m29950a(long j) {
        return ConvertUtils.m29089a(j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static byte[] m29932a(InputStream inputStream) {
        return ConvertUtils.m29063b(inputStream);
    }

    /* renamed from: b */
    static ByteArrayOutputStream m29900b(InputStream inputStream) {
        return ConvertUtils.m29081a(inputStream);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static List<String> m29931a(InputStream inputStream, String str) {
        return ConvertUtils.m29062b(inputStream, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public static byte[] m29877f(byte[] bArr) {
        return EncodeUtils.m28997a(bArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public static byte[] m29873g(byte[] bArr) {
        return EncodeUtils.m28992c(bArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static byte[] m29913a(byte[] bArr, String str) {
        return EncryptUtils.m28981a(bArr, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m29933a(File file, byte[] bArr) {
        return FileIOUtils.m28879b(file, bArr, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static byte[] m29934a(File file) {
        return FileIOUtils.m28867d(file);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m29921a(String str, String str2, boolean z) {
        return FileIOUtils.m28887a(str, str2, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m29923a(String str, InputStream inputStream) {
        return FileIOUtils.m28892a(str, inputStream);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static boolean m29901b(File file) {
        return FileUtils.m28857a(file);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public static File m29878f(String str) {
        return FileUtils.m28845a(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static boolean m29893c(File file) {
        return FileUtils.m28809h(file);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static boolean m29887d(File file) {
        return FileUtils.m28817e(file);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static boolean m29883e(File file) {
        return FileUtils.m28820d(file);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public static boolean m29879f(File file) {
        return FileUtils.m28814f(file);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public static long m29874g(String str) {
        return FileUtils.m28772z(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public static long m29870h(String str) {
        return FileUtils.m28861A(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public static void m29875g(File file) {
        FileUtils.m28779w(file);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m29927a(Object obj) {
        return GsonUtils.m30862a(obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static <T> T m29920a(String str, Type type) {
        return (T) GsonUtils.m30857a(str, type);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: n */
    public static Gson m29856n() {
        return GsonUtils.m30853b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static byte[] m29943a(Bitmap bitmap) {
        return ImageUtils.m31544a(bitmap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static byte[] m29942a(Bitmap bitmap, Bitmap.CompressFormat compressFormat, int i) {
        return ImageUtils.m31520a(bitmap, compressFormat, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public static Bitmap m29869h(byte[] bArr) {
        return ImageUtils.m31491a(bArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static byte[] m29941a(Drawable drawable) {
        return ImageUtils.m31477b(drawable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static byte[] m29940a(Drawable drawable, Bitmap.CompressFormat compressFormat, int i) {
        return ImageUtils.m31501a(drawable, compressFormat, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public static Drawable m29865i(byte[] bArr) {
        return ImageUtils.m31473b(bArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Bitmap m29937a(View view) {
        return ImageUtils.m31500a(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static Bitmap m29904b(Drawable drawable) {
        return ImageUtils.m31502a(drawable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static Drawable m29905b(Bitmap bitmap) {
        return ImageUtils.m31488b(bitmap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m29944a(Intent intent) {
        return IntentUtils.m30848a(intent);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public static Intent m29866i(String str) {
        return IntentUtils.m30830c(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public static Intent m29871h(File file) {
        return IntentUtils.m30845a(file);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Intent m29939a(Uri uri) {
        return IntentUtils.m30846a(uri);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public static Intent m29863j(String str) {
        return IntentUtils.m30832b(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public static Intent m29861k(String str) {
        return IntentUtils.m30826f(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RequiresPermission("android.permission.CALL_PHONE")
    /* renamed from: l */
    public static Intent m29859l(String str) {
        return IntentUtils.m30825g(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Intent m29922a(String str, String str2) {
        return IntentUtils.m30829c(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Intent m29919a(String str, boolean z) {
        return IntentUtils.m30834a(str, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public static String m29857m(String str) {
        return JsonUtils.m30824a(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static void m29894c(Activity activity) {
        KeyboardUtils.m30778f(activity);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static void m29888d(Activity activity) {
        LanguageUtils.m30772a(activity);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m29911a(String... strArr) {
        return PermissionUtils.m30632a(strArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RequiresApi(api = 23)
    /* renamed from: o */
    public static boolean m29854o() {
        return PermissionUtils.m30622c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: p */
    public static boolean m29852p() {
        return ProcessUtils.m30577d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: q */
    public static String m29851q() {
        return ProcessUtils.m30581a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: r */
    public static String m29850r() {
        return ProcessUtils.m30576e();
    }

    /* renamed from: s */
    static String m29849s() {
        return SDCardUtils.m30498b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: t */
    public static boolean m29848t() {
        return SDCardUtils.m30499a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: n */
    public static boolean m29855n(String str) {
        return ServiceUtils.m30358c(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static ShellUtils.C1935a m29898b(String str, boolean z) {
        return ShellUtils.m30322a(str, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m29951a(float f) {
        return SizeUtils.m30309a(f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static int m29909b(float f) {
        return SizeUtils.m30305b(f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static int m29895c(float f) {
        return SizeUtils.m30303c(f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static int m29889d(float f) {
        return SizeUtils.m30301d(f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: u */
    public static SPUtils m29847u() {
        return SPUtils.m30420a("Utils");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: o */
    public static boolean m29853o(String str) {
        return StringUtils.m30291b(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m29928a(CharSequence charSequence, CharSequence charSequence2) {
        return StringUtils.m30296a(charSequence, charSequence2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static <T> C1973bg.AbstractC1979f<T> m29935a(C1973bg.AbstractC1979f<T> fVar) {
        ThreadUtils.m30222d().execute(fVar);
        return fVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m29926a(Runnable runnable) {
        ThreadUtils.m30255a(runnable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m29925a(Runnable runnable, long j) {
        ThreadUtils.m30254a(runnable, j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m29918a(Throwable th) {
        return ThrowableUtils.m30173a(th);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m29949a(long j, int i) {
        return C1956bc.m30089g(j, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m29929a(CharSequence charSequence) {
        ToastUtils.m30055a(charSequence);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: v */
    public static void m29846v() {
        ToastUtils.m30065a();
    }

    /* renamed from: a */
    private static void m29912a(Runnable... runnableArr) {
        for (Runnable runnable : runnableArr) {
            ThreadUtils.m30222d().execute(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public static Uri m29867i(File file) {
        return UriUtils.m29997a(file);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static File m29903b(Uri uri) {
        return UriUtils.m30000a(uri);
    }
}
