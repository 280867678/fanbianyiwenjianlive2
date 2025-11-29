package com.tencent.liteav.videoencoder;

import android.opengl.GLES20;
import android.os.Bundle;
import com.tencent.avroom.TXCAVRoomConstants;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.util.TXCTimeUtil;
import com.tencent.liteav.basic.util.c;
import com.tencent.liteav.beauty.b.p;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Timer;
import java.util.TimerTask;
import javax.microedition.khronos.egl.EGLContext;

/* compiled from: TXCVideoEncoder.java */
/* loaded from: classes3.dex */
public class b extends com.tencent.liteav.basic.module.a {
    private static Integer r = 1;
    private static final String u = b.class.getSimpleName();
    private static int v = 0;
    private int e;
    private TXSVideoEncoderParam j;
    private com.tencent.liteav.basic.e.b p;
    private c q;
    private boolean s;
    private p t;

    /* renamed from: a  reason: collision with root package name */
    private c f1545a = null;

    /* renamed from: b  reason: collision with root package name */
    private d f1546b = null;
    private WeakReference<com.tencent.liteav.basic.d.a> c = null;
    private int d = 0;
    private int f = 1;
    private Timer g = null;
    private TimerTask h = null;
    private LinkedList<Runnable> i = new LinkedList<>();
    private float k = 0.0f;
    private float l = 0.0f;
    private float m = 0.0f;
    private int n = 0;
    private int o = 0;

    static /* synthetic */ int k(b bVar) {
        int i = bVar.n + 1;
        bVar.n = i;
        return i;
    }

    public b(int i) {
        this.e = 2;
        this.e = i;
    }

    public int a(TXSVideoEncoderParam tXSVideoEncoderParam) {
        int i;
        this.j = tXSVideoEncoderParam;
        int c = tXSVideoEncoderParam.enableBlackList ? com.tencent.liteav.basic.f.b.a().c() : 2;
        if (this.e == 1 && c != 0) {
            this.f1545a = new com.tencent.liteav.videoencoder.a();
            this.f = 1;
            a(1008, "启动硬编", 1);
        } else if (this.e == 3 && tXSVideoEncoderParam.width == 720 && tXSVideoEncoderParam.height == 1280 && c != 0) {
            this.f1545a = new com.tencent.liteav.videoencoder.a();
            this.f = 1;
            a(1008, "启动硬编", 1);
        } else {
            this.f1545a = new TXCSWVideoEncoder();
            this.f = 2;
            a(1008, "启动软编", 2);
        }
        setStatusValue(4004, Long.valueOf(this.f));
        c cVar = this.f1545a;
        if (cVar != null) {
            d dVar = this.f1546b;
            if (dVar != null) {
                cVar.setListener(dVar);
            }
            int i2 = this.d;
            if (i2 != 0) {
                this.f1545a.setBitrate(i2);
            }
            this.f1545a.setID(getID());
            i = this.f1545a.start(tXSVideoEncoderParam);
            if (i != 0) {
                return i;
            }
        } else {
            i = 10000002;
        }
        if (this.e == 3) {
            this.k = 0.0f;
            this.l = 0.0f;
            this.m = 0.0f;
            this.n = 0;
            this.o = com.tencent.liteav.basic.f.b.a().f();
            d();
        }
        return i;
    }

    @Override // com.tencent.liteav.basic.module.a
    public void setID(String str) {
        super.setID(str);
        c cVar = this.f1545a;
        if (cVar != null) {
            cVar.setID(str);
        }
        setStatusValue(4004, Long.valueOf(this.f));
    }

    public EGLContext a(final int i, final int i2) {
        if (!this.s) {
            this.s = true;
            synchronized (r) {
                StringBuilder sb = new StringBuilder();
                sb.append("CVGLThread");
                Integer num = r;
                r = Integer.valueOf(r.intValue() + 1);
                sb.append(num);
                this.q = new c(sb.toString());
            }
            final boolean[] zArr = new boolean[1];
            this.q.a(new Runnable() { // from class: com.tencent.liteav.videoencoder.b.1
                @Override // java.lang.Runnable
                public void run() {
                    b.this.p = com.tencent.liteav.basic.e.b.a(null, null, null, i, i2);
                    zArr[0] = b.this.p != null;
                }
            });
            if (zArr[0]) {
                return this.p.c();
            }
            return null;
        }
        com.tencent.liteav.basic.e.b bVar = this.p;
        if (bVar != null) {
            return bVar.c();
        }
        return null;
    }

