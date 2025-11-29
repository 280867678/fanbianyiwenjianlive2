package com.liulishuo.filedownloader.n0;

import android.app.ActivityManager;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Environment;
import android.os.PowerManager;
import android.os.Process;
import android.os.StatFs;
import android.text.TextUtils;
import com.liulishuo.filedownloader.exception.FileDownloadGiveUpRetryException;
import com.liulishuo.filedownloader.exception.FileDownloadSecurityException;
import com.liulishuo.filedownloader.h0.b;
import com.liulishuo.filedownloader.j0.c;
import com.liulishuo.filedownloader.m0.a;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.lzy.okgo.model.HttpHeaders;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: FileDownloadUtils.java */
/* loaded from: classes2.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    private static int f7983a = 65536;

    /* renamed from: b  reason: collision with root package name */
    private static long f7984b = 2000;

    /* renamed from: c  reason: collision with root package name */
    private static String f7985c = null;

    /* renamed from: d  reason: collision with root package name */
    private static Boolean f7986d = null;
    private static final String e = "filedownloader";
    private static final String f = ".old_file_converted";
    private static Boolean g = null;
    private static final Pattern h = Pattern.compile("attachment;\\s*filename\\*\\s*=\\s*\"*([^\"]*)'\\S*'([^\"]*)\"*");
    private static final Pattern i = Pattern.compile("attachment;\\s*filename\\s*=\\s*\"*([^\"\\n]*)\"*");
    private static final String j = "FileDownloader";

    public static void a(int i2) throws IllegalAccessException {
        if (c(d.a())) {
            f7983a = i2;
            return;
        }
        throw new IllegalAccessException("This value is used in the :filedownloader process, so set this value in your process is without effect. You can add 'process.non-separate=true' in 'filedownloader.properties' to share the main process to FileDownloadService. Or you can configure this value in 'filedownloader.properties' by 'download.min-progress-step'.");
    }

    public static String b() {
        if (!TextUtils.isEmpty(f7985c)) {
            return f7985c;
        }
        if (d.a().getExternalCacheDir() == null) {
            return Environment.getDownloadCacheDirectory().getAbsolutePath();
        }
        return d.a().getExternalCacheDir().getAbsolutePath();
    }

    public static int c() {
        return f7983a;
    }

    public static long d() {
        return f7984b;
    }

    public static String e() {
        return a(true);
    }

    public static boolean f() {
        ConnectivityManager connectivityManager = (ConnectivityManager) d.a().getSystemService("connectivity");
        if (connectivityManager == null) {
            e.e(h.class, "failed to get connectivity manager!", new Object[0]);
            return true;
        }
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        return activeNetworkInfo == null || activeNetworkInfo.getType() != 1;
    }

    public static String g(String str) {
        return n(str);
    }

    public static String h(String str) {
        return b(b(), g(str));
    }

    public static long i(String str) {
        StatFs statFs = new StatFs(str);
        if (Build.VERSION.SDK_INT >= 18) {
            return statFs.getAvailableBytes();
        }
        return statFs.getAvailableBlocks() * statFs.getBlockSize();
    }

    public static String j(String str) {
        int length = str.length();
        int i2 = 2;
        int i3 = (File.separatorChar == '\\' && length > 2 && str.charAt(1) == ':') ? 2 : 0;
        int lastIndexOf = str.lastIndexOf(File.separatorChar);
        if (lastIndexOf != -1 || i3 <= 0) {
            i2 = lastIndexOf;
        }
        if (i2 == -1) {
            return null;
        }
        char charAt = str.charAt(length - 1);
        char c2 = File.separatorChar;
        if (charAt == c2) {
            return null;
        }
        if (str.indexOf(c2) == i2 && str.charAt(i3) == File.separatorChar) {
            return str.substring(0, i2 + 1);
        }
        return str.substring(0, i2);
    }

    public static String k(String str) {
        return a("%s.temp", str);
    }

    public static String l(String str) {
        return "FileDownloader-" + str;
    }

    public static boolean m(String str) {
        return true;
    }

    public static String n(String str) {
        try {
            byte[] digest = MessageDigest.getInstance("MD5").digest(str.getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder(digest.length * 2);
            for (byte b2 : digest) {
                int i2 = b2 & 255;
                if (i2 < 16) {
                    sb.append("0");
                }
                sb.append(Integer.toHexString(i2));
            }
            return sb.toString();
        } catch (UnsupportedEncodingException e2) {
            throw new RuntimeException("Huh, UTF-8 should be supported?", e2);
        } catch (NoSuchAlgorithmException e3) {
            throw new RuntimeException("Huh, MD5 should be supported?", e3);
        }
    }

    public static String o(String str) {
        Matcher matcher;
        if (str == null) {
            return null;
        }
        try {
            matcher = h.matcher(str);
        } catch (UnsupportedEncodingException | IllegalStateException unused) {
        }
        if (matcher.find()) {
            return URLDecoder.decode(matcher.group(2), matcher.group(1));
        }
        Matcher matcher2 = i.matcher(str);
        if (matcher2.find()) {
            return matcher2.group(1);
        }
        return null;
    }

    public static long p(String str) {
        if (!(str == null || str.length() == 0)) {
            try {
                Matcher matcher = Pattern.compile("bytes (\\d+)-(\\d+)/\\d+").matcher(str);
                if (matcher.find()) {
                    return (Long.parseLong(matcher.group(2)) - Long.parseLong(matcher.group(1))) + 1;
                }
            } catch (Exception e2) {
                e.a(h.class, e2, "parse content length from content range error", new Object[0]);
            }
        }
        return -1L;
    }

    public static long q(String str) {
        if (str == null) {
            return -1L;
        }
        String[] split = str.split("/");
        if (split.length >= 2) {
            try {
                return Long.parseLong(split[1]);
            } catch (NumberFormatException unused) {
                e.e(h.class, "parse instance length failed with %s", str);
            }
        }
        return -1L;
    }

    public static void r(String str) {
        f7985c = str;
    }

    public static int c(String str, String str2) {
        return c.i().c().a(str, str2, false);
    }

    public static boolean d(Context context) {
        if (g == null) {
            g = Boolean.valueOf(a(context).exists());
        }
        return g.booleanValue();
    }

    public static void e(Context context) {
        File a2 = a(context);
        try {
            a2.getParentFile().mkdirs();
            a2.createNewFile();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    public static void a(long j2) throws IllegalAccessException {
        if (c(d.a())) {
            f7984b = j2;
            return;
        }
        throw new IllegalAccessException("This value is used in the :filedownloader process, so set this value in your process is without effect. You can add 'process.non-separate=true' in 'filedownloader.properties' to share the main process to FileDownloadService. Or you can configure this value in 'filedownloader.properties' by 'download.min-progress-time'.");
    }

    public static boolean c(Context context) {
        Boolean bool = f7986d;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean z = false;
        if (!f.a().f7976d) {
            int myPid = Process.myPid();
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null) {
                List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
                if (runningAppProcesses != null && !runningAppProcesses.isEmpty()) {
                    Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        ActivityManager.RunningAppProcessInfo next = it.next();
                        if (next.pid == myPid) {
                            z = next.processName.endsWith(":filedownloader");
                            break;
                        }
                    }
                } else {
                    e.e(h.class, "The running app process info list from ActivityManager is null or empty, maybe current App is not running.", new Object[0]);
                    return false;
                }
            } else {
                e.e(h.class, "fail to get the activity manager!", new Object[0]);
                return false;
            }
        } else {
            z = true;
        }
        f7986d = Boolean.valueOf(z);
        return f7986d.booleanValue();
    }

    private static String d(b bVar) {
        return bVar.a(HttpHeaders.HEAD_KEY_CONTENT_RANGE);
    }

    public static String b(String str, String str2) {
        if (str2 == null) {
            throw new IllegalStateException("can't generate real path, the file name is null");
        } else if (str != null) {
            return a("%s%s%s", str, File.separator, str2);
        } else {
            throw new IllegalStateException("can't generate real path, the directory is null");
        }
    }

    public static a d(String str) throws IOException {
        if (TextUtils.isEmpty(str)) {
            throw new RuntimeException("found invalid internal destination path, empty");
        } else if (m(str)) {
            File file = new File(str);
            if (file.exists() && file.isDirectory()) {
                throw new RuntimeException(a("found invalid internal destination path[%s], & path is directory[%B]", str, Boolean.valueOf(file.isDirectory())));
            } else if (file.exists() || file.createNewFile()) {
                return c.i().a(file);
            } else {
                throw new IOException(a("create new file error  %s", file.getAbsolutePath()));
            }
        } else {
            throw new RuntimeException(a("found invalid internal destination filename %s", str));
        }
    }

    public static void e(String str) {
        if (str != null) {
            File file = new File(str);
            if (file.exists()) {
                file.delete();
            }
        }
    }

    public static void f(String str) {
        if (str != null) {
            File file = new File(str);
            if (file.exists()) {
                file.delete();
            }
        }
    }

    public static int a(String str, String str2, boolean z) {
        return c.i().c().a(str, str2, z);
    }

    public static String a(boolean z) {
        return a(new Throwable().getStackTrace(), z);
    }

    public static long b(String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public static boolean f(Context context) {
        return Build.VERSION.SDK_INT >= 26 && !b(context);
    }

    public static String b(int i2, b bVar) {
        if (bVar != null) {
            String a2 = bVar.a("Etag");
            if (e.f7971a) {
                e.a(h.class, "etag find %s for task(%d)", a2, Integer.valueOf(i2));
            }
            return a2;
        }
        throw new RuntimeException("connection is null when findEtag");
    }

    public static String a(StackTraceElement[] stackTraceElementArr, boolean z) {
        if (stackTraceElementArr == null || stackTraceElementArr.length < 4) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i2 = 3; i2 < stackTraceElementArr.length; i2++) {
            if (stackTraceElementArr[i2].getClassName().contains(com.liulishuo.filedownloader.b.f7819b)) {
                sb.append("[");
                sb.append(stackTraceElementArr[i2].getClassName().substring(28));
                sb.append(":");
                sb.append(stackTraceElementArr[i2].getMethodName());
                if (z) {
                    sb.append("(");
                    sb.append(stackTraceElementArr[i2].getLineNumber());
                    sb.append(")]");
                } else {
                    sb.append("]");
                }
            }
        }
        return sb.toString();
    }

    public static long b(b bVar) {
        long c2 = c(bVar);
        if (c2 < 0) {
            e.e(h.class, "don't get instance length fromContent-Range header", new Object[0]);
            c2 = -1;
        }
        if (c2 != 0 || !f.a().h) {
            return c2;
        }
        return -1L;
    }

    private static boolean b(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        PowerManager powerManager;
        ActivityManager activityManager = (ActivityManager) context.getApplicationContext().getSystemService("activity");
        if (activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null || (powerManager = (PowerManager) context.getSystemService("power")) == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT > 19) {
            if (!powerManager.isInteractive()) {
                return false;
            }
        } else if (!powerManager.isScreenOn()) {
            return false;
        }
        String packageName = context.getApplicationContext().getPackageName();
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.processName.equals(packageName) && runningAppProcessInfo.importance == 100) {
                return true;
            }
        }
        return false;
    }

    public static String[] c(String str) {
        String[] split = str.split("\n");
        String[] strArr = new String[split.length * 2];
        for (int i2 = 0; i2 < split.length; i2++) {
            String[] split2 = split[i2].split(": ");
            int i3 = i2 * 2;
            strArr[i3] = split2[0];
            strArr[i3 + 1] = split2[1];
        }
        return strArr;
    }

    public static String a(String str, Object... objArr) {
        return String.format(Locale.ENGLISH, str, objArr);
    }

    public static boolean c(int i2, b bVar) {
        if (i2 == 206 || i2 == 1) {
            return true;
        }
        return "bytes".equals(bVar.a("Accept-Ranges"));
    }

    public static File a(Context context) {
        return new File(context.getFilesDir().getAbsolutePath() + File.separator + "filedownloader", f);
    }

    public static String a(String str, boolean z, String str2) {
        if (str == null) {
            return null;
        }
        if (!z) {
            return str;
        }
        if (str2 == null) {
            return null;
        }
        return b(str, str2);
    }

    public static long c(b bVar) {
        return q(d(bVar));
    }

    public static boolean a(String str) {
        return d.a().checkCallingOrSelfPermission(str) == 0;
    }

    public static long a(int i2, b bVar) {
        long b2 = b(bVar.a(HttpHeaders.HEAD_KEY_CONTENT_LENGTH));
        String a2 = bVar.a("Transfer-Encoding");
        if (b2 >= 0) {
            return b2;
        }
        if (a2 != null && a2.equals("chunked")) {
            return -1L;
        }
        if (!f.a().f7975c) {
            throw new FileDownloadGiveUpRetryException("can't know the size of the download file, and its Transfer-Encoding is not Chunked either.\nyou can ignore such exception by add http.lenient=true to the filedownloader.properties");
        } else if (!e.f7971a) {
            return -1L;
        } else {
            e.a(h.class, "%d response header is not legal but HTTP lenient is true, so handle as the case of transfer encoding chunk", Integer.valueOf(i2));
            return -1L;
        }
    }

    public static long a(b bVar) {
        long p = p(d(bVar));
        if (p < 0) {
            return -1L;
        }
        return p;
    }

    public static String a(b bVar, String str) throws FileDownloadSecurityException {
        String o = o(bVar.a(HttpHeaders.HEAD_KEY_CONTENT_DISPOSITION));
        if (TextUtils.isEmpty(o)) {
            return g(str);
        }
        if (!o.contains("../")) {
            return o;
        }
        throw new FileDownloadSecurityException(a("The filename [%s] from the response is not allowable, because it contains '../', which can raise the directory traversal vulnerability", o));
    }

    public static boolean a(int i2, FileDownloadModel fileDownloadModel) {
        return a(i2, fileDownloadModel, (Boolean) null);
    }

    public static boolean a(int i2, FileDownloadModel fileDownloadModel, Boolean bool) {
        if (fileDownloadModel == null) {
            if (e.f7971a) {
                e.a(h.class, "can't continue %d model == null", Integer.valueOf(i2));
            }
            return false;
        } else if (fileDownloadModel.m() != null) {
            return a(i2, fileDownloadModel, fileDownloadModel.m(), bool);
        } else {
            if (e.f7971a) {
                e.a(h.class, "can't continue %d temp path == null", Integer.valueOf(i2));
            }
            return false;
        }
    }

    public static boolean a(int i2, FileDownloadModel fileDownloadModel, String str, Boolean bool) {
        if (str != null) {
            File file = new File(str);
            boolean exists = file.exists();
            boolean isDirectory = file.isDirectory();
            if (exists && !isDirectory) {
                long length = file.length();
                long j2 = fileDownloadModel.j();
                if (fileDownloadModel.d() > 1 || j2 != 0) {
                    long n = fileDownloadModel.n();
                    if (length < j2 || (n != -1 && (length > n || j2 >= n))) {
                        if (!e.f7971a) {
                            return false;
                        }
                        e.a(h.class, "can't continue %d dirty data fileLength[%d] sofar[%d] total[%d]", Integer.valueOf(i2), Long.valueOf(length), Long.valueOf(j2), Long.valueOf(n));
                        return false;
                    } else if (bool == null || bool.booleanValue() || n != length) {
                        return true;
                    } else {
                        if (!e.f7971a) {
                            return false;
                        }
                        e.a(h.class, "can't continue %d, because of the output stream doesn't support seek, but the task has already pre-allocated, so we only can download it from the very beginning.", Integer.valueOf(i2));
                        return false;
                    }
                } else if (!e.f7971a) {
                    return false;
                } else {
                    e.a(h.class, "can't continue %d the downloaded-record is zero.", Integer.valueOf(i2));
                    return false;
                }
            } else if (!e.f7971a) {
                return false;
            } else {
                e.a(h.class, "can't continue %d file not suit, exists[%B], directory[%B]", Integer.valueOf(i2), Boolean.valueOf(exists), Boolean.valueOf(isDirectory));
                return false;
            }
        } else if (!e.f7971a) {
            return false;
        } else {
            e.a(h.class, "can't continue %d path = null", Integer.valueOf(i2));
            return false;
        }
    }

    public static void a(String str, String str2) {
        f(str2);
        e(str);
    }

    public static boolean a(long j2, long j3) {
        return j2 > ((long) c()) && j3 > d();
    }

    public static String a() {
        return a("FileDownloader/%s", com.liulishuo.filedownloader.b.f);
    }
}
