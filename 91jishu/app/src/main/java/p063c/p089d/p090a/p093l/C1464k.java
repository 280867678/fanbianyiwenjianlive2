package p063c.p089d.p090a.p093l;

import android.content.Context;
import android.os.Environment;
import android.os.Looper;
import android.text.TextUtils;
import com.bumptech.glide.ComponentCallbacks2C3436c;
import java.io.File;

/* renamed from: c.d.a.l.k */
/* loaded from: classes.dex */
public class C1464k {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.d.a.l.k$a */
    /* loaded from: classes.dex */
    public static class RunnableC1465a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f6865a;

        RunnableC1465a(Context context) {
            this.f6865a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            ComponentCallbacks2C3436c.m14189d(this.f6865a).m14191b();
        }
    }

    /* renamed from: a */
    public static void m20659a(Context context) {
        m20655e(context.getCacheDir());
        if (Environment.getExternalStorageState().equals("mounted")) {
            m20655e(context.getExternalCacheDir());
        }
    }

    /* renamed from: b */
    public static void m20658b(Context context) {
        m20657c(context);
        m20656d(context);
        m20654f(context.getExternalCacheDir() + "image_manager_disk_cache", true);
    }

    /* renamed from: c */
    private static void m20657c(Context context) {
        try {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                new Thread(new RunnableC1465a(context)).start();
            } else {
                ComponentCallbacks2C3436c.m14189d(context).m14191b();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: d */
    private static void m20656d(Context context) {
        try {
            if (Looper.myLooper() != Looper.getMainLooper()) {
                return;
            }
            ComponentCallbacks2C3436c.m14189d(context).m14190c();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: e */
    private static boolean m20655e(File file) {
        if (file != null && file.isDirectory()) {
            for (String str : file.list()) {
                if (!m20655e(new File(file, str))) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    /* renamed from: f */
    public static void m20654f(String str, boolean z) {
        if (!TextUtils.isEmpty(str)) {
            try {
                File file = new File(str);
                if (file.isDirectory()) {
                    for (File file2 : file.listFiles()) {
                        m20654f(file2.getAbsolutePath(), true);
                    }
                }
                if (!z) {
                    return;
                }
                if (file.isDirectory() && file.listFiles().length != 0) {
                    return;
                }
                file.delete();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: g */
    public static long m20653g(File file) {
        long j = 0;
        try {
            File[] listFiles = file.listFiles();
            for (int i = 0; i < listFiles.length; i++) {
                j += listFiles[i].isDirectory() ? m20653g(listFiles[i]) : listFiles[i].length();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return j;
    }

    /* renamed from: h */
    public static String m20652h(Context context) {
        long j = 0;
        try {
            j = m20653g(context.getCacheDir());
            Environment.getExternalStorageState().equals("mounted");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return C1463j.m20660b(j);
    }
}
