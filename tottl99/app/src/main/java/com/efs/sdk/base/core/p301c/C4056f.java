package com.efs.sdk.base.core.p301c;

import android.content.Context;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.util.C4097a;
import com.efs.sdk.base.core.util.C4112d;
import com.efs.sdk.base.core.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.channels.FileLock;

/* renamed from: com.efs.sdk.base.core.c.f */
/* loaded from: classes.dex */
public final class C4056f {

    /* renamed from: b */
    static FileLock f15183b;

    /* renamed from: a */
    volatile int f15184a;

    /* renamed from: com.efs.sdk.base.core.c.f$a */
    /* loaded from: classes.dex */
    public static class C4058a {

        /* renamed from: a */
        private static final C4056f f15187a = new C4056f((byte) 0);

        /* renamed from: a */
        public static /* synthetic */ C4056f m17782a() {
            return f15187a;
        }
    }

    private C4056f() {
        this.f15184a = 0;
        m17780a(ControllerCenter.getGlobalEnvStruct().mAppContext);
    }

    /* synthetic */ C4056f(byte b) {
        this();
    }

    /* renamed from: a */
    private synchronized void m17780a(final Context context) {
        Log.m17872w("efs.send_log", "tryFileLock start! ");
        this.f15184a = 1;
        new Thread(new Runnable() { // from class: com.efs.sdk.base.core.c.f.1
            {
                C4056f.this = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                FileLock lock;
                try {
                    File m17875a = C4097a.m17875a(context);
                    if (!m17875a.exists()) {
                        m17875a.mkdirs();
                    }
                    File file = new File(m17875a.getPath() + File.separator + "sendlock");
                    if (!file.exists()) {
                        file.createNewFile();
                    }
                    do {
                        lock = new FileOutputStream(file).getChannel().lock();
                        C4056f.f15183b = lock;
                    } while (!lock.isValid());
                    Log.m17872w("efs.send_log", "tryFileLock sendlock sucess! processname: " + C4112d.m17925b());
                    C4056f.this.f15184a = 2;
                } catch (Exception e) {
                    Log.m17872w("efs.send_log", "tryFileLock fail! " + e.getMessage());
                    C4056f.this.f15184a = 0;
                }
            }
        }).start();
    }

    /* renamed from: a */
    public final boolean mo14432a() {
        if (this.f15184a == 2) {
            return true;
        }
        if (this.f15184a != 0) {
            return false;
        }
        m17780a(ControllerCenter.getGlobalEnvStruct().mAppContext);
        return false;
    }
}
