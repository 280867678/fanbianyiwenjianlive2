package com.liulishuo.okdownload.p380a;

import android.content.Context;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.StatFs;
import android.util.Log;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.OkDownload;
import com.liulishuo.okdownload.p380a.p381a.BlockInfo;
import com.liulishuo.okdownload.p380a.p381a.BreakpointInfo;
import com.liulishuo.okdownload.p380a.p381a.BreakpointStoreOnCache;
import com.liulishuo.okdownload.p380a.p381a.DownloadStore;
import com.liulishuo.okdownload.p380a.p383c.DownloadConnection;
import com.liulishuo.okdownload.p380a.p383c.DownloadUrlConnection;
import com.tencent.cos.xml.common.COSRequestHeaderKey;
import com.tencent.qcloud.core.http.HttpConstants;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.InvocationTargetException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadFactory;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;

/* compiled from: Util.java */
/* renamed from: com.liulishuo.okdownload.a.c */
/* loaded from: classes.dex */
public class C3609c {

    /* renamed from: a */
    private static AbstractC3612b f16733a = new C3611a();

    /* compiled from: Util.java */
    /* renamed from: com.liulishuo.okdownload.a.c$a */
    /* loaded from: classes.dex */
    public static class C3611a implements AbstractC3612b {
        @Override // com.liulishuo.okdownload.p380a.C3609c.AbstractC3612b
        /* renamed from: a */
        public void mo7250a(String str, String str2) {
        }

        @Override // com.liulishuo.okdownload.p380a.C3609c.AbstractC3612b
        /* renamed from: b */
        public void mo7247b(String str, String str2) {
        }
    }

    /* compiled from: Util.java */
    /* renamed from: com.liulishuo.okdownload.a.c$b */
    /* loaded from: classes.dex */
    public interface AbstractC3612b {
        /* renamed from: a */
        void mo7250a(String str, String str2);

        /* renamed from: b */
        void mo7247b(String str, String str2);
    }

    /* renamed from: a */
    public static boolean m7277a(long j, long j2) {
        return j == j2;
    }

    /* renamed from: a */
    public static void m7265a(String str, String str2) {
        AbstractC3612b bVar = f16733a;
        if (bVar != null) {
            bVar.mo7250a(str, str2);
        } else {
            Log.w(str, str2);
        }
    }

    /* renamed from: b */
    public static void m7258b(String str, String str2) {
        AbstractC3612b bVar = f16733a;
        if (bVar != null) {
            bVar.mo7247b(str, str2);
        } else {
            Log.d(str, str2);
        }
    }

    /* renamed from: a */
    public static boolean m7267a(CharSequence charSequence) {
        return charSequence == null || charSequence.length() == 0;
    }

