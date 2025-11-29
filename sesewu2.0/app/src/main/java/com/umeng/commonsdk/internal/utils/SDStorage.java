package com.umeng.commonsdk.internal.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Environment;
import android.text.TextUtils;
import com.umeng.commonsdk.framework.UMEnvelopeBuildImpl;
import com.umeng.commonsdk.proguard.UMCommonContent;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.ULog;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import tencent.p583s1.outline;

/* renamed from: com.umeng.commonsdk.internal.utils.i */
/* loaded from: classes.dex */
public class SDStorage {

    /* renamed from: a */
    private static final String f4156a = "/.um/.umm.dat";

    /* renamed from: b */
    private static final String f4157b = "/.uxx/.cca.dat";

    /* renamed from: c */
    private static final String f4158c = "/.cc/.adfwe.dat";

    /* renamed from: d */
    private static final String f4159d = "/.a.dat";

    /* renamed from: e */
    private static final String f4160e = "umdat";

    /* renamed from: a */
    public static void m10830a(Context context, String str) {
        if (!TextUtils.isEmpty(str)) {
            String g = m10820g(context);
            if (TextUtils.isEmpty(g) || !str.equals(g)) {
                m10827b(context, str);
            }
        }
    }

    /* renamed from: b */
    public static String m10828b(Context context) {
        return m10819h(context);
    }

    /* renamed from: c */
    public static String m10826c(Context context) {
        return m10825c(context, f4156a);
    }

    /* renamed from: d */
    public static String m10824d(Context context) {
        return m10825c(context, f4157b);
    }

    /* renamed from: e */
    public static String m10822e(Context context) {
        return m10825c(context, f4158c);
    }

    /* renamed from: f */
    public static String m10821f(Context context) {
        return m10825c(context, f4159d);
    }

    /* renamed from: g */
    public static String m10820g(Context context) {
        return m10818i(context);
    }

    /* renamed from: h */
    private static String m10819h(Context context) {
        return UMEnvelopeBuildImpl.m10975a(context, UMCommonContent.f4367e, (String) null);
    }

    /* renamed from: i */
    private static String m10818i(Context context) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f4160e, 0);
        if (sharedPreferences != null) {
            return sharedPreferences.getString("u", null);
        }
        return null;
    }

    /* renamed from: b */
    public static void m10827b(Context context, String str) {
        m10829a(context, str, f4156a);
        m10829a(context, str, f4157b);
        m10829a(context, str, f4158c);
        m10829a(context, str, f4159d);
        m10823d(context, str);
    }

    /* renamed from: c */
    private static String m10825c(Context context, String str) {
        String externalStorageState;
        try {
            if (!DeviceConfig.checkPermission(context, "android.permission.READ_EXTERNAL_STORAGE") || (externalStorageState = Environment.getExternalStorageState()) == null || !externalStorageState.equalsIgnoreCase("mounted")) {
                return null;
            }
            if (!new File(Environment.getExternalStorageDirectory() + str).exists()) {
                return null;
            }
            FileChannel channel = new RandomAccessFile(Environment.getExternalStorageDirectory() + str, "rw").getChannel();
            FileLock tryLock = channel.tryLock();
            StringBuilder sb = new StringBuilder();
            ByteBuffer allocate = ByteBuffer.allocate(1024);
            allocate.clear();
            while (channel.read(allocate) != -1) {
                byte[] bArr = new byte[allocate.position()];
                for (int i = 0; i < allocate.position(); i++) {
                    bArr[i] = allocate.get(i);
                }
                sb.append(new String(bArr));
                allocate.clear();
            }
            tryLock.release();
            channel.close();
            return sb.toString();
        } catch (Exception e) {
            StringBuilder T = outline.m3646T("getFileUmtt:");
            T.append(e.getMessage());
            ULog.m10334e(T.toString());
            return null;
        }
    }

    /* renamed from: d */
    private static void m10823d(Context context, String str) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f4160e, 0);
        if (sharedPreferences != null) {
            String string = sharedPreferences.getString("u", null);
            if (string == null || !string.equals(str)) {
                sharedPreferences.edit().putString("u", str).commit();
            }
        }
    }

    /* renamed from: a */
    public static String m10831a(Context context) {
        String b = m10828b(context);
        if (b == null || b.equals("")) {
            b = m10820g(context);
        }
        if (b == null || b.equals("")) {
            b = m10826c(context);
        }
        if (b == null || b.equals("")) {
            b = m10824d(context);
        }
        if (b == null || b.equals("")) {
            b = m10822e(context);
        }
        return (b == null || b.equals("")) ? m10821f(context) : b;
    }

    /* renamed from: a */
    private static void m10829a(Context context, String str, String str2) {
        if (DeviceConfig.checkPermission(context, "android.permission.WRITE_EXTERNAL_STORAGE")) {
            try {
                String externalStorageState = Environment.getExternalStorageState();
                if (externalStorageState != null && externalStorageState.equalsIgnoreCase("mounted")) {
                    String c = m10825c(context, str2);
                    if (c == null || !c.equals(str)) {
                        File file = new File(Environment.getExternalStorageDirectory() + str2);
                        if (file.getParentFile() != null && !file.getParentFile().exists()) {
                            file.getParentFile().mkdir();
                        }
                        RandomAccessFile randomAccessFile = new RandomAccessFile(Environment.getExternalStorageDirectory() + str2, "rw");
                        randomAccessFile.setLength((long) str.getBytes().length);
                        FileChannel channel = randomAccessFile.getChannel();
                        FileLock tryLock = channel.tryLock();
                        ByteBuffer allocate = ByteBuffer.allocate(1024);
                        allocate.clear();
                        allocate.put(str.getBytes());
                        allocate.flip();
                        while (allocate.hasRemaining()) {
                            channel.write(allocate);
                        }
                        channel.force(true);
                        if (tryLock != null) {
                            tryLock.release();
                        }
                        channel.close();
                    }
                }
            } catch (Exception e) {
                StringBuilder T = outline.m3646T("saveFileUmtt:");
                T.append(e.getMessage());
                ULog.m10334e(T.toString());
            }
        }
    }
}
