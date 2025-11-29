package p063c.p089d.p090a.p093l;

import android.content.Context;
import android.os.Environment;
import android.os.Looper;
import android.text.TextUtils;
import com.bumptech.glide.ComponentCallbacks2C3509c;
import java.io.File;

/* renamed from: c.d.a.l.l */
/* loaded from: classes.dex */
public class C1480l {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.d.a.l.l$a */
    /* loaded from: classes.dex */
    public static class RunnableC1481a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f6872a;

        RunnableC1481a(Context context) {
            this.f6872a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            ComponentCallbacks2C3509c.m15100d(this.f6872a).m15102b();
        }
    }

    /* renamed from: a */
    public static void m21676a(Context context) {
        m21672e(context.getCacheDir());
        if (Environment.getExternalStorageState().equals("mounted")) {
            m21672e(context.getExternalCacheDir());
        }
    }

    /* renamed from: b */
    public static void m21675b(Context context) {
        m21674c(context);
        m21673d(context);
        m21671f(context.getExternalCacheDir() + "image_manager_disk_cache", true);
    }

    /* renamed from: c */
    private static void m21674c(Context context) {
        try {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                new Thread(new RunnableC1481a(context)).start();
            } else {
                ComponentCallbacks2C3509c.m15100d(context).m15102b();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: d */
    private static void m21673d(Context context) {
        try {
            if (Looper.myLooper() != Looper.getMainLooper()) {
                return;
            }
            ComponentCallbacks2C3509c.m15100d(context).m15101c();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: e */
    private static boolean m21672e(File file) {
        if (file != null && file.isDirectory()) {
            for (String str : file.list()) {
                if (!m21672e(new File(file, str))) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    /* renamed from: f */
    public static void m21671f(String str, boolean z) {
        if (!TextUtils.isEmpty(str)) {
            try {
                File file = new File(str);
                if (file.isDirectory()) {
                    for (File file2 : file.listFiles()) {
                        m21671f(file2.getAbsolutePath(), true);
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
    public static long m21670g(File file) {
        long j = 0;
        try {
            File[] listFiles = file.listFiles();
            for (int i = 0; i < listFiles.length; i++) {
                j += listFiles[i].isDirectory() ? m21670g(listFiles[i]) : listFiles[i].length();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return j;
    }

    /* renamed from: h */
    public static String m21669h(Context context) {
        long j = 0;
        try {
            j = m21670g(context.getCacheDir());
            Environment.getExternalStorageState().equals("mounted");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return C1479k.m21677b(j);
    }
}