    /* renamed from: a */
    public static ThreadFactory m7264a(final String str, final boolean z) {
        return new ThreadFactory() { // from class: com.liulishuo.okdownload.a.c.1
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                Thread thread = new Thread(runnable, str);
                thread.setDaemon(z);
                return thread;
            }
        };
    }

    /* renamed from: a */
    public static String m7266a(String str) {
        byte[] bArr;
        try {
            bArr = MessageDigest.getInstance("MD5").digest(str.getBytes("UTF-8"));
        } catch (UnsupportedEncodingException | NoSuchAlgorithmException unused) {
            bArr = null;
        }
        if (bArr == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b : bArr) {
            int i = b & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD;
            if (i < 16) {
                sb.append('0');
            }
            sb.append(Integer.toHexString(i));
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static void m7272a(BlockInfo aVar) {
        boolean z = true;
        if (aVar.m7324a() >= 0 && aVar.m7324a() <= aVar.m7321c()) {
            z = false;
        }
        if (z) {
            m7265a("resetBlockIfDirty", "block is dirty so have to reset: " + aVar);
            aVar.m7319e();
        }
    }

    /* renamed from: a */
    public static long m7273a(StatFs statFs) {
        if (Build.VERSION.SDK_INT >= 18) {
            return statFs.getAvailableBytes();
        }
        return statFs.getAvailableBlocks() * statFs.getBlockSize();
    }

    /* renamed from: a */
    public static DownloadStore m7276a(Context context) {
        try {
            return (DownloadStore) Class.forName("com.liulishuo.okdownload.core.breakpoint.BreakpointStoreOnSQLite").getDeclaredConstructor(Context.class).newInstance(context);
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused) {
            return new BreakpointStoreOnCache();
        }
    }

    /* renamed from: a */
    public static DownloadStore m7271a(DownloadStore eVar) {
        try {
            eVar = (DownloadStore) eVar.getClass().getMethod("createRemitSelf", new Class[0]).invoke(eVar, new Object[0]);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
        m7258b("Util", "Get final download store is " + eVar);
        return eVar;
    }

    /* renamed from: a */
    public static DownloadConnection.AbstractC3614b m7278a() {
        try {
            return (DownloadConnection.AbstractC3614b) Class.forName("com.liulishuo.okdownload.core.connection.DownloadOkHttp3Connection$Factory").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused) {
            return new DownloadUrlConnection.C3616b();
        }
    }

    /* renamed from: a */
    public static void m7269a(DownloadTask cVar, BreakpointInfo bVar, long j, boolean z) {
        int a = OkDownload.m7017j().m7020g().m7119a(z) ? OkDownload.m7017j().m7020g().m7124a(cVar, j) : 1;
        bVar.m7308d();
        long j2 = a;
        long j3 = j / j2;
        int i = 0;
        long j4 = 0;
        long j5 = 0;
        while (i < a) {
            j4 += j5;
            j5 = i == 0 ? (j % j2) + j3 : j3;
            bVar.m7315a(new BlockInfo(j4, j5));
            i++;
        }
    }

    /* renamed from: b */
    public static long m7259b(String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            m7258b("Util", "parseContentLength failed parse for '" + str + "'");
            return -1L;
        }
    }

    /* renamed from: a */
    public static boolean m7275a(ConnectivityManager connectivityManager) {
        if (connectivityManager == null) {
            m7265a("Util", "failed to get connectivity manager!");
            return true;
        }
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        return activeNetworkInfo == null || activeNetworkInfo.getType() != 1;
    }

    /* renamed from: c */
    public static boolean m7255c(String str) {
        return OkDownload.m7017j().m7019h().checkCallingOrSelfPermission(str) == 0;
    }

    /* renamed from: d */
    public static long m7254d(String str) {
        if (str == null || str.length() == 0) {
            return -1L;
        }
        try {
            Matcher matcher = Pattern.compile("bytes (\\d+)-(\\d+)/\\d+").matcher(str);
            if (matcher.find()) {
                return (Long.parseLong(matcher.group(2)) - Long.parseLong(matcher.group(1))) + 1;
            }
        } catch (Exception e) {
            m7265a("Util", "parse content-length from content-range failed " + e);
        }
        return -1L;
    }

    /* renamed from: a */
    public static boolean m7274a(Uri uri) {
        return uri.getScheme().equals("content");
    }

    /* renamed from: b */
    public static boolean m7260b(Uri uri) {
        return uri.getScheme().equals("file");
    }

    @SuppressFBWarnings({"DMI"})
    /* renamed from: a */
    public static File m7268a(File file) {
        File parentFile = file.getParentFile();
        return parentFile == null ? new File("/") : parentFile;
    }

    /* renamed from: c */
    public static long m7256c(Uri uri) {
        Cursor query = OkDownload.m7017j().m7019h().getContentResolver().query(uri, null, null, null, null);
        if (query == null) {
            return 0L;
        }
        try {
            query.moveToFirst();
            return query.getLong(query.getColumnIndex("_size"));
        } finally {
            query.close();
        }
    }

    /* renamed from: b */
    public static boolean m7261b(ConnectivityManager connectivityManager) {
        if (connectivityManager == null) {
            m7265a("Util", "failed to get connectivity manager!");
            return true;
        }
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    /* renamed from: a */
    public static void m7263a(Map<String, List<String>> map) throws IOException {
        if (map.containsKey(COSRequestHeaderKey.IF_MATCH) || map.containsKey("Range")) {
            throw new IOException("If-Match and Range only can be handle by internal!");
        }
    }

    /* renamed from: a */
    public static void m7262a(Map<String, List<String>> map, DownloadConnection aVar) throws IOException {
        m7263a(map);
        m7257b(map, aVar);
    }

    /* renamed from: b */
    public static void m7257b(Map<String, List<String>> map, DownloadConnection aVar) {
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            String key = entry.getKey();
            for (String str : entry.getValue()) {
                aVar.a(key, str);
            }
        }
    }

    /* renamed from: a */
    public static void m7270a(DownloadConnection aVar) {
        aVar.a(HttpConstants.Header.USER_AGENT, "OkDownload/1.0.5");
    }
}