    protected void a(Runnable runnable) {
        synchronized (this.i) {
            this.i.add(runnable);
        }
    }

    private boolean a(Queue<Runnable> queue) {
        synchronized (queue) {
            if (queue.isEmpty()) {
                return false;
            }
            Runnable poll = queue.poll();
            if (poll == null) {
                return false;
            }
            poll.run();
            return true;
        }
    }

    public long a(final byte[] bArr, final int i, final int i2, final int i3, final long j) {
        if (this.p == null) {
            return -1L;
        }
        this.q.b(new Runnable() { // from class: com.tencent.liteav.videoencoder.b.2
            @Override // java.lang.Runnable
            public void run() {
                if (!(b.this.t != null && b.this.t.o() == i2 && b.this.t.p() == i3)) {
                    if (b.this.t != null) {
                        b.this.t.e();
                        b.this.t = null;
                    }
                    b.this.t = new p(i);
                    if (!b.this.t.c()) {
                        b.this.p.b();
                        b.this.p = null;
                        b.this.t = null;
                        return;
                    }
                    b.this.t.a(true);
                    b.this.t.a(i2, i3);
                }
                b.this.t.a(bArr);
                GLES20.glViewport(0, 0, i2, i3);
                int r2 = b.this.t.r();
                GLES20.glFlush();
                b bVar = b.this;
                bVar.a(r2, bVar.j.width, b.this.j.height, j);
            }
        });
        return 0L;
    }

    public void a() {
        c cVar = this.q;
        if (cVar != null) {
            final com.tencent.liteav.basic.e.b bVar = this.p;
            cVar.b(new Runnable() { // from class: com.tencent.liteav.videoencoder.b.3
                @Override // java.lang.Runnable
                public void run() {
                    b.this.i.clear();
                    if (b.this.f1545a != null) {
                        b.this.f1545a.stop();
                    }
                    if (b.this.t != null) {
                        b.this.t.e();
                        b.this.t = null;
                    }
                    com.tencent.liteav.basic.e.b bVar2 = bVar;
                    if (bVar2 != null) {
                        bVar2.b();
                    }
                }
            });
            this.q = null;
            this.p = null;
        } else {
            this.i.clear();
            c cVar2 = this.f1545a;
            if (cVar2 != null) {
                cVar2.stop();
            }
        }
        if (this.e == 3) {
            this.k = 0.0f;
            this.l = 0.0f;
            this.m = 0.0f;
            this.n = 0;
            e();
        }
        this.f1546b = null;
        this.d = 0;
    }

    public long a(int i, int i2, int i3, long j) {
        do {
        } while (a(this.i));
        c cVar = this.f1545a;
        if (cVar != null) {
            return cVar.pushVideoFrame(i, i2, i3, j);
        }
        return 10000002L;
    }

    public long b(int i, int i2, int i3, long j) {
        do {
        } while (a(this.i));
        c cVar = this.f1545a;
        if (cVar != null) {
            return cVar.pushVideoFrameSync(i, i2, i3, j);
        }
        return 10000002L;
    }

    public void b() {
        c cVar = this.f1545a;
        if (cVar != null) {
            cVar.signalEOSAndFlush();
        }
    }

    public void a(com.tencent.liteav.basic.d.a aVar) {
        this.c = new WeakReference<>(aVar);
    }

    public void a(d dVar) {
        this.f1546b = dVar;
        a(new Runnable() { // from class: com.tencent.liteav.videoencoder.b.4
            @Override // java.lang.Runnable
            public void run() {
                if (b.this.f1545a != null) {
                    b.this.f1545a.setListener(b.this.f1546b);
                }
            }
        });
    }

