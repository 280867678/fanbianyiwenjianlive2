package com.efs.sdk.base.core.p305c;

import android.content.Context;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.util.C4191a;
import com.efs.sdk.base.core.util.C4206d;
import com.efs.sdk.base.core.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.channels.FileLock;

/* renamed from: com.efs.sdk.base.core.c.f */
/* loaded from: classes.dex */
public final class C4150f {

    /* renamed from: b */
    static FileLock f15367b;

    /* renamed from: a */
    volatile int f15368a;

    /* renamed from: com.efs.sdk.base.core.c.f$a */
    /* loaded from: classes.dex */
    public static class C4152a {

        /* renamed from: a */
        private static final C4150f f15371a = new C4150f((byte) 0);

        /* renamed from: a */
        public static /* synthetic */ C4150f m13556a() {
            return f15371a;
        }
    }

    private C4150f() {
        this.f15368a = 0;
        m13557a(ControllerCenter.getGlobalEnvStruct().mAppContext);
    }

    /* synthetic */ C4150f(byte b) {
        this();
    }

    /* renamed from: a */
    private synchronized void m13557a(final Context context) {
        Log.m13474w("efs.send_log", "tryFileLock start! ");
        this.f15368a = 1;
        new Thread(new Runnable() { // from class: com.efs.sdk.base.core.c.f.1
            {
                C4150f.this = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                FileLock lock;
                try {
                    File m13471a = C4191a.m13471a(context);
                    if (!m13471a.exists()) {
                        m13471a.mkdirs();
                    }
                    File file = new File(m13471a.getPath() + File.separator + "sendlock");
                    if (!file.exists()) {
                        file.createNewFile();
                    }
                    do {
                        lock = new FileOutputStream(file).getChannel().lock();
                        C4150f.f15367b = lock;
                    } while (!lock.isValid());
                    Log.m13474w("efs.send_log", "tryFileLock sendlock sucess! processname: " + C4206d.m13422b());
                    C4150f.this.f15368a = 2;
                } catch (Exception e) {
                    Log.m13474w("efs.send_log", "tryFileLock fail! " + e.getMessage());
                    C4150f.this.f15368a = 0;
                }
            }
        }).start();
    }

    /* renamed from: a */
    public final boolean m13558a() {
        if (this.f15368a == 2) {
            return true;
        }
        if (this.f15368a != 0) {
            return false;
        }
        m13557a(ControllerCenter.getGlobalEnvStruct().mAppContext);
        return false;
    }
}
