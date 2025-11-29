package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6548hj;
import com.xiaomi.push.C6754y;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.service.bo */
/* loaded from: classes2.dex */
public final class RunnableC6701bo implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Context f26007a;

    /* renamed from: a */
    final /* synthetic */ C6548hj f26008a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC6701bo(Context context, C6548hj hjVar) {
        this.f26007a = context;
        this.f26008a = hjVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        RandomAccessFile randomAccessFile;
        Throwable th;
        Exception e;
        synchronized (C6700bn.f26006a) {
            FileLock fileLock = null;
            try {
                File file = new File(this.f26007a.getFilesDir(), "tiny_data.lock");
                C6754y.m404a(file);
                randomAccessFile = new RandomAccessFile(file, "rw");
                try {
                    try {
                        fileLock = randomAccessFile.getChannel().lock();
                        C6700bn.m559c(this.f26007a, this.f26008a);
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
}
