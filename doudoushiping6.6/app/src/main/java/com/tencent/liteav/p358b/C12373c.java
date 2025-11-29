package com.tencent.liteav.p358b;

import android.content.Context;
import android.opengl.EGLContext;
import android.view.Surface;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.beauty.C12542d;
import com.tencent.liteav.p358b.C12368a;
import com.tencent.liteav.p373d.C12586e;
import com.tencent.liteav.p373d.C12588g;
import com.tencent.liteav.p374e.AbstractC12648m;
import com.tencent.liteav.p374e.AbstractC12650o;
import com.tencent.liteav.p378i.C12757a;
import com.tencent.ugc.TXRecordCommon;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* renamed from: com.tencent.liteav.b.c */
/* loaded from: classes5.dex */
public class C12373c {

    /* renamed from: b */
    private Context f42178b;

    /* renamed from: j */
    private C12379a f42186j;

    /* renamed from: k */
    private boolean f42187k;

    /* renamed from: l */
    private boolean f42188l;

    /* renamed from: m */
    private boolean f42189m;

    /* renamed from: n */
    private boolean f42190n;

    /* renamed from: o */
    private C12542d f42191o;

    /* renamed from: p */
    private C12542d f42192p;

    /* renamed from: q */
    private C12384e f42193q;

    /* renamed from: s */
    private int f42195s;

    /* renamed from: t */
    private int f42196t;

    /* renamed from: w */
    private C12586e f42199w;

    /* renamed from: x */
    private boolean f42200x;

    /* renamed from: y */
    private C12368a.AbstractC12371c f42201y;

    /* renamed from: a */
    private final String f42177a = "TXCombineDecAndRender";

    /* renamed from: v */
    private int f42198v = -1;

    /* renamed from: z */
    private final AbstractC12648m f42202z = new AbstractC12648m() { // from class: com.tencent.liteav.b.c.1
        @Override // com.tencent.liteav.p374e.AbstractC12648m
        /* renamed from: a */
        public void mo28946a(int i, int i2) {
        }

        @Override // com.tencent.liteav.p374e.AbstractC12648m
        /* renamed from: a */
        public void mo28943a(boolean z) {
        }

        @Override // com.tencent.liteav.p374e.AbstractC12648m
        /* renamed from: a */
        public void mo28944a(Surface surface) {
            TXCLog.m29915i("TXCombineDecAndRender", "mVideoRenderCallback onSurfaceTextureAvailable");
            C12373c.this.f42179c.m30230a(surface);
            C12373c cVar = C12373c.this;
            cVar.f42191o = new C12542d(cVar.f42178b, true);
        }

        @Override // com.tencent.liteav.p374e.AbstractC12648m
        /* renamed from: b */
        public void mo28942b(Surface surface) {
            TXCLog.m29915i("TXCombineDecAndRender", "mVideoRenderCallback onSurfaceTextureDestroy");
            if (C12373c.this.f42191o != null) {
                C12373c.this.f42191o.m29635a();
                C12373c.this.f42191o = null;
            }
            if (C12373c.this.f42193q != null) {
                C12373c.this.f42193q.m30253a();
            }
        }

        @Override // com.tencent.liteav.p374e.AbstractC12648m
        /* renamed from: a */
        public int mo28945a(int i, float[] fArr, C12586e eVar) {
            if (C12373c.this.f42188l) {
                TXCLog.m29915i("TXCombineDecAndRender", "mVideoRenderCallback mDecodeVideoEnd, ignore");
                return 0;
            } else if (C12373c.this.m30309a(eVar, false)) {
                TXCLog.m29915i("TXCombineDecAndRender", "mVideoRenderCallback onTextureProcess, end frame");
                return 0;
            } else if (C12373c.this.f42199w == null) {
                TXCLog.m29915i("TXCombineDecAndRender", "mVideoRenderCallback onTextureProcess, mCurRenderFrame is null, frame pts = " + eVar.m29331e());
                C12373c.this.f42199w = eVar;
                C12373c.this.f42191o.m29615a(fArr);
                C12373c.this.f42198v = C12373c.this.f42191o.m29629a(i, eVar.m29315m(), eVar.m29313n(), eVar.m29325h(), 4, 0);
                return 0;
            } else {
                C12373c.this.f42191o.m29615a(fArr);
                int a = C12373c.this.f42191o.m29629a(i, eVar.m29315m(), eVar.m29313n(), eVar.m29325h(), 4, 0);
                TXCLog.m29915i("TXCombineDecAndRender", "mVideoRenderCallback onTextureProcess, mCurRenderFrame is second pts = " + C12373c.this.f42199w.m29331e() + ", process frame pts = " + eVar.m29331e());
                C12373c cVar = C12373c.this;
                cVar.m30317a(a, eVar, cVar.f42198v, C12373c.this.f42199w);
                return 0;
            }
        }
    };

