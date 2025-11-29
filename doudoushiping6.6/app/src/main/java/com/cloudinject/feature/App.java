package com.cloudinject.feature;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Base64;
import android.widget.Toast;
import bin.p025mt.apksignaturekillerplus.HookApplication;
import cd.C22328;
import cd.C22357;
import cd.C22359;
import cd.C22367;
import cd.C22372;
import cd.C22402;
import cd.C22406;
import cd.C22411;
import cd.C22415;
import cd.C22433;
import cd.C22457;
import cd.C22483;
import cd.C22484;
import cd.C22491;
import cd.C22535;
import com.cloudinject.feature.ann.Dex2C;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

/* loaded from: classes6.dex */
public class App extends HookApplication {
    public static String APP_ID = "6d0f6f739ba5ac1a0000ba22bb5590ff";
    public static final String TAG = "App";

    /* renamed from: ̖̖̖̖̗̖̗  reason: not valid java name and contains not printable characters */
    public static SecretKey f69796 = null;

    /* renamed from: ̖̖̙̖̙̙̗  reason: not valid java name and contains not printable characters */
    public static String f69797 = "5e4c84b711564e01d5824d8ee4294839";

    /* renamed from: ̖̙̖̖̙̙̖  reason: not valid java name and contains not printable characters */
    public static String f69799 = "com.one.cucumber.ui.main.MainActivity";

    /* renamed from: ̖̙̖̙̗̖̗  reason: not valid java name and contains not printable characters */
    public static IvParameterSpec f69800 = null;

    /* renamed from: ̖̙̖̙̙̙̖  reason: not valid java name and contains not printable characters */
    public static DESKeySpec f69801 = null;

    /* renamed from: ̖̙̙̖̖̗̗  reason: not valid java name and contains not printable characters */
    private static App f69802 = null;

    /* renamed from: ̖̙̙̙̖̗̗  reason: not valid java name and contains not printable characters */
    public static int f69803 = 1;

    /* renamed from: ̖̙̙̙̙̗̗  reason: not valid java name and contains not printable characters */
    public static String f69804 = "6ecb13fe271ee023";

    /* renamed from: ̗̖ */
    public static String f11673 = "1.11";

    /* renamed from: ̗̗ */
    public static int f11674 = 11;

    /* renamed from: ̙̖̖̖̗̙̗  reason: not valid java name and contains not printable characters */
    public static String f69805 = "2fc6e78f57b650681e85defef76d9353";

    /* renamed from: ̙̖̖̖̙̗̗  reason: not valid java name and contains not printable characters */
    private static Context f69806 = null;

    /* renamed from: ̙̖̙̙̖̗̙  reason: not valid java name and contains not printable characters */
    public static DESKeySpec f69807 = null;

    /* renamed from: ̙̙̖̖̖̙̖  reason: not valid java name and contains not printable characters */
    public static IvParameterSpec f69808 = null;

    /* renamed from: ̙̙̖̙̙̗̗  reason: not valid java name and contains not printable characters */
    public static SecretKey f69810 = null;

    /* renamed from: ̙̙̙̖̗̙̖  reason: not valid java name and contains not printable characters */
    public static String f69811 = "710e8cd82e312a05371005dd7694daba";

    /* renamed from: ̙̙̙̙̙̖̗  reason: not valid java name and contains not printable characters */
    public static int f69812 = 2;
    private Object object;

    /* renamed from: ̖̙̙̙̖̗̖  reason: not valid java name and contains not printable characters */
    private byte[][] f69813;

    /* renamed from: ̙̖̖̖̙̗̖  reason: not valid java name and contains not printable characters */
    private String f69814 = "";

    /* renamed from: ̖̙̖̖̙̗̙  reason: not valid java name and contains not printable characters */
    public static List<Activity> f69798 = new ArrayList();

    /* renamed from: ̙̙̖̖̗̗̙  reason: not valid java name and contains not printable characters */
    public static ExecutorService f69809 = Executors.newCachedThreadPool();

