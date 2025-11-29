package p063c.p089d.p090a.p093l;

import android.content.Context;
import android.os.Environment;
import android.os.Looper;
import android.text.TextUtils;
import com.bumptech.glide.ComponentCallbacks2C3418c;
import java.io.File;

/* renamed from: c.d.a.l.k */
/* loaded from: classes.dex */
public class C1446k {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.d.a.l.k$a */
    /* loaded from: classes.dex */
    public static class RunnableC1447a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f6859a;

        RunnableC1447a(Context context) {
            this.f6859a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            ComponentCallbacks2C3418c.m15641d(this.f6859a).mo12712b();
        }
    }

    /* renamed from: a */
    public static void m7381a(Context context) {
        m7385e(context.getCacheDir());
        if (Environment.getExternalStorageState().equals("mounted")) {
            m7385e(context.getExternalCacheDir());
        }
    }

    /* renamed from: b */
    public static void m7382b(Context context) {
        m7383c(context);
        m7384d(context);
        m7386f(context.getExternalCacheDir() + "image_manager_disk_cache", true);
    }

    /* renamed from: c */
    private static void m7383c(Context context) {
        try {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                new Thread(new RunnableC1447a(context)).start();
            } else {
                ComponentCallbacks2C3418c.m15641d(context).mo12712b();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: d */
    private static void m7384d(Context context) {
        try {
            if (Looper.myLooper() != Looper.getMainLooper()) {
                return;
            }
            ComponentCallbacks2C3418c.m15641d(context).mo12713c();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: e */
    private static boolean m7385e(File file) {
        if (file != null && file.isDirectory()) {
            for (String str : file.list()) {
                if (!m7385e(new File(file, str))) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    /* renamed from: f */
    public static void m7386f(String str, boolean z) {
        if (!TextUtils.isEmpty(str)) {
            try {
                File file = new File(str);
                if (file.isDirectory()) {
                    for (File file2 : file.listFiles()) {
                        m7386f(file2.getAbsolutePath(), true);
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
    public static long m7387g(File file) {
        long j = 0;
        try {
            File[] listFiles = file.listFiles();
            for (int i = 0; i < listFiles.length; i++) {
                j += listFiles[i].isDirectory() ? m7387g(listFiles[i]) : listFiles[i].length();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return j;
    }

    /* renamed from: h */
    public static String m7388h(Context context) {
        long j = 0;
        try {
            j = m7387g(context.getCacheDir());
            Environment.getExternalStorageState().equals("mounted");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return C1445j.m7380b(j);
    }
}
