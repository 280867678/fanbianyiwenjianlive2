package d.k.a.d.a.i;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Looper;
import android.os.Process;
import android.os.StatFs;
import android.text.TextUtils;
import android.util.SparseArray;
import com.duoduo.ui.widgets.KeyboardListenRelativeLayout;
import com.duoduo.util.g;
import com.duoduo.util.n;
import com.ss.android.socialbase.downloader.d.a;
import com.ss.android.socialbase.downloader.f.b;
import com.ss.android.socialbase.downloader.f.c;
import com.ss.android.socialbase.downloader.impls.l;
import d.k.a.d.a.b.h;
import d.k.a.d.a.b.i;
import d.k.a.d.a.d.f;
import f.d.h.a;
import i.a.a.a.a.e;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.SocketTimeoutException;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.net.ssl.SSLHandshakeException;

/* compiled from: DownloadUtils.java */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private static final String f9918a = "d";

    /* renamed from: b  reason: collision with root package name */
    private static String f9919b;

    /* renamed from: c  reason: collision with root package name */
    private static volatile SparseArray<Boolean> f9920c = new SparseArray<>();

    /* renamed from: d  reason: collision with root package name */
    private static volatile SparseArray<List<f>> f9921d = new SparseArray<>();

    /* renamed from: e  reason: collision with root package name */
    private static final char[] f9922e = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: f  reason: collision with root package name */
    private static Pattern f9923f = null;

    /* renamed from: g  reason: collision with root package name */
    private static Pattern f9924g = null;

    public static long a() {
        return 2147483648L;
    }

    public static String a(byte[] bArr) {
        if (bArr != null) {
            return a(bArr, 0, bArr.length);
        }
        throw new NullPointerException("bytes is null");
    }

    public static boolean a(int i2) {
        return i2 == 206 || i2 == 1;
    }

    public static boolean a(long j2) {
        return j2 == -1;
    }

    public static boolean a(long j2, long j3) {
        return j2 > 65536 && j3 > 500;
    }

    public static String b(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        return String.format("%s%s%s", str, File.separator, str2);
    }

    public static boolean b(int i2) {
        return i2 == 200 || i2 == 201 || i2 == 0;
    }

    public static String c(String str, String str2) {
        if (!TextUtils.isEmpty(str) || !TextUtils.isEmpty(str2)) {
            return !TextUtils.isEmpty(str2) ? str2 : str;
        }
        return null;
    }

    public static boolean c(int i2) {
        return i2 == 206 || i2 == 200;
    }

    public static void d(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            File file = new File(str, str2);
            if (file.exists()) {
                file.delete();
            }
        }
    }

    public static boolean e(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        return new File(str, str2).exists();
    }

    private static String f(String str) {
        Matcher matcher;
        if (str == null) {
            return null;
        }
        try {
            if (f9923f == null) {
                f9923f = Pattern.compile("attachment;\\s*filename\\s*=\\s*\"([^\"]*)\"");
            }
            matcher = f9923f.matcher(str);
        } catch (Exception unused) {
        }
        if (matcher.find()) {
            return matcher.group(1);
        }
        if (f9924g == null) {
            f9924g = Pattern.compile("attachment;\\s*filename\\s*=\\s*(.*)");
        }
        Matcher matcher2 = f9924g.matcher(str);
        if (matcher2.find()) {
            return matcher2.group(1);
        }
        return null;
    }

    public static String g(Throwable th) {
        if (th == null) {
            return "";
        }
        try {
            return th.toString();
        } catch (Throwable th2) {
            th2.printStackTrace();
            return "throwable getMsg error";
        }
    }

    private static boolean h(Throwable th) {
        if (th == null) {
            return false;
        }
        String g2 = g(th);
        return !TextUtils.isEmpty(g2) && g2.contains("ENOSPC");
    }

    public static String a(byte[] bArr, int i2, int i3) {
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        } else if (i2 < 0 || i2 + i3 > bArr.length) {
            throw new IndexOutOfBoundsException();
        } else {
            int i4 = i3 * 2;
            char[] cArr = new char[i4];
            int i5 = 0;
            for (int i6 = 0; i6 < i3; i6++) {
                int i7 = bArr[i6 + i2] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT;
                int i8 = i5 + 1;
                char[] cArr2 = f9922e;
                cArr[i5] = cArr2[i7 >> 4];
                i5 = i8 + 1;
                cArr[i8] = cArr2[i7 & 15];
            }
            return new String(cArr, 0, i4);
        }
    }

    public static long b(List<b> list) {
        long j2 = 0;
        for (b bVar : list) {
            j2 += bVar.p();
        }
        return j2;
    }

    public static String c(String str) {
        if (str != null) {
            try {
                if (str.length() != 0) {
                    MessageDigest instance = MessageDigest.getInstance(n.MD5);
                    instance.update(str.getBytes("UTF-8"));
                    return a(instance.digest());
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static boolean e() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    public static boolean b(c cVar) {
        return a(cVar, cVar.p(), cVar.a());
    }

    public static boolean d() {
        String b2 = b(com.ss.android.socialbase.downloader.downloader.b.y());
        if (b2 == null) {
            return false;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(com.ss.android.socialbase.downloader.downloader.b.y().getPackageName());
        sb.append(":downloader");
        return b2.equals(sb.toString());
    }

    public static String e(String str) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str.charAt(i2);
            if (charAt <= 31 || charAt >= 127) {
                sb.append(String.format("\\u%04x", Integer.valueOf(charAt)));
            } else {
                sb.append(charAt);
            }
        }
        return sb.toString();
    }

    public static long b(String str) throws a {
        try {
            StatFs statFs = new StatFs(str);
            if (Build.VERSION.SDK_INT >= 18) {
                return statFs.getAvailableBytes();
            }
            return statFs.getAvailableBlocks() * statFs.getBlockSize();
        } catch (IllegalArgumentException e2) {
            throw new a(1050, e2);
        } catch (Throwable th) {
            throw new a(1052, th);
        }
    }

    public static boolean d(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        String b2 = b(com.ss.android.socialbase.downloader.downloader.b.y());
        return b2 != null && b2.equals(str);
    }

    public static boolean c() {
        return !d() && com.ss.android.socialbase.downloader.downloader.b.c() && l.a(true).f();
    }

    public static boolean c(Throwable th) {
        if (th == null) {
            return false;
        }
        String g2 = g(th);
        return !TextUtils.isEmpty(g2) && g2.contains("network not available");
    }

    public static boolean d(Throwable th) {
        if (th == null) {
            return false;
        }
        String g2 = g(th);
        return !TextUtils.isEmpty(g2) && g2.contains("Exception in connect");
    }

    public static long a(d.k.a.d.a.g.c cVar) {
        if (cVar == null) {
            return -1L;
        }
        String a2 = cVar.a(a.b.CONTENT_LENGTH);
        if (TextUtils.isEmpty(a2)) {
            return -1L;
        }
        try {
            return Long.parseLong(a2);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public static boolean e(Throwable th) {
        if (th == null) {
            return false;
        }
        String g2 = g(th);
        return !TextUtils.isEmpty(g2) && g2.contains("Precondition Failed");
    }

    private static String f() {
        BufferedReader bufferedReader;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream("/proc/" + Process.myPid() + "/cmdline"), "iso-8859-1"));
            try {
                StringBuilder sb = new StringBuilder();
                while (true) {
                    int read = bufferedReader.read();
                    if (read <= 0) {
                        break;
                    }
                    sb.append((char) read);
                }
                if (d.k.a.d.a.e.a.a()) {
                    d.k.a.d.a.e.a.b("Process", "get processName = " + sb.toString());
                }
                String sb2 = sb.toString();
                try {
                    bufferedReader.close();
                } catch (Exception unused) {
                }
                return sb2;
            } catch (Throwable unused2) {
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (Exception unused3) {
                    }
                }
                return null;
            }
        } catch (Throwable unused4) {
            bufferedReader = null;
        }
    }

    @TargetApi(19)
    private static void b(File file, File file2, boolean z) throws IOException {
        if (!file2.exists() || !file2.isDirectory()) {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                FileChannel channel = fileInputStream.getChannel();
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                FileChannel channel2 = fileOutputStream.getChannel();
                try {
                    long size = channel.size();
                    long j2 = 0;
                    while (j2 < size) {
                        long j3 = size - j2;
                        long transferFrom = channel2.transferFrom(channel, j2, j3 > 31457280 ? 31457280L : j3);
                        if (transferFrom == 0) {
                            break;
                        }
                        j2 += transferFrom;
                    }
                    if (channel2 != null) {
                        channel2.close();
                    }
                    fileOutputStream.close();
                    if (channel != null) {
                        channel.close();
                    }
                    fileInputStream.close();
                    long length = file.length();
                    long length2 = file2.length();
                    if (length != length2) {
                        throw new IOException("Failed to copy full contents from '" + file + "' to '" + file2 + "' Expected length: " + length + " Actual: " + length2);
                    } else if (z) {
                        file2.setLastModified(file.lastModified());
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        if (channel2 != null) {
                            try {
                                channel2.close();
                            } catch (Throwable th3) {
                                th.addSuppressed(th3);
                            }
                        }
                        throw th2;
                    }
                }
            } catch (Throwable th4) {
                try {
                    throw th4;
                } catch (Throwable th5) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th6) {
                        th4.addSuppressed(th6);
                    }
                    throw th5;
                }
            }
        } else {
            throw new IOException("Destination '" + file2 + "' exists but is a directory");
        }
    }

    public static h d(int i2) {
        h hVar = h.MAIN;
        if (i2 == h.SUB.ordinal()) {
            return h.SUB;
        }
        return i2 == h.NOTIFICATION.ordinal() ? h.NOTIFICATION : hVar;
    }

    public static String a(d.k.a.d.a.g.c cVar, String str) {
        String f2 = f(cVar.a(e.CONTENT_DISPOSITION));
        return TextUtils.isEmpty(f2) ? c(str) : f2;
    }

    public static com.ss.android.socialbase.downloader.f.f a(String str, String str2) throws com.ss.android.socialbase.downloader.d.a {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            throw new com.ss.android.socialbase.downloader.d.a(1021, new IOException("path must be not empty"));
        }
        File file = new File(str, str2);
        if (!file.exists() || !file.isDirectory()) {
            if (!file.exists()) {
                try {
                    File file2 = new File(str);
                    if (!file2.exists() || !file2.isDirectory()) {
                        if (file2.exists()) {
                            file2.delete();
                            throw new com.ss.android.socialbase.downloader.d.a(1031, "download savePath is not directory");
                        } else if (!file2.mkdirs()) {
                            throw new com.ss.android.socialbase.downloader.d.a(1030, "download savePath directory can not created");
                        }
                    }
                    file.createNewFile();
                } catch (IOException e2) {
                    throw new com.ss.android.socialbase.downloader.d.a(1036, e2);
                }
            }
            return new com.ss.android.socialbase.downloader.f.f(file);
        }
        throw new com.ss.android.socialbase.downloader.d.a(1035, new IOException(String.format("path is :%s, path is directory:%B:", str, Boolean.valueOf(file.isDirectory()))));
    }

    public static boolean f(Throwable th) {
        if (th == null) {
            return false;
        }
        String g2 = g(th);
        return !TextUtils.isEmpty(g2) && g2.contains("Requested Range Not Satisfiable");
    }

    public static boolean b(File file, File file2) throws com.ss.android.socialbase.downloader.d.a {
        boolean renameTo = file.renameTo(file2);
        if (!renameTo) {
            renameTo = a(file, file2);
            try {
                file.delete();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return renameTo;
    }

    public static List<b> a(List<b> list) {
        SparseArray sparseArray = new SparseArray();
        SparseArray sparseArray2 = new SparseArray();
        for (b bVar : list) {
            if (bVar != null) {
                if (bVar.e()) {
                    sparseArray.put(bVar.t(), bVar);
                    List<b> list2 = (List) sparseArray2.get(bVar.t());
                    if (list2 != null) {
                        for (b bVar2 : list2) {
                            bVar2.a(bVar);
                        }
                        bVar.a(list2);
                    }
                } else {
                    b bVar3 = (b) sparseArray.get(bVar.b());
                    if (bVar3 != null) {
                        List<b> h2 = bVar3.h();
                        if (h2 == null) {
                            h2 = new ArrayList<>();
                            bVar3.a(h2);
                        }
                        bVar.a(bVar3);
                        h2.add(bVar);
                    } else {
                        List list3 = (List) sparseArray2.get(bVar.b());
                        if (list3 == null) {
                            list3 = new ArrayList();
                            sparseArray2.put(bVar.b(), list3);
                        }
                        list3.add(bVar);
                    }
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            arrayList.add(sparseArray.get(sparseArray.keyAt(i2)));
        }
        return arrayList.isEmpty() ? list : arrayList;
    }

    public static String b(Context context) {
        String str = f9919b;
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            int myPid = Process.myPid();
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null) {
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : activityManager.getRunningAppProcesses()) {
                    if (runningAppProcessInfo.pid == myPid) {
                        if (d.k.a.d.a.e.a.a()) {
                            d.k.a.d.a.e.a.b("Process", "processName = " + runningAppProcessInfo.processName);
                        }
                        f9919b = runningAppProcessInfo.processName;
                        return f9919b;
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        f9919b = f();
        return f9919b;
    }

    public static boolean b() {
        String b2 = b(com.ss.android.socialbase.downloader.downloader.b.y());
        return (b2 == null || !b2.contains(":")) && b2 != null && b2.equals(com.ss.android.socialbase.downloader.downloader.b.y().getPackageName());
    }

    public static boolean b(Throwable th) {
        com.ss.android.socialbase.downloader.d.c cVar;
        if (th == null) {
            return false;
        }
        String g2 = g(th);
        if (!(th instanceof com.ss.android.socialbase.downloader.d.c) || (((cVar = (com.ss.android.socialbase.downloader.d.c) th) == null || cVar.c() != 403) && (TextUtils.isEmpty(g2) || !g2.contains("403")))) {
            return !TextUtils.isEmpty(g2) && g2.contains("Forbidden");
        }
        return true;
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return String.format("%s.temp", str);
    }

    public static boolean b(com.ss.android.socialbase.downloader.d.a aVar) {
        if (aVar instanceof com.ss.android.socialbase.downloader.d.c) {
            com.ss.android.socialbase.downloader.d.c cVar = (com.ss.android.socialbase.downloader.d.c) aVar;
            if (cVar.c() == 412 || cVar.c() == 416) {
                return true;
            }
        }
        return false;
    }

    public static void a(c cVar) {
        if (cVar != null) {
            d(cVar.u0(), cVar.r0());
            d(cVar.v0(), cVar.w0());
        }
    }

    public static String b(Throwable th, String str) {
        if (str == null) {
            return g(th);
        }
        return str + "-" + g(th);
    }

    public static boolean a(Context context, String str) {
        return context != null && !TextUtils.isEmpty(str) && context.checkCallingOrSelfPermission(str) == 0;
    }

    public static boolean a(c cVar, boolean z, String str) {
        if (!z && !TextUtils.isEmpty(cVar.u0()) && !TextUtils.isEmpty(cVar.r0())) {
            try {
                if (new File(cVar.u0(), cVar.r0()).exists()) {
                    if (a(cVar.u0(), cVar.r0(), str) == i.VALID) {
                        return true;
                    }
                }
            } catch (OutOfMemoryError e2) {
                e2.printStackTrace();
            }
        }
        return false;
    }

    public static i a(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str3)) {
            return i.VALID;
        }
        File file = new File(str, str2);
        if (!file.exists()) {
            return i.INVALID_FILE_NO_EXIST;
        }
        String a2 = a.a(file);
        if (TextUtils.isEmpty(a2)) {
            return i.INVALID_FILE_MD5_EMPTY;
        }
        if (!a2.equals(str3)) {
            return i.INVALID_MD5_NOT_EQUALS;
        }
        return i.VALID;
    }

    private static i a(File file, String str) {
        if (TextUtils.isEmpty(str)) {
            return i.VALID;
        }
        String a2 = a.a(file);
        if (TextUtils.isEmpty(a2)) {
            return i.INVALID_FILE_MD5_EMPTY;
        }
        if (!a2.equals(str)) {
            return i.INVALID_MD5_NOT_EQUALS;
        }
        return i.VALID;
    }

    public static void a(c cVar, f fVar) {
        com.ss.android.socialbase.downloader.d.a e2;
        boolean z;
        i H;
        d.k.a.d.a.e.a.b(f9918a, "saveFileAsTargetName targetName is " + cVar.x0());
        try {
            File file = new File(cVar.v0(), cVar.w0());
            File file2 = new File(cVar.u0(), cVar.r0());
            c g2 = com.ss.android.socialbase.downloader.downloader.f.a(com.ss.android.socialbase.downloader.downloader.b.y()).g(cVar.q0());
            if (!file.exists()) {
                d.k.a.d.a.e.a.b(f9918a, "tempFile not exist");
                if (file2.exists()) {
                    d.k.a.d.a.e.a.b(f9918a, "targetFile exist");
                    if (cVar.H() == i.VALID) {
                        d.k.a.d.a.e.a.b(f9918a, "tempFile not exist , targetFile exists and md5 check valid");
                        if (fVar != null) {
                            fVar.a();
                            return;
                        }
                        return;
                    } else if (g2 != null && g2.E()) {
                        g2.a(fVar);
                        return;
                    }
                } else {
                    d.k.a.d.a.e.a.b(f9918a, "targetFile not exist");
                    if (g2 != null && g2.E()) {
                        g2.a(fVar);
                        return;
                    }
                }
            } else if (file2.exists()) {
                d.k.a.d.a.e.a.b(f9918a, "targetFile exist");
                if (cVar.H() == i.VALID) {
                    d.k.a.d.a.e.a.b(f9918a, "tempFile exist , targetFile exists and md5 check valid");
                    if (fVar != null) {
                        fVar.a();
                        return;
                    }
                    return;
                } else if (g2 == null || !g2.E()) {
                    if (g2 != null) {
                        g2.g(true);
                    }
                    if (!file2.delete()) {
                        com.ss.android.socialbase.downloader.d.a aVar = new com.ss.android.socialbase.downloader.d.a(1037, "delete targetPath file existed with md5 check invalid status:" + H.name() + " failed!");
                        if (fVar != null) {
                            fVar.a(aVar);
                        }
                        if (g2 != null) {
                            g2.a(false, aVar);
                            return;
                        }
                        return;
                    }
                } else {
                    g2.a(fVar);
                    return;
                }
            }
            if (g2 != null) {
                g2.g(true);
            }
            try {
                z = !b(file, file2);
                e2 = null;
            } catch (com.ss.android.socialbase.downloader.d.a e3) {
                e2 = e3;
                z = false;
            }
            if (z) {
                if (e2 == null) {
                    e2 = new com.ss.android.socialbase.downloader.d.a(1038, String.format("Can't save the temp downloaded file(%s/%s) to the target file(%s/%s), temp file is exist: %d", cVar.v0(), cVar.w0(), cVar.u0(), cVar.r0(), Boolean.valueOf(file.exists())));
                }
                if (fVar != null) {
                    fVar.a(e2);
                }
                if (g2 != null) {
                    g2.a(false, e2);
                    return;
                }
                return;
            }
            if (fVar != null) {
                fVar.a();
            }
            if (g2 != null) {
                g2.a(true, (com.ss.android.socialbase.downloader.d.a) null);
            }
        } catch (Throwable th) {
            d.k.a.d.a.e.a.b(f9918a, "saveFileAsTargetName throwable " + th.getMessage());
            if (fVar != null) {
                fVar.a(new com.ss.android.socialbase.downloader.d.a(1038, b(th, "saveFileAsTargetName")));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0198 A[Catch: all -> 0x024a, TryCatch #1 {all -> 0x024a, blocks: (B:3:0x0020, B:4:0x0022, B:20:0x0088, B:22:0x00af, B:24:0x00be, B:26:0x00c7, B:27:0x00ca, B:28:0x00d3, B:30:0x00d9, B:32:0x0106, B:33:0x0109, B:35:0x0113, B:39:0x011d, B:40:0x012e, B:42:0x0151, B:43:0x0154, B:44:0x015c, B:46:0x0162, B:48:0x0189, B:49:0x018c, B:53:0x0198, B:55:0x01a4, B:57:0x01d3, B:58:0x01d6, B:61:0x01e5, B:62:0x01f7, B:68:0x0205, B:70:0x022e, B:71:0x0231, B:73:0x023b, B:74:0x023e, B:5:0x0023, B:10:0x0038, B:12:0x0041, B:14:0x004f, B:15:0x005d, B:16:0x0060, B:18:0x0062, B:19:0x0087), top: B:80:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(com.ss.android.socialbase.downloader.f.c r17, d.k.a.d.a.d.e0 r18, d.k.a.d.a.d.f r19) {
        /*
            Method dump skipped, instructions count: 632
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: d.k.a.d.a.i.d.a(com.ss.android.socialbase.downloader.f.c, d.k.a.d.a.d.e0, d.k.a.d.a.d.f):void");
    }

    private static void a(int i2, boolean z, com.ss.android.socialbase.downloader.d.a aVar) {
        synchronized (f9920c) {
            List<f> list = f9921d.get(i2);
            if (list != null) {
                for (f fVar : list) {
                    if (fVar != null) {
                        if (z) {
                            fVar.a();
                        } else {
                            fVar.a(aVar);
                        }
                    }
                }
            }
            String str = f9918a;
            d.k.a.d.a.e.a.b(str, "handleTempSaveCallback id:" + i2);
            f9920c.remove(i2);
        }
    }

    public static void a(c cVar, String str) throws com.ss.android.socialbase.downloader.d.a {
        if (cVar != null && !TextUtils.isEmpty(str) && !str.equals(cVar.r0())) {
            File file = new File(cVar.u0(), str);
            File file2 = new File(cVar.u0(), cVar.r0());
            if (file2.exists() && !file2.delete()) {
                throw new com.ss.android.socialbase.downloader.d.a(1037, "targetPath file exists but can't delete");
            } else if (!a(file, file2)) {
                throw new com.ss.android.socialbase.downloader.d.a((int) g.REPORT_POLITICS_ID, String.format("Can't copy the exist file(%s/%s) to the target file(%s/%s)", cVar.u0(), str, cVar.u0(), cVar.r0()));
            }
        }
    }

    public static boolean a(File file, File file2) throws com.ss.android.socialbase.downloader.d.a {
        return a(file, file2, true);
    }

    public static boolean a(File file, File file2, boolean z) throws com.ss.android.socialbase.downloader.d.a {
        if (!(file == null || file2 == null)) {
            try {
                if (file.exists() && !file.isDirectory() && !file.getCanonicalPath().equals(file2.getCanonicalPath())) {
                    File parentFile = file2.getParentFile();
                    if (parentFile != null && !parentFile.mkdirs() && !parentFile.isDirectory()) {
                        throw new com.ss.android.socialbase.downloader.d.a(1053, "Destination '" + parentFile + "' directory cannot be created");
                    }
                    if (file2.exists() && !file2.canWrite() && !file2.delete()) {
                        throw new IOException("Destination '" + file2 + "' exists but is read-only and delete failed");
                    }
                    b(file, file2, z);
                    return true;
                }
            } catch (com.ss.android.socialbase.downloader.d.a e2) {
                throw e2;
            } catch (Throwable th) {
                a(th, "CopyFile");
                return false;
            }
        }
        return false;
    }

    public static List<com.ss.android.socialbase.downloader.f.e> a(List<com.ss.android.socialbase.downloader.f.e> list, String str, b bVar) {
        return a(list, str, bVar.n(), bVar.q());
    }

    public static List<com.ss.android.socialbase.downloader.f.e> a(List<com.ss.android.socialbase.downloader.f.e> list, String str, long j2, long j3) {
        ArrayList arrayList = new ArrayList();
        if (list != null && list.size() > 0) {
            for (com.ss.android.socialbase.downloader.f.e eVar : list) {
                if (eVar != null) {
                    arrayList.add(eVar);
                }
            }
        }
        if (!TextUtils.isEmpty(str)) {
            arrayList.add(new com.ss.android.socialbase.downloader.f.e("If-Match", str));
        }
        arrayList.add(new com.ss.android.socialbase.downloader.f.e(d.g.a.a.a.HEADER_ACCEPT_ENCODING, "identity"));
        String str2 = f9918a;
        d.k.a.d.a.e.a.b(str2, "range CurrentOffset:" + j2 + " EndOffset:" + j3);
        arrayList.add(new com.ss.android.socialbase.downloader.f.e("Range", j3 == 0 ? String.format("bytes=%s-", String.valueOf(j2)) : String.format("bytes=%s-%s", String.valueOf(j2), String.valueOf(j3))));
        return arrayList;
    }

    public static boolean a(int i2, String str, String str2) {
        return i2 == -3 && !e(str, str2);
    }

    public static boolean a(Context context) {
        NetworkInfo activeNetworkInfo;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (!(connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || !activeNetworkInfo.isAvailable())) {
                return 1 == activeNetworkInfo.getType();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean a(Throwable th) {
        if (th == null) {
            return false;
        }
        String g2 = g(th);
        if (!(th instanceof SocketTimeoutException)) {
            if (TextUtils.isEmpty(g2)) {
                return false;
            }
            if (!g2.contains("time out") && !g2.contains("Time-out")) {
                return false;
            }
        }
        return true;
    }

    public static boolean a(com.ss.android.socialbase.downloader.d.a aVar) {
        return aVar != null && aVar.a() == 1051;
    }

    public static void a(Throwable th, String str) throws com.ss.android.socialbase.downloader.d.a {
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        if (th instanceof com.ss.android.socialbase.downloader.d.a) {
            com.ss.android.socialbase.downloader.d.a aVar = (com.ss.android.socialbase.downloader.d.a) th;
            aVar.a(str + "-" + aVar.b());
            throw aVar;
        } else if (th instanceof SSLHandshakeException) {
            throw new com.ss.android.socialbase.downloader.d.a(1011, b(th, str));
        } else if (a(th)) {
            throw new com.ss.android.socialbase.downloader.d.a(1048, b(th, str));
        } else if (e(th)) {
            throw new com.ss.android.socialbase.downloader.d.c(1004, 412, b(th, str));
        } else if (f(th)) {
            throw new com.ss.android.socialbase.downloader.d.c(1004, 416, b(th, str));
        } else if (b(th)) {
            throw new com.ss.android.socialbase.downloader.d.a(1047, b(th, str));
        } else if (c(th)) {
            throw new com.ss.android.socialbase.downloader.d.a(1049, b(th, str));
        } else if (d(th)) {
            throw new com.ss.android.socialbase.downloader.d.a(1041, b(th, str));
        } else if (!(th instanceof IOException)) {
            throw new com.ss.android.socialbase.downloader.d.a(1000, b(th, str));
        } else if (h(th)) {
            throw new com.ss.android.socialbase.downloader.d.a(1006, b(th, str));
        } else {
            throw new com.ss.android.socialbase.downloader.d.a(1023, b(th, str));
        }
    }
}
