package com.google.android.exoplayer2.video;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.EGLSurfaceTexture;
import com.google.android.exoplayer2.util.GlUtil;
import com.google.android.exoplayer2.util.Log;

/* loaded from: classes.dex */
public final class DummySurface extends Surface {

    /* renamed from: a */
    public static int f19641a;

    /* renamed from: b */
    public static boolean f19642b;

    /* renamed from: c */
    public final boolean f19643c;

    /* renamed from: d */
    public final DummySurfaceThread f19644d;

    /* renamed from: e */
    public boolean f19645e;

    /* renamed from: a */
    public static DummySurface m25212a(Context context, boolean z) {
        int i = 0;
        Assertions.m25710b(!z || m25210d(context));
        DummySurfaceThread dummySurfaceThread = new DummySurfaceThread();
        if (z) {
            i = f19641a;
        }
        return dummySurfaceThread.m25208a(i);
    }

    /* renamed from: c */
    public static int m25211c(Context context) {
        if (GlUtil.m25627a(context)) {
            return GlUtil.m25621c() ? 1 : 2;
        }
        return 0;
    }

    /* renamed from: d */
    public static synchronized boolean m25210d(Context context) {
        boolean z;
        synchronized (DummySurface.class) {
            z = true;
            if (!f19642b) {
                f19641a = m25211c(context);
                f19642b = true;
            }
            if (f19641a == 0) {
                z = false;
            }
        }
        return z;
    }

    @Override // android.view.Surface
    public void release() {
        super.release();
        synchronized (this.f19644d) {
            if (!this.f19645e) {
                this.f19644d.m25209a();
                this.f19645e = true;
            }
        }
    }

    public DummySurface(DummySurfaceThread dummySurfaceThread, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.f19644d = dummySurfaceThread;
        this.f19643c = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class DummySurfaceThread extends HandlerThread implements Handler.Callback {

        /* renamed from: a */
        public EGLSurfaceTexture f19646a;

        /* renamed from: b */
        public Handler f19647b;
        @Nullable

        /* renamed from: c */
        public Error f19648c;
        @Nullable

        /* renamed from: d */
        public RuntimeException f19649d;
        @Nullable

        /* renamed from: e */
        public DummySurface f19650e;

        public DummySurfaceThread() {
            super("ExoPlayer:DummySurface");
        }

        /* renamed from: a */
        public DummySurface m25208a(int i) {
            boolean z;
            start();
            this.f19647b = new Handler(getLooper(), this);
            this.f19646a = new EGLSurfaceTexture(this.f19647b);
            synchronized (this) {
                z = false;
                this.f19647b.obtainMessage(1, i, 0).sendToTarget();
                while (this.f19650e == null && this.f19649d == null && this.f19648c == null) {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
            RuntimeException runtimeException = this.f19649d;
            if (runtimeException == null) {
                Error error = this.f19648c;
                if (error == null) {
                    DummySurface dummySurface = this.f19650e;
                    Assertions.m25717a(dummySurface);
                    return dummySurface;
                }
                throw error;
            }
            throw runtimeException;
        }

        /* renamed from: b */
        public final void m25206b(int i) {
            Assertions.m25717a(this.f19646a);
            this.f19646a.m25673a(i);
            this.f19650e = new DummySurface(this, this.f19646a.m25667c(), i != 0);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            try {
                if (i == 1) {
                    try {
                        m25206b(message.arg1);
                        synchronized (this) {
                            notify();
                        }
                    } catch (Error e) {
                        Log.m25599a("DummySurface", "Failed to initialize dummy surface", e);
                        this.f19648c = e;
                        synchronized (this) {
                            notify();
                        }
                    } catch (RuntimeException e2) {
                        Log.m25599a("DummySurface", "Failed to initialize dummy surface", e2);
                        this.f19649d = e2;
                        synchronized (this) {
                            notify();
                        }
                    }
                    return true;
                } else if (i != 2) {
                    return true;
                } else {
                    try {
                        m25207b();
                    } catch (Throwable th) {
                        try {
                            Log.m25599a("DummySurface", "Failed to release dummy surface", th);
                        } finally {
                            quit();
                        }
                    }
                    return true;
                }
            } catch (Throwable th2) {
                synchronized (this) {
                    notify();
                    throw th2;
                }
            }
        }

        /* renamed from: b */
        public final void m25207b() {
            Assertions.m25717a(this.f19646a);
            this.f19646a.m25666d();
        }

        /* renamed from: a */
        public void m25209a() {
            Assertions.m25717a(this.f19647b);
            this.f19647b.sendEmptyMessage(2);
        }
    }
}
