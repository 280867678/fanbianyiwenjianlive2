package com.google.android.exoplayer2.video;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.support.annotation.AbstractC0209ag;
import android.util.Log;
import android.view.Surface;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.EGLSurfaceTexture;
import org.checkerframework.checker.nullness.qual.MonotonicNonNull;

@TargetApi(17)
/* loaded from: classes4.dex */
public final class DummySurface extends Surface {

    /* renamed from: b */
    private static final String f22676b = "DummySurface";

    /* renamed from: c */
    private static final String f22677c = "EGL_EXT_protected_content";

    /* renamed from: d */
    private static final String f22678d = "EGL_KHR_surfaceless_context";

    /* renamed from: e */
    private static int f22679e;

    /* renamed from: f */
    private static boolean f22680f;

    /* renamed from: a */
    public final boolean f22681a;

    /* renamed from: g */
    private final HandlerThreadC6852a f22682g;

    /* renamed from: h */
    private boolean f22683h;

    /* renamed from: a */
    public static synchronized boolean m47522a(Context context) {
        boolean z;
        synchronized (DummySurface.class) {
            z = true;
            if (!f22680f) {
                f22679e = C6812ad.f22479a < 24 ? 0 : m47520b(context);
                f22680f = true;
            }
            if (f22679e == 0) {
                z = false;
            }
        }
        return z;
    }

    /* renamed from: a */
    public static DummySurface m47521a(Context context, boolean z) {
        m47523a();
        int i = 0;
        C6808a.m47822b(!z || m47522a(context));
        HandlerThreadC6852a aVar = new HandlerThreadC6852a();
        if (z) {
            i = f22679e;
        }
        return aVar.m47518a(i);
    }

    private DummySurface(HandlerThreadC6852a aVar, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.f22682g = aVar;
        this.f22681a = z;
    }

    @Override // android.view.Surface
    public void release() {
        super.release();
        synchronized (this.f22682g) {
            if (!this.f22683h) {
                this.f22682g.m47519a();
                this.f22683h = true;
            }
        }
    }

    /* renamed from: a */
    private static void m47523a() {
        if (C6812ad.f22479a < 17) {
            throw new UnsupportedOperationException("Unsupported prior to API level 17");
        }
    }

    @TargetApi(24)
    /* renamed from: b */
    private static int m47520b(Context context) {
        String eglQueryString;
        if (C6812ad.f22479a < 26 && ("samsung".equals(C6812ad.f22481c) || "XT1650".equals(C6812ad.f22482d))) {
            return 0;
        }
        if ((C6812ad.f22479a >= 26 || context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")) && (eglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && eglQueryString.contains(f22677c)) {
            return eglQueryString.contains(f22678d) ? 1 : 2;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.video.DummySurface$a */
    /* loaded from: classes3.dex */
    public static class HandlerThreadC6852a extends HandlerThread implements Handler.Callback {

        /* renamed from: a */
        private static final int f22684a = 1;

        /* renamed from: b */
        private static final int f22685b = 2;
        @MonotonicNonNull

        /* renamed from: c */
        private EGLSurfaceTexture f22686c;
        @MonotonicNonNull

        /* renamed from: d */
        private Handler f22687d;
        @AbstractC0209ag

        /* renamed from: e */
        private Error f22688e;
        @AbstractC0209ag

        /* renamed from: f */
        private RuntimeException f22689f;
        @AbstractC0209ag

        /* renamed from: g */
        private DummySurface f22690g;

        public HandlerThreadC6852a() {
            super("dummySurface");
        }

        /* renamed from: a */
        public DummySurface m47518a(int i) {
            boolean z;
            start();
            this.f22687d = new Handler(getLooper(), this);
            this.f22686c = new EGLSurfaceTexture(this.f22687d);
            synchronized (this) {
                z = false;
                this.f22687d.obtainMessage(1, i, 0).sendToTarget();
                while (this.f22690g == null && this.f22689f == null && this.f22688e == null) {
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
            RuntimeException runtimeException = this.f22689f;
            if (runtimeException == null) {
                Error error = this.f22688e;
                if (error == null) {
                    return (DummySurface) C6808a.m47828a(this.f22690g);
                }
                throw error;
            }
            throw runtimeException;
        }

        /* renamed from: a */
        public void m47519a() {
            C6808a.m47828a(this.f22687d);
            this.f22687d.sendEmptyMessage(2);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            try {
                if (i == 1) {
                    try {
                        m47516b(message.arg1);
                        synchronized (this) {
                            notify();
                        }
                    } catch (Error e) {
                        Log.e(DummySurface.f22676b, "Failed to initialize dummy surface", e);
                        this.f22688e = e;
                        synchronized (this) {
                            notify();
                        }
                    } catch (RuntimeException e2) {
                        Log.e(DummySurface.f22676b, "Failed to initialize dummy surface", e2);
                        this.f22689f = e2;
                        synchronized (this) {
                            notify();
                        }
                    }
                    return true;
                } else if (i != 2) {
                    return true;
                } else {
                    try {
                        m47517b();
                    } catch (Throwable th) {
                        try {
                            Log.e(DummySurface.f22676b, "Failed to release dummy surface", th);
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
        private void m47516b(int i) {
            C6808a.m47828a(this.f22686c);
            this.f22686c.m47842a(i);
            this.f22690g = new DummySurface(this, this.f22686c.m47837b(), i != 0);
        }

        /* renamed from: b */
        private void m47517b() {
            C6808a.m47828a(this.f22686c);
            this.f22686c.m47843a();
        }
    }
}
