package com.tencent.liteav.videoencoder;

import android.opengl.GLES20;
import android.os.Bundle;
import com.tencent.avroom.TXCAVRoomConstants;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.module.C12460a;
import com.tencent.liteav.basic.p362d.AbstractC12414a;
import com.tencent.liteav.basic.p363e.C12417b;
import com.tencent.liteav.basic.p364f.C12451b;
import com.tencent.liteav.basic.util.C12462b;
import com.tencent.liteav.basic.util.C12463c;
import com.tencent.liteav.basic.util.TXCTimeUtil;
import com.tencent.liteav.beauty.p369b.C12526p;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Timer;
import java.util.TimerTask;
import javax.microedition.khronos.egl.EGLContext;

/* renamed from: com.tencent.liteav.videoencoder.b */
/* loaded from: classes5.dex */
public class C13025b extends C12460a {

    /* renamed from: r */
    private static Integer f45594r = 1;

    /* renamed from: u */
    private static final String f45595u = C13025b.class.getSimpleName();

    /* renamed from: v */
    private static int f45596v = 0;

    /* renamed from: e */
    private int f45601e;

    /* renamed from: j */
    private TXSVideoEncoderParam f45606j;

    /* renamed from: p */
    private C12417b f45612p;

    /* renamed from: q */
    private C12463c f45613q;

    /* renamed from: s */
    private boolean f45614s;

    /* renamed from: t */
    private C12526p f45615t;

    /* renamed from: a */
    private C13033c f45597a = null;

    /* renamed from: b */
    private AbstractC13034d f45598b = null;

    /* renamed from: c */
    private WeakReference<AbstractC12414a> f45599c = null;

    /* renamed from: d */
    private int f45600d = 0;

    /* renamed from: f */
    private int f45602f = 1;

    /* renamed from: g */
    private Timer f45603g = null;

    /* renamed from: h */
    private TimerTask f45604h = null;

    /* renamed from: i */
    private LinkedList<Runnable> f45605i = new LinkedList<>();

    /* renamed from: k */
    private float f45607k = 0.0f;

    /* renamed from: l */
    private float f45608l = 0.0f;

    /* renamed from: m */
    private float f45609m = 0.0f;

    /* renamed from: n */
    private int f45610n = 0;

    /* renamed from: o */
    private int f45611o = 0;

    /* renamed from: k */
    static /* synthetic */ int m27400k(C13025b bVar) {
        int i = bVar.f45610n + 1;
        bVar.f45610n = i;
        return i;
    }

    public C13025b(int i) {
        this.f45601e = 2;
        this.f45601e = i;
    }

    /* renamed from: a */
    public int m27429a(TXSVideoEncoderParam tXSVideoEncoderParam) {
        int i;
        this.f45606j = tXSVideoEncoderParam;
        int c = tXSVideoEncoderParam.enableBlackList ? C12451b.m29990a().m29970c() : 2;
        if (this.f45601e == 1 && c != 0) {
            this.f45597a = new C13016a();
            this.f45602f = 1;
            m27431a(1008, "启动硬编", 1);
        } else if (this.f45601e == 3 && tXSVideoEncoderParam.width == 720 && tXSVideoEncoderParam.height == 1280 && c != 0) {
            this.f45597a = new C13016a();
            this.f45602f = 1;
            m27431a(1008, "启动硬编", 1);
        } else {
            this.f45597a = new TXCSWVideoEncoder();
            this.f45602f = 2;
            m27431a(1008, "启动软编", 2);
        }
        setStatusValue(4004, Long.valueOf(this.f45602f));
        C13033c cVar = this.f45597a;
        if (cVar != null) {
            AbstractC13034d dVar = this.f45598b;
            if (dVar != null) {
                cVar.setListener(dVar);
            }
            int i2 = this.f45600d;
            if (i2 != 0) {
                this.f45597a.setBitrate(i2);
            }
            this.f45597a.setID(getID());
            i = this.f45597a.start(tXSVideoEncoderParam);
            if (i != 0) {
                return i;
            }
        } else {
            i = 10000002;
        }
        if (this.f45601e == 3) {
            this.f45607k = 0.0f;
            this.f45608l = 0.0f;
            this.f45609m = 0.0f;
            this.f45610n = 0;
            this.f45611o = C12451b.m29990a().m29964f();
            m27410d();
        }
        return i;
    }

    @Override // com.tencent.liteav.basic.module.C12460a
    public void setID(String str) {
        super.setID(str);
        C13033c cVar = this.f45597a;
        if (cVar != null) {
            cVar.setID(str);
        }
        setStatusValue(4004, Long.valueOf(this.f45602f));
    }

