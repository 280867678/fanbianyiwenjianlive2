package com.liulishuo.filedownloader.p250g;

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
import com.liulishuo.filedownloader.C4388b;
import com.liulishuo.filedownloader.exception.FileDownloadGiveUpRetryException;
import com.liulishuo.filedownloader.exception.FileDownloadSecurityException;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.liulishuo.filedownloader.p244a.FileDownloadConnection;
import com.liulishuo.filedownloader.p246c.CustomComponentHolder;
import com.liulishuo.filedownloader.p249f.FileDownloadOutputStream;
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

/* renamed from: com.liulishuo.filedownloader.g.h */
/* loaded from: classes2.dex */
public class FileDownloadUtils {

    /* renamed from: a */
    private static int f25273a = 65536;

    /* renamed from: b */
    private static long f25274b = 2000;

    /* renamed from: c */
    private static String f25275c = null;

    /* renamed from: d */
    private static Boolean f25276d = null;

    /* renamed from: e */
    private static final String f25277e = "filedownloader";

    /* renamed from: f */
    private static final String f25278f = ".old_file_converted";

    /* renamed from: g */
    private static Boolean f25279g = null;

    /* renamed from: h */
    private static final Pattern f25280h = Pattern.compile("attachment;\\s*filename\\*\\s*=\\s*\"*([^\"]*)'\\S*'([^\"]*)\"*");

    /* renamed from: i */
    private static final Pattern f25281i = Pattern.compile("attachment;\\s*filename\\s*=\\s*\"*([^\"\\n]*)\"*");

    /* renamed from: j */
    private static final String f25282j = "FileDownloader";

    /* renamed from: a */
    public static boolean m11308a(String str) {
        return true;
    }

    /* renamed from: a */
    public static void m11318a(int i) throws IllegalAccessException {
        if (m11311a(FileDownloadHelper.m11350a())) {
            f25273a = i;
            return;
        }
        throw new IllegalAccessException("This value is used in the :filedownloader process, so set this value in your process is without effect. You can add 'process.non-separate=true' in 'filedownloader.properties' to share the main process to FileDownloadService. Or you can configure this value in 'filedownloader.properties' by 'download.min-progress-step'.");
    }

    /* renamed from: a */
    public static void m11313a(long j) throws IllegalAccessException {
        if (m11311a(FileDownloadHelper.m11350a())) {
            f25274b = j;
            return;
        }
        throw new IllegalAccessException("This value is used in the :filedownloader process, so set this value in your process is without effect. You can add 'process.non-separate=true' in 'filedownloader.properties' to share the main process to FileDownloadService. Or you can configure this value in 'filedownloader.properties' by 'download.min-progress-time'.");
    }

    /* renamed from: a */
    public static int m11319a() {
        return f25273a;
    }

    /* renamed from: b */
    public static long m11301b() {
        return f25274b;
    }

    /* renamed from: c */
    public static String m11295c() {
        if (!TextUtils.isEmpty(f25275c)) {
            return f25275c;
        }
        if (FileDownloadHelper.m11350a().getExternalCacheDir() == null) {
            return Environment.getDownloadCacheDirectory().getAbsolutePath();
        }
        return FileDownloadHelper.m11350a().getExternalCacheDir().getAbsolutePath();
    }

    /* renamed from: b */
    public static String m11297b(String str) {
        return m11307a(m11295c(), m11291c(str));
    }

    /* renamed from: c */
    public static String m11291c(String str) {
        return m11280f(str);
    }

    /* renamed from: a */
    public static String m11307a(String str, String str2) {
        if (str2 == null) {
            throw new IllegalStateException("can't generate real path, the file name is null");
        } else if (str != null) {
            return m11304a("%s%s%s", str, File.separator, str2);
        } else {
            throw new IllegalStateException("can't generate real path, the directory is null");
        }
    }

    /* renamed from: d */
    public static void m11286d(String str) {
        f25275c = str;
    }

    /* renamed from: e */
    public static String m11283e(String str) {
        return m11304a("%s.temp", str);
    }

    /* renamed from: b */
    public static int m11296b(String str, String str2) {
        return CustomComponentHolder.m11647a().m11641b().mo11089a(str, str2, false);
    }

    /* renamed from: a */
    public static int m11306a(String str, String str2, boolean z) {
        return CustomComponentHolder.m11647a().m11641b().mo11089a(str, str2, z);
    }