    public void a(int i) {
        this.d = i;
        a(new Runnable() { // from class: com.tencent.liteav.videoencoder.b.5
            @Override // java.lang.Runnable
            public void run() {
                if (b.this.f1545a != null) {
                    b.this.f1545a.setBitrate(b.this.d);
                }
            }
        });
    }

    public long c() {
        c cVar = this.f1545a;
        if (cVar != null) {
            return cVar.getRealFPS();
        }
        return 0L;
    }

    private void d() {
        if (this.h == null) {
            this.h = new a(this);
        }
        this.g = new Timer();
        this.g.schedule(this.h, 1000L, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        Timer timer = this.g;
        if (timer != null) {
            timer.cancel();
            this.g = null;
        }
        if (this.h != null) {
            this.h = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, String str) {
        com.tencent.liteav.basic.d.a aVar;
        WeakReference<com.tencent.liteav.basic.d.a> weakReference = this.c;
        if (weakReference != null && (aVar = weakReference.get()) != null) {
            Bundle bundle = new Bundle();
            bundle.putInt(TXCAVRoomConstants.EVT_ID, i);
            bundle.putLong("EVT_TIME", TXCTimeUtil.getTimeTick());
            bundle.putCharSequence("EVT_MSG", str);
            aVar.onNotifyEvent(i, bundle);
        }
    }

    private void a(int i, String str, int i2) {
        com.tencent.liteav.basic.d.a aVar;
        WeakReference<com.tencent.liteav.basic.d.a> weakReference = this.c;
        if (weakReference != null && (aVar = weakReference.get()) != null) {
            Bundle bundle = new Bundle();
            bundle.putInt(TXCAVRoomConstants.EVT_ID, i);
            bundle.putLong("EVT_TIME", TXCTimeUtil.getTimeTick());
            bundle.putCharSequence("EVT_MSG", str);
            bundle.putInt("EVT_PARAM1", i2);
            aVar.onNotifyEvent(i, bundle);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        a(new Runnable() { // from class: com.tencent.liteav.videoencoder.b.6
            @Override // java.lang.Runnable
            public void run() {
                b.this.a(1107, "软编切硬编");
                if (b.this.f1545a != null) {
                    b.this.f1545a.setListener(null);
                    b.this.f1545a.stop();
                }
                b.this.f1545a = new com.tencent.liteav.videoencoder.a();
                b.this.f = 1;
                b bVar = b.this;
                bVar.setStatusValue(4004, Long.valueOf(bVar.f));
                b.this.f1545a.start(b.this.j);
                if (b.this.f1546b != null) {
                    b.this.f1545a.setListener(b.this.f1546b);
                }
                if (b.this.d != 0) {
                    b.this.f1545a.setBitrate(b.this.d);
                }
                b.this.f1545a.setID(b.this.getID());
            }
        });
        TXCLog.w("TXCVideoEncoder", "switchSWToHW");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TXCVideoEncoder.java */
    /* loaded from: classes3.dex */
    public static class a extends TimerTask {

        /* renamed from: a  reason: collision with root package name */
        private WeakReference<b> f1556a;

        public a(b bVar) {
            this.f1556a = new WeakReference<>(bVar);
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            b bVar;
            WeakReference<b> weakReference = this.f1556a;
            if (weakReference != null && (bVar = weakReference.get()) != null) {
                if (bVar.n < bVar.o) {
                    int[] a2 = com.tencent.liteav.basic.util.b.a();
                    b.k(bVar);
                    bVar.k += a2[0] / 10;
                    bVar.l += a2[1] / 10;
                    bVar.m += (float) ((bVar.c() * 100) / bVar.j.fps);
                    return;
                }
                if (com.tencent.liteav.basic.f.b.a().a(bVar.k / bVar.o, bVar.l / bVar.o, bVar.m / bVar.o) && com.tencent.liteav.basic.f.b.a().c() != 0) {
                    bVar.f();
                }
                bVar.e();
            }
        }
    }
}
