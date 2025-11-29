package com.tencent.bugly.crashreport.crash.jni;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.ContainerUtils;
import com.tencent.bugly.crashreport.common.info.C3888a;
import com.tencent.bugly.crashreport.crash.CrashDetailBean;
import com.tencent.bugly.proguard.C3971x;
import com.tencent.bugly.proguard.C3975z;
import com.tencent.qcloud.core.util.IOUtils;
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

/* compiled from: BUGLY */
/* renamed from: com.tencent.bugly.crashreport.crash.jni.b */
/* loaded from: classes.dex */
public final class C3921b {

    /* renamed from: a */
    private static List<File> f18362a = new ArrayList();

    /* renamed from: d */
    private static Map<String, Integer> m6058d(String str) {
        String[] split;
        if (str == null) {
            return null;
        }
        try {
            HashMap hashMap = new HashMap();
            for (String str2 : str.split(",")) {
                String[] split2 = str2.split(":");
                if (split2.length != 2) {
                    C3971x.m5864e("error format at %s", str2);
                    return null;
                }
                hashMap.put(split2[0], Integer.valueOf(Integer.parseInt(split2[1])));
            }
            return hashMap;
        } catch (Exception e) {
            C3971x.m5864e("error format intStateStr %s", str);
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static String m6066a(String str) {
        if (str == null) {
            return "";
        }
        String[] split = str.split(IOUtils.LINE_SEPARATOR_UNIX);
        if (split == null || split.length == 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        for (String str2 : split) {
            if (!str2.contains("java.lang.Thread.getStackTrace(")) {
                sb.append(str2);
                sb.append(IOUtils.LINE_SEPARATOR_UNIX);
            }
        }
        return sb.toString();
    }

    /* renamed from: a */
    private static CrashDetailBean m6068a(Context context, Map<String, String> map, NativeExceptionHandler nativeExceptionHandler) {
        String str;
        String str2;
        String str3;
        String str4;
        HashMap hashMap;
        Map<String, String> map2;
        if (map == null) {
            return null;
        }
        if (C3888a.m6262a(context) == null) {
            C3971x.m5864e("abnormal com info not created", new Object[0]);
            return null;
        }
        String str5 = map.get("intStateStr");
        if (str5 == null || str5.trim().length() <= 0) {
            C3971x.m5864e("no intStateStr", new Object[0]);
            return null;
        }
        Map<String, Integer> d = m6058d(str5);
        if (d == null) {
            C3971x.m5864e("parse intSateMap fail", Integer.valueOf(map.size()));
            return null;
        }
        try {
            d.get("sino").intValue();
            d.get("sud").intValue();
            String str6 = map.get("soVersion");
            if (TextUtils.isEmpty(str6)) {
                C3971x.m5864e("error format at version", new Object[0]);
                return null;
            }
            String str7 = map.get("errorAddr");
            if (str7 == null) {
                str7 = "unknown";
            }
            String str8 = map.get("codeMsg");
            if (str8 == null) {
                str8 = "unknown";
            }
            String str9 = map.get("tombPath");
            if (str9 == null) {
                str9 = "unknown";
            }
            String str10 = map.get("signalName");
            if (str10 == null) {
                str10 = "unknown";
            }
            map.get("errnoMsg");
            String str11 = map.get("stack");
            if (str11 == null) {
                str11 = "unknown";
            }
            String str12 = map.get("jstack");
            if (str12 != null) {
                str11 = str11 + "java:\n" + str12;
            }
            Integer num = d.get("sico");
            if (num == null || num.intValue() <= 0) {
                str = str8;
                str2 = str10;
            } else {
                str2 = str10 + "(" + str8 + ")";
                str = "KERNEL";
            }
            String str13 = map.get("nativeLog");
            byte[] a = (str13 == null || str13.isEmpty()) ? null : C3975z.m5832a((File) null, str13, "BuglyNativeLog.txt");
            String str14 = map.get("sendingProcess");
            if (str14 == null) {
                str14 = "unknown";
            }
            Integer num2 = d.get("spd");
            if (num2 != null) {
                str3 = str14 + "(" + num2 + ")";
            } else {
                str3 = str14;
            }
            String str15 = map.get("threadName");
            if (str15 == null) {
                str15 = "unknown";
            }
            Integer num3 = d.get("et");
            if (num3 != null) {
                str4 = str15 + "(" + num3 + ")";
            } else {
                str4 = str15;
            }
            String str16 = map.get("processName");
            if (str16 == null) {
                str16 = "unknown";
            }
            Integer num4 = d.get("ep");
            if (num4 != null) {
                str16 = str16 + "(" + num4 + ")";
            }
            String str17 = map.get("key-value");
            if (str17 != null) {
                HashMap hashMap2 = new HashMap();
                String[] split = str17.split(IOUtils.LINE_SEPARATOR_UNIX);
                int length = split.length;
                int i = 0;
                while (i < length) {
                    String[] split2 = split[i].split(ContainerUtils.KEY_VALUE_DELIMITER);
                    if (split2.length == 2) {
                        hashMap2.put(split2[0], split2[1]);
                    }
                    i++;
                    split = split;
                }
                hashMap = hashMap2;
            } else {
                hashMap = null;
            }
            CrashDetailBean packageCrashDatas = nativeExceptionHandler.packageCrashDatas(str16, str4, (d.get("ets").intValue() * 1000) + (d.get("etms").intValue() / 1000), str2, str7, m6066a(str11), str, str3, str9, map.get("sysLogPath"), map.get("jniLogPath"), str6, a, hashMap, false, false);
            if (packageCrashDatas != null) {
                String str18 = map.get("userId");
                if (str18 != null) {
                    C3971x.m5866c("[Native record info] userId: %s", str18);
                    packageCrashDatas.f18202m = str18;
                }
                String str19 = map.get("sysLog");
                if (str19 != null) {
                    packageCrashDatas.f18212w = str19;
                }
                String str20 = map.get("appVersion");
                if (str20 != null) {
                    C3971x.m5866c("[Native record info] appVersion: %s", str20);
                    packageCrashDatas.f18195f = str20;
                }
                String str21 = map.get("isAppForeground");
                if (str21 != null) {
                    C3971x.m5866c("[Native record info] isAppForeground: %s", str21);
                    packageCrashDatas.f18179N = str21.equalsIgnoreCase("true");
                }
                String str22 = map.get("launchTime");
                if (str22 != null) {
                    C3971x.m5866c("[Native record info] launchTime: %s", str22);
                    try {
                        packageCrashDatas.f18178M = Long.parseLong(str22);
                        map2 = null;
                    } catch (NumberFormatException e) {
                        if (!C3971x.m5870a(e)) {
                            e.printStackTrace();
                            map2 = null;
                        } else {
                            map2 = null;
                        }
                    }
                } else {
                    map2 = null;
                }
                packageCrashDatas.f18215z = map2;
                packageCrashDatas.f18200k = true;
            }
            return packageCrashDatas;
        } catch (Throwable th) {
            C3971x.m5864e("error format", new Object[0]);
            th.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    private static String m6067a(BufferedInputStream bufferedInputStream) throws IOException {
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
                        C3971x.m5870a(th);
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
    /* JADX WARN: Type inference failed for: r7v8 */
    /* renamed from: a */
    public static CrashDetailBean m6069a(Context context, String str, NativeExceptionHandler nativeExceptionHandler) {
        Throwable th;
        BufferedInputStream bufferedInputStream;
        IOException e;
        if (context == null || str == null || nativeExceptionHandler == null) {
            C3971x.m5864e("get eup record file args error", new Object[0]);
            return null;
        }
        File file = new File(str, "rqd_record.eup");
        if (file.exists()) {
            BufferedInputStream canRead = file.canRead();
            try {
                if (canRead != 0) {
                    try {
                        bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                        try {
                            String a = m6067a(bufferedInputStream);
                            if (a != null && a.equals("NATIVE_RQD_REPORT")) {
                                HashMap hashMap = new HashMap();
                                String str2 = null;
                                while (true) {
                                    String a2 = m6067a(bufferedInputStream);
                                    if (a2 == null) {
                                        break;
                                    } else if (str2 == null) {
                                        str2 = a2;
                                    } else {
                                        hashMap.put(str2, a2);
                                        str2 = null;
                                    }
                                }
                                if (str2 != null) {
                                    C3971x.m5864e("record not pair! drop! %s", str2);
                                    try {
                                        bufferedInputStream.close();
                                    } catch (IOException e2) {
                                        e2.printStackTrace();
                                    }
                                    return null;
                                }
                                CrashDetailBean a3 = m6068a(context, hashMap, nativeExceptionHandler);
                                try {
                                    bufferedInputStream.close();
                                } catch (IOException e3) {
                                    e3.printStackTrace();
                                }
                                return a3;
                            }
                            C3971x.m5864e("record read fail! %s", a);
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

    /* JADX WARN: Code restructure failed: missing block: B:30:0x006f, code lost:
        r9.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0073, code lost:
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0074, code lost:
        com.tencent.bugly.proguard.C3971x.m5870a(r9);
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String m6061b(java.lang.String r9, java.lang.String r10) {
        /*
            java.lang.String r0 = "reg_record.txt"
            java.io.BufferedReader r9 = com.tencent.bugly.proguard.C3975z.m5826a(r9, r0)
            r0 = 0
            if (r9 != 0) goto L_0x000a
            return r0
        L_0x000a:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: Throwable -> 0x007a
            r1.<init>()     // Catch: Throwable -> 0x007a
            java.lang.String r2 = r9.readLine()     // Catch: Throwable -> 0x007a
            if (r2 == 0) goto L_0x006d
            boolean r10 = r2.startsWith(r10)     // Catch: Throwable -> 0x007a
            if (r10 != 0) goto L_0x001c
            goto L_0x006d
        L_0x001c:
            java.lang.String r10 = "                "
            r2 = 18
            r3 = 0
            r2 = 0
            r4 = 18
            r5 = 0
        L_0x0025:
            java.lang.String r6 = r9.readLine()     // Catch: Throwable -> 0x007a
            if (r6 == 0) goto L_0x0059
            int r7 = r2 % 4
            if (r7 != 0) goto L_0x003c
            if (r2 <= 0) goto L_0x0036
            java.lang.String r5 = "\n"
            r1.append(r5)     // Catch: Throwable -> 0x007a
        L_0x0036:
            java.lang.String r5 = "  "
            r1.append(r5)     // Catch: Throwable -> 0x007a
            goto L_0x004f
        L_0x003c:
            int r7 = r6.length()     // Catch: Throwable -> 0x007a
            r8 = 16
            if (r7 <= r8) goto L_0x0046
            r4 = 28
        L_0x0046:
            int r5 = r4 - r5
            java.lang.String r5 = r10.substring(r3, r5)     // Catch: Throwable -> 0x007a
            r1.append(r5)     // Catch: Throwable -> 0x007a
        L_0x004f:
            int r5 = r6.length()     // Catch: Throwable -> 0x007a
            r1.append(r6)     // Catch: Throwable -> 0x007a
            int r2 = r2 + 1
            goto L_0x0025
        L_0x0059:
            java.lang.String r10 = "\n"
            r1.append(r10)     // Catch: Throwable -> 0x007a
            java.lang.String r10 = r1.toString()     // Catch: Throwable -> 0x007a
            if (r9 == 0) goto L_0x006c
            r9.close()     // Catch: Exception -> 0x0068
            goto L_0x006c
        L_0x0068:
            r9 = move-exception
            com.tencent.bugly.proguard.C3971x.m5870a(r9)
        L_0x006c:
            return r10
        L_0x006d:
            if (r9 == 0) goto L_0x0077
            r9.close()     // Catch: Exception -> 0x0073
            goto L_0x0077
        L_0x0073:
            r9 = move-exception
            com.tencent.bugly.proguard.C3971x.m5870a(r9)
        L_0x0077:
            return r0
        L_0x0078:
            r10 = move-exception
            goto L_0x0089
        L_0x007a:
            r10 = move-exception
            com.tencent.bugly.proguard.C3971x.m5870a(r10)     // Catch: all -> 0x0078
            if (r9 == 0) goto L_0x0088
            r9.close()     // Catch: Exception -> 0x0084
            goto L_0x0088
        L_0x0084:
            r9 = move-exception
            com.tencent.bugly.proguard.C3971x.m5870a(r9)
        L_0x0088:
            return r0
        L_0x0089:
            if (r9 == 0) goto L_0x0093
            r9.close()     // Catch: Exception -> 0x008f
            goto L_0x0093
        L_0x008f:
            r9 = move-exception
            com.tencent.bugly.proguard.C3971x.m5870a(r9)
        L_0x0093:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.crashreport.crash.jni.C3921b.m6061b(java.lang.String, java.lang.String):java.lang.String");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0041, code lost:
        r3.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0045, code lost:
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0046, code lost:
        com.tencent.bugly.proguard.C3971x.m5870a(r3);
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String m6059c(java.lang.String r3, java.lang.String r4) {
        /*
            java.lang.String r0 = "map_record.txt"
            java.io.BufferedReader r3 = com.tencent.bugly.proguard.C3975z.m5826a(r3, r0)
            r0 = 0
            if (r3 != 0) goto L_0x000a
            return r0
        L_0x000a:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: Throwable -> 0x004c
            r1.<init>()     // Catch: Throwable -> 0x004c
            java.lang.String r2 = r3.readLine()     // Catch: Throwable -> 0x004c
            if (r2 == 0) goto L_0x003f
            boolean r4 = r2.startsWith(r4)     // Catch: Throwable -> 0x004c
            if (r4 != 0) goto L_0x001c
            goto L_0x003f
        L_0x001c:
            java.lang.String r4 = r3.readLine()     // Catch: Throwable -> 0x004c
            if (r4 == 0) goto L_0x0030
            java.lang.String r2 = "  "
            r1.append(r2)     // Catch: Throwable -> 0x004c
            r1.append(r4)     // Catch: Throwable -> 0x004c
            java.lang.String r4 = "\n"
            r1.append(r4)     // Catch: Throwable -> 0x004c
            goto L_0x001c
        L_0x0030:
            java.lang.String r4 = r1.toString()     // Catch: Throwable -> 0x004c
            if (r3 == 0) goto L_0x003e
            r3.close()     // Catch: Exception -> 0x003a
            goto L_0x003e
        L_0x003a:
            r3 = move-exception
            com.tencent.bugly.proguard.C3971x.m5870a(r3)
        L_0x003e:
            return r4
        L_0x003f:
            if (r3 == 0) goto L_0x0049
            r3.close()     // Catch: Exception -> 0x0045
            goto L_0x0049
        L_0x0045:
            r3 = move-exception
            com.tencent.bugly.proguard.C3971x.m5870a(r3)
        L_0x0049:
            return r0
        L_0x004a:
            r4 = move-exception
            goto L_0x005b
        L_0x004c:
            r4 = move-exception
            com.tencent.bugly.proguard.C3971x.m5870a(r4)     // Catch: all -> 0x004a
            if (r3 == 0) goto L_0x005a
            r3.close()     // Catch: Exception -> 0x0056
            goto L_0x005a
        L_0x0056:
            r3 = move-exception
            com.tencent.bugly.proguard.C3971x.m5870a(r3)
        L_0x005a:
            return r0
        L_0x005b:
            if (r3 == 0) goto L_0x0065
            r3.close()     // Catch: Exception -> 0x0061
            goto L_0x0065
        L_0x0061:
            r3 = move-exception
            com.tencent.bugly.proguard.C3971x.m5870a(r3)
        L_0x0065:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.crashreport.crash.jni.C3921b.m6059c(java.lang.String, java.lang.String):java.lang.String");
    }

    /* renamed from: a */
    public static String m6064a(String str, String str2) {
        if (str == null || str2 == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        String b = m6061b(str, str2);
        if (b != null && !b.isEmpty()) {
            sb.append("Register infos:\n");
            sb.append(b);
        }
        String c = m6059c(str, str2);
        if (c != null && !c.isEmpty()) {
            if (sb.length() > 0) {
                sb.append(IOUtils.LINE_SEPARATOR_UNIX);
            }
            sb.append("System SO infos:\n");
            sb.append(c);
        }
        return sb.toString();
    }

    /* renamed from: b */
    public static String m6062b(String str) {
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
    public static void m6060c(String str) {
        File[] listFiles;
        if (str != null) {
            try {
                File file = new File(str);
                if (file.canRead() && file.isDirectory() && (listFiles = file.listFiles()) != null) {
                    for (File file2 : listFiles) {
                        if (file2.canRead() && file2.canWrite() && file2.length() == 0) {
                            file2.delete();
                            C3971x.m5866c("Delete empty record file %s", file2.getAbsoluteFile());
                        }
                    }
                }
            } catch (Throwable th) {
                C3971x.m5870a(th);
            }
        }
    }

    /* renamed from: a */
    public static void m6063a(boolean z, String str) {
        if (str != null) {
            f18362a.add(new File(str, "rqd_record.eup"));
            f18362a.add(new File(str, "reg_record.txt"));
            f18362a.add(new File(str, "map_record.txt"));
            f18362a.add(new File(str, "backup_record.txt"));
            if (z) {
                m6060c(str);
            }
        }
        List<File> list = f18362a;
        if (list != null && list.size() > 0) {
            for (File file : f18362a) {
                if (file.exists() && file.canWrite()) {
                    file.delete();
                    C3971x.m5866c("Delete record file %s", file.getAbsoluteFile());
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.String] */
    /* renamed from: a */
    public static String m6065a(String str, int i, String str2, boolean z) {
        Throwable th;
        BufferedReader bufferedReader = null;
        if (str == null || i <= 0) {
            return null;
        }
        File file = new File(str);
        if (!file.exists() || !file.canRead()) {
            return null;
        }
        C3971x.m5871a("Read system log from native record file(length: %s bytes): %s", Long.valueOf(file.length()), file.getAbsolutePath());
        f18362a.add(file);
        C3971x.m5866c("Add this record file to list for cleaning lastly.", new Object[0]);
        if (str2 == null) {
            return C3975z.m5834a(new File(str), i, z);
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
                            sb.append(IOUtils.LINE_SEPARATOR_UNIX);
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
                            C3971x.m5870a(th);
                            sb.append("\n[error:" + th.toString() + "]");
                            String sb2 = sb.toString();
                            if (bufferedReader == null) {
                                return sb2;
                            }
                            bufferedReader.close();
                            sb = sb2;
                            return sb;
                        } catch (Throwable th3) {
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (Exception e) {
                                    C3971x.m5870a(e);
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
            C3971x.m5870a(e2);
            return sb;
        }
    }
}