    /* renamed from: a */
    public EGLContext m27434a(final int i, final int i2) {
        if (!this.f45614s) {
            this.f45614s = true;
            synchronized (f45594r) {
                StringBuilder sb = new StringBuilder();
                sb.append("CVGLThread");
                Integer num = f45594r;
                f45594r = Integer.valueOf(f45594r.intValue() + 1);
                sb.append(num);
                this.f45613q = new C12463c(sb.toString());
            }
            final boolean[] zArr = new boolean[1];
            this.f45613q.m29868a(new Runnable() { // from class: com.tencent.liteav.videoencoder.b.1
                @Override // java.lang.Runnable
                public void run() {
                    C13025b.this.f45612p = C12417b.m30084a(null, null, null, i, i2);
                    zArr[0] = C13025b.this.f45612p != null;
                }
            });
            if (zArr[0]) {
                return this.f45612p.m30082c();
            }
            return null;
        }
        C12417b bVar = this.f45612p;
        if (bVar != null) {
            return bVar.m30082c();
        }
        return null;
    }

    /* renamed from: a */
    protected void m27420a(Runnable runnable) {
        synchronized (this.f45605i) {
            this.f45605i.add(runnable);
        }
    }

    /* renamed from: a */
    private boolean m27419a(Queue<Runnable> queue) {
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

    /* renamed from: a */
    public long m27418a(final byte[] bArr, final int i, final int i2, final int i3, final long j) {
        if (this.f45612p == null) {
            return -1L;
        }
        this.f45613q.m29866b(new Runnable() { // from class: com.tencent.liteav.videoencoder.b.2
            @Override // java.lang.Runnable
            public void run() {
                if (!(C13025b.this.f45615t != null && C13025b.this.f45615t.m30015o() == i2 && C13025b.this.f45615t.m30014p() == i3)) {
                    if (C13025b.this.f45615t != null) {
                        C13025b.this.f45615t.mo28353e();
                        C13025b.this.f45615t = null;
                    }
                    C13025b.this.f45615t = new C12526p(i);
                    if (!C13025b.this.f45615t.mo29655c()) {
                        C13025b.this.f45612p.m30083b();
                        C13025b.this.f45612p = null;
                        C13025b.this.f45615t = null;
                        return;
                    }
                    C13025b.this.f45615t.mo28355a(true);
                    C13025b.this.f45615t.mo28335a(i2, i3);
                }
                C13025b.this.f45615t.m29674a(bArr);
                GLES20.glViewport(0, 0, i2, i3);
                int r = C13025b.this.f45615t.m29673r();
                GLES20.glFlush();
                C13025b bVar = C13025b.this;
                bVar.m27433a(r, bVar.f45606j.width, C13025b.this.f45606j.height, j);
            }
        });
        return 0L;
    }

    /* renamed from: a */
    public void m27436a() {
        C12463c cVar = this.f45613q;
        if (cVar != null) {
            final C12417b bVar = this.f45612p;
            cVar.m29866b(new Runnable() { // from class: com.tencent.liteav.videoencoder.b.3
                @Override // java.lang.Runnable
                public void run() {
                    C13025b.this.f45605i.clear();
                    if (C13025b.this.f45597a != null) {
                        C13025b.this.f45597a.stop();
                    }
                    if (C13025b.this.f45615t != null) {
                        C13025b.this.f45615t.mo28353e();
                        C13025b.this.f45615t = null;
                    }
                    C12417b bVar2 = bVar;
                    if (bVar2 != null) {
                        bVar2.m30083b();
                    }
                }
            });
            this.f45613q = null;
            this.f45612p = null;
        } else {
            this.f45605i.clear();
            C13033c cVar2 = this.f45597a;
            if (cVar2 != null) {
                cVar2.stop();
            }
        }
        if (this.f45601e == 3) {
            this.f45607k = 0.0f;
            this.f45608l = 0.0f;
            this.f45609m = 0.0f;
            this.f45610n = 0;
            m27408e();
        }
        this.f45598b = null;
        this.f45600d = 0;
    }

    /* renamed from: a */
    public long m27433a(int i, int i2, int i3, long j) {
        do {
        } while (m27419a(this.f45605i));
        C13033c cVar = this.f45597a;
        if (cVar != null) {
            return cVar.pushVideoFrame(i, i2, i3, j);
        }
        return 10000002L;
    }

    /* renamed from: b */
    public long m27416b(int i, int i2, int i3, long j) {
        do {
        } while (m27419a(this.f45605i));
        C13033c cVar = this.f45597a;
        if (cVar != null) {
            return cVar.pushVideoFrameSync(i, i2, i3, j);
        }
        return 10000002L;
    }

    /* renamed from: b */
    public void m27417b() {
        C13033c cVar = this.f45597a;
        if (cVar != null) {
            cVar.signalEOSAndFlush();
        }
    }

    /* renamed from: a */
    public void m27430a(AbstractC12414a aVar) {
        this.f45599c = new WeakReference<>(aVar);
    }

    /* renamed from: a */
    public void m27421a(AbstractC13034d dVar) {
        this.f45598b = dVar;
        m27420a(new Runnable() { // from class: com.tencent.liteav.videoencoder.b.4
            @Override // java.lang.Runnable
            public void run() {
                if (C13025b.this.f45597a != null) {
                    C13025b.this.f45597a.setListener(C13025b.this.f45598b);
                }
            }
        });
    }

    /* renamed from: a */
    public void m27435a(int i) {
        this.f45600d = i;
        m27420a(new Runnable() { // from class: com.tencent.liteav.videoencoder.b.5
            @Override // java.lang.Runnable
            public void run() {
                if (C13025b.this.f45597a != null) {
                    C13025b.this.f45597a.setBitrate(C13025b.this.f45600d);
                }
            }
        });
    }

    /* renamed from: c */
    public long m27413c() {
        C13033c cVar = this.f45597a;
        if (cVar != null) {
            return cVar.getRealFPS();
        }
        return 0L;
    }

    /* renamed from: d */
    private void m27410d() {
        if (this.f45604h == null) {
            this.f45604h = new C13032a(this);
        }
        this.f45603g = new Timer();
        this.f45603g.schedule(this.f45604h, 1000L, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m27408e() {
        Timer timer = this.f45603g;
        if (timer != null) {
            timer.cancel();
            this.f45603g = null;
        }
        if (this.f45604h != null) {
            this.f45604h = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m27432a(int i, String str) {
        AbstractC12414a aVar;
        WeakReference<AbstractC12414a> weakReference = this.f45599c;
        if (weakReference != null && (aVar = weakReference.get()) != null) {
            Bundle bundle = new Bundle();
            bundle.putInt(TXCAVRoomConstants.EVT_ID, i);
            bundle.putLong("EVT_TIME", TXCTimeUtil.getTimeTick());
            bundle.putCharSequence("EVT_MSG", str);
            aVar.onNotifyEvent(i, bundle);
        }
    }

    /* renamed from: a */
    private void m27431a(int i, String str, int i2) {
        AbstractC12414a aVar;
        WeakReference<AbstractC12414a> weakReference = this.f45599c;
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
    /* renamed from: f */
    public void m27406f() {
        m27420a(new Runnable() { // from class: com.tencent.liteav.videoencoder.b.6
            @Override // java.lang.Runnable
            public void run() {
                C13025b.this.m27432a(1107, "软编切硬编");
                if (C13025b.this.f45597a != null) {
                    C13025b.this.f45597a.setListener(null);
                    C13025b.this.f45597a.stop();
                }
                C13025b.this.f45597a = new C13016a();
                C13025b.this.f45602f = 1;
                C13025b bVar = C13025b.this;
                bVar.setStatusValue(4004, Long.valueOf(bVar.f45602f));
                C13025b.this.f45597a.start(C13025b.this.f45606j);
                if (C13025b.this.f45598b != null) {
                    C13025b.this.f45597a.setListener(C13025b.this.f45598b);
                }
                if (C13025b.this.f45600d != 0) {
                    C13025b.this.f45597a.setBitrate(C13025b.this.f45600d);
                }
                C13025b.this.f45597a.setID(C13025b.this.getID());
            }
        });
        TXCLog.m29913w("TXCVideoEncoder", "switchSWToHW");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.liteav.videoencoder.b$a */
    /* loaded from: classes5.dex */
    public static class C13032a extends TimerTask {

        /* renamed from: a */
        private WeakReference<C13025b> f45631a;

        public C13032a(C13025b bVar) {
            this.f45631a = new WeakReference<>(bVar);
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            C13025b bVar;
            WeakReference<C13025b> weakReference = this.f45631a;
            if (weakReference != null && (bVar = weakReference.get()) != null) {
                if (bVar.f45610n < bVar.f45611o) {
                    int[] a = C12462b.m29896a();
                    C13025b.m27400k(bVar);
                    bVar.f45607k += a[0] / 10;
                    bVar.f45608l += a[1] / 10;
                    bVar.f45609m += (float) ((bVar.m27413c() * 100) / bVar.f45606j.fps);
                    return;
                }
                if (C12451b.m29990a().m29989a(bVar.f45607k / bVar.f45611o, bVar.f45608l / bVar.f45611o, bVar.f45609m / bVar.f45611o) && C12451b.m29990a().m29970c() != 0) {
                    bVar.m27406f();
                }
                bVar.m27408e();
            }
        }
    }
}