    /* renamed from: A */
    private final AbstractC12648m f42173A = new AbstractC12648m() { // from class: com.tencent.liteav.b.c.2
        @Override // com.tencent.liteav.p374e.AbstractC12648m
        /* renamed from: a */
        public void mo28946a(int i, int i2) {
        }

        @Override // com.tencent.liteav.p374e.AbstractC12648m
        /* renamed from: a */
        public void mo28943a(boolean z) {
        }

        @Override // com.tencent.liteav.p374e.AbstractC12648m
        /* renamed from: a */
        public void mo28944a(Surface surface) {
            TXCLog.m29915i("TXCombineDecAndRender", "mVideoRenderCallback2 onSurfaceTextureAvailable");
            C12373c.this.f42180d.m30230a(surface);
            C12373c cVar = C12373c.this;
            cVar.f42192p = new C12542d(cVar.f42178b, true);
        }

        @Override // com.tencent.liteav.p374e.AbstractC12648m
        /* renamed from: b */
        public void mo28942b(Surface surface) {
            TXCLog.m29915i("TXCombineDecAndRender", "mVideoRenderCallback2 onSurfaceTextureDestroy");
            if (C12373c.this.f42192p != null) {
                C12373c.this.f42192p.m29635a();
                C12373c.this.f42192p = null;
            }
        }

        @Override // com.tencent.liteav.p374e.AbstractC12648m
        /* renamed from: a */
        public int mo28945a(int i, float[] fArr, C12586e eVar) {
            if (C12373c.this.f42188l) {
                TXCLog.m29915i("TXCombineDecAndRender", "mVideoRenderCallback2 mDecodeVideoEnd, ignore");
                return 0;
            } else if (C12373c.this.m30309a(eVar, false)) {
                TXCLog.m29915i("TXCombineDecAndRender", "mVideoRenderCallback2 onTextureProcess, end frame");
                return 0;
            } else if (C12373c.this.f42199w == null) {
                TXCLog.m29915i("TXCombineDecAndRender", "mVideoRenderCallback2 onTextureProcess, mCurRenderFrame is null, frame pts = " + eVar.m29331e());
                C12373c.this.f42199w = eVar;
                C12373c.this.f42192p.m29615a(fArr);
                C12373c.this.f42198v = C12373c.this.f42192p.m29629a(i, eVar.m29315m(), eVar.m29313n(), eVar.m29325h(), 4, 0);
                return 0;
            } else {
                C12373c.this.f42192p.m29615a(fArr);
                int a = C12373c.this.f42192p.m29629a(i, eVar.m29315m(), eVar.m29313n(), eVar.m29325h(), 4, 0);
                TXCLog.m29915i("TXCombineDecAndRender", "mVideoRenderCallback2 onTextureProcess, mCurRenderFrame is first pts = " + C12373c.this.f42199w.m29331e() + ", process frame pts = " + eVar.m29331e());
                C12373c cVar = C12373c.this;
                cVar.m30317a(cVar.f42198v, C12373c.this.f42199w, a, eVar);
                return 0;
            }
        }
    };