    /* renamed from: ̗̖̗̗̙̖  reason: not valid java name and contains not printable characters */
    public static App m73471() {
        return f69802;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // bin.p025mt.apksignaturekillerplus.HookApplication, com.tencent.tinker.loader.app.TinkerApplication, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        m73473(context);
        Thread.setDefaultUncaughtExceptionHandler(new C22483());
        super.attachBaseContext(context);
    }

    @Override // com.tencent.tinker.loader.app.TinkerApplication, android.app.Application
    public void onCreate() {
        m73470();
        super.onCreate();
    }

    @Dex2C
    /* renamed from: ̗̙̖  reason: not valid java name and contains not printable characters */
    private void m73473(Context context) {
        f69806 = context;
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("KbMMxfM");
            File file = new File(context.getFilesDir(), "decode");
            if (!file.mkdirs()) {
                sb.append(".");
            } else {
                file.delete();
                sb.append(C16737c.f52602r);
            }
            if (f69807 == null || f69808 == null || f69796 == null) {
                f69807 = new DESKeySpec(sb.toString().getBytes("UTF-8"));
                f69796 = SecretKeyFactory.getInstance("DES").generateSecret(f69807);
                f69808 = new IvParameterSpec(sb.toString().getBytes("UTF-8"));
            }
            File file2 = new File(context.getCacheDir(), "cloudinject.apk");
            C22372.m69599(context.getAssets().open("cloudinject"), file2);
            if (C22357.m72639(C22357.m69634(file2) + APP_ID).equals(f69811)) {
                try {
                    C22328.m72615().init(context);
                    C22328.m72615().m69657(file2);
                } catch (Exception e) {
                    e.printStackTrace();
                    C22402.m69556("Initialization error. ", C22406.m69549(getContext(), e));
                }
            }
        } catch (Exception unused) {
        }
        m73472(context);
    }

    @Dex2C
    /* renamed from: ̗̖̗̗̗̙  reason: not valid java name and contains not printable characters */
    private void m73470() {
        f69802 = this;
        C22491.m69385(C22457.m72771(C22411.decode(APP_ID.substring(0, 5), f69804)));
        C22359.m72641().init(f69802);
        registerActivityLifecycleCallbacks(new C22535());
    }

    /* renamed from: ̗̖̗̗̗̗  reason: not valid java name and contains not printable characters */
    public static Activity m73469() {
        return f69798.get(0);
    }

    @Dex2C
    /* renamed from: ̗̗ */
    public void m57178(Activity activity) {
        List<String> list = C22367.m72664(activity);
        if (C22415.m69498(list) || !list.contains("android.permission.INTERNET")) {
            Toast.makeText(activity, "软件无联网权限，请在AndroidManifest.xml内配置！\n\n<uses-permission android:name=\"android.permission.INTERNET\" />", 1).show();
            activity.finish();
            return;
        }
        C22433.m72750().init();
    }

    public static Context getContext() {
        return f69806;
    }

    /* renamed from: ̗̗̙  reason: not valid java name and contains not printable characters */
    private void m73472(Context context) {
        try {
            if (C22367.m72665("AQAABKwwggSoMIIDkKADAgECAgkAk26svgfyAd8wDQYJKoZIhvcNAQEFBQAwgZQxCzAJBgNVBAYTAlVTMRMwEQYDVQQIEwpDYWxpZm9ybmlhMRYwFAYDVQQHEw1Nb3VudGFpbiBWaWV3MRAwDgYDVQQKEwdBbmRyb2lkMRAwDgYDVQQLEwdBbmRyb2lkMRAwDgYDVQQDEwdBbmRyb2lkMSIwIAYJKoZIhvcNAQkBFhNhbmRyb2lkQGFuZHJvaWQuY29tMB4XDTA4MDIyOTAxMzM0NloXDTM1MDcxNzAxMzM0NlowgZQxCzAJBgNVBAYTAlVTMRMwEQYDVQQIEwpDYWxpZm9ybmlhMRYwFAYDVQQHEw1Nb3VudGFpbiBWaWV3MRAwDgYDVQQKEwdBbmRyb2lkMRAwDgYDVQQLEwdBbmRyb2lkMRAwDgYDVQQDEwdBbmRyb2lkMSIwIAYJKoZIhvcNAQkBFhNhbmRyb2lkQGFuZHJvaWQuY29tMIIBIDANBgkqhkiG9w0BAQEFAAOCAQ0AMIIBCAKCAQEA1pMZBN7GCySx7cdi4NnYJT4+zWzrHeL/Boyo6LyozWvTeG6nCqds5g67D5k1Wf/ZPnepQ+foPUtkuOT+otPmVvHiZ6gbv7IwtXjCBEO+THIYuEb1IRWG8DihTonCvjh/jr7Pj8rD2h7jMMnqk9Cnw9xK81AiDVAIBzLggJcX7moFM1nmppTsLLPyhKCkZsh6lNg7MQk6ZzcuL2QSwG5tQvFYGN/+A4HMDNRE2mzdw7gkWBlIAbMlZBNPv96YySh3SNv1Z2pUDYFUyLvKB7niR1UzEcRrmvdv3uzMjmnnyKLQjngmIJQ/mXJ9PAT+cpkdmd+brjigshd/ox1bav7pHwIBA6OB/DCB+TAdBgNVHQ4EFgQUSFkAVj0nLEauEYYFpHQZrAnKjBEwgckGA1UdIwSBwTCBvoAUSFkAVj0nLEauEYYFpHQZrAnKjBGhgZqkgZcwgZQxCzAJBgNVBAYTAlVTMRMwEQYDVQQIEwpDYWxpZm9ybmlhMRYwFAYDVQQHEw1Nb3VudGFpbiBWaWV3MRAwDgYDVQQKEwdBbmRyb2lkMRAwDgYDVQQLEwdBbmRyb2lkMRAwDgYDVQQDEwdBbmRyb2lkMSIwIAYJKoZIhvcNAQkBFhNhbmRyb2lkQGFuZHJvaWQuY29tggkAk26svgfyAd8wDAYDVR0TBAUwAwEB/zANBgkqhkiG9w0BAQUFAAOCAQEAeq+WjOtQxEEFURjQ2quvAVuKdlonpxWiwrRPIhQV/9rOAwlav6Qt9wcIcmwgaeXDbt2uBAC+KUUsCEvCfrahfqydvhgsIE6xUxH0Vdgktlbb5NwiQJEtdYb+iJUdAaj+ta5aQmBTXfg0MQUkIkaMNuIsKl75lNYd1zBq5Mn2lRujwS8dGRTdxh8aYtot+Cf2A/6lYDssVA29fAGcNrqymkJxwRffUjzbxfOBekng76YMvX90F356Txk9Q/QiB3JmbkxNg+G9WoYIfPNPLewh4kXKbCuwFuaDY4BQ0sQw7qfCahxJ03YKWKt/GoLMk4tIMThDJL0EAfoSFjpQVw5oTQ==")) {
                DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(Base64.decode("AQAABKwwggSoMIIDkKADAgECAgkAk26svgfyAd8wDQYJKoZIhvcNAQEFBQAwgZQxCzAJBgNVBAYTAlVTMRMwEQYDVQQIEwpDYWxpZm9ybmlhMRYwFAYDVQQHEw1Nb3VudGFpbiBWaWV3MRAwDgYDVQQKEwdBbmRyb2lkMRAwDgYDVQQLEwdBbmRyb2lkMRAwDgYDVQQDEwdBbmRyb2lkMSIwIAYJKoZIhvcNAQkBFhNhbmRyb2lkQGFuZHJvaWQuY29tMB4XDTA4MDIyOTAxMzM0NloXDTM1MDcxNzAxMzM0NlowgZQxCzAJBgNVBAYTAlVTMRMwEQYDVQQIEwpDYWxpZm9ybmlhMRYwFAYDVQQHEw1Nb3VudGFpbiBWaWV3MRAwDgYDVQQKEwdBbmRyb2lkMRAwDgYDVQQLEwdBbmRyb2lkMRAwDgYDVQQDEwdBbmRyb2lkMSIwIAYJKoZIhvcNAQkBFhNhbmRyb2lkQGFuZHJvaWQuY29tMIIBIDANBgkqhkiG9w0BAQEFAAOCAQ0AMIIBCAKCAQEA1pMZBN7GCySx7cdi4NnYJT4+zWzrHeL/Boyo6LyozWvTeG6nCqds5g67D5k1Wf/ZPnepQ+foPUtkuOT+otPmVvHiZ6gbv7IwtXjCBEO+THIYuEb1IRWG8DihTonCvjh/jr7Pj8rD2h7jMMnqk9Cnw9xK81AiDVAIBzLggJcX7moFM1nmppTsLLPyhKCkZsh6lNg7MQk6ZzcuL2QSwG5tQvFYGN/+A4HMDNRE2mzdw7gkWBlIAbMlZBNPv96YySh3SNv1Z2pUDYFUyLvKB7niR1UzEcRrmvdv3uzMjmnnyKLQjngmIJQ/mXJ9PAT+cpkdmd+brjigshd/ox1bav7pHwIBA6OB/DCB+TAdBgNVHQ4EFgQUSFkAVj0nLEauEYYFpHQZrAnKjBEwgckGA1UdIwSBwTCBvoAUSFkAVj0nLEauEYYFpHQZrAnKjBGhgZqkgZcwgZQxCzAJBgNVBAYTAlVTMRMwEQYDVQQIEwpDYWxpZm9ybmlhMRYwFAYDVQQHEw1Nb3VudGFpbiBWaWV3MRAwDgYDVQQKEwdBbmRyb2lkMRAwDgYDVQQLEwdBbmRyb2lkMRAwDgYDVQQDEwdBbmRyb2lkMSIwIAYJKoZIhvcNAQkBFhNhbmRyb2lkQGFuZHJvaWQuY29tggkAk26svgfyAd8wDAYDVR0TBAUwAwEB/zANBgkqhkiG9w0BAQUFAAOCAQEAeq+WjOtQxEEFURjQ2quvAVuKdlonpxWiwrRPIhQV/9rOAwlav6Qt9wcIcmwgaeXDbt2uBAC+KUUsCEvCfrahfqydvhgsIE6xUxH0Vdgktlbb5NwiQJEtdYb+iJUdAaj+ta5aQmBTXfg0MQUkIkaMNuIsKl75lNYd1zBq5Mn2lRujwS8dGRTdxh8aYtot+Cf2A/6lYDssVA29fAGcNrqymkJxwRffUjzbxfOBekng76YMvX90F356Txk9Q/QiB3JmbkxNg+G9WoYIfPNPLewh4kXKbCuwFuaDY4BQ0sQw7qfCahxJ03YKWKt/GoLMk4tIMThDJL0EAfoSFjpQVw5oTQ==", 0)));
                byte[][] bArr = new byte[dataInputStream.read() & 255];
                for (int i = 0; i < bArr.length; i++) {
                    bArr[i] = new byte[dataInputStream.readInt()];
                    dataInputStream.readFully(bArr[i]);
                }
                Class<?> cls = Class.forName("android.app.ActivityThread");
                Object invoke = cls.getDeclaredMethod("currentActivityThread", new Class[0]).invoke(null, new Object[0]);
                Field declaredField = cls.getDeclaredField("sPackageManager");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(invoke);
                Class<?> cls2 = Class.forName("android.content.pm.IPackageManager");
                this.object = obj;
                this.f69813 = bArr;
                this.f69814 = context.getPackageName();
                Object newProxyInstance = Proxy.newProxyInstance(cls2.getClassLoader(), new Class[]{cls2}, new C22484(this.object, this.f69813, this.f69814));
                declaredField.set(invoke, newProxyInstance);
                PackageManager packageManager = context.getPackageManager();
                Field declaredField2 = packageManager.getClass().getDeclaredField("mPM");
                declaredField2.setAccessible(true);
                declaredField2.set(packageManager, newProxyInstance);
            }
        } catch (Throwable unused) {
        }
    }
}
