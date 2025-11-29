package com.liulishuo.filedownloader.p274g;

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
import com.liulishuo.filedownloader.C4777b;
import com.liulishuo.filedownloader.exception.FileDownloadGiveUpRetryException;
import com.liulishuo.filedownloader.exception.FileDownloadSecurityException;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.liulishuo.filedownloader.p268a.FileDownloadConnection;
import com.liulishuo.filedownloader.p270c.CustomComponentHolder;
import com.liulishuo.filedownloader.p273f.FileDownloadOutputStream;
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
    private static int f27457a = 65536;

    /* renamed from: b */
    private static long f27458b = 2000;

    /* renamed from: c */
    private static String f27459c = null;

    /* renamed from: d */
    private static Boolean f27460d = null;

    /* renamed from: e */
    private static final String f27461e = "filedownloader";

    /* renamed from: f */
    private static final String f27462f = ".old_file_converted";

    /* renamed from: g */
    private static Boolean f27463g = null;

    /* renamed from: h */
    private static final Pattern f27464h = Pattern.compile("attachment;\\s*filename\\*\\s*=\\s*\"*([^\"]*)'\\S*'([^\"]*)\"*");

    /* renamed from: i */
    private static final Pattern f27465i = Pattern.compile("attachment;\\s*filename\\s*=\\s*\"*([^\"\\n]*)\"*");

    /* renamed from: j */
    private static final String f27466j = "FileDownloader";

    /* renamed from: a */
    public static boolean m13710a(String str) {
        return true;
    }

    /* renamed from: a */
    public static void m13720a(int i) throws IllegalAccessException {
        if (m13713a(FileDownloadHelper.m13752a())) {
            f27457a = i;
            return;
        }
        throw new IllegalAccessException("This value is used in the :filedownloader process, so set this value in your process is without effect. You can add 'process.non-separate=true' in 'filedownloader.properties' to share the main process to FileDownloadService. Or you can configure this value in 'filedownloader.properties' by 'download.min-progress-step'.");
    }

    /* renamed from: a */
    public static void m13715a(long j) throws IllegalAccessException {
        if (m13713a(FileDownloadHelper.m13752a())) {
            f27458b = j;
            return;
        }
        throw new IllegalAccessException("This value is used in the :filedownloader process, so set this value in your process is without effect. You can add 'process.non-separate=true' in 'filedownloader.properties' to share the main process to FileDownloadService. Or you can configure this value in 'filedownloader.properties' by 'download.min-progress-time'.");
    }

    /* renamed from: a */
    public static int m13721a() {
        return f27457a;
    }

    /* renamed from: b */
    public static long m13703b() {
        return f27458b;
    }

    /* renamed from: c */
    public static String m13697c() {
        if (!TextUtils.isEmpty(f27459c)) {
            return f27459c;
        }
        if (FileDownloadHelper.m13752a().getExternalCacheDir() == null) {
            return Environment.getDownloadCacheDirectory().getAbsolutePath();
        }
        return FileDownloadHelper.m13752a().getExternalCacheDir().getAbsolutePath();
    }

    /* renamed from: b */
    public static String m13699b(String str) {
        return m13709a(m13697c(), m13693c(str));
    }

    /* renamed from: c */
    public static String m13693c(String str) {
        return m13682f(str);
    }

    /* renamed from: a */
    public static String m13709a(String str, String str2) {
        if (str2 == null) {
            throw new IllegalStateException("can't generate real path, the file name is null");
        } else if (str != null) {
            return m13706a("%s%s%s", str, File.separator, str2);
        } else {
            throw new IllegalStateException("can't generate real path, the directory is null");
        }
    }

    /* renamed from: d */
    public static void m13688d(String str) {
        f27459c = str;
    }

    /* renamed from: e */
    public static String m13685e(String str) {
        return m13706a("%s.temp", str);
    }

    /* renamed from: b */
    public static int m13698b(String str, String str2) {
        return CustomComponentHolder.m14049a().m14043b().mo13491a(str, str2, false);
    }

    /* renamed from: a */
    public static int m13708a(String str, String str2, boolean z) {
        return CustomComponentHolder.m14049a().m14043b().mo13491a(str, str2, z);
    }

    /* renamed from: f */
    public static String m13682f(String str) {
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
    public static String m13691d() {
        return m13705a(true);
    }

    /* renamed from: a */
    public static String m13705a(boolean z) {
        return m13704a(new Throwable().getStackTrace(), z);
    }

    /* renamed from: a */
    public static String m13704a(StackTraceElement[] stackTraceElementArr, boolean z) {
        if (stackTraceElementArr == null || stackTraceElementArr.length < 4) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 3; i < stackTraceElementArr.length; i++) {
            if (stackTraceElementArr[i].getClassName().contains(C4777b.f27165b)) {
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
    public static boolean m13713a(Context context) {
        Boolean bool = f27460d;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean z = false;
        if (!FileDownloadProperties.m13734a().f27439d) {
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
                    FileDownloadLog.m13736d(FileDownloadUtils.class, "The running app process info list from ActivityManager is null or empty, maybe current App is not running.", new Object[0]);
                    return false;
                }
            } else {
                FileDownloadLog.m13736d(FileDownloadUtils.class, "fail to get the activity manager!", new Object[0]);
                return false;
            }
        } else {
            z = true;
        }
        f27460d = Boolean.valueOf(z);
        return f27460d.booleanValue();
    }

    /* renamed from: g */
    public static String[] m13681g(String str) {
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
    public static long m13680h(String str) {
        StatFs statFs = new StatFs(str);
        if (Build.VERSION.SDK_INT >= 18) {
            return statFs.getAvailableBytes();
        }
        return statFs.getAvailableBlocks() * statFs.getBlockSize();
    }

    /* renamed from: a */
    public static String m13706a(String str, Object... objArr) {
        return String.format(Locale.ENGLISH, str, objArr);
    }

    /* renamed from: b */
    public static void m13701b(Context context) {
        File d = m13690d(context);
        try {
            d.getParentFile().mkdirs();
            d.createNewFile();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /* renamed from: c */
    public static boolean m13695c(Context context) {
        if (f27463g == null) {
            f27463g = Boolean.valueOf(m13690d(context).exists());
        }
        return f27463g.booleanValue();
    }

    /* renamed from: d */
    public static File m13690d(Context context) {
        return new File(context.getFilesDir().getAbsolutePath() + File.separator + "filedownloader", f27462f);
    }

    /* renamed from: i */
    public static long m13679i(String str) {
        if (str == null) {
            return -1L;
        }
        String[] split = str.split("/");
        if (split.length >= 2) {
            try {
                return Long.parseLong(split[1]);
            } catch (NumberFormatException unused) {
                FileDownloadLog.m13736d(FileDownloadUtils.class, "parse instance length failed with %s", str);
            }
        }
        return -1L;
    }

    /* renamed from: j */
    public static String m13678j(String str) {
        Matcher matcher;
        if (str == null) {
            return null;
        }
        try {
            matcher = f27464h.matcher(str);
        } catch (UnsupportedEncodingException | IllegalStateException unused) {
        }
        if (matcher.find()) {
            return URLDecoder.decode(matcher.group(2), matcher.group(1));
        }
        Matcher matcher2 = f27465i.matcher(str);
        if (matcher2.find()) {
            return matcher2.group(1);
        }
        return null;
    }

    /* renamed from: a */
    public static String m13707a(String str, boolean z, String str2) {
        if (str == null) {
            return null;
        }
        if (!z) {
            return str;
        }
        if (str2 == null) {
            return null;
        }
        return m13709a(str, str2);
    }

    /* renamed from: k */
    public static String m13677k(String str) {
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
    public static String m13676l(String str) {
        return "FileDownloader-" + str;
    }

    /* renamed from: e */
    public static boolean m13687e() {
        ConnectivityManager connectivityManager = (ConnectivityManager) FileDownloadHelper.m13752a().getSystemService("connectivity");
        if (connectivityManager == null) {
            FileDownloadLog.m13736d(FileDownloadUtils.class, "failed to get connectivity manager!", new Object[0]);
            return true;
        }
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        return activeNetworkInfo == null || activeNetworkInfo.getType() != 1;
    }

    /* renamed from: m */
    public static boolean m13675m(String str) {
        return FileDownloadHelper.m13752a().checkCallingOrSelfPermission(str) == 0;
    }

    /* renamed from: n */
    public static long m13674n(String str) {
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
    public static String m13719a(int i, FileDownloadConnection bVar) {
        if (bVar != null) {
            String a = bVar.mo6422a("Etag");
            if (FileDownloadLog.f27424a) {
                FileDownloadLog.m13737c(FileDownloadUtils.class, "etag find %s for task(%d)", a, Integer.valueOf(i));
            }
            return a;
        }
        throw new RuntimeException("connection is null when findEtag");
    }

    /* renamed from: b */
    public static boolean m13702b(int i, FileDownloadConnection bVar) {
        if (i == 206 || i == 1) {
            return true;
        }
        return "bytes".equals(bVar.mo6422a("Accept-Ranges"));
    }

    /* renamed from: a */
    public static long m13712a(FileDownloadConnection bVar) {
        long b = m13700b(bVar);
        if (b < 0) {
            FileDownloadLog.m13736d(FileDownloadUtils.class, "don't get instance length fromContent-Range header", new Object[0]);
            b = -1;
        }
        if (b != 0 || !FileDownloadProperties.m13734a().f27443h) {
            return b;
        }
        return -1L;
    }

    /* renamed from: b */
    public static long m13700b(FileDownloadConnection bVar) {
        return m13679i(m13689d(bVar));
    }

    /* renamed from: d */
    private static String m13689d(FileDownloadConnection bVar) {
        return bVar.mo6422a(HttpHeaders.HEAD_KEY_CONTENT_RANGE);
    }

    /* renamed from: c */
    public static long m13696c(int i, FileDownloadConnection bVar) {
        long n = m13674n(bVar.mo6422a(HttpHeaders.HEAD_KEY_CONTENT_LENGTH));
        String a = bVar.mo6422a("Transfer-Encoding");
        if (n >= 0) {
            return n;
        }
        if (a != null && a.equals("chunked")) {
            return -1L;
        }
        if (!FileDownloadProperties.m13734a().f27438c) {
            throw new FileDownloadGiveUpRetryException("can't know the size of the download file, and its Transfer-Encoding is not Chunked either.\nyou can ignore such exception by add http.lenient=true to the filedownloader.properties");
        } else if (!FileDownloadLog.f27424a) {
            return -1L;
        } else {
            FileDownloadLog.m13737c(FileDownloadUtils.class, "%d response header is not legal but HTTP lenient is true, so handle as the case of transfer encoding chunk", Integer.valueOf(i));
            return -1L;
        }
    }

    /* renamed from: c */
    public static long m13694c(FileDownloadConnection bVar) {
        long o = m13673o(m13689d(bVar));
        if (o < 0) {
            return -1L;
        }
        return o;
    }

    /* renamed from: o */
    public static long m13673o(String str) {
        if (str == null || str.length() == 0) {
            return -1L;
        }
        try {
            Matcher matcher = Pattern.compile("bytes (\\d+)-(\\d+)/\\d+").matcher(str);
            if (matcher.find()) {
                return (Long.parseLong(matcher.group(2)) - Long.parseLong(matcher.group(1))) + 1;
            }
        } catch (Exception e) {
            FileDownloadLog.m13739a(FileDownloadUtils.class, e, "parse content length from content range error", new Object[0]);
        }
        return -1L;
    }

    /* renamed from: a */
    public static String m13711a(FileDownloadConnection bVar, String str) throws FileDownloadSecurityException {
        String j = m13678j(bVar.mo6422a(HttpHeaders.HEAD_KEY_CONTENT_DISPOSITION));
        if (TextUtils.isEmpty(j)) {
            return m13693c(str);
        }
        if (!j.contains("../")) {
            return j;
        }
        throw new FileDownloadSecurityException(m13706a("The filename [%s] from the response is not allowable, because it contains '../', which can raise the directory traversal vulnerability", j));
    }

    /* renamed from: p */
    public static FileDownloadOutputStream m13672p(String str) throws IOException {
        if (TextUtils.isEmpty(str)) {
            throw new RuntimeException("found invalid internal destination path, empty");
        } else if (m13710a(str)) {
            File file = new File(str);
            if (file.exists() && file.isDirectory()) {
                throw new RuntimeException(m13706a("found invalid internal destination path[%s], & path is directory[%B]", str, Boolean.valueOf(file.isDirectory())));
            } else if (file.exists() || file.createNewFile()) {
                return CustomComponentHolder.m14049a().m14045a(file);
            } else {
                throw new IOException(m13706a("create new file error  %s", file.getAbsolutePath()));
            }
        } else {
            throw new RuntimeException(m13706a("found invalid internal destination filename %s", str));
        }
    }

    /* renamed from: a */
    public static boolean m13718a(int i, FileDownloadModel fileDownloadModel) {
        return m13717a(i, fileDownloadModel, (Boolean) null);
    }

    /* renamed from: a */
    public static boolean m13717a(int i, FileDownloadModel fileDownloadModel, Boolean bool) {
        if (fileDownloadModel == null) {
            if (FileDownloadLog.f27424a) {
                FileDownloadLog.m13737c(FileDownloadUtils.class, "can't continue %d model == null", Integer.valueOf(i));
            }
            return false;
        } else if (fileDownloadModel.m13574e() != null) {
            return m13716a(i, fileDownloadModel, fileDownloadModel.m13574e(), bool);
        } else {
            if (FileDownloadLog.f27424a) {
                FileDownloadLog.m13737c(FileDownloadUtils.class, "can't continue %d temp path == null", Integer.valueOf(i));
            }
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m13716a(int i, FileDownloadModel fileDownloadModel, String str, Boolean bool) {
        if (str != null) {
            File file = new File(str);
            boolean exists = file.exists();
            boolean isDirectory = file.isDirectory();
            if (exists && !isDirectory) {
                long length = file.length();
                long g = fileDownloadModel.m13572g();
                if (fileDownloadModel.m13565n() > 1 || g != 0) {
                    long h = fileDownloadModel.m13571h();
                    if (length < g || (h != -1 && (length > h || g >= h))) {
                        if (!FileDownloadLog.f27424a) {
                            return false;
                        }
                        FileDownloadLog.m13737c(FileDownloadUtils.class, "can't continue %d dirty data fileLength[%d] sofar[%d] total[%d]", Integer.valueOf(i), Long.valueOf(length), Long.valueOf(g), Long.valueOf(h));
                        return false;
                    } else if (bool == null || bool.booleanValue() || h != length) {
                        return true;
                    } else {
                        if (!FileDownloadLog.f27424a) {
                            return false;
                        }
                        FileDownloadLog.m13737c(FileDownloadUtils.class, "can't continue %d, because of the output stream doesn't support seek, but the task has already pre-allocated, so we only can download it from the very beginning.", Integer.valueOf(i));
                        return false;
                    }
                } else if (!FileDownloadLog.f27424a) {
                    return false;
                } else {
                    FileDownloadLog.m13737c(FileDownloadUtils.class, "can't continue %d the downloaded-record is zero.", Integer.valueOf(i));
                    return false;
                }
            } else if (!FileDownloadLog.f27424a) {
                return false;
            } else {
                FileDownloadLog.m13737c(FileDownloadUtils.class, "can't continue %d file not suit, exists[%B], directory[%B]", Integer.valueOf(i), Boolean.valueOf(exists), Boolean.valueOf(isDirectory));
                return false;
            }
        } else if (!FileDownloadLog.f27424a) {
            return false;
        } else {
            FileDownloadLog.m13737c(FileDownloadUtils.class, "can't continue %d path = null", Integer.valueOf(i));
            return false;
        }
    }

    /* renamed from: c */
    public static void m13692c(String str, String str2) {
        m13671q(str2);
        m13670r(str);
    }

    /* renamed from: q */
    public static void m13671q(String str) {
        if (str != null) {
            File file = new File(str);
            if (file.exists()) {
                file.delete();
            }
        }
    }

    /* renamed from: r */
    public static void m13670r(String str) {
        if (str != null) {
            File file = new File(str);
            if (file.exists()) {
                file.delete();
            }
        }
    }

    /* renamed from: a */
    public static boolean m13714a(long j, long j2) {
        return j > ((long) m13721a()) && j2 > m13703b();
    }

    /* renamed from: f */
    public static String m13684f() {
        return m13706a("FileDownloader/%s", C4777b.f27169f);
    }

    /* renamed from: f */
    private static boolean m13683f(Context context) {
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
    public static boolean m13686e(Context context) {
        return Build.VERSION.SDK_INT >= 26 && !m13683f(context);
    }
}
