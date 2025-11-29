package com.liulishuo.filedownloader;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.RemoteException;
import com.liulishuo.filedownloader.k0.b;
import com.liulishuo.filedownloader.n0.d;
import com.liulishuo.filedownloader.n0.e;
import java.io.File;
import java.io.IOException;

/* compiled from: PauseAllMarker.java */
/* loaded from: classes2.dex */
public class f0 implements Handler.Callback {
    private static final String r0 = ".filedownloader_pause_all_marker.b";
    private static File s0;
    private static final Long t0 = 1000L;
    private static final int u0 = 0;
    private HandlerThread o0;
    private Handler p0;
    private final b q0;

    public f0(b bVar) {
        this.q0 = bVar;
    }

    public static void c() {
        File f = f();
        if (f.exists()) {
            e.a(f0.class, "delete marker file " + f.delete(), new Object[0]);
        }
    }

    public static void d() {
        File f = f();
        if (!f.getParentFile().exists()) {
            f.getParentFile().mkdirs();
        }
        if (f.exists()) {
            e.e(f0.class, "marker file " + f.getAbsolutePath() + " exists", new Object[0]);
            return;
        }
        try {
            boolean createNewFile = f.createNewFile();
            e.a(f0.class, "create marker file" + f.getAbsolutePath() + " " + createNewFile, new Object[0]);
        } catch (IOException e) {
            e.b(f0.class, "create marker file failed", e);
        }
    }

    private static boolean e() {
        return f().exists();
    }

    private static File f() {
        if (s0 == null) {
            Context a2 = d.a();
            s0 = new File(a2.getCacheDir() + File.separator + r0);
        }
        return s0;
    }

    public void a() {
        this.o0 = new HandlerThread("PauseAllChecker");
        this.o0.start();
        this.p0 = new Handler(this.o0.getLooper(), this);
        this.p0.sendEmptyMessageDelayed(0, t0.longValue());
    }

    public void b() {
        this.p0.removeMessages(0);
        this.o0.quit();
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        try {
            if (e()) {
                try {
                    this.q0.e();
                } catch (RemoteException e) {
                    e.a(this, e, "pause all failed", new Object[0]);
                }
            }
            this.p0.sendEmptyMessageDelayed(0, t0.longValue());
            return true;
        } finally {
            c();
        }
    }
}
