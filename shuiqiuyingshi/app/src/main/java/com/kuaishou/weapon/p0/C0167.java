package com.kuaishou.weapon.p0;

import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import androidx.exifinterface.media.ExifInterface;
import com.alibaba.android.arouter.utils.Consts;
import com.kuaishou.weapon.p0.jni.Engine;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;

/* renamed from: com.kuaishou.weapon.p0.ʿ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0167 {

    /* renamed from: ʽ  reason: contains not printable characters */
    public static C0167 f365;

    /* renamed from: ʾ  reason: contains not printable characters */
    public static Application f366;

    /* renamed from: ʿ  reason: contains not printable characters */
    public static Random f367 = new Random();

    /* renamed from: ˆ  reason: contains not printable characters */
    public static Map<String, C0169> f368 = new ConcurrentHashMap();

    /* renamed from: ˈ  reason: contains not printable characters */
    public static Map<String, C0169> f369 = new ConcurrentHashMap();

    /* renamed from: ˉ  reason: contains not printable characters */
    public static List<Integer> f370 = new ArrayList();

    /* renamed from: ʻ  reason: contains not printable characters */
    public boolean f371;

    /* renamed from: ʼ  reason: contains not printable characters */
    public String f372;

    /* renamed from: ʻ  reason: contains not printable characters */
    private Pair<Boolean, String> m1821(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return new Pair<>(Boolean.FALSE, "");
        }
        File file = new File(str2);
        if (!C0154.m1775(file)) {
            return new Pair<>(Boolean.FALSE, "");
        }
        String m1487 = C0075.m1487(file);
        return TextUtils.isEmpty(m1487) ? new Pair<>(Boolean.FALSE, "") : !m1487.equalsIgnoreCase(str) ? new Pair<>(Boolean.FALSE, m1487) : new Pair<>(Boolean.TRUE, "");
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public static C0167 m1822(Context context, boolean z) {
        if (f365 == null) {
            f366 = (Application) context.getApplicationContext();
            f365 = new C0167();
        }
        return f365;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:5|(1:88)(11:9|10|11|(4:13|14|(4:21|(3:22|23|(1:25)(1:26))|27|28)|58)|84|14|(3:16|18|20)(1:83)|21|(4:22|23|(0)(0)|25)|27|28)|29|30|(8:35|36|37|(3:38|39|(1:41)(1:42))|43|(1:45)|46|47)|56|57|58) */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x014a, code lost:
        r10 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00c7 A[Catch: all -> 0x00d6, LOOP:1: B:22:0x00c1->B:25:0x00c7, LOOP_END, TryCatch #2 {all -> 0x00d6, blocks: (B:23:0x00c1, B:25:0x00c7, B:27:0x00cc), top: B:22:0x00c1 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00cc A[EDGE_INSN: B:26:0x00cc->B:27:0x00cc ?: BREAK  , SYNTHETIC] */
    /* renamed from: ʻ  reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m1823(C0169 c0169, String str, String str2, HashSet<String> hashSet, byte[] bArr, StringBuilder sb, boolean z) {
        FileOutputStream fileOutputStream;
        String str3;
        int read;
        ZipInputStream zipInputStream = new ZipInputStream(new FileInputStream(c0169.f378));
        FileOutputStream fileOutputStream2 = null;
        while (true) {
            try {
                ZipEntry nextEntry = zipInputStream.getNextEntry();
                if (nextEntry == null) {
                    break;
                }
                String name = nextEntry.getName();
                if (name.startsWith("lib/") && !nextEntry.isDirectory()) {
                    String str4 = Build.CPU_ABI;
                    if (Build.VERSION.SDK_INT >= 8) {
                        str3 = Build.CPU_ABI2;
                        if (!name.contains(str4) || ((!TextUtils.isEmpty(str3) && name.contains(str3)) || (name.contains("armeabi") && ("armeabi-v7a".equalsIgnoreCase(str4) || (!TextUtils.isEmpty(str3) && "armeabi-v7a".equalsIgnoreCase(str3)))))) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(str);
                            String substring = name.substring(3);
                            sb2.append(substring.replace(".so", str2 + ".so"));
                            String sb3 = sb2.toString();
                            String substring2 = sb3.substring(0, sb3.lastIndexOf(47));
                            hashSet.add(substring2.substring(substring2.lastIndexOf(47) + 1));
                            m1827(substring2);
                            File file = new File(sb3);
                            file.delete();
                            file.createNewFile();
                            fileOutputStream = new FileOutputStream(sb3);
                            while (true) {
                                try {
                                    read = zipInputStream.read(bArr);
                                    if (read > 0) {
                                        break;
                                    }
                                    fileOutputStream.write(bArr, 0, read);
                                } catch (Throwable th) {
                                    th = th;
                                    zipInputStream.close();
                                    if (fileOutputStream != null) {
                                        fileOutputStream.close();
                                    }
                                    throw th;
                                }
                            }
                            fileOutputStream.close();
                            C0154.m1774(sb3, Boolean.TRUE);
                            fileOutputStream2 = fileOutputStream;
                        }
                    }
                    str3 = null;
                    if (!name.contains(str4)) {
                    }
                    StringBuilder sb22 = new StringBuilder();
                    sb22.append(str);
                    String substring3 = name.substring(3);
                    sb22.append(substring3.replace(".so", str2 + ".so"));
                    String sb32 = sb22.toString();
                    String substring22 = sb32.substring(0, sb32.lastIndexOf(47));
                    hashSet.add(substring22.substring(substring22.lastIndexOf(47) + 1));
                    m1827(substring22);
                    File file2 = new File(sb32);
                    file2.delete();
                    file2.createNewFile();
                    fileOutputStream = new FileOutputStream(sb32);
                    while (true) {
                        read = zipInputStream.read(bArr);
                        if (read > 0) {
                        }
                        fileOutputStream.write(bArr, 0, read);
                    }
                    fileOutputStream.close();
                    C0154.m1774(sb32, Boolean.TRUE);
                    fileOutputStream2 = fileOutputStream;
                }
                if (name.endsWith(".dex") && !nextEntry.isDirectory() && z) {
                    String str5 = c0169.f386;
                    m1827(str5);
                    File file3 = new File(str5, c0169.f374 + "-" + c0169.f377 + ".dex");
                    try {
                        file3.delete();
                        file3.createNewFile();
                        FileOutputStream fileOutputStream3 = new FileOutputStream(file3);
                        while (true) {
                            try {
                                int read2 = zipInputStream.read(bArr);
                                if (read2 <= 0) {
                                    break;
                                }
                                fileOutputStream3.write(bArr, 0, read2);
                            } catch (Throwable unused) {
                                fileOutputStream2 = fileOutputStream3;
                                if (file3 != null && file3.exists()) {
                                    file3.delete();
                                }
                                zipInputStream.closeEntry();
                            }
                        }
                        fileOutputStream3.close();
                        if (sb.length() > 0) {
                            sb.setLength(0);
                        }
                        sb.append(file3.getAbsolutePath());
                        C0154.m1774(sb.toString(), Boolean.TRUE);
                        fileOutputStream2 = fileOutputStream3;
                    } catch (Throwable unused2) {
                    }
                }
                zipInputStream.closeEntry();
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = fileOutputStream2;
            }
        }
        zipInputStream.close();
        if (fileOutputStream2 != null) {
            fileOutputStream2.close();
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:27|(1:219)(13:31|32|33|(4:35|36|(6:54|55|56|(3:57|58|(1:60)(1:61))|62|63)|51)|216|36|(2:38|40)|54|55|56|(4:57|58|(0)(0)|60)|62|63)|64|65|(5:99|86|87|88|51)(11:70|71|72|(4:73|74|75|(2:77|78)(1:89))|90|(1:92)|93|94|87|88|51)|24|25) */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01a4, code lost:
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0236, code lost:
        if (r14 != null) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0257, code lost:
        r0 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x025f, code lost:
        if (r11.contains(android.os.Build.CPU_ABI) == false) goto L178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0261, code lost:
        r0 = new java.lang.StringBuilder();
        r1 = r20;
        r0.append(r1);
        r0.append("/");
        r0.append(android.os.Build.CPU_ABI);
        r0 = r0.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x027d, code lost:
        if (android.os.Build.VERSION.SDK_INT < 8) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0285, code lost:
        if (r11.contains(android.os.Build.CPU_ABI2) == false) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0287, code lost:
        r14 = r1 + "/" + android.os.Build.CPU_ABI2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x02cb, code lost:
        r1 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x02d1, code lost:
        if (android.os.Build.VERSION.SDK_INT < 8) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x02d9, code lost:
        if (r11.contains(android.os.Build.CPU_ABI2) == false) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x02db, code lost:
        r0 = r1 + "/" + android.os.Build.CPU_ABI2 + ":" + java.lang.System.getProperty("java.library.path");
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x0253, code lost:
        r7 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x0254, code lost:
        r7.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x0251, code lost:
        if (r14 != null) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x021b, code lost:
        if (r14 != null) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x01c1, code lost:
        if (r7 == null) goto L111;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0064 A[Catch: all -> 0x01c5, IOException -> 0x01d0, EOFException -> 0x01d6, FileNotFoundException | ZipException -> 0x01dc, TryCatch #17 {EOFException -> 0x01d6, FileNotFoundException | ZipException -> 0x01dc, IOException -> 0x01d0, all -> 0x01c5, blocks: (B:25:0x005e, B:27:0x0064, B:29:0x0076, B:31:0x007c, B:36:0x0086, B:38:0x008c, B:40:0x0092, B:42:0x0098, B:44:0x00a0, B:46:0x00a8, B:48:0x00ae, B:54:0x00b6, B:56:0x00c7, B:83:0x01a8, B:85:0x01ae), top: B:24:0x005e }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0115 A[Catch: all -> 0x0121, IOException -> 0x0124, EOFException -> 0x0129, FileNotFoundException | ZipException -> 0x012e, LOOP:1: B:57:0x010f->B:60:0x0115, LOOP_END, TryCatch #19 {EOFException -> 0x0129, FileNotFoundException | ZipException -> 0x012e, IOException -> 0x0124, all -> 0x0121, blocks: (B:58:0x010f, B:60:0x0115, B:62:0x011a), top: B:57:0x010f }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x011a A[EDGE_INSN: B:61:0x011a->B:62:0x011a ?: BREAK  , SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8, types: [java.util.zip.ZipFile] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8, types: [java.io.InputStream] */
    /* renamed from: ʻ  reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m1824(C0169 c0169, String str, String str2, boolean z) {
        boolean z2;
        String str3;
        StringBuilder sb;
        byte[] bArr;
        InputStream inputStream;
        ZipFile zipFile;
        FileOutputStream fileOutputStream;
        InputStream inputStream2;
        FileOutputStream fileOutputStream2;
        InputStream inputStream3;
        ZipFile zipFile2;
        FileOutputStream fileOutputStream3;
        String str4;
        String str5;
        String sb2;
        StringBuilder sb3;
        Enumeration<? extends ZipEntry> entries;
        Enumeration<? extends ZipEntry> enumeration;
        String str6;
        int read;
        String str7 = str;
        HashSet<String> hashSet = new HashSet<>();
        try {
            try {
                try {
                    try {
                        if (!z && !TextUtils.isEmpty(c0169.f387)) {
                            File file = new File(c0169.f387);
                            if (file.exists() && file.isFile()) {
                                z2 = false;
                                String str8 = "";
                                if (!TextUtils.isEmpty(c0169.f377)) {
                                    str8 = c0169.f377.replace(Consts.DOT, "");
                                }
                                str3 = str8;
                                sb = new StringBuilder();
                                if (!z2) {
                                    sb.append(c0169.f387);
                                }
                                bArr = new byte[4096];
                                inputStream = 8;
                                int i = 8;
                                zipFile = new ZipFile(c0169.f378);
                                entries = zipFile.entries();
                                inputStream3 = null;
                                fileOutputStream = null;
                                while (entries.hasMoreElements()) {
                                    try {
                                        ZipEntry nextElement = entries.nextElement();
                                        String name = nextElement.getName();
                                        if (!name.startsWith("lib/") || nextElement.isDirectory()) {
                                            enumeration = entries;
                                        } else {
                                            String str9 = Build.CPU_ABI;
                                            if (Build.VERSION.SDK_INT >= i) {
                                                str6 = Build.CPU_ABI2;
                                                if (!name.contains(str9) || ((!TextUtils.isEmpty(str6) && name.contains(str6)) || (name.contains("armeabi") && ("armeabi-v7a".equalsIgnoreCase(str9) || (!TextUtils.isEmpty(str6) && "armeabi-v7a".equalsIgnoreCase(str6)))))) {
                                                    StringBuilder sb4 = new StringBuilder();
                                                    sb4.append(str7);
                                                    enumeration = entries;
                                                    sb4.append(name.substring(3).replace(".so", str3 + ".so"));
                                                    String sb5 = sb4.toString();
                                                    String substring = sb5.substring(0, sb5.lastIndexOf(47));
                                                    hashSet.add(substring.substring(substring.lastIndexOf(47) + 1));
                                                    m1827(substring);
                                                    new File(sb5).delete();
                                                    inputStream3 = zipFile.getInputStream(nextElement);
                                                    fileOutputStream2 = new FileOutputStream(sb5);
                                                    while (true) {
                                                        try {
                                                            read = inputStream3.read(bArr);
                                                            if (read > 0) {
                                                                break;
                                                            }
                                                            fileOutputStream2.write(bArr, 0, read);
                                                        } catch (EOFException unused) {
                                                            fileOutputStream3 = fileOutputStream2;
                                                            str7 = zipFile;
                                                            inputStream = inputStream3;
                                                            m1823(c0169, str, str3, hashSet, bArr, sb, z2);
                                                            if (str7 != 0) {
                                                            }
                                                            if (inputStream != 0) {
                                                            }
                                                        } catch (FileNotFoundException | ZipException unused2) {
                                                            fileOutputStream3 = fileOutputStream2;
                                                            str7 = zipFile;
                                                            inputStream = inputStream3;
                                                            m1823(c0169, str, str3, hashSet, bArr, sb, z2);
                                                            if (str7 != null) {
                                                            }
                                                            if (inputStream != null) {
                                                            }
                                                        } catch (IOException unused3) {
                                                            fileOutputStream3 = fileOutputStream2;
                                                            str7 = zipFile;
                                                            inputStream = inputStream3;
                                                            m1823(c0169, str, str3, hashSet, bArr, sb, z2);
                                                            if (str7 != null) {
                                                            }
                                                            if (inputStream != null) {
                                                            }
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            zipFile2 = zipFile;
                                                            if (zipFile2 != null) {
                                                            }
                                                            if (inputStream3 != null) {
                                                            }
                                                            if (fileOutputStream2 != null) {
                                                            }
                                                            throw th;
                                                        }
                                                    }
                                                    C0154.m1774(sb5, Boolean.TRUE);
                                                    fileOutputStream = fileOutputStream2;
                                                }
                                                i = 8;
                                            }
                                            str6 = null;
                                            if (!name.contains(str9)) {
                                            }
                                            StringBuilder sb42 = new StringBuilder();
                                            sb42.append(str7);
                                            enumeration = entries;
                                            sb42.append(name.substring(3).replace(".so", str3 + ".so"));
                                            String sb52 = sb42.toString();
                                            String substring2 = sb52.substring(0, sb52.lastIndexOf(47));
                                            hashSet.add(substring2.substring(substring2.lastIndexOf(47) + 1));
                                            m1827(substring2);
                                            new File(sb52).delete();
                                            inputStream3 = zipFile.getInputStream(nextElement);
                                            fileOutputStream2 = new FileOutputStream(sb52);
                                            while (true) {
                                                read = inputStream3.read(bArr);
                                                if (read > 0) {
                                                }
                                                fileOutputStream2.write(bArr, 0, read);
                                            }
                                            C0154.m1774(sb52, Boolean.TRUE);
                                            fileOutputStream = fileOutputStream2;
                                        }
                                        if (!name.endsWith(".dex") || nextElement.isDirectory() || !z2) {
                                            str7 = str;
                                            entries = enumeration;
                                            i = 8;
                                        } else {
                                            String str10 = c0169.f386;
                                            m1827(str10);
                                            File file2 = new File(str10, c0169.f374 + "-" + c0169.f377 + ".dex");
                                            try {
                                                inputStream3 = zipFile.getInputStream(nextElement);
                                                FileOutputStream fileOutputStream4 = new FileOutputStream(file2);
                                                while (true) {
                                                    try {
                                                        int read2 = inputStream3.read(bArr);
                                                        if (read2 <= 0) {
                                                            break;
                                                        }
                                                        try {
                                                            fileOutputStream4.write(bArr, 0, read2);
                                                        } catch (Throwable unused4) {
                                                            fileOutputStream = fileOutputStream4;
                                                            if (file2 != null && file2.exists()) {
                                                                file2.delete();
                                                            }
                                                            str7 = str;
                                                            entries = enumeration;
                                                            i = 8;
                                                        }
                                                    } catch (Throwable unused5) {
                                                    }
                                                }
                                                fileOutputStream4.close();
                                                if (inputStream3 != null) {
                                                    inputStream3.close();
                                                }
                                                sb.append(file2.getAbsolutePath());
                                                C0154.m1774(sb.toString(), Boolean.TRUE);
                                                str7 = str;
                                                fileOutputStream = fileOutputStream4;
                                            } catch (Throwable unused6) {
                                            }
                                            entries = enumeration;
                                            i = 8;
                                        }
                                    } catch (EOFException unused7) {
                                        str7 = zipFile;
                                        inputStream = inputStream3;
                                        fileOutputStream3 = fileOutputStream;
                                        m1823(c0169, str, str3, hashSet, bArr, sb, z2);
                                        if (str7 != 0) {
                                        }
                                        if (inputStream != 0) {
                                        }
                                    } catch (FileNotFoundException | ZipException unused8) {
                                        str7 = zipFile;
                                        inputStream = inputStream3;
                                        fileOutputStream3 = fileOutputStream;
                                        m1823(c0169, str, str3, hashSet, bArr, sb, z2);
                                        if (str7 != null) {
                                        }
                                        if (inputStream != null) {
                                        }
                                    } catch (IOException unused9) {
                                        str7 = zipFile;
                                        inputStream = inputStream3;
                                        fileOutputStream3 = fileOutputStream;
                                        m1823(c0169, str, str3, hashSet, bArr, sb, z2);
                                        if (str7 != null) {
                                        }
                                        if (inputStream != null) {
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        inputStream2 = inputStream3;
                                        fileOutputStream2 = fileOutputStream;
                                        inputStream3 = inputStream2;
                                        zipFile2 = zipFile;
                                        if (zipFile2 != null) {
                                        }
                                        if (inputStream3 != null) {
                                        }
                                        if (fileOutputStream2 != null) {
                                        }
                                        throw th;
                                    }
                                }
                                zipFile.close();
                                if (inputStream3 != null) {
                                    inputStream3.close();
                                }
                            }
                        }
                        entries = zipFile.entries();
                        inputStream3 = null;
                        fileOutputStream = null;
                        while (entries.hasMoreElements()) {
                        }
                        zipFile.close();
                        if (inputStream3 != null) {
                        }
                    } catch (EOFException unused10) {
                        inputStream3 = null;
                        fileOutputStream = null;
                    } catch (FileNotFoundException | ZipException unused11) {
                        inputStream3 = null;
                        fileOutputStream = null;
                    } catch (IOException unused12) {
                        inputStream3 = null;
                        fileOutputStream = null;
                    } catch (Throwable th3) {
                        th = th3;
                        fileOutputStream = null;
                        inputStream2 = null;
                    }
                    zipFile = new ZipFile(c0169.f378);
                } catch (Throwable th4) {
                    th = th4;
                    fileOutputStream2 = null;
                    inputStream3 = null;
                    zipFile2 = null;
                    if (zipFile2 != null) {
                        zipFile2.close();
                    }
                    if (inputStream3 != null) {
                        inputStream3.close();
                    }
                    if (fileOutputStream2 != null) {
                        fileOutputStream2.close();
                    }
                    throw th;
                }
            } catch (IOException e) {
                try {
                    throw new FileNotFoundException(e.getMessage() + "--backupFile not exists");
                } catch (EOFException unused13) {
                    str7 = 0;
                    inputStream = 0;
                    fileOutputStream3 = null;
                    m1823(c0169, str, str3, hashSet, bArr, sb, z2);
                    if (str7 != 0) {
                        str7.close();
                    }
                    if (inputStream != 0) {
                        inputStream.close();
                    }
                } catch (FileNotFoundException | ZipException unused14) {
                    str7 = null;
                    inputStream = null;
                    fileOutputStream3 = null;
                    m1823(c0169, str, str3, hashSet, bArr, sb, z2);
                    if (str7 != null) {
                        str7.close();
                    }
                    if (inputStream != null) {
                        inputStream.close();
                    }
                } catch (IOException unused15) {
                    str7 = null;
                    inputStream = null;
                    fileOutputStream3 = null;
                    m1823(c0169, str, str3, hashSet, bArr, sb, z2);
                    if (str7 != null) {
                        str7.close();
                    }
                    if (inputStream != null) {
                        inputStream.close();
                    }
                }
            }
            if (TextUtils.isEmpty(str4) && (("armeabi-v7a".equals(Build.CPU_ABI) && hashSet.contains("armeabi")) || (Build.VERSION.SDK_INT >= 8 && "armeabi-v7a".equals(Build.CPU_ABI2) && hashSet.contains("armeabi")))) {
                str4 = str5 + "/armeabi:" + System.getProperty("java.library.path");
            }
            c0169.f381 = str4;
            c0169.f387 = sb.toString();
            try {
                String absolutePath = new File(str2, "apkDex").getAbsolutePath();
                C0154.m1778(absolutePath);
                m1827(absolutePath);
                String m1772 = C0152.m1772(f366);
                if (!TextUtils.isEmpty(c0169.f387) && (c0169.f376.endsWith("v7") || c0169.f376.endsWith("v8"))) {
                    synchronized (Runtime.getRuntime()) {
                        Engine.soVersion = c0169.f377;
                        C0155.m1781(getClass().getClassLoader(), new File(str5 + "/" + m1772));
                        Engine.getInstance(f366);
                    }
                    return;
                } else if (c0169.f374 != 0 || m1772.equals(Build.CPU_ABI) || m1772.equals(Build.CPU_ABI2)) {
                    return;
                } else {
                    HashMap hashMap = new HashMap();
                    hashMap.put("e", C0102.f95);
                    hashMap.put("m", m1772);
                    hashMap.put("m1", Build.CPU_ABI);
                    hashMap.put("m2", Build.CPU_ABI2);
                    hashMap.put(C0171.f406, ExifInterface.LATITUDE_SOUTH);
                    C0204.m2170(f366, "1002001", hashMap);
                    return;
                }
            } catch (Throwable unused16) {
                return;
            }
            String str11 = null;
            if (str11 != null) {
                sb3 = new StringBuilder();
                sb3.append(sb2);
                sb3.append(":");
                sb3.append(str11);
            } else {
                sb3 = new StringBuilder();
                sb3.append(sb2);
            }
            sb3.append(":");
            sb3.append(System.getProperty("java.library.path"));
            str4 = sb3.toString();
            if (TextUtils.isEmpty(str4)) {
                str4 = str5 + "/armeabi:" + System.getProperty("java.library.path");
            }
            c0169.f381 = str4;
            c0169.f387 = sb.toString();
            String absolutePath2 = new File(str2, "apkDex").getAbsolutePath();
            C0154.m1778(absolutePath2);
            m1827(absolutePath2);
            String m17722 = C0152.m1772(f366);
            if (!TextUtils.isEmpty(c0169.f387)) {
            }
            if (c0169.f374 != 0) {
                return;
            }
            return;
        } catch (Throwable th5) {
            th = th5;
            zipFile = str7;
            fileOutputStream = fileOutputStream3;
            inputStream2 = inputStream;
        }
        z2 = true;
        String str82 = "";
        if (!TextUtils.isEmpty(c0169.f377)) {
        }
        str3 = str82;
        sb = new StringBuilder();
        if (!z2) {
        }
        bArr = new byte[4096];
        inputStream = 8;
        int i2 = 8;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    private synchronized boolean m1825(C0169 c0169) {
        if (c0169 != null) {
            if (!TextUtils.isEmpty(c0169.f378)) {
                C0169 c01692 = f368.get(c0169.f378);
                if (c01692 != null) {
                    if (c01692.f377.equals(c0169.f377)) {
                        return true;
                    }
                    m1833(c01692.f378);
                }
                try {
                    try {
                        c0169.f379 = f366;
                        if (c0169.f389 == 1) {
                            if (TextUtils.isEmpty(c0169.f376) || TextUtils.isEmpty(c0169.f378)) {
                                throw new RuntimeException("apkPackageName or apkPkgPath is null");
                            }
                            c0169.f386 = f366.getFilesDir().getCanonicalPath() + C0224.f704 + c0169.f374;
                            String str = c0169.f386 + "/dex";
                            C0154.m1778(c0169.f386 + "/lib");
                            String str2 = (c0169.f386 + "/lib/" + this.f372) + "/" + f367.nextInt();
                            m1827(str);
                            C0154.m1774(str, Boolean.FALSE);
                            m1827(str2);
                            m1824(c0169, str2, str, false);
                            f369.put(c0169.f376, c0169);
                            f368.put(c0169.f378, c0169);
                        }
                        if (c0169.f389 != 1 || 0 != 0) {
                            PackageInfo packageInfo = c0169.f391;
                            if (packageInfo == null || TextUtils.isEmpty(packageInfo.packageName) || TextUtils.isEmpty(packageInfo.versionName)) {
                                packageInfo = f366.getPackageManager().getPackageArchiveInfo(c0169.f378, 1);
                            }
                            if (TextUtils.isEmpty(packageInfo.packageName) || !packageInfo.packageName.startsWith("com.kuaishou.weapon")) {
                                throw new Exception("weapon package name check failed");
                            }
                            if (c0169.f389 != 1 && c0169.f375 != 1 && !((Boolean) m1821(c0169.f383, c0169.f378).first).booleanValue()) {
                                return false;
                            }
                            c0169.f376 = packageInfo.packageName;
                            c0169.f388 = packageInfo.applicationInfo.className;
                            c0169.f377 = packageInfo.versionName;
                            c0169.f385 = packageInfo.activities;
                            c0169.f390 = packageInfo.applicationInfo.theme;
                            c0169.f386 = f366.getFilesDir().getCanonicalPath() + C0224.f704 + c0169.f374;
                            String str3 = c0169.f386 + "/dex";
                            C0154.m1778(c0169.f386 + "/lib");
                            String str4 = (c0169.f386 + "/lib/" + this.f372) + "/" + f367.nextInt();
                            m1827(str3);
                            C0154.m1774(str3, Boolean.FALSE);
                            m1827(str4);
                            m1824(c0169, str4, str3, true);
                            f369.put(c0169.f376, c0169);
                            f368.put(c0169.f378, c0169);
                            f370.add(Integer.valueOf(c0169.f374));
                        }
                        return true;
                    } catch (Throwable unused) {
                        m1833(c0169.f378);
                        return false;
                    }
                } catch (Throwable unused2) {
                    return false;
                }
            }
        }
        return false;
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public static C0167 m1826() {
        return f365;
    }

    /* renamed from: ʿ  reason: contains not printable characters */
    public static boolean m1827(String str) {
        try {
            File file = new File(str);
            if (file.exists() && !file.isDirectory()) {
                file.delete();
            }
            if (file.exists()) {
                return true;
            }
            file.mkdirs();
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public C0169 m1828(String str) {
        try {
            return f369.get(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public Map<String, C0169> m1829() {
        return f369;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public boolean m1830(C0169 c0169, boolean z) {
        this.f371 = z;
        this.f372 = c0169.f377;
        return m1825(c0169);
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public C0169 m1831(String str) {
        try {
            return f368.get(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: ʽ  reason: contains not printable characters */
    public boolean m1832(String str) {
        C0169 c0169 = f369.get(str);
        if (c0169 != null) {
            f368.remove(c0169.f378);
            f369.remove(str);
            C0154.m1778(c0169.f386);
            Application application = f366;
            if (application == null) {
                return true;
            }
            C0154.m1778(application.getFileStreamPath(c0169.f376).getAbsolutePath());
            return true;
        }
        return false;
    }

    /* renamed from: ʾ  reason: contains not printable characters */
    public boolean m1833(String str) {
        C0169 c0169 = f368.get(str);
        if (c0169 != null) {
            f368.remove(str);
            f369.remove(c0169.f376);
            C0154.m1778(c0169.f386);
            Application application = f366;
            if (application == null) {
                return true;
            }
            C0154.m1778(application.getFileStreamPath(c0169.f376).getAbsolutePath());
            return true;
        }
        return false;
    }
}
