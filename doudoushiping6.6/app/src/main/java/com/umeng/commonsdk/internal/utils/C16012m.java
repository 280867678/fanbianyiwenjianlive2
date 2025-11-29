package com.umeng.commonsdk.internal.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Environment;
import android.text.TextUtils;
import com.umeng.commonsdk.framework.C15972c;
import com.umeng.commonsdk.proguard.C16041ao;
import com.umeng.commonsdk.statistics.p407a.C16113b;
import com.umeng.commonsdk.statistics.p407a.C16138j;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;

/* renamed from: com.umeng.commonsdk.internal.utils.m */
/* loaded from: classes3.dex */
public class C16012m {

    /* renamed from: a */
    private static final String f49706a = "/.um/.umm.dat";

    /* renamed from: b */
    private static final String f49707b = "/.uxx/.cca.dat";

    /* renamed from: c */
    private static final String f49708c = "/.cc/.adfwe.dat";

    /* renamed from: d */
    private static final String f49709d = "/.a.dat";

    /* renamed from: e */
    private static final String f49710e = "umdat";

    /* renamed from: a */
    public static void m24503a(Context context, String str) {
        if (!TextUtils.isEmpty(str)) {
            String g = m24493g(context);
            if (TextUtils.isEmpty(g) || !str.equals(g)) {
                m24500b(context, str);
            }
        }
    }

    /* renamed from: a */
    public static String m24504a(Context context) {
        String b = m24501b(context);
        if (b == null || b.equals("")) {
            b = m24493g(context);
        }
        if (b == null || b.equals("")) {
            b = m24499c(context);
        }
        if (b == null || b.equals("")) {
            b = m24497d(context);
        }
        if (b == null || b.equals("")) {
            b = m24495e(context);
        }
        return (b == null || b.equals("")) ? m24494f(context) : b;
    }

    /* renamed from: b */
    public static String m24501b(Context context) {
        return m24492h(context);
    }

    /* renamed from: c */
    public static String m24499c(Context context) {
        return m24498c(context, f49706a);
    }

    /* renamed from: d */
    public static String m24497d(Context context) {
        return m24498c(context, f49707b);
    }

    /* renamed from: e */
    public static String m24495e(Context context) {
        return m24498c(context, f49708c);
    }

    /* renamed from: f */
    public static String m24494f(Context context) {
        return m24498c(context, f49709d);
    }

    /* renamed from: g */
    public static String m24493g(Context context) {
        return m24491i(context);
    }

    /* renamed from: h */
    private static String m24492h(Context context) {
        return C15972c.m24678a(context, C16041ao.f49877e, (String) null);
    }

    /* renamed from: b */
    public static void m24500b(Context context, String str) {
        m24502a(context, str, f49706a);
        m24502a(context, str, f49707b);
        m24502a(context, str, f49708c);
        m24502a(context, str, f49709d);
        m24496d(context, str);
    }

    /* renamed from: a */
    private static void m24502a(Context context, String str, String str2) {
        if (C16113b.m24025a(context, "android.permission.WRITE_EXTERNAL_STORAGE")) {
            try {
                String externalStorageState = Environment.getExternalStorageState();
                if (externalStorageState != null && externalStorageState.equalsIgnoreCase("mounted")) {
                    String c = m24498c(context, str2);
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
                C16138j.m23879e("saveFileUmtt:" + e.getMessage());
            }
        }
    }

    /* renamed from: c */
    private static String m24498c(Context context, String str) {
        String externalStorageState;
        try {
            if (!C16113b.m24025a(context, "android.permission.READ_EXTERNAL_STORAGE") || (externalStorageState = Environment.getExternalStorageState()) == null || !externalStorageState.equalsIgnoreCase("mounted")) {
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
            if (channel != null) {
                tryLock.release();
            }
            channel.close();
            return sb.toString();
        } catch (Exception e) {
            C16138j.m23879e("getFileUmtt:" + e.getMessage());
            return null;
        }
    }

    /* renamed from: d */
    private static void m24496d(Context context, String str) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f49710e, 0);
        if (sharedPreferences != null) {
            String string = sharedPreferences.getString("u", null);
            if (string == null || !string.equals(str)) {
                sharedPreferences.edit().putString("u", str).commit();
            }
        }
    }

    /* renamed from: i */
    private static String m24491i(Context context) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f49710e, 0);
        if (sharedPreferences != null) {
            return sharedPreferences.getString("u", null);
        }
        return null;
    }
}
