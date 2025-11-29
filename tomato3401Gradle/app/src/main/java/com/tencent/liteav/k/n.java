package com.tencent.liteav.k;

import android.content.Context;
import com.tencent.liteav.basic.log.TXCLog;
import java.util.LinkedList;
import java.util.Queue;

/* compiled from: TXCVideoEffect.java */
/* loaded from: classes3.dex */
public class n {
    private Context A;
    private com.tencent.liteav.k.h e;

    /* renamed from: a  reason: collision with root package name */
    private com.tencent.liteav.k.j f1243a = null;

    /* renamed from: b  reason: collision with root package name */
    private com.tencent.liteav.k.k f1244b = null;
    private com.tencent.liteav.k.c c = null;
    private com.tencent.liteav.k.a d = null;
    private com.tencent.liteav.k.e f = null;
    private com.tencent.liteav.k.i g = null;
    private com.tencent.liteav.k.d h = null;
    private com.tencent.liteav.k.g i = null;
    private com.tencent.liteav.k.b j = null;
    private com.tencent.liteav.e k = null;
    private com.tencent.liteav.f l = null;
    private l m = null;
    private m n = null;
    private d o = null;
    private a p = null;
    private i q = null;
    private f r = null;
    private k s = null;
    private e t = null;
    private h u = null;
    private c v = null;
    private g w = null;
    private j x = null;
    private final Queue<Runnable> y = new LinkedList();
    private final String z = "VideoEffect";

    /* compiled from: TXCVideoEffect.java */
    /* loaded from: classes3.dex */
    public static class a extends C0085n {
    }

