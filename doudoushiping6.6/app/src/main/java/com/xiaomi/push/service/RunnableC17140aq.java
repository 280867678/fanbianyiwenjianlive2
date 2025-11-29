package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C17026hj;
import com.xiaomi.push.C17083jk;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.service.aq */
/* loaded from: classes3.dex */
public final class RunnableC17140aq implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Context f54606a;

    /* renamed from: b */
    final /* synthetic */ C17026hj f54607b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC17140aq(Context context, C17026hj hjVar) {
        this.f54606a = context;
        this.f54607b = hjVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        RandomAccessFile randomAccessFile;
        Throwable th;
        Exception e;
        synchronized (C17139ap.f54605a) {
            FileLock fileLock = null;
            try {
                File file = new File(this.f54606a.getFilesDir(), "tiny_data.lock");
                C17083jk.m19618c(file);
                randomAccessFile = new RandomAccessFile(file, "rw");
                try {
                    try {
                        fileLock = randomAccessFile.getChannel().lock();
                        C17139ap.m19414c(this.f54606a, this.f54607b);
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
}
