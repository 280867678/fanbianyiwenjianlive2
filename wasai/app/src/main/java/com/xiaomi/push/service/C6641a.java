package com.xiaomi.push.service;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6754y;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;

/* renamed from: com.xiaomi.push.service.a */
/* loaded from: classes2.dex */
public class C6641a {

    /* renamed from: a */
    private static volatile C6641a f25818a;

    /* renamed from: a */
    private Context f25819a;

    /* renamed from: e */
    private volatile String f25826e;

    /* renamed from: f */
    private volatile String f25827f;

    /* renamed from: a */
    private final Object f25820a = new Object();

    /* renamed from: b */
    private final Object f25822b = new Object();

    /* renamed from: a */
    private final String f25821a = "mipush_region";

    /* renamed from: b */
    private final String f25823b = "mipush_country_code";

    /* renamed from: c */
    private final String f25824c = "mipush_region.lock";

    /* renamed from: d */
    private final String f25825d = "mipush_country_code.lock";

    public C6641a(Context context) {
        this.f25819a = context;
    }

    /* renamed from: a */
    public static C6641a m823a(Context context) {
        if (f25818a == null) {
            synchronized (C6641a.class) {
                if (f25818a == null) {
                    f25818a = new C6641a(context);
                }
            }
        }
        return f25818a;
    }

    /* renamed from: a */
    private String m822a(Context context, String str, String str2, Object obj) {
        Throwable th;
        RandomAccessFile randomAccessFile;
        Exception e;
        FileLock fileLock;
        File file = new File(context.getFilesDir(), str);
        FileLock fileLock2 = null;
        if (!file.exists()) {
            AbstractC6188c.m3173a("No ready file to get data from " + str);
            return null;
        }
        synchronized (obj) {
            try {
                File file2 = new File(context.getFilesDir(), str2);
                C6754y.m404a(file2);
                randomAccessFile = new RandomAccessFile(file2, "rw");
            } catch (Exception e2) {
                e = e2;
                randomAccessFile = null;
                fileLock = null;
            } catch (Throwable th2) {
                th = th2;
                randomAccessFile = null;
            }
            try {
                fileLock = randomAccessFile.getChannel().lock();
                try {
                    try {
                        String a = C6754y.m406a(file);
                        if (fileLock != null && fileLock.isValid()) {
                            try {
                                fileLock.release();
                            } catch (IOException e3) {
                                AbstractC6188c.m3170a(e3);
                            }
                        }
                        C6754y.m407a(randomAccessFile);
                        return a;
                    } catch (Exception e4) {
                        e = e4;
                        AbstractC6188c.m3170a(e);
                        if (fileLock != null && fileLock.isValid()) {
                            try {
                                fileLock.release();
                            } catch (IOException e5) {
                                AbstractC6188c.m3170a(e5);
                            }
                        }
                        C6754y.m407a(randomAccessFile);
                        return null;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    fileLock2 = fileLock;
                    if (fileLock2 != null && fileLock2.isValid()) {
                        try {
                            fileLock2.release();
                        } catch (IOException e6) {
                            AbstractC6188c.m3170a(e6);
                        }
                    }
                    C6754y.m407a(randomAccessFile);
                    throw th;
                }
            } catch (Exception e7) {
                e = e7;
                fileLock = null;
            } catch (Throwable th4) {
                th = th4;
                if (fileLock2 != null) {
                    fileLock2.release();
                }
                C6754y.m407a(randomAccessFile);
                throw th;
            }
        }
    }

    /* renamed from: a */
    private void m821a(Context context, String str, String str2, String str3, Object obj) {
        RandomAccessFile randomAccessFile;
        Throwable th;
        Exception e;
        synchronized (obj) {
            FileLock fileLock = null;
            try {
                File file = new File(context.getFilesDir(), str3);
                C6754y.m404a(file);
                randomAccessFile = new RandomAccessFile(file, "rw");
                try {
                    try {
                        fileLock = randomAccessFile.getChannel().lock();
                        C6754y.m402a(new File(context.getFilesDir(), str2), str);
                        if (fileLock != null && fileLock.isValid()) {
                            try {
                                fileLock.release();
                            } catch (IOException e2) {
                                AbstractC6188c.m3170a(e2);
                            }
                        }
                    } catch (Exception e3) {
                        e = e3;
                        AbstractC6188c.m3170a(e);
                        if (fileLock != null && fileLock.isValid()) {
                            try {
                                fileLock.release();
                            } catch (IOException e4) {
                                AbstractC6188c.m3170a(e4);
                            }
                        }
                        C6754y.m407a(randomAccessFile);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (fileLock != null && fileLock.isValid()) {
                        try {
                            fileLock.release();
                        } catch (IOException e5) {
                            AbstractC6188c.m3170a(e5);
                        }
                    }
                    C6754y.m407a(randomAccessFile);
                    throw th;
                }
            } catch (Exception e6) {
                e = e6;
                randomAccessFile = null;
            } catch (Throwable th3) {
                th = th3;
                randomAccessFile = null;
                if (fileLock != null) {
                    fileLock.release();
                }
                C6754y.m407a(randomAccessFile);
                throw th;
            }
            C6754y.m407a(randomAccessFile);
        }
    }

    /* renamed from: a */
    public String m824a() {
        if (TextUtils.isEmpty(this.f25826e)) {
            this.f25826e = m822a(this.f25819a, "mipush_region", "mipush_region.lock", this.f25820a);
        }
        return this.f25826e;
    }

    /* renamed from: a */
    public void m820a(String str) {
        if (!TextUtils.equals(str, this.f25826e)) {
            this.f25826e = str;
            m821a(this.f25819a, this.f25826e, "mipush_region", "mipush_region.lock", this.f25820a);
        }
    }

    /* renamed from: b */
    public String m819b() {
        if (TextUtils.isEmpty(this.f25827f)) {
            this.f25827f = m822a(this.f25819a, "mipush_country_code", "mipush_country_code.lock", this.f25822b);
        }
        return this.f25827f;
    }

    /* renamed from: b */
    public void m818b(String str) {
        if (!TextUtils.equals(str, this.f25827f)) {
            this.f25827f = str;
            m821a(this.f25819a, this.f25827f, "mipush_country_code", "mipush_country_code.lock", this.f25822b);
        }
    }
}
