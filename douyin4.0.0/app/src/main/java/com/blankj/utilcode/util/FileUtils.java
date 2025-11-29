package com.blankj.utilcode.util;

import android.content.Intent;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Build;
import android.os.StatFs;
import android.text.TextUtils;
import com.blankj.utilcode.constant.RegexConstants;
import com.lzy.okgo.model.HttpHeaders;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import javax.net.ssl.HttpsURLConnection;
import kotlin.jvm.internal.ByteCompanionObject;

/* renamed from: com.blankj.utilcode.util.y */
/* loaded from: classes.dex */
public final class FileUtils {

    /* renamed from: a */
    private static final String f12904a = System.getProperty("line.separator");

    /* compiled from: FileUtils.java */
    /* renamed from: com.blankj.utilcode.util.y$a */
    /* loaded from: classes.dex */
    public interface AbstractC2014a {
        /* renamed from: a */
        boolean m28771a(File file, File file2);
    }

    private FileUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static File m28845a(String str) {
        if (UtilsBridge.m29853o(str)) {
            return null;
        }
        return new File(str);
    }

    /* renamed from: a */
    public static boolean m28857a(File file) {
        if (file == null) {
            return false;
        }
        if (file.exists()) {
            return true;
        }
        return m28828b(file.getAbsolutePath());
    }

    /* renamed from: b */
    public static boolean m28828b(String str) {
        File a = m28845a(str);
        if (a == null) {
            return false;
        }
        if (a.exists()) {
            return true;
        }
        return m28859B(str);
    }

