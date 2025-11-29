package com.huawei.p290a.p291a.p292a.p297b.p298a;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.huawei.hms.framework.common.BuildConfig;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;

/* renamed from: com.huawei.a.a.a.b.a.a */
/* loaded from: classes.dex */
public class C3163a {

    /* renamed from: a */
    private static final String f15208a = "a";

    /* renamed from: b */
    private static final Uri f15209b = Uri.parse("content://com.huawei.hwid");

    private C3163a() {
    }

    /* renamed from: a */
    public static synchronized InputStream m9528a(Context context) {
        synchronized (C3163a.class) {
            C3168f.m9508b(f15208a, "get bks from tss begin");
            if (context != null) {
                C3165c.m9517a(context);
            }
            Context a = C3165c.m9518a();
            if (a == null) {
                C3168f.m9506d(f15208a, "context is null");
                return null;
            } else if (!C3169g.m9505a("com.huawei.hwid") && !C3169g.m9505a("com.huawei.hms")) {
                C3168f.m9506d(f15208a, "hms not exist");
                return null;
            } else if (m9524b(C3169g.m9504b("com.huawei.hwid")) || m9524b(C3169g.m9504b("com.huawei.hms"))) {
                try {
                    InputStream openInputStream = a.getContentResolver().openInputStream(Uri.withAppendedPath(f15209b, "files/hmsrootcas.bks"));
                    long b = C3170h.m9501b("last_update_time", 0L, a);
                    long currentTimeMillis = System.currentTimeMillis();
                    if (m9522d(a) && currentTimeMillis - b <= 604800000 && b != 0) {
                        C3168f.m9508b(f15208a, "load bks from hms core");
                        return openInputStream;
                    }
                    C3170h.m9502a("last_update_time", currentTimeMillis, a);
                    m9527a(openInputStream, a);
                    C3168f.m9508b(f15208a, "save last bks and update bks timestamp");
                    if (openInputStream != null) {
                        AbstractC3167e.m9512a(openInputStream);
                    }
                    return m9525b(a);
                } catch (Exception unused) {
                    C3168f.m9506d(f15208a, "Get bks from HMS_VERSION_CODE exception : No content provider");
                    return null;
                }
            } else {
                String str = f15208a;
                C3168f.m9506d(str, "hms version code is too low : " + C3169g.m9504b("com.huawei.hwid"));
                return null;
            }
        }
    }

    /* renamed from: a */
    private static void m9527a(InputStream inputStream, Context context) {
        Throwable th;
        FileOutputStream fileOutputStream;
        if (inputStream != null && context != null) {
            String c = m9523c(context);
            if (!new File(c).exists()) {
                m9526a(c);
            }
            File file = new File(c, "hmsrootcas.bks");
            if (file.exists()) {
                file.delete();
            }
            FileOutputStream fileOutputStream2 = null;
            try {
                try {
                    C3168f.m9508b(f15208a, "write output stream ");
                    fileOutputStream = new FileOutputStream(file);
                } catch (IOException unused) {
                }
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                byte[] bArr = new byte[2048];
                while (true) {
                    int read = inputStream.read(bArr, 0, bArr.length);
                    if (read != -1) {
                        fileOutputStream.write(bArr, 0, read);
                    } else {
                        AbstractC3167e.m9511a((OutputStream) fileOutputStream);
                        return;
                    }
                }
            } catch (IOException unused2) {
                fileOutputStream2 = fileOutputStream;
                C3168f.m9506d(f15208a, " IOException");
                AbstractC3167e.m9511a((OutputStream) fileOutputStream2);
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream2 = fileOutputStream;
                AbstractC3167e.m9511a((OutputStream) fileOutputStream2);
                throw th;
            }
        }
    }

    /* renamed from: a */
    private static int m9526a(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        File file = new File(str);
        if (file.exists()) {
            C3168f.m9507c(f15208a, "The directory  has already exists");
            return 1;
        } else if (file.mkdirs()) {
            C3168f.m9509a(f15208a, "create directory  success");
            return 0;
        } else {
            C3168f.m9506d(f15208a, "create directory  failed");
            return -1;
        }
    }

    /* renamed from: b */
    public static InputStream m9525b(Context context) {
        if (!m9522d(context)) {
            return null;
        }
        m9520f(context);
        try {
            return new FileInputStream(m9521e(context));
        } catch (FileNotFoundException unused) {
            C3168f.m9506d(f15208a, "FileNotFoundExceptio: ");
            return null;
        }
    }

    /* renamed from: c */
    private static String m9523c(Context context) {
        if (Build.VERSION.SDK_INT >= 24) {
            return context.createDeviceProtectedStorageContext().getFilesDir() + File.separator + "aegis";
        }
        return context.getApplicationContext().getFilesDir() + File.separator + "aegis";
    }

    /* renamed from: d */
    private static boolean m9522d(Context context) {
        return new File(m9523c(context) + File.separator + "hmsrootcas.bks").exists();
    }

    /* renamed from: e */
    private static String m9521e(Context context) {
        return m9523c(context) + File.separator + "hmsrootcas.bks";
    }

    /* renamed from: f */
    private static void m9520f(Context context) {
        String str = f15208a;
        C3168f.m9508b(str, "load bks from aegis folder , time is : " + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(Long.valueOf(C3170h.m9501b("last_update_time", 0L, context))));
    }

    /* renamed from: b */
    private static boolean m9524b(String str) {
        int parseInt;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String str2 = f15208a;
        C3168f.m9508b(str2, "hms version code is : " + str);
        String[] split = str.split("\\.");
        String[] split2 = BuildConfig.VERSION_NAME.split("\\.");
        int length = split.length;
        int length2 = split2.length;
        int max = Math.max(length, length2);
        int i = 0;
        while (i < max) {
            if (i < length) {
                try {
                    parseInt = Integer.parseInt(split[i]);
                } catch (Exception e) {
                    String str3 = f15208a;
                    C3168f.m9506d(str3, " exception : " + e.getMessage());
                    return i >= length2;
                }
            } else {
                parseInt = 0;
            }
            int parseInt2 = i < length2 ? Integer.parseInt(split2[i]) : 0;
            if (parseInt < parseInt2) {
                return false;
            }
            if (parseInt > parseInt2) {
                return true;
            }
            i++;
        }
        return true;
    }
}
