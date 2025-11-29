package com.tencent.liteav.b;

import android.content.Context;
import android.opengl.EGLContext;
import android.view.Surface;
import com.tencent.liteav.b.a;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.beauty.d;
import com.tencent.liteav.d.e;
import com.tencent.liteav.d.g;
import com.tencent.liteav.e.m;
import com.tencent.liteav.e.o;
import com.tencent.liteav.i.a;
import com.tencent.ugc.TXRecordCommon;
import com.tomatolive.library.utils.ConstantUtils;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* compiled from: TXCombineDecAndRender.java */
/* loaded from: classes3.dex */
public class c {

    /* renamed from: b  reason: collision with root package name */
    private Context f745b;
    private a j;
    private boolean k;
    private boolean l;
    private boolean m;
    private boolean n;
    private d o;
    private d p;
    private e q;
    private int s;
    private int t;
    private e w;
    private boolean x;
    private a.c y;

    /* renamed from: a  reason: collision with root package name */
    private final String f744a = "TXCombineDecAndRender";
    private int v = -1;
    private final m z = new m() { // from class: com.tencent.liteav.b.c.1
        @Override // com.tencent.liteav.e.m
        public void a(int i, int i2) {
        }

        @Override // com.tencent.liteav.e.m
        public void a(boolean z) {
        }

        @Override // com.tencent.liteav.e.m
        public void a(Surface surface) {
            TXCLog.i("TXCombineDecAndRender", "mVideoRenderCallback onSurfaceTextureAvailable");
            c.this.c.a(surface);
            c cVar = c.this;
            cVar.o = new d(cVar.f745b, true);
        }

        @Override // com.tencent.liteav.e.m
        public void b(Surface surface) {
            TXCLog.i("TXCombineDecAndRender", "mVideoRenderCallback onSurfaceTextureDestroy");
            if (c.this.o != null) {
                c.this.o.a();
                c.this.o = null;
            }
            if (c.this.q != null) {
                c.this.q.a();
            }
        }

        @Override // com.tencent.liteav.e.m
        public int a(int i, float[] fArr, e eVar) {
            if (c.this.l) {
                TXCLog.i("TXCombineDecAndRender", "mVideoRenderCallback mDecodeVideoEnd, ignore");
                return 0;
            } else if (c.this.a(eVar, false)) {
                TXCLog.i("TXCombineDecAndRender", "mVideoRenderCallback onTextureProcess, end frame");
                return 0;
            } else if (c.this.w == null) {
                TXCLog.i("TXCombineDecAndRender", "mVideoRenderCallback onTextureProcess, mCurRenderFrame is null, frame pts = " + eVar.e());
                c.this.w = eVar;
                c.this.o.a(fArr);
                c.this.v = c.this.o.a(i, eVar.m(), eVar.n(), eVar.h(), 4, 0);
                return 0;
            } else {
                c.this.o.a(fArr);
                int a2 = c.this.o.a(i, eVar.m(), eVar.n(), eVar.h(), 4, 0);
                TXCLog.i("TXCombineDecAndRender", "mVideoRenderCallback onTextureProcess, mCurRenderFrame is second pts = " + c.this.w.e() + ", process frame pts = " + eVar.e());
                c cVar = c.this;
                cVar.a(a2, eVar, cVar.v, c.this.w);
                return 0;
            }
        }
    };
    private final m A = new m() { // from class: com.tencent.liteav.b.c.2
        @Override // com.tencent.liteav.e.m
        public void a(int i, int i2) {
        }

        @Override // com.tencent.liteav.e.m
        public void a(boolean z) {
        }

        @Override // com.tencent.liteav.e.m
        public void a(Surface surface) {
            TXCLog.i("TXCombineDecAndRender", "mVideoRenderCallback2 onSurfaceTextureAvailable");
            c.this.d.a(surface);
            c cVar = c.this;
            cVar.p = new d(cVar.f745b, true);
        }

        @Override // com.tencent.liteav.e.m
        public void b(Surface surface) {
            TXCLog.i("TXCombineDecAndRender", "mVideoRenderCallback2 onSurfaceTextureDestroy");
            if (c.this.p != null) {
                c.this.p.a();
                c.this.p = null;
            }
        }

        @Override // com.tencent.liteav.e.m
        public int a(int i, float[] fArr, e eVar) {
            if (c.this.l) {
                TXCLog.i("TXCombineDecAndRender", "mVideoRenderCallback2 mDecodeVideoEnd, ignore");
                return 0;
            } else if (c.this.a(eVar, false)) {
                TXCLog.i("TXCombineDecAndRender", "mVideoRenderCallback2 onTextureProcess, end frame");
                return 0;
            } else if (c.this.w == null) {
                TXCLog.i("TXCombineDecAndRender", "mVideoRenderCallback2 onTextureProcess, mCurRenderFrame is null, frame pts = " + eVar.e());
                c.this.w = eVar;
                c.this.p.a(fArr);
                c.this.v = c.this.p.a(i, eVar.m(), eVar.n(), eVar.h(), 4, 0);
                return 0;
            } else {
                c.this.p.a(fArr);
                int a2 = c.this.p.a(i, eVar.m(), eVar.n(), eVar.h(), 4, 0);
                TXCLog.i("TXCombineDecAndRender", "mVideoRenderCallback2 onTextureProcess, mCurRenderFrame is first pts = " + c.this.w.e() + ", process frame pts = " + eVar.e());
                c cVar = c.this;
                cVar.a(cVar.v, c.this.w, a2, eVar);
                return 0;
            }
        }
    };
    private o B = new o() { // from class: com.tencent.liteav.b.c.3
        @Override // com.tencent.liteav.e.o
        public void a(EGLContext eGLContext) {
            TXCLog.d("TXCombineDecAndRender", "OnContextListener onContext");
            if (c.this.y != null) {
                c.this.y.a(eGLContext);
            }
            c.this.c.g();
            c.this.c.a(c.this.C);
            c.this.d.g();
            c.this.d.a(c.this.D);
            c.this.j.start();
        }
    };
    private a.AbstractC0072a C = new a.AbstractC0072a() { // from class: com.tencent.liteav.b.c.4
        @Override // com.tencent.liteav.b.a.AbstractC0072a
        public void b(e eVar) {
            if (!c.this.n) {
                TXCLog.i("TXCombineDecAndRender", "Video1 frame put one:" + eVar.e() + ",VideoBlockingQueue size:" + c.this.f.size());
                try {
                    c.this.f.put(eVar);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                if (c.this.e != null) {
                    c.this.e.a(eVar, 0);
                }
            }
        }

        @Override // com.tencent.liteav.b.a.AbstractC0072a
        public void a(e eVar) {
            if (!c.this.n) {
                if (c.this.g.size() > 3) {
                    try {
                        Thread.sleep(10L);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                TXCLog.i("TXCombineDecAndRender", "Audio1 frame put one:" + eVar.e() + ", flag = " + eVar.f() + ", AudioBlockingQueue size:" + c.this.g.size());
                try {
                    c.this.g.put(eVar);
                } catch (InterruptedException e2) {
                    e2.printStackTrace();
                }
                c.this.e();
            }
        }
    };
    private a.AbstractC0072a D = new a.AbstractC0072a() { // from class: com.tencent.liteav.b.c.5
        @Override // com.tencent.liteav.b.a.AbstractC0072a
        public void b(e eVar) {
            if (!c.this.n) {
                TXCLog.i("TXCombineDecAndRender", "Video2 frame put one:" + eVar.e() + ", flag = " + eVar.f() + ",VideoBlockingQueue2 size:" + c.this.h.size());
                try {
                    c.this.h.put(eVar);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                if (c.this.e != null) {
                    c.this.e.a(eVar, 1);
                }
            }
        }

        @Override // com.tencent.liteav.b.a.AbstractC0072a
        public void a(e eVar) {
            if (!c.this.n) {
                if (c.this.i.size() > 3) {
                    try {
                        Thread.sleep(10L);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                TXCLog.i("TXCombineDecAndRender", "Audio2 frame put one:" + eVar.e() + ", flag = " + eVar.f() + ",AudioBlockingQueue2 size:" + c.this.i.size());
                try {
                    c.this.i.put(eVar);
                } catch (InterruptedException e2) {
                    e2.printStackTrace();
                }
                c.this.e();
            }
        }
    };
    private h c = new h();
    private h d = new h();
    private i e = new i(2);
    private b r = new b();
    private ArrayBlockingQueue<e> f = new ArrayBlockingQueue<>(1);
    private ArrayBlockingQueue<e> h = new ArrayBlockingQueue<>(1);
    private ArrayBlockingQueue<e> g = new ArrayBlockingQueue<>(10);
    private ArrayBlockingQueue<e> i = new ArrayBlockingQueue<>(10);
    private LinkedBlockingQueue<e> u = new LinkedBlockingQueue<>();

    public c(Context context) {
        this.f745b = context;
        this.q = new e(this.f745b);
        this.c.a(this.f);
        this.d.a(this.h);
        this.c.b(this.g);
        this.d.b(this.i);
    }

    public void a(a.c cVar) {
        this.y = cVar;
    }

    public int a(List<String> list) {
        if (list == null || list.size() < 2) {
            return -1;
        }
        this.c.a(list.get(0));
        boolean z = true;
        this.d.a(list.get(1));
        if (this.c.d() > this.d.d()) {
            z = false;
        }
        this.x = z;
        this.r.a(this.c.a());
        this.r.b(this.d.a());
        this.r.a(a());
        this.r.a();
        return 0;
    }

    public void a(List<a.C0083a> list, int i, int i2) {
        this.q.a(list, i, i2);
        this.s = i;
        this.t = i2;
    }

    public int a() {
        int e = this.c.e();
        int e2 = this.d.e();
        if (e < e2) {
            e = e2;
        }
        return e > 0 ? e : TXRecordCommon.AUDIO_SAMPLERATE_48000;
    }

    public int b() {
        int f = this.c.f();
        int f2 = this.d.f();
        if (f < f2) {
            f = f2;
        }
        return f >= 0 ? f : ConstantUtils.MAX_ITEM_NUM;
    }

    public void c() {
        g gVar = new g();
        g gVar2 = new g();
        gVar.f1001a = this.c.b();
        gVar.f1002b = this.c.c();
        gVar2.f1001a = this.d.b();
        gVar2.f1002b = this.d.c();
        this.e.a(gVar, 0);
        this.e.a(gVar2, 1);
        this.e.a(this.z, 0);
        this.e.a(this.A, 1);
        this.e.a(this.B);
        this.e.a();
        this.n = false;
        this.k = false;
        this.l = false;
        this.m = false;
        this.j = new a();
    }

    public void d() {
        this.n = true;
        a aVar = this.j;
        if (aVar != null && aVar.isAlive()) {
            try {
                this.j.join(500L);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        h hVar = this.c;
        if (hVar != null) {
            hVar.h();
        }
        h hVar2 = this.d;
        if (hVar2 != null) {
            hVar2.h();
        }
        b bVar = this.r;
        if (bVar != null) {
            bVar.b();
        }
        i iVar = this.e;
        if (iVar != null) {
            iVar.b();
        }
        this.g.clear();
        this.i.clear();
        this.w = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, e eVar, int i2, e eVar2) {
        if (this.x) {
            if (eVar2.e() < eVar.e()) {
                TXCLog.i("TXCombineDecAndRender", "prepareToCombine, mFirstFpsSmall true, secondFrame pts < first pts, drop second, current second queue size = " + this.h.size());
                this.w = eVar;
                this.v = i;
                this.h.remove();
                return;
            }
            TXCLog.i("TXCombineDecAndRender", "prepareToCombine, mFirstFpsSmall true, secondFrame pts >= first pts, to combine");
            int a2 = this.q.a(i, i2, eVar, eVar2);
            a.c cVar = this.y;
            if (cVar != null) {
                cVar.a(a2, this.s, this.t, eVar);
            }
            this.f.remove();
            this.h.remove();
            TXCLog.i("TXCombineDecAndRender", "prepareToCombine, after combine, remain queue queue2 size = " + this.f.size() + ", " + this.h.size());
            this.v = -1;
            this.w = null;
        } else if (eVar2.e() > eVar.e()) {
            TXCLog.i("TXCombineDecAndRender", "mFirstFpsSmall false, secondFrame pts > first pts, drop first, current first queue size = " + this.f.size());
            this.w = eVar2;
            this.v = i2;
            this.f.remove();
        } else {
            TXCLog.i("TXCombineDecAndRender", "mFirstFpsSmall false, secondFrame pts <= first pts, to combine");
            int a3 = this.q.a(i, i2, eVar, eVar2);
            a.c cVar2 = this.y;
            if (cVar2 != null) {
                cVar2.a(a3, this.s, this.t, eVar);
            }
            this.f.remove();
            this.h.remove();
            this.v = -1;
            this.w = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TXCombineDecAndRender.java */
    /* loaded from: classes3.dex */
    public class a extends Thread {
        a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            setName("DecodeThread");
            try {
                TXCLog.i("TXCombineDecAndRender", "===DecodeThread Start===");
                while (!c.this.k && !c.this.n) {
                    c.this.c.i();
                    c.this.d.i();
                }
                c.this.f.clear();
                c.this.h.clear();
                TXCLog.i("TXCombineDecAndRender", "===DecodeThread Exit===");
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void e() {
        e eVar;
        e eVar2;
        a.c cVar;
        InterruptedException e;
        if (this.g.isEmpty()) {
            TXCLog.i("TXCombineDecAndRender", "combineAudioFrame, mAudioBlockingQueue is empty, ignore");
            return;
        }
        e peek = this.g.peek();
        if (a(peek, true)) {
            TXCLog.i("TXCombineDecAndRender", "combineAudioFrame, frame1 is end");
        } else if (this.i.isEmpty()) {
            TXCLog.i("TXCombineDecAndRender", "combineAudioFrame, mAudioBlockingQueue2 is empty, ignore");
        } else {
            e peek2 = this.i.peek();
            if (a(peek2, true)) {
                TXCLog.i("TXCombineDecAndRender", "combineAudioFrame, frame2 is end");
                return;
            }
            try {
                eVar = this.g.take();
            } catch (InterruptedException e2) {
                e = e2;
                eVar = peek;
            }
            try {
                eVar2 = this.i.take();
            } catch (InterruptedException e3) {
                e = e3;
                e.printStackTrace();
                eVar2 = peek2;
                TXCLog.i("TXCombineDecAndRender", "===combineAudioFrame===after take, size1:" + this.g.size() + ",size2:" + this.i.size());
                e a2 = this.r.a(eVar, eVar2);
                cVar = this.y;
                if (cVar == null) {
                }
            }
            TXCLog.i("TXCombineDecAndRender", "===combineAudioFrame===after take, size1:" + this.g.size() + ",size2:" + this.i.size());
            e a22 = this.r.a(eVar, eVar2);
            cVar = this.y;
            if (cVar == null) {
                cVar.a(a22);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(e eVar, boolean z) {
        if (!eVar.p()) {
            return false;
        }
        if (this.y != null) {
            if (z) {
                TXCLog.i("TXCombineDecAndRender", "===judgeDecodeComplete=== audio end");
                this.m = true;
                this.g.clear();
                this.i.clear();
                this.y.c(eVar);
            } else {
                TXCLog.i("TXCombineDecAndRender", "===judgeDecodeComplete=== video end");
                this.l = true;
                this.y.b(eVar);
            }
            if (this.m && this.l) {
                TXCLog.i("TXCombineDecAndRender", "judgeDecodeComplete, video and audio both end");
                this.k = true;
                d();
            }
        }
        return true;
    }
}
