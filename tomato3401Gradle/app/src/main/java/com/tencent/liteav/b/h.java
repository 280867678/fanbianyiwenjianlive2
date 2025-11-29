package com.tencent.liteav.b;

import android.annotation.TargetApi;
import android.media.MediaFormat;
import android.util.LongSparseArray;
import android.view.Surface;
import com.tencent.liteav.b.a;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.d.e;
import com.tencent.liteav.g.f;
import java.io.IOException;
import java.util.LinkedList;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: TXReaderLone.java */
@TargetApi(16)
/* loaded from: classes3.dex */
public class h {
    private Surface f;
    private a.AbstractC0072a g;
    private g i;
    private f j;
    private e k;
    private e l;
    private ArrayBlockingQueue<e> m;
    private ArrayBlockingQueue<e> n;
    private com.tencent.liteav.g.e h = new com.tencent.liteav.g.e();

    /* renamed from: a  reason: collision with root package name */
    private LongSparseArray<e> f769a = new LongSparseArray<>();

    /* renamed from: b  reason: collision with root package name */
    private LongSparseArray<e> f770b = new LongSparseArray<>();
    private AtomicBoolean c = new AtomicBoolean(false);
    private AtomicBoolean d = new AtomicBoolean(false);
    private LinkedList<e> e = new LinkedList<>();

    public h() {
        this.e.clear();
    }

    public int a(String str) {
        int i;
        try {
            i = this.h.a(str);
        } catch (IOException e) {
            e.printStackTrace();
            i = 0;
        }
        if (i < 0) {
            return i;
        }
        return 0;
    }

    public void a(Surface surface) {
        this.f = surface;
    }

    public MediaFormat a() {
        return this.h.m();
    }

    public int b() {
        return this.h.b();
    }

    public int c() {
        return this.h.c();
    }

    public int d() {
        return this.h.e();
    }

    public int e() {
        MediaFormat m = this.h.m();
        if (m.containsKey("sample-rate")) {
            return m.getInteger("sample-rate");
        }
        return 0;
    }

    public int f() {
        MediaFormat m = this.h.m();
        if (m.containsKey("max-input-size")) {
            return m.getInteger("max-input-size");
        }
        return 0;
    }

    public void a(a.AbstractC0072a aVar) {
        this.g = aVar;
    }

    public void g() {
        this.i = new g();
        this.j = new f();
        MediaFormat m = this.h.m();
        this.j.a(m);
        this.j.a(m, (Surface) null);
        this.j.a();
        this.i.a(this.h.l());
        this.i.a(this.h.l(), this.f);
        this.i.a();
    }

    public void h() {
        f fVar = this.j;
        if (fVar != null) {
            fVar.b();
        }
        g gVar = this.i;
        if (gVar != null) {
            gVar.b();
        }
        LinkedList<e> linkedList = this.e;
        if (linkedList != null) {
            linkedList.clear();
        }
        LongSparseArray<e> longSparseArray = this.f770b;
        if (longSparseArray != null) {
            longSparseArray.clear();
        }
        LongSparseArray<e> longSparseArray2 = this.f769a;
        if (longSparseArray2 != null) {
            longSparseArray2.clear();
        }
        this.h.o();
        this.c.compareAndSet(true, false);
        this.d.compareAndSet(true, false);
    }

    public void i() throws InterruptedException {
        j();
        k();
        l();
        m();
    }

    private void j() throws InterruptedException {
        if (this.c.get()) {
            TXCLog.d("TXReaderLone", "mReadVideoEOF, ignore");
            return;
        }
        e c = this.i.c();
        if (c != null) {
            e a2 = this.h.a(c);
            if (this.h.c(a2)) {
                this.c.compareAndSet(false, true);
                TXCLog.i("TXReaderLone", "==TXReaderLone Read Video End===");
            }
            this.f770b.put(a2.e(), a2);
            this.i.a(a2);
        }
    }

    private void k() throws InterruptedException {
        e c;
        if (!this.d.get() && (c = this.j.c()) != null) {
            e b2 = this.h.b(c);
            if (this.h.d(b2)) {
                this.d.compareAndSet(false, true);
                TXCLog.i("TXReaderLone", "==TXReaderLone Read Audio End===");
            }
            this.f769a.put(b2.e(), b2);
            this.j.a(b2);
        }
    }

    private void l() {
        if (this.e.size() == 0) {
            ArrayBlockingQueue<e> arrayBlockingQueue = this.m;
            if (arrayBlockingQueue == null || arrayBlockingQueue.size() <= 0) {
                e d = this.i.d();
                if (d != null && d.o() != null) {
                    if (this.k == null) {
                        this.k = d;
                    }
                    e eVar = this.f770b.get(d.e());
                    if (eVar != null) {
                        d = this.i.a(eVar, d);
                    }
                    if ((d.o().flags & 4) != 0) {
                        TXCLog.i("TXReaderLone", "==TXReaderLone Decode Video End===");
                    }
                    this.e.add(d);
                } else {
                    return;
                }
            } else {
                TXCLog.d("TXReaderLone", "decodeVideoFrame, ignore because mVideoBlockingQueue.size() = " + this.m.size());
                return;
            }
        }
        if (this.e.size() > 0) {
            e eVar2 = this.e.get(0);
            if (this.k == null) {
                this.k = eVar2;
            }
            a.AbstractC0072a aVar = this.g;
            if (aVar != null) {
                aVar.b(eVar2);
            }
            if (!this.e.isEmpty() && this.e.size() > 0) {
                this.e.remove(0);
            }
            this.k = eVar2;
        }
    }

    private void m() {
        ArrayBlockingQueue<e> arrayBlockingQueue = this.n;
        if (arrayBlockingQueue == null || arrayBlockingQueue.size() <= 9) {
            e d = this.j.d();
            if (d != null && d.o() != null) {
                e eVar = this.f769a.get(d.e());
                e a2 = eVar != null ? this.j.a(eVar, d) : d;
                if (a2 == null) {
                    TXCLog.e("TXReaderLone", "decodeAudioFrame, fixFrame is null, sampleTime = " + d.e());
                    return;
                }
                if ((a2.o().flags & 4) != 0) {
                    TXCLog.i("TXReaderLone", "==TXReaderLone Decode Audio End===");
                }
                if (this.l == null) {
                    this.l = d;
                }
                a.AbstractC0072a aVar = this.g;
                if (aVar != null) {
                    aVar.a(a2);
                }
                this.l = a2;
                return;
            }
            return;
        }
        TXCLog.d("TXReaderLone", "decodeAudioFrame, ignore because mAudioBlockingQueue size = " + this.n.size());
    }

    public void a(ArrayBlockingQueue<e> arrayBlockingQueue) {
        this.m = arrayBlockingQueue;
    }

    public void b(ArrayBlockingQueue<e> arrayBlockingQueue) {
        this.n = arrayBlockingQueue;
    }
}