    /* compiled from: TXCVideoEffect.java */
    /* loaded from: classes3.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public int f1247a;

        /* renamed from: b  reason: collision with root package name */
        public int f1248b;
        public int c;
    }

    /* compiled from: TXCVideoEffect.java */
    /* loaded from: classes3.dex */
    public static class d extends C0085n {

        /* renamed from: a  reason: collision with root package name */
        public float f1253a = 0.0f;

        /* renamed from: b  reason: collision with root package name */
        public float f1254b = 0.4f;
        public float[] c = {0.5f, 0.5f};
        public float d = 0.0f;
        public float e = 10.0f;
        public float[] f = {0.0f, 0.0f};
        public float[] g = {0.0f, 0.0f};
        public float[] h = {0.0f, 0.0f};
    }

    /* compiled from: TXCVideoEffect.java */
    /* loaded from: classes3.dex */
    public static class e extends C0085n {

        /* renamed from: a  reason: collision with root package name */
        public float f1255a = 0.0f;

        /* renamed from: b  reason: collision with root package name */
        public float f1256b = 0.0f;
        public float c = 0.0f;
    }

    /* compiled from: TXCVideoEffect.java */
    /* loaded from: classes3.dex */
    public static class f extends C0085n {

        /* renamed from: a  reason: collision with root package name */
        public int f1257a = 5;

        /* renamed from: b  reason: collision with root package name */
        public int f1258b = 1;
        public float c = 0.5f;
    }

    /* compiled from: TXCVideoEffect.java */
    /* loaded from: classes3.dex */
    public static class g extends C0085n {
    }

    /* compiled from: TXCVideoEffect.java */
    /* loaded from: classes3.dex */
    public static class h extends C0085n {

        /* renamed from: a  reason: collision with root package name */
        public float f1259a = 0.0f;
    }

    /* compiled from: TXCVideoEffect.java */
    /* loaded from: classes3.dex */
    public static class i extends C0085n {

        /* renamed from: a  reason: collision with root package name */
        public float f1260a = 0.0f;

        /* renamed from: b  reason: collision with root package name */
        public float f1261b = 0.0f;
        public float c = 0.0f;
        public float d = 0.0f;
        public float e = 0.05f;
    }

    /* compiled from: TXCVideoEffect.java */
    /* loaded from: classes3.dex */
    public static class j extends C0085n {

        /* renamed from: a  reason: collision with root package name */
        public float f1262a = 0.0f;
    }

    /* compiled from: TXCVideoEffect.java */
    /* loaded from: classes3.dex */
    public static class k extends l {

        /* renamed from: a  reason: collision with root package name */
        public float[] f1263a = {0.0f, 0.0f};

        /* renamed from: b  reason: collision with root package name */
        public float[] f1264b = {0.0f, 0.1f};
        public float[] c = {0.0f, 0.0f};
    }

    /* compiled from: TXCVideoEffect.java */
    /* loaded from: classes3.dex */
    public static class l extends C0085n {
        public float d = 0.5f;
        public float e = 0.5f;
        public int f = 1;
        public int g = 1;
        public float h = 0.5f;
    }

    /* compiled from: TXCVideoEffect.java */
    /* loaded from: classes3.dex */
    public static class m extends C0085n {

        /* renamed from: a  reason: collision with root package name */
        public int f1265a;
    }

    /* compiled from: TXCVideoEffect.java */
    /* renamed from: com.tencent.liteav.k.n$n  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static class C0085n {
    }

    /* compiled from: TXCVideoEffect.java */
    /* loaded from: classes3.dex */
    public static class c extends C0085n {

        /* renamed from: a  reason: collision with root package name */
        public float f1249a = 0.01f;

        /* renamed from: b  reason: collision with root package name */
        public float f1250b = 0.02f;
        public float c = 0.05f;
        public float d = 30.0f;
        public float e = 0.6f;
        public float f = 0.0f;
        public a g = a.MODE_ZOOM_IN;
        public float h = 0.3f;
        public float i = 0.5f;
        public float j = 1.5f;
        public boolean k = false;

        /* compiled from: TXCVideoEffect.java */
        /* loaded from: classes3.dex */
        public enum a {
            MODE_NONE(-1),
            MODE_ZOOM_IN(0),
            MODE_ZOOM_OUT(1);
            
            public int value;

            a(int i) {
                this.value = i;
            }
        }
    }

    public n(Context context) {
        this.A = null;
        this.A = context;
    }

    public void a(final int i2, final C0085n nVar) {
        a(new Runnable() { // from class: com.tencent.liteav.k.n.1
            @Override // java.lang.Runnable
            public void run() {
                switch (i2) {
                    case 0:
                        n.this.p = (a) nVar;
                        return;
                    case 1:
                        n.this.o = (d) nVar;
                        return;
                    case 2:
                        n.this.m = (l) nVar;
                        return;
                    case 3:
                        n.this.n = (m) nVar;
                        return;
                    case 4:
                        n.this.q = (i) nVar;
                        return;
                    case 5:
                        n.this.r = (f) nVar;
                        return;
                    case 6:
                        n.this.s = (k) nVar;
                        return;
                    case 7:
                        n.this.t = (e) nVar;
                        return;
                    case 8:
                        n.this.u = (h) nVar;
                        return;
                    case 9:
                        n.this.v = (c) nVar;
                        return;
                    case 10:
                        n.this.w = (g) nVar;
                        return;
                    case 11:
                        n.this.x = (j) nVar;
                        return;
                    default:
                        return;
                }
            }
        });
    }

    public int a(b bVar) {
        a(this.y);
        int i2 = bVar.f1247a;
        if (this.p != null) {
            d(bVar.f1248b, bVar.c);
            com.tencent.liteav.k.a aVar = this.d;
            if (aVar != null) {
                aVar.a(this.p);
                i2 = this.d.a(i2);
            }
        }
        if (this.o != null) {
            c(bVar.f1248b, bVar.c);
            com.tencent.liteav.k.c cVar = this.c;
            if (cVar != null) {
                cVar.a(this.o);
                i2 = this.c.a(i2);
            }
        }
        if (this.m != null) {
            a(bVar.f1248b, bVar.c);
            com.tencent.liteav.k.j jVar = this.f1243a;
            if (jVar != null) {
                jVar.a(this.m);
                i2 = this.f1243a.a(i2);
            }
        }
        if (this.n != null) {
            b(bVar.f1248b, bVar.c);
            com.tencent.liteav.k.k kVar = this.f1244b;
            if (kVar != null) {
                kVar.a(this.n);
                i2 = this.f1244b.a(i2);
            }
        }
        if (this.q != null) {
            e(bVar.f1248b, bVar.c);
            com.tencent.liteav.k.h hVar = this.e;
            if (hVar != null) {
                hVar.a(this.q);
                i2 = this.e.a(i2);
            }
        }
        if (this.r != null) {
            f(bVar.f1248b, bVar.c);
            com.tencent.liteav.k.e eVar = this.f;
            if (eVar != null) {
                eVar.a(this.r);
                i2 = this.f.a(i2);
            }
        }
        if (this.s != null) {
            g(bVar.f1248b, bVar.c);
            com.tencent.liteav.k.i iVar = this.g;
            if (iVar != null) {
                iVar.a(this.s);
                i2 = this.g.a(i2);
            }
        }
        if (this.t != null) {
            h(bVar.f1248b, bVar.c);
            com.tencent.liteav.k.d dVar = this.h;
            if (dVar != null) {
                dVar.a(this.t);
                i2 = this.h.a(i2);
            }
        }
        if (this.u != null) {
            i(bVar.f1248b, bVar.c);
            com.tencent.liteav.k.g gVar = this.i;
            if (gVar != null) {
                gVar.a(this.u);
                i2 = this.i.a(i2);
            }
        }
        if (this.v != null) {
            j(bVar.f1248b, bVar.c);
            com.tencent.liteav.k.b bVar2 = this.j;
            if (bVar2 != null) {
                bVar2.a(this.v);
                i2 = this.j.a(i2);
            }
        }
        if (this.w != null) {
            k(bVar.f1248b, bVar.c);
            com.tencent.liteav.e eVar2 = this.k;
            if (eVar2 != null) {
                i2 = eVar2.a(i2);
            }
        }
        if (this.x != null) {
            l(bVar.f1248b, bVar.c);
            com.tencent.liteav.f fVar = this.l;
            if (fVar != null) {
                fVar.a(this.x);
                i2 = this.l.a(i2);
            }
        }
        b();
        return i2;
    }

    private void a(int i2, int i3) {
        if (this.f1243a == null) {
            this.f1243a = new com.tencent.liteav.k.j();
            if (!this.f1243a.a(i2, i3)) {
                TXCLog.e("VideoEffect", "mSpiritOutFilter.init failed");
                return;
            }
        }
        this.f1243a.b(i2, i3);
    }

    private void b(int i2, int i3) {
        if (this.f1244b == null) {
            this.f1244b = new com.tencent.liteav.k.k();
            this.f1244b.a(true);
            if (!this.f1244b.c()) {
                TXCLog.e("VideoEffect", "mSpiritOutFilter.init failed");
                return;
            }
        }
        this.f1244b.a(i2, i3);
    }

    private void c(int i2, int i3) {
        if (this.c == null) {
            this.c = new com.tencent.liteav.k.c();
            this.c.a(true);
            if (!this.c.c()) {
                TXCLog.e("VideoEffect", "mSpiritOutFilter.init failed");
                return;
            }
        }
        this.c.a(i2, i3);
    }

    private void d(int i2, int i3) {
        if (this.d == null) {
            this.d = new com.tencent.liteav.k.a();
            this.d.a(true);
            if (!this.d.c()) {
                TXCLog.e("VideoEffect", "mAnHeiFilter.init failed");
                return;
            }
        }
        this.d.a(i2, i3);
    }

    private void e(int i2, int i3) {
        if (this.e == null) {
            this.e = new com.tencent.liteav.k.h();
            this.e.a(true);
            if (!this.e.c()) {
                TXCLog.e("VideoEffect", "mShadowFilter.init failed");
                return;
            }
        }
        this.e.a(i2, i3);
    }

    private void f(int i2, int i3) {
        if (this.f == null) {
            this.f = new com.tencent.liteav.k.e();
            if (!this.f.a(i2, i3)) {
                TXCLog.e("VideoEffect", "mGhostShadowFilter.init failed");
                return;
            }
        }
        this.f.b(i2, i3);
    }

    private void g(int i2, int i3) {
        if (this.g == null) {
            this.g = new com.tencent.liteav.k.i();
            if (!this.g.a(i2, i3)) {
                TXCLog.e("VideoEffect", "createPhontomFilter.init failed");
                return;
            }
        }
        this.g.b(i2, i3);
    }

    private void h(int i2, int i3) {
        if (this.h == null) {
            this.h = new com.tencent.liteav.k.d();
            this.h.a(true);
            if (!this.h.c()) {
                TXCLog.e("VideoEffect", "createGhostFilter.init failed");
                return;
            }
        }
        this.h.a(i2, i3);
    }

    private void i(int i2, int i3) {
        if (this.i == null) {
            this.i = new com.tencent.liteav.k.g(this.A);
            if (!this.i.a(i2, i3)) {
                TXCLog.e("VideoEffect", "createGhostFilter.init failed");
                return;
            }
        }
        this.i.b(i2, i3);
    }

    private void j(int i2, int i3) {
        if (this.j == null) {
            this.j = new com.tencent.liteav.k.b();
            if (!this.j.a(i2, i3)) {
                TXCLog.e("VideoEffect", "mDiffuseFilter.init failed");
                return;
            }
        }
        this.j.b(i2, i3);
    }

    private void k(int i2, int i3) {
        if (this.k == null) {
            this.k = new com.tencent.liteav.e();
            this.k.a(true);
            if (!this.k.c()) {
                TXCLog.e("VideoEffect", "mDiffuseFilter.init failed");
                return;
            }
        }
        this.k.a(i2, i3);
    }

    private void l(int i2, int i3) {
        if (this.l == null) {
            this.l = new com.tencent.liteav.f();
            this.l.a(true);
            if (!this.l.c()) {
                TXCLog.e("VideoEffect", "mDiffuseFilter.init failed");
                return;
            }
        }
        this.l.a(i2, i3);
    }

    private void b() {
        this.p = null;
        this.o = null;
        this.m = null;
        this.n = null;
        this.q = null;
        this.r = null;
        this.s = null;
        this.t = null;
        this.u = null;
        this.v = null;
        this.w = null;
        this.x = null;
    }

    private void a(Runnable runnable) {
        synchronized (this.y) {
            this.y.add(runnable);
        }
    }

    private void a(Queue<Runnable> queue) {
        while (true) {
            Runnable runnable = null;
            synchronized (queue) {
                if (!queue.isEmpty()) {
                    runnable = queue.poll();
                }
            }
            if (runnable != null) {
                runnable.run();
            } else {
                return;
            }
        }
    }

    public void a() {
        c();
        b();
    }

    private void c() {
        com.tencent.liteav.k.j jVar = this.f1243a;
        if (jVar != null) {
            jVar.a();
            this.f1243a = null;
        }
        com.tencent.liteav.k.k kVar = this.f1244b;
        if (kVar != null) {
            kVar.e();
            this.f1244b = null;
        }
        com.tencent.liteav.k.c cVar = this.c;
        if (cVar != null) {
            cVar.e();
            this.c = null;
        }
        com.tencent.liteav.k.a aVar = this.d;
        if (aVar != null) {
            aVar.e();
            this.d = null;
        }
        com.tencent.liteav.k.h hVar = this.e;
        if (hVar != null) {
            hVar.e();
            this.e = null;
        }
        com.tencent.liteav.k.e eVar = this.f;
        if (eVar != null) {
            eVar.a();
            this.f = null;
        }
        com.tencent.liteav.k.i iVar = this.g;
        if (iVar != null) {
            iVar.a();
            this.g = null;
        }
        com.tencent.liteav.k.d dVar = this.h;
        if (dVar != null) {
            dVar.e();
            this.h = null;
        }
        com.tencent.liteav.k.g gVar = this.i;
        if (gVar != null) {
            gVar.b();
            this.i = null;
        }
        com.tencent.liteav.k.b bVar = this.j;
        if (bVar != null) {
            bVar.a();
            this.j = null;
        }
        com.tencent.liteav.e eVar2 = this.k;
        if (eVar2 != null) {
            eVar2.e();
            this.k = null;
        }
        com.tencent.liteav.f fVar = this.l;
        if (fVar != null) {
            fVar.e();
            this.l = null;
        }
    }
}