    /* renamed from: B */
    private static boolean m28859B(String str) {
        if (Build.VERSION.SDK_INT < 29) {
            return false;
        }
        try {
            AssetFileDescriptor openAssetFileDescriptor = C1973bg.m29992a().getContentResolver().openAssetFileDescriptor(Uri.parse(str), "r");
            if (openAssetFileDescriptor == null) {
                return false;
            }
            try {
                openAssetFileDescriptor.close();
                return true;
            } catch (IOException unused) {
                return true;
            }
        } catch (FileNotFoundException unused2) {
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m28840a(String str, String str2) {
        return m28849a(m28845a(str), str2);
    }

    /* renamed from: a */
    public static boolean m28849a(File file, String str) {
        if (file == null || !file.exists() || UtilsBridge.m29853o(str)) {
            return false;
        }
        if (str.equals(file.getName())) {
            return true;
        }
        File file2 = new File(file.getParent() + File.separator + str);
        return !file2.exists() && file.renameTo(file2);
    }

    /* renamed from: c */
    public static boolean m28822c(String str) {
        return m28834b(m28845a(str));
    }

    /* renamed from: b */
    public static boolean m28834b(File file) {
        return file != null && file.exists() && file.isDirectory();
    }

    /* renamed from: d */
    public static boolean m28818d(String str) {
        return m28824c(m28845a(str));
    }

    /* renamed from: c */
    public static boolean m28824c(File file) {
        return file != null && file.exists() && file.isFile();
    }

    /* renamed from: e */
    public static boolean m28815e(String str) {
        return m28820d(m28845a(str));
    }

    /* renamed from: d */
    public static boolean m28820d(File file) {
        return file != null && (!file.exists() ? file.mkdirs() : file.isDirectory());
    }

    /* renamed from: f */
    public static boolean m28812f(String str) {
        return m28817e(m28845a(str));
    }

    /* renamed from: e */
    public static boolean m28817e(File file) {
        if (file == null) {
            return false;
        }
        if (file.exists()) {
            return file.isFile();
        }
        if (!m28820d(file.getParentFile())) {
            return false;
        }
        try {
            return file.createNewFile();
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: g */
    public static boolean m28810g(String str) {
        return m28814f(m28845a(str));
    }

    /* renamed from: f */
    public static boolean m28814f(File file) {
        if (file == null) {
            return false;
        }
        if ((file.exists() && !file.delete()) || !m28820d(file.getParentFile())) {
            return false;
        }
        try {
            return file.createNewFile();
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m28826b(String str, String str2) {
        return m28855a(m28845a(str), m28845a(str2), (AbstractC2014a) null);
    }

    /* renamed from: a */
    public static boolean m28839a(String str, String str2, AbstractC2014a aVar) {
        return m28855a(m28845a(str), m28845a(str2), aVar);
    }

    /* renamed from: a */
    public static boolean m28856a(File file, File file2) {
        return m28855a(file, file2, (AbstractC2014a) null);
    }

    /* renamed from: a */
    public static boolean m28855a(File file, File file2, AbstractC2014a aVar) {
        if (file == null) {
            return false;
        }
        if (file.isDirectory()) {
            return m28816e(file, file2, aVar);
        }
        return m28813f(file, file2, aVar);
    }

    /* renamed from: e */
    private static boolean m28816e(File file, File file2, AbstractC2014a aVar) {
        return m28854a(file, file2, aVar, false);
    }

    /* renamed from: f */
    private static boolean m28813f(File file, File file2, AbstractC2014a aVar) {
        return m28831b(file, file2, aVar, false);
    }

    /* renamed from: c */
    public static boolean m28821c(String str, String str2) {
        return m28832b(m28845a(str), m28845a(str2), (AbstractC2014a) null);
    }

    /* renamed from: b */
    public static boolean m28825b(String str, String str2, AbstractC2014a aVar) {
        return m28832b(m28845a(str), m28845a(str2), aVar);
    }

    /* renamed from: b */
    public static boolean m28833b(File file, File file2) {
        return m28832b(file, file2, (AbstractC2014a) null);
    }

    /* renamed from: b */
    public static boolean m28832b(File file, File file2, AbstractC2014a aVar) {
        if (file == null) {
            return false;
        }
        if (file.isDirectory()) {
            return m28823c(file, file2, aVar);
        }
        return m28819d(file, file2, aVar);
    }

    /* renamed from: c */
    public static boolean m28823c(File file, File file2, AbstractC2014a aVar) {
        return m28854a(file, file2, aVar, true);
    }

    /* renamed from: d */
    public static boolean m28819d(File file, File file2, AbstractC2014a aVar) {
        return m28831b(file, file2, aVar, true);
    }

    /* renamed from: a */
    private static boolean m28854a(File file, File file2, AbstractC2014a aVar, boolean z) {
        if (file == null || file2 == null) {
            return false;
        }
        String str = file2.getPath() + File.separator;
        if (!(!str.contains(file.getPath() + File.separator) && file.exists() && file.isDirectory() && m28820d(file2))) {
            return false;
        }
        File[] listFiles = file.listFiles();
        if (listFiles != null && listFiles.length > 0) {
            for (File file3 : listFiles) {
                File file4 = new File(str + file3.getName());
                if (file3.isFile()) {
                    if (!m28831b(file3, file4, aVar, z)) {
                        return false;
                    }
                } else if (file3.isDirectory() && !m28854a(file3, file4, aVar, z)) {
                    return false;
                }
            }
        }
        return !z || m28777x(file);
    }

    /* renamed from: b */
    private static boolean m28831b(File file, File file2, AbstractC2014a aVar, boolean z) {
        if (file == null || file2 == null || file.equals(file2) || !file.exists() || !file.isFile()) {
            return false;
        }
        if (file2.exists()) {
            if (aVar != null && !aVar.m28771a(file, file2)) {
                return true;
            }
            if (!file2.delete()) {
                return false;
            }
        }
        if (!m28820d(file2.getParentFile())) {
            return false;
        }
        try {
            if (!UtilsBridge.m29923a(file2.getAbsolutePath(), new FileInputStream(file))) {
                return false;
            }
            if (z) {
                if (!m28775y(file)) {
                    return false;
                }
            }
            return true;
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: h */
    public static boolean m28808h(String str) {
        return m28811g(m28845a(str));
    }

    /* renamed from: g */
    public static boolean m28811g(File file) {
        if (file == null) {
            return false;
        }
        if (file.isDirectory()) {
            return m28777x(file);
        }
        return m28775y(file);
    }

    /* renamed from: x */
    private static boolean m28777x(File file) {
        if (file == null) {
            return false;
        }
        if (!file.exists()) {
            return true;
        }
        if (!file.isDirectory()) {
            return false;
        }
        File[] listFiles = file.listFiles();
        if (listFiles != null && listFiles.length > 0) {
            for (File file2 : listFiles) {
                if (file2.isFile()) {
                    if (!file2.delete()) {
                        return false;
                    }
                } else if (file2.isDirectory() && !m28777x(file2)) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    /* renamed from: y */
    private static boolean m28775y(File file) {
        return file != null && (!file.exists() || (file.isFile() && file.delete()));
    }

    /* renamed from: i */
    public static boolean m28806i(String str) {
        return m28809h(m28845a(str));
    }

    /* renamed from: h */
    public static boolean m28809h(File file) {
        return m28853a(file, new FileFilter() { // from class: com.blankj.utilcode.util.y.1
            @Override // java.io.FileFilter
            public boolean accept(File file2) {
                return true;
            }
        });
    }

    /* renamed from: j */
    public static boolean m28804j(String str) {
        return m28807i(m28845a(str));
    }

    /* renamed from: i */
    public static boolean m28807i(File file) {
        return m28853a(file, new FileFilter() { // from class: com.blankj.utilcode.util.y.2
            @Override // java.io.FileFilter
            public boolean accept(File file2) {
                return file2.isFile();
            }
        });
    }

    /* renamed from: a */
    public static boolean m28844a(String str, FileFilter fileFilter) {
        return m28853a(m28845a(str), fileFilter);
    }

    /* renamed from: a */
    public static boolean m28853a(File file, FileFilter fileFilter) {
        if (file == null || fileFilter == null) {
            return false;
        }
        if (!file.exists()) {
            return true;
        }
        if (!file.isDirectory()) {
            return false;
        }
        File[] listFiles = file.listFiles();
        if (!(listFiles == null || listFiles.length == 0)) {
            for (File file2 : listFiles) {
                if (fileFilter.accept(file2)) {
                    if (file2.isFile()) {
                        if (!file2.delete()) {
                            return false;
                        }
                    } else if (file2.isDirectory() && !m28777x(file2)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    /* renamed from: k */
    public static List<File> m28802k(String str) {
        return m28838a(str, (Comparator<File>) null);
    }

    /* renamed from: j */
    public static List<File> m28805j(File file) {
        return m28848a(file, (Comparator<File>) null);
    }

    /* renamed from: a */
    public static List<File> m28838a(String str, Comparator<File> comparator) {
        return m28846a(m28845a(str), false, comparator);
    }

    /* renamed from: a */
    public static List<File> m28848a(File file, Comparator<File> comparator) {
        return m28846a(file, false, comparator);
    }

    /* renamed from: a */
    public static List<File> m28837a(String str, boolean z) {
        return m28847a(m28845a(str), z);
    }

    /* renamed from: a */
    public static List<File> m28847a(File file, boolean z) {
        return m28846a(file, z, (Comparator<File>) null);
    }

    /* renamed from: a */
    public static List<File> m28836a(String str, boolean z, Comparator<File> comparator) {
        return m28846a(m28845a(str), z, comparator);
    }

    /* renamed from: a */
    public static List<File> m28846a(File file, boolean z, Comparator<File> comparator) {
        return m28850a(file, new FileFilter() { // from class: com.blankj.utilcode.util.y.3
            @Override // java.io.FileFilter
            public boolean accept(File file2) {
                return true;
            }
        }, z, comparator);
    }

    /* renamed from: b */
    public static List<File> m28827b(String str, FileFilter fileFilter) {
        return m28830b(m28845a(str), fileFilter);
    }

    /* renamed from: b */
    public static List<File> m28830b(File file, FileFilter fileFilter) {
        return m28850a(file, fileFilter, false, (Comparator<File>) null);
    }

    /* renamed from: a */
    public static List<File> m28843a(String str, FileFilter fileFilter, Comparator<File> comparator) {
        return m28852a(m28845a(str), fileFilter, comparator);
    }

    /* renamed from: a */
    public static List<File> m28852a(File file, FileFilter fileFilter, Comparator<File> comparator) {
        return m28850a(file, fileFilter, false, comparator);
    }

    /* renamed from: a */
    public static List<File> m28842a(String str, FileFilter fileFilter, boolean z) {
        return m28851a(m28845a(str), fileFilter, z);
    }

    /* renamed from: a */
    public static List<File> m28851a(File file, FileFilter fileFilter, boolean z) {
        return m28850a(file, fileFilter, z, (Comparator<File>) null);
    }

    /* renamed from: a */
    public static List<File> m28841a(String str, FileFilter fileFilter, boolean z, Comparator<File> comparator) {
        return m28850a(m28845a(str), fileFilter, z, comparator);
    }

    /* renamed from: a */
    public static List<File> m28850a(File file, FileFilter fileFilter, boolean z, Comparator<File> comparator) {
        List<File> b = m28829b(file, fileFilter, z);
        if (comparator != null) {
            Collections.sort(b, comparator);
        }
        return b;
    }

    /* renamed from: b */
    private static List<File> m28829b(File file, FileFilter fileFilter, boolean z) {
        File[] listFiles;
        ArrayList arrayList = new ArrayList();
        if (m28834b(file) && (listFiles = file.listFiles()) != null && listFiles.length > 0) {
            for (File file2 : listFiles) {
                if (fileFilter.accept(file2)) {
                    arrayList.add(file2);
                }
                if (z && file2.isDirectory()) {
                    arrayList.addAll(m28829b(file2, fileFilter, true));
                }
            }
        }
        return arrayList;
    }

    /* renamed from: l */
    public static long m28800l(String str) {
        return m28803k(m28845a(str));
    }

    /* renamed from: k */
    public static long m28803k(File file) {
        if (file == null) {
            return -1L;
        }
        return file.lastModified();
    }

    /* renamed from: m */
    public static String m28798m(String str) {
        return m28801l(m28845a(str));
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004f A[RETURN] */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m28801l(java.io.File r4) {
        /*
            if (r4 != 0) goto L_0x0005
            java.lang.String r4 = ""
            return r4
        L_0x0005:
            boolean r0 = m28799m(r4)
            if (r0 == 0) goto L_0x000e
            java.lang.String r4 = "UTF-8"
            return r4
        L_0x000e:
            r0 = 0
            r1 = 0
            java.io.BufferedInputStream r2 = new java.io.BufferedInputStream     // Catch: all -> 0x0034, IOException -> 0x0036
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: all -> 0x0034, IOException -> 0x0036
            r3.<init>(r4)     // Catch: all -> 0x0034, IOException -> 0x0036
            r2.<init>(r3)     // Catch: all -> 0x0034, IOException -> 0x0036
            int r4 = r2.read()     // Catch: all -> 0x002e, IOException -> 0x0031
            int r4 = r4 << 8
            int r0 = r2.read()     // Catch: all -> 0x002e, IOException -> 0x0031
            int r0 = r0 + r4
            r2.close()     // Catch: IOException -> 0x0029
            goto L_0x003f
        L_0x0029:
            r4 = move-exception
            r4.printStackTrace()
            goto L_0x003f
        L_0x002e:
            r4 = move-exception
            r1 = r2
            goto L_0x0052
        L_0x0031:
            r4 = move-exception
            r1 = r2
            goto L_0x0037
        L_0x0034:
            r4 = move-exception
            goto L_0x0052
        L_0x0036:
            r4 = move-exception
        L_0x0037:
            r4.printStackTrace()     // Catch: all -> 0x0034
            if (r1 == 0) goto L_0x003f
            r1.close()     // Catch: IOException -> 0x0029
        L_0x003f:
            r4 = 65279(0xfeff, float:9.1475E-41)
            if (r0 == r4) goto L_0x004f
            r4 = 65534(0xfffe, float:9.1833E-41)
            if (r0 == r4) goto L_0x004c
            java.lang.String r4 = "GBK"
            return r4
        L_0x004c:
            java.lang.String r4 = "Unicode"
            return r4
        L_0x004f:
            java.lang.String r4 = "UTF-16BE"
            return r4
        L_0x0052:
            if (r1 == 0) goto L_0x005c
            r1.close()     // Catch: IOException -> 0x0058
            goto L_0x005c
        L_0x0058:
            r0 = move-exception
            r0.printStackTrace()
        L_0x005c:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.blankj.utilcode.util.FileUtils.m28801l(java.io.File):java.lang.String");
    }

    /* renamed from: n */
    public static boolean m28796n(String str) {
        return m28799m(m28845a(str));
    }

    /* renamed from: m */
    public static boolean m28799m(File file) {
        Throwable th;
        IOException e;
        byte[] bArr;
        BufferedInputStream bufferedInputStream;
        boolean z = false;
        if (file == null) {
            return false;
        }
        BufferedInputStream bufferedInputStream2 = null;
        try {
            try {
                bArr = new byte[24];
                bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e2) {
            e = e2;
        }
        try {
            int read = bufferedInputStream.read(bArr);
            if (read != -1) {
                byte[] bArr2 = new byte[read];
                System.arraycopy(bArr, 0, bArr2, 0, read);
                if (m28835a(bArr2) == 100) {
                    z = true;
                }
                try {
                    bufferedInputStream.close();
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
                return z;
            }
            try {
                bufferedInputStream.close();
            } catch (IOException e4) {
                e4.printStackTrace();
            }
            return false;
        } catch (IOException e5) {
            e = e5;
            bufferedInputStream2 = bufferedInputStream;
            e.printStackTrace();
            if (bufferedInputStream2 != null) {
                try {
                    bufferedInputStream2.close();
                } catch (IOException e6) {
                    e6.printStackTrace();
                }
            }
            return false;
        } catch (Throwable th3) {
            th = th3;
            bufferedInputStream2 = bufferedInputStream;
            if (bufferedInputStream2 != null) {
                try {
                    bufferedInputStream2.close();
                } catch (IOException e7) {
                    e7.printStackTrace();
                }
            }
            throw th;
        }
    }

    /* renamed from: a */
    private static int m28835a(byte[] bArr) {
        if (bArr.length > 3 && bArr[0] == -17 && bArr[1] == -69 && bArr[2] == -65) {
            return 100;
        }
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i < length) {
            if ((bArr[i] & (-1)) == -1 || (bArr[i] & (-2)) == -2) {
                return 0;
            }
            if (i4 == 0) {
                if ((bArr[i] & ByteCompanionObject.MAX_VALUE) == bArr[i] && bArr[i] != 0) {
                    i2++;
                } else if ((bArr[i] & (-64)) == -64) {
                    i4 = i4;
                    int i5 = 0;
                    while (i5 < 8) {
                        byte b = (byte) (128 >> i5);
                        if ((bArr[i] & b) != b) {
                            break;
                        }
                        i5++;
                        i4 = i5;
                    }
                    i3++;
                }
                i++;
            } else {
                if (bArr.length - i <= i4) {
                    i4 = bArr.length - i;
                }
                int i6 = i2;
                boolean z = false;
                for (int i7 = 0; i7 < i4; i7++) {
                    int i8 = i + i7;
                    if ((bArr[i8] & ByteCompanionObject.MIN_VALUE) != -128) {
                        if ((bArr[i8] & ByteCompanionObject.MAX_VALUE) == bArr[i8] && bArr[i] != 0) {
                            i6++;
                        }
                        z = true;
                    }
                }
                if (z) {
                    i3--;
                    i++;
                } else {
                    i3 += i4;
                    i += i4;
                }
                i2 = i6;
                i4 = 0;
            }
        }
        if (i2 == length) {
            return 100;
        }
        return (int) (((i3 + i2) / length) * 100.0f);
    }

    /* renamed from: o */
    public static int m28794o(String str) {
        return m28797n(m28845a(str));
    }

    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0033: MOVE  (r0 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r6 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:17:0x0032 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0053 -> B:49:0x0068). Please submit an issue!!! */
    /* renamed from: n */
    public static int m28797n(File file) {
        Throwable th;
        IOException e;
        byte[] bArr;
        int i = 1;
        BufferedInputStream bufferedInputStream = null;
        try {
            try {
                try {
                    bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                    try {
                        try {
                            bArr = new byte[1024];
                        } catch (IOException e2) {
                            e = e2;
                            bufferedInputStream = bufferedInputStream;
                        }
                        try {
                            if (!f12904a.endsWith("\n")) {
                                while (true) {
                                    int read = bufferedInputStream.read(bArr, 0, 1024);
                                    if (read == -1) {
                                        break;
                                    }
                                    int i2 = i;
                                    for (int i3 = 0; i3 < read; i3++) {
                                        if (bArr[i3] == 13) {
                                            i2++;
                                        }
                                    }
                                    i = i2;
                                }
                            } else {
                                while (true) {
                                    int read2 = bufferedInputStream.read(bArr, 0, 1024);
                                    if (read2 == -1) {
                                        break;
                                    }
                                    int i4 = i;
                                    for (int i5 = 0; i5 < read2; i5++) {
                                        if (bArr[i5] == 10) {
                                            i4++;
                                        }
                                    }
                                    i = i4;
                                }
                            }
                            bufferedInputStream.close();
                        } catch (IOException e3) {
                            e = e3;
                            bufferedInputStream = bufferedInputStream;
                            e.printStackTrace();
                            if (bufferedInputStream != null) {
                                bufferedInputStream.close();
                            }
                            return i;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (IOException e4) {
                                e4.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (IOException e5) {
                    e5.printStackTrace();
                }
            } catch (IOException e6) {
                e = e6;
            }
            return i;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: p */
    public static String m28792p(String str) {
        return m28795o(m28845a(str));
    }

    /* renamed from: o */
    public static String m28795o(File file) {
        if (file == null) {
            return "";
        }
        if (file.isDirectory()) {
            return m28773z(file);
        }
        return m28862A(file);
    }

    /* renamed from: z */
    private static String m28773z(File file) {
        long B = m28860B(file);
        return B == -1 ? "" : UtilsBridge.m29950a(B);
    }

    /* renamed from: A */
    private static String m28862A(File file) {
        long C = m28858C(file);
        return C == -1 ? "" : UtilsBridge.m29950a(C);
    }

    /* renamed from: q */
    public static long m28790q(String str) {
        return m28793p(m28845a(str));
    }

    /* renamed from: p */
    public static long m28793p(File file) {
        if (file == null) {
            return 0L;
        }
        if (file.isDirectory()) {
            return m28860B(file);
        }
        return m28858C(file);
    }

    /* renamed from: B */
    private static long m28860B(File file) {
        long j;
        if (!m28834b(file)) {
            return -1L;
        }
        long j2 = 0;
        File[] listFiles = file.listFiles();
        if (listFiles != null && listFiles.length > 0) {
            for (File file2 : listFiles) {
                if (file2.isDirectory()) {
                    j = m28860B(file2);
                } else {
                    j = file2.length();
                }
                j2 += j;
            }
        }
        return j2;
    }

    /* renamed from: r */
    public static long m28788r(String str) {
        if (str.matches(RegexConstants.f12267g)) {
            try {
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) new URL(str).openConnection();
                httpsURLConnection.setRequestProperty(HttpHeaders.HEAD_KEY_ACCEPT_ENCODING, "identity");
                httpsURLConnection.connect();
                if (httpsURLConnection.getResponseCode() == 200) {
                    return httpsURLConnection.getContentLength();
                }
                return -1L;
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return m28858C(m28845a(str));
    }

    /* renamed from: C */
    private static long m28858C(File file) {
        if (!m28824c(file)) {
            return -1L;
        }
        return file.length();
    }

    /* renamed from: s */
    public static String m28786s(String str) {
        return m28791q(UtilsBridge.m29853o(str) ? null : new File(str));
    }

    /* renamed from: q */
    public static String m28791q(File file) {
        return UtilsBridge.m29915a(m28789r(file));
    }

    /* renamed from: t */
    public static byte[] m28784t(String str) {
        return m28789r(m28845a(str));
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0048: MOVE  (r0 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:28:0x0048 */
    /* JADX WARN: Removed duplicated region for block: B:37:0x003e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] m28789r(java.io.File r3) {
        /*
            r0 = 0
            if (r3 != 0) goto L_0x0004
            return r0
        L_0x0004:
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch: all -> 0x0033, IOException -> 0x0035, NoSuchAlgorithmException -> 0x0037
            r1.<init>(r3)     // Catch: all -> 0x0033, IOException -> 0x0035, NoSuchAlgorithmException -> 0x0037
            java.lang.String r3 = "MD5"
            java.security.MessageDigest r3 = java.security.MessageDigest.getInstance(r3)     // Catch: all -> 0x0033, IOException -> 0x0035, NoSuchAlgorithmException -> 0x0037
            java.security.DigestInputStream r2 = new java.security.DigestInputStream     // Catch: all -> 0x0033, IOException -> 0x0035, NoSuchAlgorithmException -> 0x0037
            r2.<init>(r1, r3)     // Catch: all -> 0x0033, IOException -> 0x0035, NoSuchAlgorithmException -> 0x0037
            r3 = 262144(0x40000, float:3.67342E-40)
            byte[] r3 = new byte[r3]     // Catch: IOException -> 0x002f, NoSuchAlgorithmException -> 0x0031, all -> 0x0047
        L_0x0018:
            int r1 = r2.read(r3)     // Catch: IOException -> 0x002f, NoSuchAlgorithmException -> 0x0031, all -> 0x0047
            if (r1 > 0) goto L_0x0018
            java.security.MessageDigest r3 = r2.getMessageDigest()     // Catch: IOException -> 0x002f, NoSuchAlgorithmException -> 0x0031, all -> 0x0047
            byte[] r3 = r3.digest()     // Catch: IOException -> 0x002f, NoSuchAlgorithmException -> 0x0031, all -> 0x0047
            r2.close()     // Catch: IOException -> 0x002a
            goto L_0x002e
        L_0x002a:
            r0 = move-exception
            r0.printStackTrace()
        L_0x002e:
            return r3
        L_0x002f:
            r3 = move-exception
            goto L_0x0039
        L_0x0031:
            r3 = move-exception
            goto L_0x0039
        L_0x0033:
            r3 = move-exception
            goto L_0x0049
        L_0x0035:
            r3 = move-exception
            goto L_0x0038
        L_0x0037:
            r3 = move-exception
        L_0x0038:
            r2 = r0
        L_0x0039:
            r3.printStackTrace()     // Catch: all -> 0x0047
            if (r2 == 0) goto L_0x0046
            r2.close()     // Catch: IOException -> 0x0042
            goto L_0x0046
        L_0x0042:
            r3 = move-exception
            r3.printStackTrace()
        L_0x0046:
            return r0
        L_0x0047:
            r3 = move-exception
            r0 = r2
        L_0x0049:
            if (r0 == 0) goto L_0x0053
            r0.close()     // Catch: IOException -> 0x004f
            goto L_0x0053
        L_0x004f:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0053:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.blankj.utilcode.util.FileUtils.m28789r(java.io.File):byte[]");
    }

    /* renamed from: s */
    public static String m28787s(File file) {
        return file == null ? "" : m28782u(file.getAbsolutePath());
    }

    /* renamed from: u */
    public static String m28782u(String str) {
        int lastIndexOf;
        return (!UtilsBridge.m29853o(str) && (lastIndexOf = str.lastIndexOf(File.separator)) != -1) ? str.substring(0, lastIndexOf + 1) : "";
    }

    /* renamed from: t */
    public static String m28785t(File file) {
        return file == null ? "" : m28780v(file.getAbsolutePath());
    }

    /* renamed from: v */
    public static String m28780v(String str) {
        if (UtilsBridge.m29853o(str)) {
            return "";
        }
        int lastIndexOf = str.lastIndexOf(File.separator);
        return lastIndexOf == -1 ? str : str.substring(lastIndexOf + 1);
    }

    /* renamed from: u */
    public static String m28783u(File file) {
        return file == null ? "" : m28778w(file.getPath());
    }

    /* renamed from: w */
    public static String m28778w(String str) {
        if (UtilsBridge.m29853o(str)) {
            return "";
        }
        int lastIndexOf = str.lastIndexOf(46);
        int lastIndexOf2 = str.lastIndexOf(File.separator);
        if (lastIndexOf2 == -1) {
            return lastIndexOf == -1 ? str : str.substring(0, lastIndexOf);
        }
        if (lastIndexOf == -1 || lastIndexOf2 > lastIndexOf) {
            return str.substring(lastIndexOf2 + 1);
        }
        return str.substring(lastIndexOf2 + 1, lastIndexOf);
    }

    /* renamed from: v */
    public static String m28781v(File file) {
        return file == null ? "" : m28776x(file.getPath());
    }

    /* renamed from: x */
    public static String m28776x(String str) {
        if (UtilsBridge.m29853o(str)) {
            return "";
        }
        int lastIndexOf = str.lastIndexOf(46);
        return (lastIndexOf == -1 || str.lastIndexOf(File.separator) >= lastIndexOf) ? "" : str.substring(lastIndexOf + 1);
    }

    /* renamed from: y */
    public static void m28774y(String str) {
        m28779w(m28845a(str));
    }

    /* renamed from: w */
    public static void m28779w(File file) {
        if (file != null && file.exists()) {
            Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
            intent.setData(Uri.parse("file://" + file.getAbsolutePath()));
            C1973bg.m29992a().sendBroadcast(intent);
        }
    }

    /* renamed from: z */
    public static long m28772z(String str) {
        long j;
        long j2;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        StatFs statFs = new StatFs(str);
        if (Build.VERSION.SDK_INT >= 18) {
            j2 = statFs.getBlockSizeLong();
            j = statFs.getBlockCountLong();
        } else {
            j2 = statFs.getBlockSize();
            j = statFs.getBlockCount();
        }
        return j2 * j;
    }

    /* renamed from: A */
    public static long m28861A(String str) {
        long j;
        long j2;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        StatFs statFs = new StatFs(str);
        if (Build.VERSION.SDK_INT >= 18) {
            j2 = statFs.getBlockSizeLong();
            j = statFs.getAvailableBlocksLong();
        } else {
            j2 = statFs.getBlockSize();
            j = statFs.getAvailableBlocks();
        }
        return j2 * j;
    }
}
