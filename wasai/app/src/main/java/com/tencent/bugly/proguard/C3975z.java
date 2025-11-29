package com.tencent.bugly.proguard;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import cn.jiguang.internal.JConstants;
import com.tencent.bugly.crashreport.common.info.AppInfo;
import com.tencent.bugly.crashreport.common.info.C3888a;
import com.tencent.bugly.crashreport.common.info.PlugInBean;
import com.tencent.qcloud.core.util.IOUtils;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;

/* compiled from: BUGLY */
/* renamed from: com.tencent.bugly.proguard.z */
/* loaded from: classes.dex */
public class C3975z {

    /* renamed from: a */
    private static Map<String, String> f18636a;

    /* renamed from: a */
    public static String m5824a(Throwable th) {
        if (th == null) {
            return "";
        }
        try {
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            return stringWriter.getBuffer().toString();
        } catch (Throwable th2) {
            if (C3971x.m5870a(th2)) {
                return "fail";
            }
            th2.printStackTrace();
            return "fail";
        }
    }

    /* renamed from: a */
    public static String m5846a() {
        return m5844a(System.currentTimeMillis());
    }

    /* renamed from: a */
    public static String m5844a(long j) {
        try {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).format(new Date(j));
        } catch (Exception unused) {
            return new Date().toString();
        }
    }

    /* renamed from: a */
    public static String m5823a(Date date) {
        if (date == null) {
            return null;
        }
        try {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).format(date);
        } catch (Exception unused) {
            return new Date().toString();
        }
    }

    /* renamed from: a */
    public static byte[] m5832a(File file, String str, String str2) {
        Throwable th;
        ZipOutputStream zipOutputStream;
        byte[] bArr = null;
        if (str == null || str.length() == 0) {
            return null;
        }
        C3971x.m5866c("rqdp{  ZF start}", new Object[0]);
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(str.getBytes("UTF-8"));
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            zipOutputStream = new ZipOutputStream(byteArrayOutputStream);
            try {
                zipOutputStream.setMethod(8);
                zipOutputStream.putNextEntry(new ZipEntry(str2));
                byte[] bArr2 = new byte[1024];
                while (true) {
                    int read = byteArrayInputStream.read(bArr2);
                    if (read <= 0) {
                        break;
                    }
                    zipOutputStream.write(bArr2, 0, read);
                }
                zipOutputStream.closeEntry();
                zipOutputStream.flush();
                zipOutputStream.finish();
                bArr = byteArrayOutputStream.toByteArray();
                try {
                    zipOutputStream.close();
                } catch (IOException e) {
                    e = e;
                    e.printStackTrace();
                    C3971x.m5866c("rqdp{  ZF end}", new Object[0]);
                    return bArr;
                }
            } catch (Throwable th2) {
                th = th2;
                try {
                    if (!C3971x.m5870a(th)) {
                        th.printStackTrace();
                    }
                    if (zipOutputStream != null) {
                        try {
                            zipOutputStream.close();
                        } catch (IOException e2) {
                            e = e2;
                            e.printStackTrace();
                            C3971x.m5866c("rqdp{  ZF end}", new Object[0]);
                            return bArr;
                        }
                    }
                    C3971x.m5866c("rqdp{  ZF end}", new Object[0]);
                    return bArr;
                } catch (Throwable th3) {
                    if (zipOutputStream != null) {
                        try {
                            zipOutputStream.close();
                        } catch (IOException e3) {
                            e3.printStackTrace();
                        }
                    }
                    C3971x.m5866c("rqdp{  ZF end}", new Object[0]);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            th = th4;
            zipOutputStream = null;
        }
        C3971x.m5866c("rqdp{  ZF end}", new Object[0]);
        return bArr;
    }

    /* renamed from: a */
    public static byte[] m5821a(byte[] bArr, int i) {
        if (bArr == null) {
            return bArr;
        }
        C3971x.m5866c("[Util] Zip %d bytes data with type %s", Integer.valueOf(bArr.length), "Gzip");
        try {
            AbstractC3927ae a = C3926ad.m6029a(2);
            if (a == null) {
                return null;
            }
            return a.mo6028a(bArr);
        } catch (Throwable th) {
            if (!C3971x.m5870a(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    /* renamed from: b */
    public static byte[] m5810b(byte[] bArr, int i) {
        if (bArr == null) {
            return bArr;
        }
        C3971x.m5866c("[Util] Unzip %d bytes data with type %s", Integer.valueOf(bArr.length), "Gzip");
        try {
            AbstractC3927ae a = C3926ad.m6029a(2);
            if (a == null) {
                return null;
            }
            return a.mo6027b(bArr);
        } catch (Throwable th) {
            if (th.getMessage() != null && th.getMessage().contains("Not in GZIP format")) {
                C3971x.m5865d(th.getMessage(), new Object[0]);
            } else if (!C3971x.m5870a(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    /* renamed from: b */
    public static long m5819b() {
        try {
            return (((System.currentTimeMillis() + TimeZone.getDefault().getRawOffset()) / JConstants.DAY) * JConstants.DAY) - TimeZone.getDefault().getRawOffset();
        } catch (Throwable th) {
            if (C3971x.m5870a(th)) {
                return -1L;
            }
            th.printStackTrace();
            return -1L;
        }
    }

    /* renamed from: a */
    public static String m5822a(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return "NULL";
        }
        try {
            MessageDigest instance = MessageDigest.getInstance("SHA-1");
            instance.update(bArr);
            byte[] digest = instance.digest();
            if (digest == null) {
                return "";
            }
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b : digest) {
                String hexString = Integer.toHexString(b & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD);
                if (hexString.length() == 1) {
                    stringBuffer.append("0");
                }
                stringBuffer.append(hexString);
            }
            return stringBuffer.toString().toUpperCase();
        } catch (Throwable th) {
            if (C3971x.m5870a(th)) {
                return null;
            }
            th.printStackTrace();
            return null;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:44:0x00ae
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: a */
    public static boolean m5833a(java.io.File r5, java.io.File r6, int r7) {
        /*
            Method dump skipped, instructions count: 275
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.proguard.C3975z.m5833a(java.io.File, java.io.File, int):boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find immediate dominator for block B:23:0x0067 in {1, 5, 10, 14, 15, 17, 20, 21, 22, 25, 27, 30, 32, 34, 36, 38, 39, 43, 45, 47, 49, 50} preds:[]
        	at jadx.core.dex.visitors.blocks.BlockProcessor.calcImmediateDominators(BlockProcessor.java:279)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:231)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:50)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: a */
    private static java.util.ArrayList<java.lang.String> m5839a(android.content.Context r4, java.lang.String[] r5) {
        /*
            boolean r4 = com.tencent.bugly.crashreport.common.info.AppInfo.m6271e(r4)
            if (r4 == 0) goto L_0x0016
            java.util.ArrayList r4 = new java.util.ArrayList
            java.lang.String r5 = "unknown(low memory)"
            java.lang.String[] r5 = new java.lang.String[]{r5}
            java.util.List r5 = java.util.Arrays.asList(r5)
            r4.<init>(r5)
            return r4
        L_0x0016:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r0 = 0
            java.lang.Runtime r1 = java.lang.Runtime.getRuntime()     // Catch: Throwable -> 0x006f
            java.lang.Process r5 = r1.exec(r5)     // Catch: Throwable -> 0x006f
            java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch: Throwable -> 0x006f
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch: Throwable -> 0x006f
            java.io.InputStream r3 = r5.getInputStream()     // Catch: Throwable -> 0x006f
            r2.<init>(r3)     // Catch: Throwable -> 0x006f
            r1.<init>(r2)     // Catch: Throwable -> 0x006f
        L_0x0032:
            java.lang.String r2 = r1.readLine()     // Catch: Throwable -> 0x0069
            if (r2 == 0) goto L_0x003c
            r4.add(r2)     // Catch: Throwable -> 0x0069
            goto L_0x0032
        L_0x003c:
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: Throwable -> 0x0069
            java.io.InputStreamReader r3 = new java.io.InputStreamReader     // Catch: Throwable -> 0x0069
            java.io.InputStream r5 = r5.getErrorStream()     // Catch: Throwable -> 0x0069
            r3.<init>(r5)     // Catch: Throwable -> 0x0069
            r2.<init>(r3)     // Catch: Throwable -> 0x0069
        L_0x004a:
            java.lang.String r5 = r2.readLine()     // Catch: Throwable -> 0x0065
            if (r5 == 0) goto L_0x0054
            r4.add(r5)     // Catch: Throwable -> 0x0065
            goto L_0x004a
        L_0x0054:
            r1.close()     // Catch: IOException -> 0x0058
            goto L_0x005c
        L_0x0058:
            r5 = move-exception
            r5.printStackTrace()
        L_0x005c:
            r2.close()     // Catch: IOException -> 0x0060
            goto L_0x0064
        L_0x0060:
            r5 = move-exception
            r5.printStackTrace()
        L_0x0064:
            return r4
        L_0x0065:
            r4 = move-exception
            goto L_0x0072
        L_0x0067:
            r4 = move-exception
            goto L_0x0092
        L_0x0069:
            r4 = move-exception
            r2 = r0
            goto L_0x0072
        L_0x006c:
            r4 = move-exception
            r1 = r0
            goto L_0x0092
        L_0x006f:
            r4 = move-exception
            r1 = r0
            r2 = r1
        L_0x0072:
            boolean r5 = com.tencent.bugly.proguard.C3971x.m5870a(r4)     // Catch: all -> 0x0090
            if (r5 != 0) goto L_0x007b
            r4.printStackTrace()     // Catch: all -> 0x0090
        L_0x007b:
            if (r1 == 0) goto L_0x0085
            r1.close()     // Catch: IOException -> 0x0081
            goto L_0x0085
        L_0x0081:
            r4 = move-exception
            r4.printStackTrace()
        L_0x0085:
            if (r2 == 0) goto L_0x008f
            r2.close()     // Catch: IOException -> 0x008b
            goto L_0x008f
        L_0x008b:
            r4 = move-exception
            r4.printStackTrace()
        L_0x008f:
            return r0
        L_0x0090:
            r4 = move-exception
            r0 = r2
        L_0x0092:
            if (r1 == 0) goto L_0x009c
            r1.close()     // Catch: IOException -> 0x0098
            goto L_0x009c
        L_0x0098:
            r5 = move-exception
            r5.printStackTrace()
        L_0x009c:
            if (r0 == 0) goto L_0x00a6
            r0.close()     // Catch: IOException -> 0x00a2
            goto L_0x00a6
        L_0x00a2:
            r5 = move-exception
            r5.printStackTrace()
        L_0x00a6:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.proguard.C3975z.m5839a(android.content.Context, java.lang.String[]):java.util.ArrayList");
    }

    /* renamed from: a */
    public static String m5841a(Context context, String str) {
        if (str == null || str.trim().equals("")) {
            return "";
        }
        if (f18636a == null) {
            f18636a = new HashMap();
            String str2 = "/system/bin/sh";
            if (!new File(str2).exists() || !new File(str2).canExecute()) {
                str2 = "sh";
            }
            ArrayList<String> a = m5839a(context, new String[]{str2, "-c", "getprop"});
            if (a != null && a.size() > 0) {
                C3971x.m5869b(C3975z.class, "Successfully get 'getprop' list.", new Object[0]);
                Pattern compile = Pattern.compile("\\[(.+)\\]: \\[(.*)\\]");
                for (String str3 : a) {
                    Matcher matcher = compile.matcher(str3);
                    if (matcher.find()) {
                        f18636a.put(matcher.group(1), matcher.group(2));
                    }
                }
                C3971x.m5869b(C3975z.class, "Systems properties number: %d.", Integer.valueOf(f18636a.size()));
            }
        }
        return f18636a.containsKey(str) ? f18636a.get(str) : "fail";
    }

    /* renamed from: b */
    public static void m5818b(long j) {
        try {
            Thread.sleep(j);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public static boolean m5828a(String str) {
        return str == null || str.trim().length() <= 0;
    }

    /* renamed from: b */
    public static void m5814b(String str) {
        if (str != null) {
            File file = new File(str);
            if (file.isFile() && file.exists() && file.canWrite()) {
                file.delete();
            }
        }
    }

    /* renamed from: c */
    public static byte[] m5809c(long j) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(j);
            return sb.toString().getBytes("utf-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    public static long m5811b(byte[] bArr) {
        if (bArr == null) {
            return -1L;
        }
        try {
            return Long.parseLong(new String(bArr, "utf-8"));
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return -1L;
        }
    }

    /* renamed from: a */
    public static Context m5843a(Context context) {
        Context applicationContext;
        return (context == null || (applicationContext = context.getApplicationContext()) == null) ? context : applicationContext;
    }

    /* renamed from: b */
    public static String m5812b(Throwable th) {
        if (th == null) {
            return "";
        }
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        printWriter.flush();
        return stringWriter.toString();
    }

    /* renamed from: a */
    public static void m5831a(Class<?> cls, String str, Object obj, Object obj2) {
        try {
            Field declaredField = cls.getDeclaredField(str);
            declaredField.setAccessible(true);
            declaredField.set(null, obj);
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public static Object m5825a(String str, String str2, Object obj, Class<?>[] clsArr, Object[] objArr) {
        try {
            Method declaredMethod = Class.forName(str).getDeclaredMethod(str2, clsArr);
            declaredMethod.setAccessible(true);
            return declaredMethod.invoke(null, objArr);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static void m5837a(Parcel parcel, Map<String, PlugInBean> map) {
        if (map == null || map.size() <= 0) {
            parcel.writeBundle(null);
            return;
        }
        int size = map.size();
        ArrayList arrayList = new ArrayList(size);
        ArrayList arrayList2 = new ArrayList(size);
        for (Map.Entry<String, PlugInBean> entry : map.entrySet()) {
            arrayList.add(entry.getKey());
            arrayList2.add(entry.getValue());
        }
        Bundle bundle = new Bundle();
        bundle.putInt("pluginNum", arrayList.size());
        for (int i = 0; i < arrayList.size(); i++) {
            bundle.putString("pluginKey" + i, (String) arrayList.get(i));
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            bundle.putString("pluginVal" + i2 + "plugInId", ((PlugInBean) arrayList2.get(i2)).f18055a);
            bundle.putString("pluginVal" + i2 + "plugInUUID", ((PlugInBean) arrayList2.get(i2)).f18057c);
            bundle.putString("pluginVal" + i2 + "plugInVersion", ((PlugInBean) arrayList2.get(i2)).f18056b);
        }
        parcel.writeBundle(bundle);
    }

    /* renamed from: a */
    public static Map<String, PlugInBean> m5838a(Parcel parcel) {
        Bundle readBundle = parcel.readBundle();
        HashMap hashMap = null;
        if (readBundle == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int intValue = ((Integer) readBundle.get("pluginNum")).intValue();
        for (int i = 0; i < intValue; i++) {
            arrayList.add(readBundle.getString("pluginKey" + i));
        }
        for (int i2 = 0; i2 < intValue; i2++) {
            String string = readBundle.getString("pluginVal" + i2 + "plugInId");
            String string2 = readBundle.getString("pluginVal" + i2 + "plugInUUID");
            arrayList2.add(new PlugInBean(string, readBundle.getString("pluginVal" + i2 + "plugInVersion"), string2));
        }
        if (arrayList.size() == arrayList2.size()) {
            hashMap = new HashMap(arrayList.size());
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                hashMap.put(arrayList.get(i3), PlugInBean.class.cast(arrayList2.get(i3)));
            }
        } else {
            C3971x.m5864e("map plugin parcel error!", new Object[0]);
        }
        return hashMap;
    }

    /* renamed from: b */
    public static void m5815b(Parcel parcel, Map<String, String> map) {
        if (map == null || map.size() <= 0) {
            parcel.writeBundle(null);
            return;
        }
        int size = map.size();
        ArrayList<String> arrayList = new ArrayList<>(size);
        ArrayList<String> arrayList2 = new ArrayList<>(size);
        for (Map.Entry<String, String> entry : map.entrySet()) {
            arrayList.add(entry.getKey());
            arrayList2.add(entry.getValue());
        }
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("keys", arrayList);
        bundle.putStringArrayList("values", arrayList2);
        parcel.writeBundle(bundle);
    }

    /* renamed from: b */
    public static Map<String, String> m5816b(Parcel parcel) {
        Bundle readBundle = parcel.readBundle();
        HashMap hashMap = null;
        if (readBundle == null) {
            return null;
        }
        ArrayList<String> stringArrayList = readBundle.getStringArrayList("keys");
        ArrayList<String> stringArrayList2 = readBundle.getStringArrayList("values");
        if (stringArrayList == null || stringArrayList2 == null || stringArrayList.size() != stringArrayList2.size()) {
            C3971x.m5864e("map parcel error!", new Object[0]);
        } else {
            hashMap = new HashMap(stringArrayList.size());
            for (int i = 0; i < stringArrayList.size(); i++) {
                hashMap.put(stringArrayList.get(i), stringArrayList2.get(i));
            }
        }
        return hashMap;
    }

    /* renamed from: a */
    public static byte[] m5836a(Parcelable parcelable) {
        Parcel obtain = Parcel.obtain();
        parcelable.writeToParcel(obtain, 0);
        byte[] marshall = obtain.marshall();
        obtain.recycle();
        return marshall;
    }

    /* renamed from: a */
    public static <T> T m5820a(byte[] bArr, Parcelable.Creator<T> creator) {
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        try {
            return creator.createFromParcel(obtain);
        } catch (Throwable th) {
            try {
                th.printStackTrace();
                if (obtain == null) {
                    return null;
                }
                obtain.recycle();
                return null;
            } finally {
                if (obtain != null) {
                    obtain.recycle();
                }
            }
        }
    }

    /* renamed from: a */
    public static String m5842a(Context context, int i, String str) {
        Process process = null;
        if (!AppInfo.m6276a(context, "android.permission.READ_LOGS")) {
            C3971x.m5865d("no read_log permission!", new Object[0]);
            return null;
        }
        String[] strArr = str == null ? new String[]{"logcat", "-d", "-v", "threadtime"} : new String[]{"logcat", "-d", "-v", "threadtime", "-s", str};
        StringBuilder sb = new StringBuilder();
        try {
            process = Runtime.getRuntime().exec(strArr);
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                sb.append(readLine);
                sb.append(IOUtils.LINE_SEPARATOR_UNIX);
                if (i > 0 && sb.length() > i) {
                    sb.delete(0, sb.length() - i);
                }
            }
            return sb.toString();
        } catch (Throwable th) {
            try {
                if (!C3971x.m5870a(th)) {
                    th.printStackTrace();
                }
                sb.append("\n[error:" + th.toString() + "]");
                String sb2 = sb.toString();
                if (process != null) {
                    try {
                        process.getOutputStream().close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    try {
                        process.getInputStream().close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                    try {
                        process.getErrorStream().close();
                    } catch (IOException e3) {
                        e3.printStackTrace();
                    }
                }
                return sb2;
            } finally {
                if (process != null) {
                    try {
                        process.getOutputStream().close();
                    } catch (IOException e4) {
                        e4.printStackTrace();
                    }
                    try {
                        process.getInputStream().close();
                    } catch (IOException e5) {
                        e5.printStackTrace();
                    }
                    try {
                        process.getErrorStream().close();
                    } catch (IOException e6) {
                        e6.printStackTrace();
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public static Map<String, String> m5845a(int i, boolean z) {
        HashMap hashMap = new HashMap(12);
        Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
        if (allStackTraces == null) {
            return null;
        }
        Thread thread = Looper.getMainLooper().getThread();
        if (!allStackTraces.containsKey(thread)) {
            allStackTraces.put(thread, thread.getStackTrace());
        }
        Thread.currentThread().getId();
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<Thread, StackTraceElement[]> entry : allStackTraces.entrySet()) {
            int i2 = 0;
            sb.setLength(0);
            if (!(entry.getValue() == null || entry.getValue().length == 0)) {
                StackTraceElement[] value = entry.getValue();
                int length = value.length;
                while (true) {
                    if (i2 >= length) {
                        break;
                    }
                    StackTraceElement stackTraceElement = value[i2];
                    if (i > 0 && sb.length() >= i) {
                        sb.append("\n[Stack over limit size :" + i + " , has been cut!]");
                        break;
                    }
                    sb.append(stackTraceElement.toString());
                    sb.append(IOUtils.LINE_SEPARATOR_UNIX);
                    i2++;
                }
                hashMap.put(entry.getKey().getName() + "(" + entry.getKey().getId() + ")", sb.toString());
            }
        }
        return hashMap;
    }

    /* renamed from: a */
    public static boolean m5840a(Context context, String str, long j) {
        C3971x.m5866c("[Util] Try to lock file:%s (pid=%d | tid=%d)", str, Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
        try {
            File file = new File(context.getFilesDir() + File.separator + str);
            if (file.exists()) {
                if (System.currentTimeMillis() - file.lastModified() < 10000) {
                    return false;
                }
                C3971x.m5866c("[Util] Lock file (%s) is expired, unlock it.", str);
                m5817b(context, str);
            }
            if (file.createNewFile()) {
                C3971x.m5866c("[Util] Successfully locked file: %s (pid=%d | tid=%d)", str, Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
                return true;
            }
            C3971x.m5866c("[Util] Failed to locked file: %s (pid=%d | tid=%d)", str, Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
            return false;
        } catch (Throwable th) {
            C3971x.m5870a(th);
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m5817b(Context context, String str) {
        C3971x.m5866c("[Util] Try to unlock file: %s (pid=%d | tid=%d)", str, Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
        try {
            File file = new File(context.getFilesDir() + File.separator + str);
            if (!file.exists()) {
                return true;
            }
            if (!file.delete()) {
                return false;
            }
            C3971x.m5866c("[Util] Successfully unlocked file: %s (pid=%d | tid=%d)", str, Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()));
            return true;
        } catch (Throwable th) {
            C3971x.m5870a(th);
            return false;
        }
    }

    /* renamed from: a */
    public static String m5834a(File file, int i, boolean z) {
        Throwable th;
        BufferedReader bufferedReader;
        if (file == null || !file.exists() || !file.canRead()) {
            return null;
        }
        try {
            StringBuilder sb = new StringBuilder();
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), "utf-8"));
            while (true) {
                try {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    }
                    sb.append(readLine);
                    sb.append(IOUtils.LINE_SEPARATOR_UNIX);
                    if (i > 0 && sb.length() > i) {
                        if (z) {
                            sb.delete(i, sb.length());
                            break;
                        }
                        sb.delete(0, sb.length() - i);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        C3971x.m5870a(th);
                        return null;
                    } finally {
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (Exception e) {
                                C3971x.m5870a(e);
                            }
                        }
                    }
                }
            }
            String sb2 = sb.toString();
            try {
                bufferedReader.close();
            } catch (Exception e2) {
                C3971x.m5870a(e2);
            }
            return sb2;
        } catch (Throwable th3) {
            th = th3;
            bufferedReader = null;
        }
    }

    /* renamed from: a */
    private static BufferedReader m5835a(File file) {
        if (file == null || !file.exists() || !file.canRead()) {
            return null;
        }
        try {
            return new BufferedReader(new InputStreamReader(new FileInputStream(file), "utf-8"));
        } catch (Throwable th) {
            C3971x.m5870a(th);
            return null;
        }
    }

    /* renamed from: a */
    public static BufferedReader m5826a(String str, String str2) {
        if (str == null) {
            return null;
        }
        try {
            File file = new File(str, str2);
            if (file.exists() && file.canRead()) {
                return m5835a(file);
            }
            return null;
        } catch (NullPointerException e) {
            C3971x.m5870a(e);
            return null;
        }
    }

    /* renamed from: a */
    public static Thread m5829a(Runnable runnable, String str) {
        try {
            Thread thread = new Thread(runnable);
            thread.setName(str);
            thread.start();
            return thread;
        } catch (Throwable th) {
            C3971x.m5864e("[Util] Failed to start a thread to execute task with message: %s", th.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    public static boolean m5830a(Runnable runnable) {
        if (runnable == null) {
            return false;
        }
        C3969w a = C3969w.m5879a();
        if (a != null) {
            return a.m5878a(runnable);
        }
        String[] split = runnable.getClass().getName().split("\\.");
        return m5829a(runnable, split[split.length - 1]) != null;
    }

    /* renamed from: c */
    public static boolean m5808c(String str) {
        if (str == null || str.trim().length() <= 0) {
            return false;
        }
        if (str.length() > 255) {
            C3971x.m5871a("URL(%s)'s length is larger than 255.", str);
            return false;
        } else if (str.toLowerCase().startsWith("http")) {
            return true;
        } else {
            C3971x.m5871a("URL(%s) is not start with \"http\".", str);
            return false;
        }
    }

    /* renamed from: a */
    public static SharedPreferences m5827a(String str, Context context) {
        if (context != null) {
            return context.getSharedPreferences(str, 0);
        }
        return null;
    }

    /* renamed from: b */
    public static void m5813b(String str, String str2) {
        if (C3888a.m6258b() != null && C3888a.m6258b().f18063E != null) {
            C3888a.m6258b().f18063E.edit().putString(str, str2).apply();
        }
    }

    /* renamed from: c */
    public static String m5807c(String str, String str2) {
        return (C3888a.m6258b() == null || C3888a.m6258b().f18063E == null) ? "" : C3888a.m6258b().f18063E.getString(str, str2);
    }
}
