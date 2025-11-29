package com.tencent.bugly.crashreport.crash.jni;

import android.content.Context;
import android.text.TextUtils;
import co.tinode.tinodesdk.p041db.TopicDb;
import com.tencent.bugly.crashreport.common.info.C12213a;
import com.tencent.bugly.crashreport.crash.CrashDetailBean;
import com.tencent.bugly.proguard.C12296x;
import com.tencent.bugly.proguard.C12300z;
import com.tomatolive.library.utils.LogConstants;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* renamed from: com.tencent.bugly.crashreport.crash.jni.b */
/* loaded from: classes5.dex */
public final class C12242b {

    /* renamed from: a */
    private static List<File> f41696a = new ArrayList();

    /* renamed from: d */
    private static Map<String, Integer> m30786d(String str) {
        String[] split;
        if (str == null) {
            return null;
        }
        try {
            HashMap hashMap = new HashMap();
            for (String str2 : str.split(C16737c.f52602r)) {
                String[] split2 = str2.split(C16737c.f52579I);
                if (split2.length != 2) {
                    C12296x.m30569e("error format at %s", str2);
                    return null;
                }
                hashMap.put(split2[0], Integer.valueOf(Integer.parseInt(split2[1])));
            }
            return hashMap;
        } catch (Exception e) {
            C12296x.m30569e("error format intStateStr %s", str);
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static String m30794a(String str) {
        if (str == null) {
            return "";
        }
        String[] split = str.split("\n");
        if (split == null || split.length == 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        for (String str2 : split) {
            if (!str2.contains("java.lang.Thread.getStackTrace(")) {
                sb.append(str2);
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    /* renamed from: a */
    private static CrashDetailBean m30796a(Context context, Map<String, String> map, NativeExceptionHandler nativeExceptionHandler) {
        String str;
        String str2;
        HashMap hashMap;
        if (map == null) {
            return null;
        }
        if (C12213a.m30993a(context) == null) {
            C12296x.m30569e("abnormal com info not created", new Object[0]);
            return null;
        }
        String str3 = map.get("intStateStr");
        if (str3 == null || str3.trim().length() <= 0) {
            C12296x.m30569e("no intStateStr", new Object[0]);
            return null;
        }
        Map<String, Integer> d = m30786d(str3);
        if (d == null) {
            C12296x.m30569e("parse intSateMap fail", Integer.valueOf(map.size()));
            return null;
        }
        try {
            d.get("sino").intValue();
            d.get("sud").intValue();
            String str4 = map.get("soVersion");
            if (TextUtils.isEmpty(str4)) {
                C12296x.m30569e("error format at version", new Object[0]);
                return null;
            }
            String str5 = map.get("errorAddr");
            String str6 = "unknown";
            String str7 = str5 == null ? str6 : str5;
            String str8 = map.get("codeMsg");
            if (str8 == null) {
                str8 = str6;
            }
            String str9 = map.get("tombPath");
            String str10 = str9 == null ? str6 : str9;
            String str11 = map.get("signalName");
            if (str11 == null) {
                str11 = str6;
            }
            map.get("errnoMsg");
            String str12 = map.get("stack");
            if (str12 == null) {
                str12 = str6;
            }
            String str13 = map.get("jstack");
            if (str13 != null) {
                str12 = str12 + "java:\n" + str13;
            }
            Integer num = d.get("sico");
            if (num == null || num.intValue() <= 0) {
                str = str8;
                str2 = str11;
            } else {
                str2 = str11 + "(" + str8 + ")";
                str = "KERNEL";
            }
            String str14 = map.get("nativeLog");
            byte[] a = (str14 == null || str14.isEmpty()) ? null : C12300z.m30536a((File) null, str14, "BuglyNativeLog.txt");
            String str15 = map.get("sendingProcess");
            if (str15 == null) {
                str15 = str6;
            }
            Integer num2 = d.get("spd");
            if (num2 != null) {
                str15 = str15 + "(" + num2 + ")";
            }
            String str16 = str15;
            String str17 = map.get("threadName");
            if (str17 == null) {
                str17 = str6;
            }
            Integer num3 = d.get("et");
            if (num3 != null) {
                str17 = str17 + "(" + num3 + ")";
            }
            String str18 = str17;
            String str19 = map.get("processName");
            if (str19 != null) {
                str6 = str19;
            }
            Integer num4 = d.get("ep");
            if (num4 != null) {
                str6 = str6 + "(" + num4 + ")";
            }
            String str20 = str6;
            String str21 = map.get("key-value");
            if (str21 != null) {
                HashMap hashMap2 = new HashMap();
                String[] split = str21.split("\n");
                int length = split.length;
                for (int i = 0; i < length; i++) {
                    String[] split2 = split[i].split("=");
                    split = split;
                    if (split2.length == 2) {
                        hashMap2.put(split2[0], split2[1]);
                    }
                }
                hashMap = hashMap2;
            } else {
                hashMap = null;
            }
            CrashDetailBean packageCrashDatas = nativeExceptionHandler.packageCrashDatas(str20, str18, (d.get("etms").intValue() / 1000) + (d.get("ets").intValue() * 1000), str2, str7, m30794a(str12), str, str16, str10, map.get("sysLogPath"), map.get("jniLogPath"), str4, a, hashMap, false, false);
            if (packageCrashDatas != null) {
                String str22 = map.get(TopicDb.COLUMN_NAME_USERID);
                if (str22 != null) {
                    C12296x.m30571c("[Native record info] userId: %s", str22);
                    packageCrashDatas.f41542m = str22;
                }
                String str23 = map.get("sysLog");
                if (str23 != null) {
                    packageCrashDatas.f41552w = str23;
                }
                String str24 = map.get(LogConstants.APP_VERSION);
                if (str24 != null) {
                    C12296x.m30571c("[Native record info] appVersion: %s", str24);
                    packageCrashDatas.f41535f = str24;
                }
                String str25 = map.get("isAppForeground");
                if (str25 != null) {
                    C12296x.m30571c("[Native record info] isAppForeground: %s", str25);
                    packageCrashDatas.f41519N = str25.equalsIgnoreCase("true");
                }
                String str26 = map.get("launchTime");
                if (str26 != null) {
                    C12296x.m30571c("[Native record info] launchTime: %s", str26);
                    try {
                        packageCrashDatas.f41518M = Long.parseLong(str26);
                    } catch (NumberFormatException e) {
                        if (!C12296x.m30575a(e)) {
                            e.printStackTrace();
                        }
                    }
                }
                packageCrashDatas.f41555z = null;
                packageCrashDatas.f41540k = true;
            }
            return packageCrashDatas;
        } catch (Throwable th) {
            C12296x.m30569e("error format", new Object[0]);
            th.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    private static String m30795a(BufferedInputStream bufferedInputStream) throws IOException {
        Throwable th;
        ByteArrayOutputStream byteArrayOutputStream;
        if (bufferedInputStream == null) {
            return null;
        }
        try {
            byteArrayOutputStream = new ByteArrayOutputStream(1024);
            while (true) {
                try {
                    int read = bufferedInputStream.read();
                    if (read == -1) {
                        byteArrayOutputStream.close();
                        break;
                    } else if (read == 0) {
                        String str = new String(byteArrayOutputStream.toByteArray(), "UTf-8");
                        byteArrayOutputStream.close();
                        return str;
                    } else {
                        byteArrayOutputStream.write(read);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        C12296x.m30575a(th);
                        return null;
                    } finally {
                        if (byteArrayOutputStream != null) {
                            byteArrayOutputStream.close();
                        }
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.io.BufferedInputStream] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* renamed from: a */
    public static CrashDetailBean m30797a(Context context, String str, NativeExceptionHandler nativeExceptionHandler) {
        Throwable th;
        BufferedInputStream bufferedInputStream;
        IOException e;
        String str2;
        String a;
        if (context == null || str == null || nativeExceptionHandler == null) {
            C12296x.m30569e("get eup record file args error", new Object[0]);
            return null;
        }
        File file = new File(str, "rqd_record.eup");
        if (file.exists()) {
            ?? canRead = file.canRead();
            try {
                if (canRead != 0) {
                    try {
                        bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                        try {
                            String a2 = m30795a(bufferedInputStream);
                            if (a2 != null && a2.equals("NATIVE_RQD_REPORT")) {
                                HashMap hashMap = new HashMap();
                                loop0: while (true) {
                                    str2 = null;
                                    while (true) {
                                        a = m30795a(bufferedInputStream);
                                        if (a == null) {
                                            break loop0;
                                        } else if (str2 == null) {
                                            str2 = a;
                                        }
                                    }
                                    hashMap.put(str2, a);
                                }
                                if (str2 != null) {
                                    C12296x.m30569e("record not pair! drop! %s", str2);
                                    try {
                                        bufferedInputStream.close();
                                    } catch (IOException e2) {
                                        e2.printStackTrace();
                                    }
                                    return null;
                                }
                                CrashDetailBean a3 = m30796a(context, hashMap, nativeExceptionHandler);
                                try {
                                    bufferedInputStream.close();
                                } catch (IOException e3) {
                                    e3.printStackTrace();
                                }
                                return a3;
                            }
                            C12296x.m30569e("record read fail! %s", a2);
                            try {
                                bufferedInputStream.close();
                            } catch (IOException e4) {
                                e4.printStackTrace();
                            }
                            return null;
                        } catch (IOException e5) {
                            e = e5;
                            e.printStackTrace();
                            if (bufferedInputStream != null) {
                                try {
                                    bufferedInputStream.close();
                                } catch (IOException e6) {
                                    e6.printStackTrace();
                                }
                            }
                            return null;
                        }
                    } catch (IOException e7) {
                        e = e7;
                        bufferedInputStream = null;
                    } catch (Throwable th2) {
                        th = th2;
                        canRead = 0;
                        if (canRead != 0) {
                            try {
                                canRead.close();
                            } catch (IOException e8) {
                                e8.printStackTrace();
                            }
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x006d, code lost:
        r9.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0071, code lost:
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0072, code lost:
        com.tencent.bugly.proguard.C12296x.m30575a(r9);
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String m30789b(java.lang.String r9, java.lang.String r10) {
        /*
            java.lang.String r0 = "reg_record.txt"
            java.io.BufferedReader r9 = com.tencent.bugly.proguard.C12300z.m30530a(r9, r0)
            r0 = 0
            if (r9 != 0) goto La
            return r0
        La:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L78
            r1.<init>()     // Catch: java.lang.Throwable -> L78
            java.lang.String r2 = r9.readLine()     // Catch: java.lang.Throwable -> L78
            if (r2 == 0) goto L6b
            boolean r10 = r2.startsWith(r10)     // Catch: java.lang.Throwable -> L78
            if (r10 != 0) goto L1c
            goto L6b
        L1c:
            java.lang.String r10 = "                "
            r2 = 18
            r3 = 0
            r2 = 0
            r4 = 18
            r5 = 0
        L25:
            java.lang.String r6 = r9.readLine()     // Catch: java.lang.Throwable -> L78
            java.lang.String r7 = "\n"
            if (r6 == 0) goto L59
            int r8 = r2 % 4
            if (r8 != 0) goto L3c
            if (r2 <= 0) goto L36
            r1.append(r7)     // Catch: java.lang.Throwable -> L78
        L36:
            java.lang.String r5 = "  "
            r1.append(r5)     // Catch: java.lang.Throwable -> L78
            goto L4f
        L3c:
            int r7 = r6.length()     // Catch: java.lang.Throwable -> L78
            r8 = 16
            if (r7 <= r8) goto L46
            r4 = 28
        L46:
            int r5 = r4 - r5
            java.lang.String r5 = r10.substring(r3, r5)     // Catch: java.lang.Throwable -> L78
            r1.append(r5)     // Catch: java.lang.Throwable -> L78
        L4f:
            int r5 = r6.length()     // Catch: java.lang.Throwable -> L78
            r1.append(r6)     // Catch: java.lang.Throwable -> L78
            int r2 = r2 + 1
            goto L25
        L59:
            r1.append(r7)     // Catch: java.lang.Throwable -> L78
            java.lang.String r10 = r1.toString()     // Catch: java.lang.Throwable -> L78
            if (r9 == 0) goto L6a
            r9.close()     // Catch: java.lang.Exception -> L66
            goto L6a
        L66:
            r9 = move-exception
            com.tencent.bugly.proguard.C12296x.m30575a(r9)
        L6a:
            return r10
        L6b:
            if (r9 == 0) goto L75
            r9.close()     // Catch: java.lang.Exception -> L71
            goto L75
        L71:
            r9 = move-exception
            com.tencent.bugly.proguard.C12296x.m30575a(r9)
        L75:
            return r0
        L76:
            r10 = move-exception
            goto L87
        L78:
            r10 = move-exception
            com.tencent.bugly.proguard.C12296x.m30575a(r10)     // Catch: java.lang.Throwable -> L76
            if (r9 == 0) goto L86
            r9.close()     // Catch: java.lang.Exception -> L82
            goto L86
        L82:
            r9 = move-exception
            com.tencent.bugly.proguard.C12296x.m30575a(r9)
        L86:
            return r0
        L87:
            if (r9 == 0) goto L91
            r9.close()     // Catch: java.lang.Exception -> L8d
            goto L91
        L8d:
            r9 = move-exception
            com.tencent.bugly.proguard.C12296x.m30575a(r9)
        L91:
            goto L93
        L92:
            throw r10
        L93:
            goto L92
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.crashreport.crash.jni.C12242b.m30789b(java.lang.String, java.lang.String):java.lang.String");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0041, code lost:
        r3.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0045, code lost:
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0046, code lost:
        com.tencent.bugly.proguard.C12296x.m30575a(r3);
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String m30787c(java.lang.String r3, java.lang.String r4) {
        /*
            java.lang.String r0 = "map_record.txt"
            java.io.BufferedReader r3 = com.tencent.bugly.proguard.C12300z.m30530a(r3, r0)
            r0 = 0
            if (r3 != 0) goto La
            return r0
        La:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4c
            r1.<init>()     // Catch: java.lang.Throwable -> L4c
            java.lang.String r2 = r3.readLine()     // Catch: java.lang.Throwable -> L4c
            if (r2 == 0) goto L3f
            boolean r4 = r2.startsWith(r4)     // Catch: java.lang.Throwable -> L4c
            if (r4 != 0) goto L1c
            goto L3f
        L1c:
            java.lang.String r4 = r3.readLine()     // Catch: java.lang.Throwable -> L4c
            if (r4 == 0) goto L30
            java.lang.String r2 = "  "
            r1.append(r2)     // Catch: java.lang.Throwable -> L4c
            r1.append(r4)     // Catch: java.lang.Throwable -> L4c
            java.lang.String r4 = "\n"
            r1.append(r4)     // Catch: java.lang.Throwable -> L4c
            goto L1c
        L30:
            java.lang.String r4 = r1.toString()     // Catch: java.lang.Throwable -> L4c
            if (r3 == 0) goto L3e
            r3.close()     // Catch: java.lang.Exception -> L3a
            goto L3e
        L3a:
            r3 = move-exception
            com.tencent.bugly.proguard.C12296x.m30575a(r3)
        L3e:
            return r4
        L3f:
            if (r3 == 0) goto L49
            r3.close()     // Catch: java.lang.Exception -> L45
            goto L49
        L45:
            r3 = move-exception
            com.tencent.bugly.proguard.C12296x.m30575a(r3)
        L49:
            return r0
        L4a:
            r4 = move-exception
            goto L5b
        L4c:
            r4 = move-exception
            com.tencent.bugly.proguard.C12296x.m30575a(r4)     // Catch: java.lang.Throwable -> L4a
            if (r3 == 0) goto L5a
            r3.close()     // Catch: java.lang.Exception -> L56
            goto L5a
        L56:
            r3 = move-exception
            com.tencent.bugly.proguard.C12296x.m30575a(r3)
        L5a:
            return r0
        L5b:
            if (r3 == 0) goto L65
            r3.close()     // Catch: java.lang.Exception -> L61
            goto L65
        L61:
            r3 = move-exception
            com.tencent.bugly.proguard.C12296x.m30575a(r3)
        L65:
            goto L67
        L66:
            throw r4
        L67:
            goto L66
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.crashreport.crash.jni.C12242b.m30787c(java.lang.String, java.lang.String):java.lang.String");
    }

    /* renamed from: a */
    public static String m30792a(String str, String str2) {
        if (str == null || str2 == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        String b = m30789b(str, str2);
        if (b != null && !b.isEmpty()) {
            sb.append("Register infos:\n");
            sb.append(b);
        }
        String c = m30787c(str, str2);
        if (c != null && !c.isEmpty()) {
            if (sb.length() > 0) {
                sb.append("\n");
            }
            sb.append("System SO infos:\n");
            sb.append(c);
        }
        return sb.toString();
    }

    /* renamed from: b */
    public static String m30790b(String str) {
        if (str == null) {
            return null;
        }
        File file = new File(str, "backup_record.txt");
        if (file.exists()) {
            return file.getAbsolutePath();
        }
        return null;
    }

    /* renamed from: c */
    public static void m30788c(String str) {
        File[] listFiles;
        if (str != null) {
            try {
                File file = new File(str);
                if (file.canRead() && file.isDirectory() && (listFiles = file.listFiles()) != null) {
                    for (File file2 : listFiles) {
                        if (file2.canRead() && file2.canWrite() && file2.length() == 0) {
                            file2.delete();
                            C12296x.m30571c("Delete empty record file %s", file2.getAbsoluteFile());
                        }
                    }
                }
            } catch (Throwable th) {
                C12296x.m30575a(th);
            }
        }
    }

    /* renamed from: a */
    public static void m30791a(boolean z, String str) {
        if (str != null) {
            f41696a.add(new File(str, "rqd_record.eup"));
            f41696a.add(new File(str, "reg_record.txt"));
            f41696a.add(new File(str, "map_record.txt"));
            f41696a.add(new File(str, "backup_record.txt"));
            if (z) {
                m30788c(str);
            }
        }
        List<File> list = f41696a;
        if (list != null && list.size() > 0) {
            for (File file : f41696a) {
                if (file.exists() && file.canWrite()) {
                    file.delete();
                    C12296x.m30571c("Delete record file %s", file.getAbsoluteFile());
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.String] */
    /* renamed from: a */
    public static String m30793a(String str, int i, String str2, boolean z) {
        Throwable th;
        BufferedReader bufferedReader = null;
        if (str != null && i > 0) {
            File file = new File(str);
            if (file.exists() && file.canRead()) {
                C12296x.m30576a("Read system log from native record file(length: %s bytes): %s", Long.valueOf(file.length()), file.getAbsolutePath());
                f41696a.add(file);
                C12296x.m30571c("Add this record file to list for cleaning lastly.", new Object[0]);
                if (str2 == null) {
                    return C12300z.m30538a(new File(str), i, z);
                }
                String sb = new StringBuilder();
                try {
                    try {
                        BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(new FileInputStream(file), "utf-8"));
                        while (true) {
                            try {
                                String readLine = bufferedReader2.readLine();
                                if (readLine == null) {
                                    break;
                                }
                                if (Pattern.compile(str2 + "[ ]*:").matcher(readLine).find()) {
                                    sb.append(readLine);
                                    sb.append("\n");
                                }
                                if (i > 0 && sb.length() > i) {
                                    if (z) {
                                        sb.delete(i, sb.length());
                                        break;
                                    }
                                    sb.delete(0, sb.length() - i);
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                bufferedReader = bufferedReader2;
                                try {
                                    C12296x.m30575a(th);
                                    sb.append("\n[error:" + th.toString() + "]");
                                    String sb2 = sb.toString();
                                    if (bufferedReader == null) {
                                        return sb2;
                                    }
                                    bufferedReader.close();
                                    sb = sb2;
                                    return sb;
                                } catch (Throwable th3) {
                                    BufferedReader bufferedReader3 = bufferedReader;
                                    if (bufferedReader3 != null) {
                                        try {
                                            bufferedReader3.close();
                                        } catch (Exception e) {
                                            C12296x.m30575a(e);
                                        }
                                    }
                                    throw th3;
                                }
                            }
                        }
                        String sb3 = sb.toString();
                        bufferedReader2.close();
                        sb = sb3;
                    } catch (Throwable th4) {
                        th = th4;
                    }
                    return sb;
                } catch (Exception e2) {
                    C12296x.m30575a(e2);
                    return sb;
                }
            }
        }
        return null;
    }
}
