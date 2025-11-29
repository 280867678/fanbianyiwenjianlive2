package com.kwai.filedownloader.e;

import android.app.ActivityManager;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Environment;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.downloadnew.core.TTDownloadField;
import com.google.common.net.HttpHeaders;
import com.kwad.components.offline.api.BuildConfig;
import com.kwad.sdk.utils.ak;
import com.kwai.filedownloader.exception.FileDownloadGiveUpRetryException;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import org.eclipse.jetty.http.HttpHeaderValues;

/* loaded from: classes6.dex */
public class f {

    /* renamed from: a */
    private static int f3889a = 65536;

    /* renamed from: b */
    private static long f3890b = 2000;
    private static String c;
    private static Boolean d;
    private static Boolean e;
    private static final Pattern f = Pattern.compile("attachment;\\s*filename\\s*=\\s*\"([^\"]*)\"");

    public static int a(String str, String str2) {
        return com.kwai.filedownloader.download.b.a().b().b(str, str2, false);
    }

    public static int a(String str, String str2, boolean z) {
        return com.kwai.filedownloader.download.b.a().b().b(str, str2, z);
    }

    public static String a(int i, com.kwai.filedownloader.kwai.b bVar) {
        if (bVar != null) {
            String a2 = bVar.a("Etag");
            if (d.f3885a) {
                d.c(f.class, "etag find %s for task(%d)", a2, Integer.valueOf(i));
            }
            return a2;
        }
        throw new RuntimeException("connection is null when findEtag");
    }

    public static String a(com.kwai.filedownloader.kwai.b bVar, String str) {
        String d2 = d(bVar.a(HttpHeaders.CONTENT_DISPOSITION));
        if (TextUtils.isEmpty(d2)) {
            d2 = j(str);
        }
        return d2.replaceAll("\\/", "_");
    }

    public static String a(String str) {
        return c(e(), j(str));
    }

    public static String a(String str, boolean z, String str2) {
        if (str == null) {
            return null;
        }
        if (!z) {
            return str;
        }
        if (str2 != null) {
            return c(str, str2);
        }
        return null;
    }

    public static String a(String str, Object... objArr) {
        return String.format(Locale.ENGLISH, str, objArr);
    }

    public static void a(int i) {
        if (a(c.a())) {
            f3889a = i;
            return;
        }
        throw new IllegalAccessException("This value is used in the :filedownloader process, so set this value in your process is without effect. You can add 'process.non-separate=true' in 'filedownloader.properties' to share the main process to FileDownloadService. Or you can configure this value in 'filedownloader.properties' by 'download.min-progress-step'.");
    }

    public static void a(long j) {
        if (a(c.a())) {
            f3890b = j;
            return;
        }
        throw new IllegalAccessException("This value is used in the :filedownloader process, so set this value in your process is without effect. You can add 'process.non-separate=true' in 'filedownloader.properties' to share the main process to FileDownloadService. Or you can configure this value in 'filedownloader.properties' by 'download.min-progress-time'.");
    }

    public static boolean a() {
        ConnectivityManager connectivityManager = (ConnectivityManager) c.a().getSystemService("connectivity");
        if (connectivityManager == null) {
            d.d(f.class, "failed to get connectivity manager!", new Object[0]);
            return true;
        }
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        return activeNetworkInfo == null || activeNetworkInfo.getType() != 1;
    }

    public static boolean a(int i, com.kwai.filedownloader.c.c cVar) {
        return a(i, cVar, (Boolean) null);
    }

    private static boolean a(int i, com.kwai.filedownloader.c.c cVar, Boolean bool) {
        if (cVar == null) {
            if (d.f3885a) {
                d.c(f.class, "can't continue %d model == null", Integer.valueOf(i));
            }
            return false;
        } else if (cVar.e() != null) {
            return a(i, cVar, cVar.e(), null);
        } else {
            if (d.f3885a) {
                d.c(f.class, "can't continue %d temp path == null", Integer.valueOf(i));
            }
            return false;
        }
    }

    public static boolean a(int i, com.kwai.filedownloader.c.c cVar, String str, Boolean bool) {
        if (str == null) {
            if (!d.f3885a) {
                return false;
            }
            d.c(f.class, "can't continue %d path = null", Integer.valueOf(i));
            return false;
        }
        File file = new File(str);
        boolean exists = file.exists();
        boolean isDirectory = file.isDirectory();
        if (!exists || isDirectory) {
            if (!d.f3885a) {
                return false;
            }
            d.c(f.class, "can't continue %d file not suit, exists[%B], directory[%B]", Integer.valueOf(i), Boolean.valueOf(exists), Boolean.valueOf(isDirectory));
            return false;
        }
        long length = file.length();
        long g = cVar.g();
        if (cVar.m() <= 1 && g == 0) {
            if (!d.f3885a) {
                return false;
            }
            d.c(f.class, "can't continue %d the downloaded-record is zero.", Integer.valueOf(i));
            return false;
        }
        long h = cVar.h();
        if (length < g || (h != -1 && (length > h || g >= h))) {
            if (!d.f3885a) {
                return false;
            }
            d.c(f.class, "can't continue %d dirty data fileLength[%d] sofar[%d] total[%d]", Integer.valueOf(i), Long.valueOf(length), Long.valueOf(g), Long.valueOf(h));
            return false;
        } else if (bool == null || bool.booleanValue() || h != length) {
            return true;
        } else {
            if (!d.f3885a) {
                return false;
            }
            d.c(f.class, "can't continue %d, because of the output stream doesn't support seek, but the task has already pre-allocated, so we only can download it from the very beginning.", Integer.valueOf(i));
            return false;
        }
    }

