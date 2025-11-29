package com.xiaomi.push.service;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C17083jk;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;

/* renamed from: com.xiaomi.push.service.b */
/* loaded from: classes5.dex */
public class C17156b {

    /* renamed from: j */
    private static volatile C17156b f54654j;

    /* renamed from: a */
    private final Object f54655a = new Object();

    /* renamed from: b */
    private final Object f54656b = new Object();

    /* renamed from: c */
    private final String f54657c = "mipush_region";

    /* renamed from: d */
    private final String f54658d = "mipush_country_code";

    /* renamed from: e */
    private final String f54659e = "mipush_region.lock";

    /* renamed from: f */
    private final String f54660f = "mipush_country_code.lock";

    /* renamed from: g */
    private volatile String f54661g;

    /* renamed from: h */
    private volatile String f54662h;

    /* renamed from: i */
    private Context f54663i;

    public C17156b(Context context) {
        this.f54663i = context;
    }

    /* renamed from: a */
    public static C17156b m19375a(Context context) {
        if (f54654j == null) {
            synchronized (C17156b.class) {
                if (f54654j == null) {
                    f54654j = new C17156b(context);
                }
            }
        }
        return f54654j;
    }

    /* renamed from: a */
    private String m19374a(Context context, String str, String str2, Object obj) {
        Throwable th;
        RandomAccessFile randomAccessFile;
        Exception e;
        FileLock fileLock;
        File file = new File(context.getFilesDir(), str);
        FileLock fileLock2 = null;
        if (!file.exists()) {
            AbstractC16662c.m22023a("No ready file to get data from " + str);
            return null;
        }
        synchronized (obj) {
            try {
                File file2 = new File(context.getFilesDir(), str2);
                C17083jk.m19618c(file2);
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
                        String b = C17083jk.m19620b(file);
                        if (fileLock != null && fileLock.isValid()) {
                            try {
                                fileLock.release();
                            } catch (IOException e3) {
                                AbstractC16662c.m22020a(e3);
                            }
                        }
                        C17083jk.m19626a(randomAccessFile);
                        return b;
                    } catch (Exception e4) {
                        e = e4;
                        AbstractC16662c.m22020a(e);
                        if (fileLock != null && fileLock.isValid()) {
                            try {
                                fileLock.release();
                            } catch (IOException e5) {
                                AbstractC16662c.m22020a(e5);
                            }
                        }
                        C17083jk.m19626a(randomAccessFile);
                        return null;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    fileLock2 = fileLock;
                    if (fileLock2 != null && fileLock2.isValid()) {
                        try {
                            fileLock2.release();
                        } catch (IOException e6) {
                            AbstractC16662c.m22020a(e6);
                        }
                    }
                    C17083jk.m19626a(randomAccessFile);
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
                C17083jk.m19626a(randomAccessFile);
                throw th;
            }
        }
    }

    /* renamed from: a */
    private void m19373a(Context context, String str, String str2, String str3, Object obj) {
        RandomAccessFile randomAccessFile;
        Throwable th;
        Exception e;
        synchronized (obj) {
            FileLock fileLock = null;
            try {
                File file = new File(context.getFilesDir(), str3);
                C17083jk.m19618c(file);
                randomAccessFile = new RandomAccessFile(file, "rw");
                try {
                    try {
                        fileLock = randomAccessFile.getChannel().lock();
                        C17083jk.m19623a(new File(context.getFilesDir(), str2), str);
                        if (fileLock != null && fileLock.isValid()) {
                            try {
                                fileLock.release();
                            } catch (IOException e2) {
                                AbstractC16662c.m22020a(e2);
                            }
                        }
                    } catch (Exception e3) {
                        e = e3;
                        AbstractC16662c.m22020a(e);
                        if (fileLock != null && fileLock.isValid()) {
                            try {
                                fileLock.release();
                            } catch (IOException e4) {
                                AbstractC16662c.m22020a(e4);
                            }
                        }
                        C17083jk.m19626a(randomAccessFile);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (fileLock != null && fileLock.isValid()) {
                        try {
                            fileLock.release();
                        } catch (IOException e5) {
                            AbstractC16662c.m22020a(e5);
                        }
                    }
                    C17083jk.m19626a(randomAccessFile);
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
                C17083jk.m19626a(randomAccessFile);
                throw th;
            }
            C17083jk.m19626a(randomAccessFile);
        }
    }

    /* renamed from: a */
    public String m19376a() {
        if (TextUtils.isEmpty(this.f54661g)) {
            this.f54661g = m19374a(this.f54663i, "mipush_region", "mipush_region.lock", this.f54655a);
        }
        return this.f54661g;
    }

    /* renamed from: a */
    public void m19372a(String str) {
        if (!TextUtils.equals(str, this.f54661g)) {
            this.f54661g = str;
            m19373a(this.f54663i, this.f54661g, "mipush_region", "mipush_region.lock", this.f54655a);
        }
    }

    /* renamed from: b */
    public String m19371b() {
        if (TextUtils.isEmpty(this.f54662h)) {
            this.f54662h = m19374a(this.f54663i, "mipush_country_code", "mipush_country_code.lock", this.f54656b);
        }
        return this.f54662h;
    }

    /* renamed from: b */
    public void m19370b(String str) {
        if (!TextUtils.equals(str, this.f54662h)) {
            this.f54662h = str;
            m19373a(this.f54663i, this.f54662h, "mipush_country_code", "mipush_country_code.lock", this.f54656b);
        }
    }
}
