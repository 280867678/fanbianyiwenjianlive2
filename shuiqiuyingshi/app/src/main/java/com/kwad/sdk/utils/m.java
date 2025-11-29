package com.kwad.sdk.utils;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.kuaishou.weapon.p0.C0209;
import com.kuaishou.weapon.p0.C0224;
import com.kwad.sdk.service.ServiceProvider;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashSet;

/* loaded from: classes6.dex */
public final class m {

    /* renamed from: a */
    public static com.kwad.sdk.g.kwai.d f3769a;

    /* renamed from: b */
    private static Context f3770b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public static class a extends com.kwad.sdk.g.kwai.a {
        public a() {
            a();
        }

        private void a() {
            this.f3623b = new ArrayList();
            this.f3623b.add(new com.kwad.sdk.g.kwai.a(this.f3622a) { // from class: com.kwad.sdk.utils.m.a.1
                {
                    a.this = this;
                }

                @Override // com.kwad.sdk.g.kwai.a
                public final boolean b(Context context) {
                    int i = (Build.PRODUCT.contains("sdk") || Build.PRODUCT.contains("Andy") || Build.PRODUCT.contains("ttVM_Hdragon") || Build.PRODUCT.contains("google_sdk") || Build.PRODUCT.contains("Droid4X") || Build.PRODUCT.contains("nox") || Build.PRODUCT.contains("sdk_x86") || Build.PRODUCT.contains("sdk_google") || Build.PRODUCT.contains("vbox86p") || Build.PRODUCT.contains("aries")) ? 1 : 0;
                    if (Build.MANUFACTURER.equals("unknown") || Build.MANUFACTURER.equals("Genymotion") || Build.MANUFACTURER.contains("Andy") || Build.MANUFACTURER.contains("MIT") || Build.MANUFACTURER.contains("nox") || Build.MANUFACTURER.contains("TiantianVM")) {
                        i++;
                    }
                    if (Build.BRAND.equals("generic") || Build.BRAND.equals("generic_x86") || Build.BRAND.equals("TTVM") || Build.BRAND.contains("Andy")) {
                        i++;
                    }
                    if (Build.DEVICE.contains("generic") || Build.DEVICE.contains("generic_x86") || Build.DEVICE.contains("Andy") || Build.DEVICE.contains("ttVM_Hdragon") || Build.DEVICE.contains("Droid4X") || Build.DEVICE.contains("nox") || Build.DEVICE.contains("generic_x86_64") || Build.DEVICE.contains("vbox86p") || Build.DEVICE.contains("aries")) {
                        i++;
                    }
                    if (Build.MODEL.equals("sdk") || Build.MODEL.contains("Emulator") || Build.MODEL.equals("google_sdk") || Build.MODEL.contains("Droid4X") || Build.MODEL.contains("TiantianVM") || Build.MODEL.contains("Andy") || Build.MODEL.equals("Android SDK built for x86_64") || Build.MODEL.equals("Android SDK built for x86")) {
                        i++;
                    }
                    if (Build.HARDWARE.equals("goldfish") || Build.HARDWARE.equals("vbox86") || Build.HARDWARE.contains("nox") || Build.HARDWARE.contains("ttVM_x86")) {
                        i++;
                    }
                    if (Build.FINGERPRINT.contains("generic/sdk/generic") || Build.FINGERPRINT.contains("generic_x86/sdk_x86/generic_x86") || Build.FINGERPRINT.contains("Andy") || Build.FINGERPRINT.contains("ttVM_Hdragon") || Build.FINGERPRINT.contains("generic_x86_64") || Build.FINGERPRINT.contains("generic/google_sdk/generic") || Build.FINGERPRINT.contains("vbox86p") || Build.FINGERPRINT.contains("generic/vbox86p/vbox86p")) {
                        i++;
                    }
                    try {
                        if (new File(Environment.getExternalStorageDirectory().toString() + File.separatorChar + "windows" + File.separatorChar + "BstSharedFolder").exists()) {
                            i += 10;
                        }
                    } catch (Exception unused) {
                    }
                    return i > 3;
                }
            });
            this.f3623b.add(new com.kwad.sdk.g.kwai.a(this.f3622a) { // from class: com.kwad.sdk.utils.m.a.2
                {
                    a.this = this;
                }

                @Override // com.kwad.sdk.g.kwai.a
                public final boolean b(Context context) {
                    return "1".equals(au.a("ro.kernel.qemu"));
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public static class b extends com.kwad.sdk.g.kwai.a {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public static class c extends com.kwad.sdk.g.kwai.a {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public static class d extends com.kwad.sdk.g.kwai.a {
        public d() {
            a();
        }

        private void a() {
            this.f3623b = new ArrayList();
            this.f3623b.add(new com.kwad.sdk.g.kwai.a(this.f3622a) { // from class: com.kwad.sdk.utils.m.d.1
                {
                    d.this = this;
                }

                @Override // com.kwad.sdk.g.kwai.a
                public final boolean b(Context context) {
                    return new File("/system/app/Superuser.apk").exists();
                }
            });
            this.f3623b.add(new com.kwad.sdk.g.kwai.a(this.f3622a) { // from class: com.kwad.sdk.utils.m.d.2
                {
                    d.this = this;
                }

                @Override // com.kwad.sdk.g.kwai.a
                public final boolean b(Context context) {
                    String[] strArr = {"/system/bin/", "/system/xbin/", "/system/sbin/", "/sbin/", "/vendor/bin/"};
                    for (int i = 0; i < 5; i++) {
                        if (new File(strArr[i] + C0224.f720).exists()) {
                            return true;
                        }
                    }
                    return false;
                }
            });
            this.f3623b.add(new com.kwad.sdk.g.kwai.a(this.f3622a) { // from class: com.kwad.sdk.utils.m.d.3
                {
                    d.this = this;
                }

                @Override // com.kwad.sdk.g.kwai.a
                public final boolean b(Context context) {
                    return !TextUtils.isEmpty(m.a(new String[]{"/system/xbin/which", C0224.f720}));
                }
            });
            this.f3623b.add(new com.kwad.sdk.g.kwai.a(this.f3622a) { // from class: com.kwad.sdk.utils.m.d.4
                {
                    d.this = this;
                }

                @Override // com.kwad.sdk.g.kwai.a
                public final boolean b(Context context) {
                    Charset forName = Charset.forName("UTF-8");
                    File file = new File("/data/su_test");
                    try {
                        o.a(file, "ok", forName, false);
                        return o.a(file, forName).equals("ok");
                    } catch (Throwable unused) {
                        return false;
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public static class e extends com.kwad.sdk.g.kwai.a {
        public e() {
            a();
        }

        private void a() {
            this.f3623b = new ArrayList();
            this.f3623b.add(new com.kwad.sdk.g.kwai.a(this.f3622a) { // from class: com.kwad.sdk.utils.m.e.1
                {
                    e.this = this;
                }

                @Override // com.kwad.sdk.g.kwai.a
                public final boolean b(Context context) {
                    return af.a(context, "de.robv.android.xposed.installer") || af.a(context, "com.saurik.substrate");
                }
            });
            this.f3623b.add(new com.kwad.sdk.g.kwai.a(this.f3622a) { // from class: com.kwad.sdk.utils.m.e.2
                {
                    e.this = this;
                }

                @Override // com.kwad.sdk.g.kwai.a
                public final boolean b(Context context) {
                    StackTraceElement[] stackTrace;
                    try {
                        throw new Exception("empty");
                    } catch (Exception e) {
                        boolean z = false;
                        int i = 0;
                        for (StackTraceElement stackTraceElement : e.getStackTrace()) {
                            String className = stackTraceElement.getClassName();
                            String methodName = stackTraceElement.getMethodName();
                            if (className.equals("com.android.internal.os.ZygoteInit") && (i = i + 1) == 2) {
                                z = true;
                            }
                            if (className.equals("com.saurik.substrate.MS$2") && methodName.equals("invoked")) {
                                Log.wtf("HookDetection", "A method on the stack trace has been hooked using Substrate.");
                                z = true;
                            }
                            if (className.equals(C0209.f612) && methodName.equals("main")) {
                                z = true;
                            }
                            if (className.equals(C0209.f612) && methodName.equals("handleHookedMethod")) {
                                z = true;
                            }
                        }
                        return z;
                    }
                }
            });
            this.f3623b.add(new com.kwad.sdk.g.kwai.a(this.f3622a) { // from class: com.kwad.sdk.utils.m.e.3
                {
                    e.this = this;
                }

                @Override // com.kwad.sdk.g.kwai.a
                public final boolean b(Context context) {
                    BufferedReader bufferedReader;
                    FileReader fileReader;
                    Throwable th;
                    HashSet<String> hashSet;
                    BufferedReader bufferedReader2 = null;
                    boolean z = false;
                    try {
                        hashSet = new HashSet();
                        fileReader = new FileReader("/proc/" + Process.myPid() + "/maps");
                    } catch (Exception unused) {
                        fileReader = null;
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedReader = null;
                        fileReader = null;
                    }
                    try {
                        bufferedReader = new BufferedReader(fileReader);
                        while (true) {
                            try {
                                String readLine = bufferedReader.readLine();
                                if (readLine == null) {
                                    break;
                                } else if (readLine.endsWith(".so") || readLine.endsWith(".jar")) {
                                    hashSet.add(readLine.substring(readLine.lastIndexOf(" ") + 1));
                                }
                            } catch (Exception unused2) {
                                bufferedReader2 = bufferedReader;
                                com.kwad.sdk.crash.utils.b.a(bufferedReader2);
                                com.kwad.sdk.crash.utils.b.a(fileReader);
                                return z;
                            } catch (Throwable th3) {
                                th = th3;
                                com.kwad.sdk.crash.utils.b.a(bufferedReader);
                                com.kwad.sdk.crash.utils.b.a(fileReader);
                                throw th;
                            }
                        }
                        for (String str : hashSet) {
                            if (str.contains("com.saurik.substrate")) {
                                Log.wtf("HookDetection", "Substrate shared object found: " + str);
                                z = true;
                            }
                            if (str.contains("XposedBridge.jar")) {
                                Log.wtf("HookDetection", "Xposed JAR found: " + str);
                                z = true;
                            }
                        }
                        com.kwad.sdk.crash.utils.b.a(bufferedReader);
                    } catch (Exception unused3) {
                    } catch (Throwable th4) {
                        th = th4;
                        bufferedReader = null;
                        th = th;
                        com.kwad.sdk.crash.utils.b.a(bufferedReader);
                        com.kwad.sdk.crash.utils.b.a(fileReader);
                        throw th;
                    }
                    com.kwad.sdk.crash.utils.b.a(fileReader);
                    return z;
                }
            });
        }
    }

    public static synchronized com.kwad.sdk.g.kwai.d a() {
        synchronized (m.class) {
            if (!((com.kwad.sdk.service.kwai.f) ServiceProvider.a(com.kwad.sdk.service.kwai.f.class)).d()) {
                return null;
            }
            com.kwad.sdk.g.kwai.d dVar = f3769a;
            if (dVar != null) {
                return dVar;
            }
            com.kwad.sdk.g.kwai.d dVar2 = new com.kwad.sdk.g.kwai.d(f3770b);
            boolean a2 = new d().a(f3770b);
            boolean a3 = new e().a(f3770b);
            boolean a4 = new b().a(f3770b);
            boolean a5 = new a().a(f3770b);
            boolean a6 = new c().a(f3770b);
            dVar2.a(a2);
            dVar2.b(a3);
            dVar2.c(a4);
            dVar2.d(a5);
            dVar2.e(a6);
            f3769a = dVar2;
            return dVar2;
        }
    }

    public static String a(String[] strArr) {
        try {
            return com.kwad.sdk.crash.utils.g.a(Runtime.getRuntime().exec(strArr).getInputStream());
        } catch (Exception unused) {
            return null;
        }
    }

    public static synchronized void a(Context context) {
        synchronized (m.class) {
            if (context == null) {
                return;
            }
            f3770b = context.getApplicationContext();
        }
    }
}