    /* renamed from: B */
    private AbstractC12650o f42174B = new AbstractC12650o() { // from class: com.tencent.liteav.b.c.3
        @Override // com.tencent.liteav.p374e.AbstractC12650o
        /* renamed from: a */
        public void mo28534a(EGLContext eGLContext) {
            TXCLog.m29917d("TXCombineDecAndRender", "OnContextListener onContext");
            if (C12373c.this.f42201y != null) {
                C12373c.this.f42201y.mo30238a(eGLContext);
            }
            C12373c.this.f42179c.m30220g();
            C12373c.this.f42179c.m30229a(C12373c.this.f42175C);
            C12373c.this.f42180d.m30220g();
            C12373c.this.f42180d.m30229a(C12373c.this.f42176D);
            C12373c.this.f42186j.start();
        }
    };

    /* renamed from: C */
    private C12368a.AbstractC12369a f42175C = new C12368a.AbstractC12369a() { // from class: com.tencent.liteav.b.c.4
        @Override // com.tencent.liteav.p358b.C12368a.AbstractC12369a
        /* renamed from: b */
        public void mo30280b(C12586e eVar) {
            if (!C12373c.this.f42190n) {
                TXCLog.m29915i("TXCombineDecAndRender", "Video1 frame put one:" + eVar.m29331e() + ",VideoBlockingQueue size:" + C12373c.this.f42182f.size());
                try {
                    C12373c.this.f42182f.put(eVar);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                if (C12373c.this.f42181e != null) {
                    C12373c.this.f42181e.m30210a(eVar, 0);
                }
            }
        }

        @Override // com.tencent.liteav.p358b.C12368a.AbstractC12369a
        /* renamed from: a */
        public void mo30281a(C12586e eVar) {
            if (!C12373c.this.f42190n) {
                if (C12373c.this.f42183g.size() > 3) {
                    try {
                        Thread.sleep(10L);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                TXCLog.m29915i("TXCombineDecAndRender", "Audio1 frame put one:" + eVar.m29331e() + ", flag = " + eVar.m29329f() + ", AudioBlockingQueue size:" + C12373c.this.f42183g.size());
                try {
                    C12373c.this.f42183g.put(eVar);
                } catch (InterruptedException e2) {
                    e2.printStackTrace();
                }
                C12373c.this.m30299e();
            }
        }
    };

    /* renamed from: D */
    private C12368a.AbstractC12369a f42176D = new C12368a.AbstractC12369a() { // from class: com.tencent.liteav.b.c.5
        @Override // com.tencent.liteav.p358b.C12368a.AbstractC12369a
        /* renamed from: b */
        public void mo30280b(C12586e eVar) {
            if (!C12373c.this.f42190n) {
                TXCLog.m29915i("TXCombineDecAndRender", "Video2 frame put one:" + eVar.m29331e() + ", flag = " + eVar.m29329f() + ",VideoBlockingQueue2 size:" + C12373c.this.f42184h.size());
                try {
                    C12373c.this.f42184h.put(eVar);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                if (C12373c.this.f42181e != null) {
                    C12373c.this.f42181e.m30210a(eVar, 1);
                }
            }
        }

        @Override // com.tencent.liteav.p358b.C12368a.AbstractC12369a
        /* renamed from: a */
        public void mo30281a(C12586e eVar) {
            if (!C12373c.this.f42190n) {
                if (C12373c.this.f42185i.size() > 3) {
                    try {
                        Thread.sleep(10L);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                TXCLog.m29915i("TXCombineDecAndRender", "Audio2 frame put one:" + eVar.m29331e() + ", flag = " + eVar.m29329f() + ",AudioBlockingQueue2 size:" + C12373c.this.f42185i.size());
                try {
                    C12373c.this.f42185i.put(eVar);
                } catch (InterruptedException e2) {
                    e2.printStackTrace();
                }
                C12373c.this.m30299e();
            }
        }
    };

    /* renamed from: c */
    private C12391h f42179c = new C12391h();

    /* renamed from: d */
    private C12391h f42180d = new C12391h();

    /* renamed from: e */
    private C12392i f42181e = new C12392i(2);

    /* renamed from: r */
    private C12372b f42194r = new C12372b();

    /* renamed from: f */
    private ArrayBlockingQueue<C12586e> f42182f = new ArrayBlockingQueue<>(1);

    /* renamed from: h */
    private ArrayBlockingQueue<C12586e> f42184h = new ArrayBlockingQueue<>(1);

    /* renamed from: g */
    private ArrayBlockingQueue<C12586e> f42183g = new ArrayBlockingQueue<>(10);

    /* renamed from: i */
    private ArrayBlockingQueue<C12586e> f42185i = new ArrayBlockingQueue<>(10);

    /* renamed from: u */
    private LinkedBlockingQueue<C12586e> f42197u = new LinkedBlockingQueue<>();

    public C12373c(Context context) {
        this.f42178b = context;
        this.f42193q = new C12384e(this.f42178b);
        this.f42179c.m30227a(this.f42182f);
        this.f42180d.m30227a(this.f42184h);
        this.f42179c.m30225b(this.f42183g);
        this.f42180d.m30225b(this.f42185i);
    }

    /* renamed from: a */
    public void m30316a(C12368a.AbstractC12371c cVar) {
        this.f42201y = cVar;
    }

    /* renamed from: a */
    public int m30308a(List<String> list) {
        if (list == null || list.size() < 2) {
            return -1;
        }
        this.f42179c.m30228a(list.get(0));
        boolean z = true;
        this.f42180d.m30228a(list.get(1));
        if (this.f42179c.m30223d() > this.f42180d.m30223d()) {
            z = false;
        }
        this.f42200x = z;
        this.f42194r.m30325a(this.f42179c.m30231a());
        this.f42194r.m30320b(this.f42180d.m30231a());
        this.f42194r.m30326a(m30318a());
        this.f42194r.m30327a();
        return 0;
    }

    /* renamed from: a */
    public void m30307a(List<C12757a.C12758a> list, int i, int i2) {
        this.f42193q.m30251a(list, i, i2);
        this.f42195s = i;
        this.f42196t = i2;
    }

    /* renamed from: a */
    public int m30318a() {
        int e = this.f42179c.m30222e();
        int e2 = this.f42180d.m30222e();
        if (e < e2) {
            e = e2;
        }
        return e > 0 ? e : TXRecordCommon.AUDIO_SAMPLERATE_48000;
    }

    /* renamed from: b */
    public int m30306b() {
        int f = this.f42179c.m30221f();
        int f2 = this.f42180d.m30221f();
        if (f < f2) {
            f = f2;
        }
        if (f >= 0) {
            return f;
        }
        return 10000;
    }

    /* renamed from: c */
    public void m30303c() {
        C12588g gVar = new C12588g();
        C12588g gVar2 = new C12588g();
        gVar.f43455a = this.f42179c.m30226b();
        gVar.f43456b = this.f42179c.m30224c();
        gVar2.f43455a = this.f42180d.m30226b();
        gVar2.f43456b = this.f42180d.m30224c();
        this.f42181e.m30209a(gVar, 0);
        this.f42181e.m30209a(gVar2, 1);
        this.f42181e.m30208a(this.f42202z, 0);
        this.f42181e.m30208a(this.f42173A, 1);
        this.f42181e.m30207a(this.f42174B);
        this.f42181e.m30213a();
        this.f42190n = false;
        this.f42187k = false;
        this.f42188l = false;
        this.f42189m = false;
        this.f42186j = new C12379a();
    }

    /* renamed from: d */
    public void m30301d() {
        this.f42190n = true;
        C12379a aVar = this.f42186j;
        if (aVar != null && aVar.isAlive()) {
            try {
                this.f42186j.join(500L);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        C12391h hVar = this.f42179c;
        if (hVar != null) {
            hVar.m30219h();
        }
        C12391h hVar2 = this.f42180d;
        if (hVar2 != null) {
            hVar2.m30219h();
        }
        C12372b bVar = this.f42194r;
        if (bVar != null) {
            bVar.m30321b();
        }
        C12392i iVar = this.f42181e;
        if (iVar != null) {
            iVar.m30206b();
        }
        this.f42183g.clear();
        this.f42185i.clear();
        this.f42199w = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m30317a(int i, C12586e eVar, int i2, C12586e eVar2) {
        if (this.f42200x) {
            if (eVar2.m29331e() < eVar.m29331e()) {
                TXCLog.m29915i("TXCombineDecAndRender", "prepareToCombine, mFirstFpsSmall true, secondFrame pts < first pts, drop second, current second queue size = " + this.f42184h.size());
                this.f42199w = eVar;
                this.f42198v = i;
                this.f42184h.remove();
                return;
            }
            TXCLog.m29915i("TXCombineDecAndRender", "prepareToCombine, mFirstFpsSmall true, secondFrame pts >= first pts, to combine");
            int a = this.f42193q.m30252a(i, i2, eVar, eVar2);
            C12368a.AbstractC12371c cVar = this.f42201y;
            if (cVar != null) {
                cVar.mo30239a(a, this.f42195s, this.f42196t, eVar);
            }
            this.f42182f.remove();
            this.f42184h.remove();
            TXCLog.m29915i("TXCombineDecAndRender", "prepareToCombine, after combine, remain queue queue2 size = " + this.f42182f.size() + ", " + this.f42184h.size());
            this.f42198v = -1;
            this.f42199w = null;
        } else if (eVar2.m29331e() > eVar.m29331e()) {
            TXCLog.m29915i("TXCombineDecAndRender", "mFirstFpsSmall false, secondFrame pts > first pts, drop first, current first queue size = " + this.f42182f.size());
            this.f42199w = eVar2;
            this.f42198v = i2;
            this.f42182f.remove();
        } else {
            TXCLog.m29915i("TXCombineDecAndRender", "mFirstFpsSmall false, secondFrame pts <= first pts, to combine");
            int a2 = this.f42193q.m30252a(i, i2, eVar, eVar2);
            C12368a.AbstractC12371c cVar2 = this.f42201y;
            if (cVar2 != null) {
                cVar2.mo30239a(a2, this.f42195s, this.f42196t, eVar);
            }
            this.f42182f.remove();
            this.f42184h.remove();
            this.f42198v = -1;
            this.f42199w = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.liteav.b.c$a */
    /* loaded from: classes5.dex */
    public class C12379a extends Thread {
        C12379a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            setName("DecodeThread");
            try {
                TXCLog.m29915i("TXCombineDecAndRender", "===DecodeThread Start===");
                while (!C12373c.this.f42187k && !C12373c.this.f42190n) {
                    C12373c.this.f42179c.m30218i();
                    C12373c.this.f42180d.m30218i();
                }
                C12373c.this.f42182f.clear();
                C12373c.this.f42184h.clear();
                TXCLog.m29915i("TXCombineDecAndRender", "===DecodeThread Exit===");
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m30299e() {
        /*
            r6 = this;
            java.util.concurrent.ArrayBlockingQueue<com.tencent.liteav.d.e> r0 = r6.f42183g
            boolean r0 = r0.isEmpty()
            java.lang.String r1 = "TXCombineDecAndRender"
            if (r0 == 0) goto L10
            java.lang.String r0 = "combineAudioFrame, mAudioBlockingQueue is empty, ignore"
            com.tencent.liteav.basic.log.TXCLog.m29915i(r1, r0)
            return
        L10:
            java.util.concurrent.ArrayBlockingQueue<com.tencent.liteav.d.e> r0 = r6.f42183g
            java.lang.Object r0 = r0.peek()
            com.tencent.liteav.d.e r0 = (com.tencent.liteav.p373d.C12586e) r0
            r2 = 1
            boolean r3 = r6.m30309a(r0, r2)
            if (r3 == 0) goto L25
            java.lang.String r0 = "combineAudioFrame, frame1 is end"
            com.tencent.liteav.basic.log.TXCLog.m29915i(r1, r0)
            return
        L25:
            java.util.concurrent.ArrayBlockingQueue<com.tencent.liteav.d.e> r3 = r6.f42185i
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L33
            java.lang.String r0 = "combineAudioFrame, mAudioBlockingQueue2 is empty, ignore"
            com.tencent.liteav.basic.log.TXCLog.m29915i(r1, r0)
            return
        L33:
            java.util.concurrent.ArrayBlockingQueue<com.tencent.liteav.d.e> r3 = r6.f42185i
            java.lang.Object r3 = r3.peek()
            com.tencent.liteav.d.e r3 = (com.tencent.liteav.p373d.C12586e) r3
            boolean r2 = r6.m30309a(r3, r2)
            if (r2 == 0) goto L47
            java.lang.String r0 = "combineAudioFrame, frame2 is end"
            com.tencent.liteav.basic.log.TXCLog.m29915i(r1, r0)
            return
        L47:
            java.util.concurrent.ArrayBlockingQueue<com.tencent.liteav.d.e> r2 = r6.f42183g     // Catch: java.lang.InterruptedException -> L5a
            java.lang.Object r2 = r2.take()     // Catch: java.lang.InterruptedException -> L5a
            com.tencent.liteav.d.e r2 = (com.tencent.liteav.p373d.C12586e) r2     // Catch: java.lang.InterruptedException -> L5a
            java.util.concurrent.ArrayBlockingQueue<com.tencent.liteav.d.e> r0 = r6.f42185i     // Catch: java.lang.InterruptedException -> L58
            java.lang.Object r0 = r0.take()     // Catch: java.lang.InterruptedException -> L58
            com.tencent.liteav.d.e r0 = (com.tencent.liteav.p373d.C12586e) r0     // Catch: java.lang.InterruptedException -> L58
            goto L62
        L58:
            r0 = move-exception
            goto L5e
        L5a:
            r2 = move-exception
            r5 = r2
            r2 = r0
            r0 = r5
        L5e:
            r0.printStackTrace()
            r0 = r3
        L62:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "===combineAudioFrame===after take, size1:"
            r3.append(r4)
            java.util.concurrent.ArrayBlockingQueue<com.tencent.liteav.d.e> r4 = r6.f42183g
            int r4 = r4.size()
            r3.append(r4)
            java.lang.String r4 = ",size2:"
            r3.append(r4)
            java.util.concurrent.ArrayBlockingQueue<com.tencent.liteav.d.e> r4 = r6.f42185i
            int r4 = r4.size()
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            com.tencent.liteav.basic.log.TXCLog.m29915i(r1, r3)
            com.tencent.liteav.b.b r1 = r6.f42194r
            com.tencent.liteav.d.e r0 = r1.m30324a(r2, r0)
            com.tencent.liteav.b.a$c r1 = r6.f42201y
            if (r1 == 0) goto L97
            r1.mo30237a(r0)
        L97:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.liteav.p358b.C12373c.m30299e():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m30309a(C12586e eVar, boolean z) {
        if (!eVar.m29311p()) {
            return false;
        }
        if (this.f42201y != null) {
            if (z) {
                TXCLog.m29915i("TXCombineDecAndRender", "===judgeDecodeComplete=== audio end");
                this.f42189m = true;
                this.f42183g.clear();
                this.f42185i.clear();
                this.f42201y.mo30235c(eVar);
            } else {
                TXCLog.m29915i("TXCombineDecAndRender", "===judgeDecodeComplete=== video end");
                this.f42188l = true;
                this.f42201y.mo30236b(eVar);
            }
            if (this.f42189m && this.f42188l) {
                TXCLog.m29915i("TXCombineDecAndRender", "judgeDecodeComplete, video and audio both end");
                this.f42187k = true;
                m30301d();
            }
        }
        return true;
    }
}
