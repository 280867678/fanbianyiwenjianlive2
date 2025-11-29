package com.p271e.p272a;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.os.StatFs;
import android.provider.Settings;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.concurrent.ThreadFactory;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Utils.java */
/* renamed from: com.e.a.ae */
/* loaded from: classes.dex */
public final class C2962ae {

    /* renamed from: a */
    static final StringBuilder f14617a = new StringBuilder();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m10204a(Bitmap bitmap) {
        int i;
        if (Build.VERSION.SDK_INT >= 12) {
            i = C2965b.m10184a(bitmap);
        } else {
            i = bitmap.getRowBytes() * bitmap.getHeight();
        }
        if (i >= 0) {
            return i;
        }
        throw new IllegalStateException("Negative size: " + bitmap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static <T> T m10196a(T t, String str) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m10209a() {
        if (!m10192b()) {
            throw new IllegalStateException("Method call should happen from the main thread.");
        }
    }

    /* renamed from: b */
    static boolean m10192b() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m10202a(BitmapHunter cVar) {
        return m10201a(cVar, "");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m10201a(BitmapHunter cVar, String str) {
        StringBuilder sb = new StringBuilder(str);
        Action i = cVar.m10164i();
        if (i != null) {
            sb.append(i.f14570b.m10077a());
        }
        List<Action> k = cVar.m10162k();
        if (k != null) {
            int size = k.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (i2 > 0 || i != null) {
                    sb.append(", ");
                }
                sb.append(k.get(i2).f14570b.m10077a());
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m10194a(String str, String str2, String str3) {
        m10193a(str, str2, str3, "");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m10193a(String str, String str2, String str3, String str4) {
        Log.d("Picasso", String.format("%1$-11s %2$-12s %3$s %4$s", str, str2, str3, str4));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m10200a(C2999w wVar) {
        String a = m10199a(wVar, f14617a);
        f14617a.setLength(0);
        return a;
    }

    /* renamed from: a */
    static String m10199a(C2999w wVar, StringBuilder sb) {
        if (wVar.f14770f != null) {
            sb.ensureCapacity(wVar.f14770f.length() + 50);
            sb.append(wVar.f14770f);
        } else if (wVar.f14768d != null) {
            String uri = wVar.f14768d.toString();
            sb.ensureCapacity(uri.length() + 50);
            sb.append(uri);
        } else {
            sb.ensureCapacity(50);
            sb.append(wVar.f14769e);
        }
        sb.append('\n');
        if (wVar.f14777m != 0.0f) {
            sb.append("rotation:");
            sb.append(wVar.f14777m);
            if (wVar.f14780p) {
                sb.append('@');
                sb.append(wVar.f14778n);
                sb.append('x');
                sb.append(wVar.f14779o);
            }
            sb.append('\n');
        }
        if (wVar.m10074d()) {
            sb.append("resize:");
            sb.append(wVar.f14772h);
            sb.append('x');
            sb.append(wVar.f14773i);
            sb.append('\n');
        }
        if (wVar.f14774j) {
            sb.append("centerCrop");
            sb.append('\n');
        } else if (wVar.f14775k) {
            sb.append("centerInside");
            sb.append('\n');
        }
        if (wVar.f14771g != null) {
            int size = wVar.f14771g.size();
            for (int i = 0; i < size; i++) {
                sb.append(wVar.f14771g.get(i).m10215a());
                sb.append('\n');
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m10197a(InputStream inputStream) {
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m10195a(String str) {
        if (str == null) {
            return false;
        }
        String[] split = str.split(" ", 2);
        if ("CACHE".equals(split[0])) {
            return true;
        }
        if (split.length == 1) {
            return false;
        }
        try {
            if ("CONDITIONAL_CACHE".equals(split[0])) {
                return Integer.parseInt(split[1]) == 304;
            }
            return false;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Downloader m10208a(Context context) {
        try {
            Class.forName("com.squareup.okhttp.OkHttpClient");
            return C2966c.m10183a(context);
        } catch (ClassNotFoundException unused) {
            return new UrlConnectionDownloader(context);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static File m10191b(Context context) {
        File file = new File(context.getApplicationContext().getCacheDir(), "picasso-cache");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static long m10198a(File file) {
        long j;
        try {
            StatFs statFs = new StatFs(file.getAbsolutePath());
            j = (statFs.getBlockCount() * statFs.getBlockSize()) / 50;
        } catch (IllegalArgumentException unused) {
            j = 5242880;
        }
        return Math.max(Math.min(j, 52428800L), 5242880L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static int m10188c(Context context) {
        ActivityManager activityManager = (ActivityManager) m10206a(context, "activity");
        boolean z = (context.getApplicationInfo().flags & NTLMConstants.FLAG_UNIDENTIFIED_4) != 0;
        int memoryClass = activityManager.getMemoryClass();
        if (z && Build.VERSION.SDK_INT >= 11) {
            memoryClass = C2964a.m10185a(activityManager);
        }
        return (memoryClass * NTLMConstants.FLAG_UNIDENTIFIED_4) / 7;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static boolean m10186d(Context context) {
        try {
            return Settings.System.getInt(context.getContentResolver(), "airplane_mode_on", 0) != 0;
        } catch (NullPointerException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static <T> T m10206a(Context context, String str) {
        return (T) context.getSystemService(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static boolean m10190b(Context context, String str) {
        return context.checkCallingOrSelfPermission(str) == 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static byte[] m10189b(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[4096];
        while (true) {
            int read = inputStream.read(bArr);
            if (-1 == read) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, read);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static boolean m10187c(InputStream inputStream) throws IOException {
        byte[] bArr = new byte[12];
        return inputStream.read(bArr, 0, 12) == 12 && "RIFF".equals(new String(bArr, 0, 4, "US-ASCII")) && "WEBP".equals(new String(bArr, 8, 4, "US-ASCII"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m10205a(Resources resources, C2999w wVar) throws FileNotFoundException {
        if (wVar.f14769e != 0 || wVar.f14768d == null) {
            return wVar.f14769e;
        }
        String authority = wVar.f14768d.getAuthority();
        if (authority != null) {
            List<String> pathSegments = wVar.f14768d.getPathSegments();
            if (pathSegments == null || pathSegments.isEmpty()) {
                throw new FileNotFoundException("No path segments: " + wVar.f14768d);
            } else if (pathSegments.size() == 1) {
                try {
                    return Integer.parseInt(pathSegments.get(0));
                } catch (NumberFormatException unused) {
                    throw new FileNotFoundException("Last path segment is not a resource ID: " + wVar.f14768d);
                }
            } else if (pathSegments.size() == 2) {
                return resources.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
            } else {
                throw new FileNotFoundException("More than two path segments: " + wVar.f14768d);
            }
        } else {
            throw new FileNotFoundException("No package provided: " + wVar.f14768d);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Resources m10207a(Context context, C2999w wVar) throws FileNotFoundException {
        if (wVar.f14769e != 0 || wVar.f14768d == null) {
            return context.getResources();
        }
        String authority = wVar.f14768d.getAuthority();
        if (authority != null) {
            try {
                return context.getPackageManager().getResourcesForApplication(authority);
            } catch (PackageManager.NameNotFoundException unused) {
                throw new FileNotFoundException("Unable to obtain resources for package: " + wVar.f14768d);
            }
        } else {
            throw new FileNotFoundException("No package provided: " + wVar.f14768d);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m10203a(Looper looper) {
        Handler handler = new Handler(looper) { // from class: com.e.a.ae.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                sendMessageDelayed(obtainMessage(), 1000L);
            }
        };
        handler.sendMessageDelayed(handler.obtainMessage(), 1000L);
    }

    /* compiled from: Utils.java */
    @TargetApi(11)
    /* renamed from: com.e.a.ae$a */
    /* loaded from: classes.dex */
    private static class C2964a {
        /* renamed from: a */
        static int m10185a(ActivityManager activityManager) {
            return activityManager.getLargeMemoryClass();
        }
    }

    /* compiled from: Utils.java */
    /* renamed from: com.e.a.ae$e */
    /* loaded from: classes.dex */
    static class ThreadFactoryC2968e implements ThreadFactory {
        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new C2967d(runnable);
        }
    }

    /* compiled from: Utils.java */
    /* renamed from: com.e.a.ae$d */
    /* loaded from: classes.dex */
    private static class C2967d extends Thread {
        public C2967d(Runnable runnable) {
            super(runnable);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Process.setThreadPriority(10);
            super.run();
        }
    }

    /* compiled from: Utils.java */
    @TargetApi(12)
    /* renamed from: com.e.a.ae$b */
    /* loaded from: classes.dex */
    private static class C2965b {
        /* renamed from: a */
        static int m10184a(Bitmap bitmap) {
            return bitmap.getByteCount();
        }
    }

    /* compiled from: Utils.java */
    /* renamed from: com.e.a.ae$c */
    /* loaded from: classes.dex */
    private static class C2966c {
        /* renamed from: a */
        static Downloader m10183a(Context context) {
            return new OkHttpDownloader(context);
        }
    }
}