    /* renamed from: f */
    public static String m11280f(String str) {
        try {
            byte[] digest = MessageDigest.getInstance("MD5").digest(str.getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder(digest.length * 2);
            for (byte b : digest) {
                int i = b & 255;
                if (i < 16) {
                    sb.append("0");
                }
                sb.append(Integer.toHexString(i));
            }
            return sb.toString();
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("Huh, UTF-8 should be supported?", e);
        } catch (NoSuchAlgorithmException e2) {
            throw new RuntimeException("Huh, MD5 should be supported?", e2);
        }
    }

    /* renamed from: d */
    public static String m11289d() {
        return m11303a(true);
    }

    /* renamed from: a */
    public static String m11303a(boolean z) {
        return m11302a(new Throwable().getStackTrace(), z);
    }

    /* renamed from: a */
    public static String m11302a(StackTraceElement[] stackTraceElementArr, boolean z) {
        if (stackTraceElementArr == null || stackTraceElementArr.length < 4) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 3; i < stackTraceElementArr.length; i++) {
            if (stackTraceElementArr[i].getClassName().contains(C4388b.f24981b)) {
                sb.append("[");
                sb.append(stackTraceElementArr[i].getClassName().substring(28));
                sb.append(":");
                sb.append(stackTraceElementArr[i].getMethodName());
                if (z) {
                    sb.append("(");
                    sb.append(stackTraceElementArr[i].getLineNumber());
                    sb.append(")]");
                } else {
                    sb.append("]");
                }
            }
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static boolean m11311a(Context context) {
        Boolean bool = f25276d;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean z = false;
        if (!FileDownloadProperties.m11332a().f25255d) {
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
                    FileDownloadLog.m11334d(FileDownloadUtils.class, "The running app process info list from ActivityManager is null or empty, maybe current App is not running.", new Object[0]);
                    return false;
                }
            } else {
                FileDownloadLog.m11334d(FileDownloadUtils.class, "fail to get the activity manager!", new Object[0]);
                return false;
            }
        } else {
            z = true;
        }
        f25276d = Boolean.valueOf(z);
        return f25276d.booleanValue();
    }

    /* renamed from: g */
    public static String[] m11279g(String str) {
        String[] split = str.split("\n");
        String[] strArr = new String[split.length * 2];
        for (int i = 0; i < split.length; i++) {
            String[] split2 = split[i].split(": ");
            int i2 = i * 2;
            strArr[i2] = split2[0];
            strArr[i2 + 1] = split2[1];
        }
        return strArr;
    }

    /* renamed from: h */
    public static long m11278h(String str) {
        StatFs statFs = new StatFs(str);
        if (Build.VERSION.SDK_INT >= 18) {
            return statFs.getAvailableBytes();
        }
        return statFs.getAvailableBlocks() * statFs.getBlockSize();
    }

    /* renamed from: a */
    public static String m11304a(String str, Object... objArr) {
        return String.format(Locale.ENGLISH, str, objArr);
    }