    public static boolean a(long j, long j2) {
        return j > ((long) c()) && j2 > d();
    }

    public static boolean a(Context context) {
        boolean endsWith;
        Boolean bool = d;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (e.a().d) {
            endsWith = true;
        } else if (((ActivityManager) context.getSystemService(TTDownloadField.TT_ACTIVITY)) == null) {
            d.d(f.class, "fail to get the activity manager!", new Object[0]);
            return false;
        } else {
            endsWith = ak.a(context).endsWith(":filedownloader");
        }
        Boolean valueOf = Boolean.valueOf(endsWith);
        d = valueOf;
        return valueOf.booleanValue();
    }

    public static long b(int i, com.kwai.filedownloader.kwai.b bVar) {
        long k = k(bVar.a("Content-Length"));
        String a2 = bVar.a("Transfer-Encoding");
        if (k < 0) {
            if (!(a2 != null && a2.equals(HttpHeaderValues.CHUNKED))) {
                if (!e.a().c) {
                    throw new FileDownloadGiveUpRetryException("can't know the size of the download file, and its Transfer-Encoding is not Chunked either.\nyou can ignore such exception by add http.lenient=true to the filedownloader.properties");
                }
                if (d.f3885a) {
                    d.c(f.class, "%d response header is not legal but HTTP lenient is true, so handle as the case of transfer encoding chunk", Integer.valueOf(i));
                }
            }
            return -1L;
        }
        return k;
    }

    public static String b() {
        return a("FileDownloader/%s", BuildConfig.VERSION_NAME);
    }

    public static String b(String str) {
        return a("%s.temp", str);
    }

    public static void b(Context context) {
        File c2 = c(context);
        try {
            c2.getParentFile().mkdirs();
            c2.createNewFile();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    public static void b(String str, String str2) {
        l(str2);
        i(str);
    }

    private static int c() {
        return f3889a;
    }

    private static File c(Context context) {
        return new File(context.getFilesDir().getAbsolutePath() + File.separator + "filedownloader", ".old_file_converted");
    }

    public static String c(String str) {
        try {
            byte[] digest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5).digest(str.getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder(digest.length * 2);
            for (byte b2 : digest) {
                int i = b2 & 255;
                if (i < 16) {
                    sb.append("0");
                }
                sb.append(Integer.toHexString(i));
            }
            return sb.toString();
        } catch (UnsupportedEncodingException e2) {
            throw new RuntimeException("Huh, UTF-8 should be supported?", e2);
        } catch (NoSuchAlgorithmException e3) {
            throw new RuntimeException("Huh, MD5 should be supported?", e3);
        }
    }

    private static String c(String str, String str2) {
        if (str2 != null) {
            if (str == null) {
                throw new IllegalStateException("can't generate real path, the directory is null");
            }
            return a("%s%s%s", str, File.separator, str2);
        }
        throw new IllegalStateException("can't generate real path, the file name is null");
    }

    private static long d() {
        return f3890b;
    }

    public static String d(String str) {
        if (str == null) {
            return null;
        }
        try {
            Matcher matcher = f.matcher(str);
            if (matcher.find()) {
                return matcher.group(1);
            }
        } catch (IllegalStateException unused) {
        }
        return null;
    }

    private static String e() {
        if (!TextUtils.isEmpty(c)) {
            return c;
        }
        return (c.a().getExternalCacheDir() == null ? Environment.getDownloadCacheDirectory() : c.a().getExternalCacheDir()).getAbsolutePath();
    }

    public static String e(String str) {
        int length = str.length();
        int i = 2;
        int i2 = (File.separatorChar == '\\' && length > 2 && str.charAt(1) == ':') ? 2 : 0;
        int lastIndexOf = str.lastIndexOf(File.separatorChar);
        if (lastIndexOf != -1 || i2 <= 0) {
            i = lastIndexOf;
        }
        if (i == -1 || str.charAt(length - 1) == File.separatorChar) {
            return null;
        }
        return (str.indexOf(File.separatorChar) == i && str.charAt(i2) == File.separatorChar) ? str.substring(0, i + 1) : str.substring(0, i);
    }

    public static String f(String str) {
        return "FileDownloader-" + str;
    }

    public static boolean g(String str) {
        return c.a().checkCallingOrSelfPermission(str) == 0;
    }

    public static com.kwai.filedownloader.d.a h(String str) {
        if (!TextUtils.isEmpty(str)) {
            File file = new File(str);
            if (file.exists() && file.isDirectory()) {
                file.delete();
                if (!file.createNewFile()) {
                    throw new RuntimeException(a("found invalid internal destination path[%s], & path is directory[%B]", str, Boolean.valueOf(file.isDirectory())));
                }
            }
            if (!file.exists() && !file.createNewFile()) {
                throw new IOException(a("create new file error  %s", file.getAbsolutePath()));
            }
            return com.kwai.filedownloader.download.b.a().a(file);
        }
        throw new RuntimeException("found invalid internal destination path, empty");
    }

    public static void i(String str) {
        if (str != null) {
            File file = new File(str);
            if (!file.exists()) {
                return;
            }
            file.delete();
        }
    }

    private static String j(String str) {
        return c(str);
    }

    private static long k(String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    private static void l(String str) {
        if (str != null) {
            File file = new File(str);
            if (!file.exists()) {
                return;
            }
            file.delete();
        }
    }
}
