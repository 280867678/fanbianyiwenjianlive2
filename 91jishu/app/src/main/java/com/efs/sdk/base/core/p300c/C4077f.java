package com.efs.sdk.base.core.p300c;

import android.content.Context;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.util.C4118a;
import com.efs.sdk.base.core.util.C4133d;
import com.efs.sdk.base.core.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.channels.FileLock;

/* renamed from: com.efs.sdk.base.core.c.f */
/* loaded from: classes.dex */
public final class C4077f {

    /* renamed from: b */
    static FileLock f15194b;

    /* renamed from: a */
    volatile int f15195a;

    /* renamed from: com.efs.sdk.base.core.c.f$a */
    /* loaded from: classes.dex */
    public static class C4079a {

        /* renamed from: a */
        private static final C4077f f15198a = new C4077f((byte) 0);

        /* renamed from: a */
        public static /* synthetic */ C4077f m12645a() {
            return f15198a;
        }
    }

    private C4077f() {
        this.f15195a = 0;
        m12646a(ControllerCenter.getGlobalEnvStruct().mAppContext);
    }

    /* synthetic */ C4077f(byte b) {
        this();
    }

    /* renamed from: a */
    private synchronized void m12646a(final Context context) {
        Log.m12563w("efs.send_log", "tryFileLock start! ");
        this.f15195a = 1;
        new Thread(new Runnable() { // from class: com.efs.sdk.base.core.c.f.1
            {
                C4077f.this = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                FileLock lock;
                try {
                    File m12560a = C4118a.m12560a(context);
                    if (!m12560a.exists()) {
                        m12560a.mkdirs();
                    }
                    File file = new File(m12560a.getPath() + File.separator + "sendlock");
                    if (!file.exists()) {
                        file.createNewFile();
                    }
                    do {
                        lock = new FileOutputStream(file).getChannel().lock();
                        C4077f.f15194b = lock;
                    } while (!lock.isValid());
                    Log.m12563w("efs.send_log", "tryFileLock sendlock sucess! processname: " + C4133d.m12511b());
                    C4077f.this.f15195a = 2;
                } catch (Exception e) {
                    Log.m12563w("efs.send_log", "tryFileLock fail! " + e.getMessage());
                    C4077f.this.f15195a = 0;
                }
            }
        }).start();
    }

    /* renamed from: a */
    public final boolean m12647a() {
        if (this.f15195a == 2) {
            return true;
        }
        if (this.f15195a != 0) {
            return false;
        }
        m12646a(ControllerCenter.getGlobalEnvStruct().mAppContext);
        return false;
    }
}