    /* renamed from: b */
    public static void m11299b(Context context) {
        File d = m11288d(context);
        try {
            d.getParentFile().mkdirs();
            d.createNewFile();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /* renamed from: c */
    public static boolean m11293c(Context context) {
        if (f25279g == null) {
            f25279g = Boolean.valueOf(m11288d(context).exists());
        }
        return f25279g.booleanValue();
    }

    /* renamed from: d */
    public static File m11288d(Context context) {
        return new File(context.getFilesDir().getAbsolutePath() + File.separator + "filedownloader", f25278f);
    }

    /* renamed from: i */
    public static long m11277i(String str) {
        if (str == null) {
            return -1L;
        }
        String[] split = str.split("/");
        if (split.length >= 2) {
            try {
                return Long.parseLong(split[1]);
            } catch (NumberFormatException unused) {
                FileDownloadLog.m11334d(FileDownloadUtils.class, "parse instance length failed with %s", str);
            }
        }
        return -1L;
    }

    /* renamed from: j */
    public static String m11276j(String str) {
        Matcher matcher;
        if (str == null) {
            return null;
        }
        try {
            matcher = f25280h.matcher(str);
        } catch (UnsupportedEncodingException | IllegalStateException unused) {
        }
        if (matcher.find()) {
            return URLDecoder.decode(matcher.group(2), matcher.group(1));
        }
        Matcher matcher2 = f25281i.matcher(str);
        if (matcher2.find()) {
            return matcher2.group(1);
        }
        return null;
    }

    /* renamed from: a */
    public static String m11305a(String str, boolean z, String str2) {
        if (str == null) {
            return null;
        }
        if (!z) {
            return str;
        }
        if (str2 == null) {
            return null;
        }
        return m11307a(str, str2);
    }

    /* renamed from: k */
    public static String m11275k(String str) {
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
        if (str.indexOf(File.separatorChar) == i && str.charAt(i2) == File.separatorChar) {
            return str.substring(0, i + 1);
        }
        return str.substring(0, i);
    }

    /* renamed from: l */
    public static String m11274l(String str) {
        return "FileDownloader-" + str;
    }

    /* renamed from: e */
    public static boolean m11285e() {
        ConnectivityManager connectivityManager = (ConnectivityManager) FileDownloadHelper.m11350a().getSystemService("connectivity");
        if (connectivityManager == null) {
            FileDownloadLog.m11334d(FileDownloadUtils.class, "failed to get connectivity manager!", new Object[0]);
            return true;
        }
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        return activeNetworkInfo == null || activeNetworkInfo.getType() != 1;
    }

    /* renamed from: m */
    public static boolean m11273m(String str) {
        return FileDownloadHelper.m11350a().checkCallingOrSelfPermission(str) == 0;
    }

    /* renamed from: n */
    public static long m11272n(String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    /* renamed from: a */
    public static String m11317a(int i, FileDownloadConnection bVar) {
        if (bVar != null) {
            String a = bVar.mo6385a("Etag");
            if (FileDownloadLog.f25240a) {
                FileDownloadLog.m11335c(FileDownloadUtils.class, "etag find %s for task(%d)", a, Integer.valueOf(i));
            }
            return a;
        }
        throw new RuntimeException("connection is null when findEtag");
    }

    /* renamed from: b */
    public static boolean m11300b(int i, FileDownloadConnection bVar) {
        if (i == 206 || i == 1) {
            return true;
        }
        return "bytes".equals(bVar.mo6385a("Accept-Ranges"));
    }

    /* renamed from: a */
    public static long m11310a(FileDownloadConnection bVar) {
        long b = m11298b(bVar);
        if (b < 0) {
            FileDownloadLog.m11334d(FileDownloadUtils.class, "don't get instance length fromContent-Range header", new Object[0]);
            b = -1;
        }
        if (b != 0 || !FileDownloadProperties.m11332a().f25259h) {
            return b;
        }
        return -1L;
    }

    /* renamed from: b */
    public static long m11298b(FileDownloadConnection bVar) {
        return m11277i(m11287d(bVar));
    }

    /* renamed from: d */
    private static String m11287d(FileDownloadConnection bVar) {
        return bVar.mo6385a(HttpHeaders.HEAD_KEY_CONTENT_RANGE);
    }

    /* renamed from: c */
    public static long m11294c(int i, FileDownloadConnection bVar) {
        long n = m11272n(bVar.mo6385a(HttpHeaders.HEAD_KEY_CONTENT_LENGTH));
        String a = bVar.mo6385a("Transfer-Encoding");
        if (n >= 0) {
            return n;
        }
        if (a != null && a.equals("chunked")) {
            return -1L;
        }
        if (!FileDownloadProperties.m11332a().f25254c) {
            throw new FileDownloadGiveUpRetryException("can't know the size of the download file, and its Transfer-Encoding is not Chunked either.\nyou can ignore such exception by add http.lenient=true to the filedownloader.properties");
        } else if (!FileDownloadLog.f25240a) {
            return -1L;
        } else {
            FileDownloadLog.m11335c(FileDownloadUtils.class, "%d response header is not legal but HTTP lenient is true, so handle as the case of transfer encoding chunk", Integer.valueOf(i));
            return -1L;
        }
    }

    /* renamed from: c */
    public static long m11292c(FileDownloadConnection bVar) {
        long o = m11271o(m11287d(bVar));
        if (o < 0) {
            return -1L;
        }
        return o;
    }

    /* renamed from: o */
    public static long m11271o(String str) {
        if (str == null || str.length() == 0) {
            return -1L;
        }
        try {
            Matcher matcher = Pattern.compile("bytes (\\d+)-(\\d+)/\\d+").matcher(str);
            if (matcher.find()) {
                return (Long.parseLong(matcher.group(2)) - Long.parseLong(matcher.group(1))) + 1;
            }
        } catch (Exception e) {
            FileDownloadLog.m11337a(FileDownloadUtils.class, e, "parse content length from content range error", new Object[0]);
        }
        return -1L;
    }

    /* renamed from: a */
    public static String m11309a(FileDownloadConnection bVar, String str) throws FileDownloadSecurityException {
        String j = m11276j(bVar.mo6385a(HttpHeaders.HEAD_KEY_CONTENT_DISPOSITION));
        if (TextUtils.isEmpty(j)) {
            return m11291c(str);
        }
        if (!j.contains("../")) {
            return j;
        }
        throw new FileDownloadSecurityException(m11304a("The filename [%s] from the response is not allowable, because it contains '../', which can raise the directory traversal vulnerability", j));
    }

    /* renamed from: p */
    public static FileDownloadOutputStream m11270p(String str) throws IOException {
        if (TextUtils.isEmpty(str)) {
            throw new RuntimeException("found invalid internal destination path, empty");
        } else if (m11308a(str)) {
            File file = new File(str);
            if (file.exists() && file.isDirectory()) {
                throw new RuntimeException(m11304a("found invalid internal destination path[%s], & path is directory[%B]", str, Boolean.valueOf(file.isDirectory())));
            } else if (file.exists() || file.createNewFile()) {
                return CustomComponentHolder.m11647a().m11643a(file);
            } else {
                throw new IOException(m11304a("create new file error  %s", file.getAbsolutePath()));
            }
        } else {
            throw new RuntimeException(m11304a("found invalid internal destination filename %s", str));
        }
    }

    /* renamed from: a */
    public static boolean m11316a(int i, FileDownloadModel fileDownloadModel) {
        return m11315a(i, fileDownloadModel, (Boolean) null);
    }

    /* renamed from: a */
    public static boolean m11315a(int i, FileDownloadModel fileDownloadModel, Boolean bool) {
        if (fileDownloadModel == null) {
            if (FileDownloadLog.f25240a) {
                FileDownloadLog.m11335c(FileDownloadUtils.class, "can't continue %d model == null", Integer.valueOf(i));
            }
            return false;
        } else if (fileDownloadModel.m11172e() != null) {
            return m11314a(i, fileDownloadModel, fileDownloadModel.m11172e(), bool);
        } else {
            if (FileDownloadLog.f25240a) {
                FileDownloadLog.m11335c(FileDownloadUtils.class, "can't continue %d temp path == null", Integer.valueOf(i));
            }
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m11314a(int i, FileDownloadModel fileDownloadModel, String str, Boolean bool) {
        if (str != null) {
            File file = new File(str);
            boolean exists = file.exists();
            boolean isDirectory = file.isDirectory();
            if (exists && !isDirectory) {
                long length = file.length();
                long g = fileDownloadModel.m11170g();
                if (fileDownloadModel.m11163n() > 1 || g != 0) {
                    long h = fileDownloadModel.m11169h();
                    if (length < g || (h != -1 && (length > h || g >= h))) {
                        if (!FileDownloadLog.f25240a) {
                            return false;
                        }
                        FileDownloadLog.m11335c(FileDownloadUtils.class, "can't continue %d dirty data fileLength[%d] sofar[%d] total[%d]", Integer.valueOf(i), Long.valueOf(length), Long.valueOf(g), Long.valueOf(h));
                        return false;
                    } else if (bool == null || bool.booleanValue() || h != length) {
                        return true;
                    } else {
                        if (!FileDownloadLog.f25240a) {
                            return false;
                        }
                        FileDownloadLog.m11335c(FileDownloadUtils.class, "can't continue %d, because of the output stream doesn't support seek, but the task has already pre-allocated, so we only can download it from the very beginning.", Integer.valueOf(i));
                        return false;
                    }
                } else if (!FileDownloadLog.f25240a) {
                    return false;
                } else {
                    FileDownloadLog.m11335c(FileDownloadUtils.class, "can't continue %d the downloaded-record is zero.", Integer.valueOf(i));
                    return false;
                }
            } else if (!FileDownloadLog.f25240a) {
                return false;
            } else {
                FileDownloadLog.m11335c(FileDownloadUtils.class, "can't continue %d file not suit, exists[%B], directory[%B]", Integer.valueOf(i), Boolean.valueOf(exists), Boolean.valueOf(isDirectory));
                return false;
            }
        } else if (!FileDownloadLog.f25240a) {
            return false;
        } else {
            FileDownloadLog.m11335c(FileDownloadUtils.class, "can't continue %d path = null", Integer.valueOf(i));
            return false;
        }
    }

    /* renamed from: c */
    public static void m11290c(String str, String str2) {
        m11269q(str2);
        m11268r(str);
    }

    /* renamed from: q */
    public static void m11269q(String str) {
        if (str != null) {
            File file = new File(str);
            if (file.exists()) {
                file.delete();
            }
        }
    }

    /* renamed from: r */
    public static void m11268r(String str) {
        if (str != null) {
            File file = new File(str);
            if (file.exists()) {
                file.delete();
            }
        }
    }

    /* renamed from: a */
    public static boolean m11312a(long j, long j2) {
        return j > ((long) m11319a()) && j2 > m11301b();
    }

    /* renamed from: f */
    public static String m11282f() {
        return m11304a("FileDownloader/%s", C4388b.f24985f);
    }

    /* renamed from: f */
    private static boolean m11281f(Context context) {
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

    /* renamed from: e */
    public static boolean m11284e(Context context) {
        return Build.VERSION.SDK_INT >= 26 && !m11281f(context);
    }
}
