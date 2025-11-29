package com.efs.sdk.base.core.c;

import android.content.Context;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.ProcessUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.channels.FileLock;

/* loaded from: classes7.dex */
public final class f {

    /* renamed from: b */
    static FileLock f1183b;

    /* renamed from: a */
    volatile int f1184a;

    /* synthetic */ f(byte b2) {
        this();
    }

    /* loaded from: classes7.dex */
    public static class a {

        /* renamed from: a */
        private static final f f1187a = new f((byte) 0);

        public static /* synthetic */ f a() {
            return f1187a;
        }
    }

    private f() {
        this.f1184a = 0;
        a(ControllerCenter.getGlobalEnvStruct().mAppContext);
    }

    public final boolean a() {
        if (this.f1184a == 2) {
            return true;
        }
        if (this.f1184a != 0) {
            return false;
        }
        a(ControllerCenter.getGlobalEnvStruct().mAppContext);
        return false;
    }

    private synchronized void a(final Context context) {
        Log.w("efs.send_log", "tryFileLock start! ");
        this.f1184a = 1;
        new Thread(new Runnable() { // from class: com.efs.sdk.base.core.c.f.1
            {
                f.this = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                FileLock lock;
                try {
                    File a2 = com.efs.sdk.base.core.util.a.a(context);
                    if (!a2.exists()) {
                        a2.mkdirs();
                    }
                    File file = new File(a2.getPath() + File.separator + "sendlock");
                    if (!file.exists()) {
                        file.createNewFile();
                    }
                    do {
                        lock = new FileOutputStream(file).getChannel().lock();
                        f.f1183b = lock;
                    } while (!lock.isValid());
                    Log.w("efs.send_log", "tryFileLock sendlock sucess! processname: " + ProcessUtil.getCurrentProcessName());
                    f.this.f1184a = 2;
                } catch (Exception e) {
                    Log.w("efs.send_log", "tryFileLock fail! " + e.getMessage());
                    f.this.f1184a = 0;
                }
            }
        }).start();
    }
}
