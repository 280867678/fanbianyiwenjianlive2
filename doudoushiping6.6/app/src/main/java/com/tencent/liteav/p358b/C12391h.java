package com.tencent.liteav.p358b;

import android.annotation.TargetApi;
import android.media.MediaFormat;
import android.util.LongSparseArray;
import android.view.Surface;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.p358b.C12368a;
import com.tencent.liteav.p373d.C12586e;
import com.tencent.liteav.p376g.C12703e;
import com.tencent.liteav.p376g.C12704f;
import java.io.IOException;
import java.util.LinkedList;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;

@TargetApi(16)
/* renamed from: com.tencent.liteav.b.h */
/* loaded from: classes5.dex */
public class C12391h {

    /* renamed from: f */
    private Surface f42265f;

    /* renamed from: g */
    private C12368a.AbstractC12369a f42266g;

    /* renamed from: i */
    private C12390g f42268i;

    /* renamed from: j */
    private C12704f f42269j;

    /* renamed from: k */
    private C12586e f42270k;

    /* renamed from: l */
    private C12586e f42271l;

    /* renamed from: m */
    private ArrayBlockingQueue<C12586e> f42272m;

    /* renamed from: n */
    private ArrayBlockingQueue<C12586e> f42273n;

    /* renamed from: h */
    private C12703e f42267h = new C12703e();

    /* renamed from: a */
    private LongSparseArray<C12586e> f42260a = new LongSparseArray<>();

    /* renamed from: b */
    private LongSparseArray<C12586e> f42261b = new LongSparseArray<>();

    /* renamed from: c */
    private AtomicBoolean f42262c = new AtomicBoolean(false);

    /* renamed from: d */
    private AtomicBoolean f42263d = new AtomicBoolean(false);

    /* renamed from: e */
    private LinkedList<C12586e> f42264e = new LinkedList<>();

    public C12391h() {
        this.f42264e.clear();
    }

    /* renamed from: a */
    public int m30228a(String str) {
        int i;
        try {
            i = this.f42267h.m28746a(str);
        } catch (IOException e) {
            e.printStackTrace();
            i = 0;
        }
        if (i < 0) {
            return i;
        }
        return 0;
    }

    /* renamed from: a */
    public void m30230a(Surface surface) {
        this.f42265f = surface;
    }

    /* renamed from: a */
    public MediaFormat m30231a() {
        return this.f42267h.m28729m();
    }

    /* renamed from: b */
    public int m30226b() {
        return this.f42267h.m28745b();
    }

    /* renamed from: c */
    public int m30224c() {
        return this.f42267h.m28742c();
    }

    /* renamed from: d */
    public int m30223d() {
        return this.f42267h.m28737e();
    }

    /* renamed from: e */
    public int m30222e() {
        MediaFormat m = this.f42267h.m28729m();
        if (m.containsKey("sample-rate")) {
            return m.getInteger("sample-rate");
        }
        return 0;
    }

    /* renamed from: f */
    public int m30221f() {
        MediaFormat m = this.f42267h.m28729m();
        if (m.containsKey("max-input-size")) {
            return m.getInteger("max-input-size");
        }
        return 0;
    }

    /* renamed from: a */
    public void m30229a(C12368a.AbstractC12369a aVar) {
        this.f42266g = aVar;
    }

    /* renamed from: g */
    public void m30220g() {
        this.f42268i = new C12390g();
        this.f42269j = new C12704f();
        MediaFormat m = this.f42267h.m28729m();
        this.f42269j.mo27470a(m);
        this.f42269j.mo27469a(m, (Surface) null);
        this.f42269j.mo27471a();
        this.f42268i.mo27470a(this.f42267h.m28730l());
        this.f42268i.mo27469a(this.f42267h.m28730l(), this.f42265f);
        this.f42268i.mo27471a();
    }

    /* renamed from: h */
    public void m30219h() {
        C12704f fVar = this.f42269j;
        if (fVar != null) {
            fVar.mo27465b();
        }
        C12390g gVar = this.f42268i;
        if (gVar != null) {
            gVar.mo27465b();
        }
        LinkedList<C12586e> linkedList = this.f42264e;
        if (linkedList != null) {
            linkedList.clear();
        }
        LongSparseArray<C12586e> longSparseArray = this.f42261b;
        if (longSparseArray != null) {
            longSparseArray.clear();
        }
        LongSparseArray<C12586e> longSparseArray2 = this.f42260a;
        if (longSparseArray2 != null) {
            longSparseArray2.clear();
        }
        this.f42267h.m28727o();
        this.f42262c.compareAndSet(true, false);
        this.f42263d.compareAndSet(true, false);
    }

    /* renamed from: i */
    public void m30218i() throws InterruptedException {
        m30217j();
        m30216k();
        m30215l();
        m30214m();
    }

    /* renamed from: j */
    private void m30217j() throws InterruptedException {
        if (this.f42262c.get()) {
            TXCLog.m29917d("TXReaderLone", "mReadVideoEOF, ignore");
            return;
        }
        C12586e c = this.f42268i.mo27463c();
        if (c != null) {
            C12586e a = this.f42267h.m28747a(c);
            if (this.f42267h.m28740c(a)) {
                this.f42262c.compareAndSet(false, true);
                TXCLog.m29915i("TXReaderLone", "==TXReaderLone Read Video End===");
            }
            this.f42261b.put(a.m29331e(), a);
            this.f42268i.mo27468a(a);
        }
    }

    /* renamed from: k */
    private void m30216k() throws InterruptedException {
        C12586e c;
        if (!this.f42263d.get() && (c = this.f42269j.mo27463c()) != null) {
            C12586e b = this.f42267h.m28743b(c);
            if (this.f42267h.m28738d(b)) {
                this.f42263d.compareAndSet(false, true);
                TXCLog.m29915i("TXReaderLone", "==TXReaderLone Read Audio End===");
            }
            this.f42260a.put(b.m29331e(), b);
            this.f42269j.mo27468a(b);
        }
    }

    /* renamed from: l */
    private void m30215l() {
        if (this.f42264e.size() == 0) {
            ArrayBlockingQueue<C12586e> arrayBlockingQueue = this.f42272m;
            if (arrayBlockingQueue == null || arrayBlockingQueue.size() <= 0) {
                C12586e d = this.f42268i.mo27462d();
                if (d != null && d.m29312o() != null) {
                    if (this.f42270k == null) {
                        this.f42270k = d;
                    }
                    C12586e eVar = this.f42261b.get(d.m29331e());
                    if (eVar != null) {
                        d = this.f42268i.m30232a(eVar, d);
                    }
                    if ((d.m29312o().flags & 4) != 0) {
                        TXCLog.m29915i("TXReaderLone", "==TXReaderLone Decode Video End===");
                    }
                    this.f42264e.add(d);
                } else {
                    return;
                }
            } else {
                TXCLog.m29917d("TXReaderLone", "decodeVideoFrame, ignore because mVideoBlockingQueue.size() = " + this.f42272m.size());
                return;
            }
        }
        if (this.f42264e.size() > 0) {
            C12586e eVar2 = this.f42264e.get(0);
            if (this.f42270k == null) {
                this.f42270k = eVar2;
            }
            C12368a.AbstractC12369a aVar = this.f42266g;
            if (aVar != null) {
                aVar.mo30280b(eVar2);
            }
            if (!this.f42264e.isEmpty() && this.f42264e.size() > 0) {
                this.f42264e.remove(0);
            }
            this.f42270k = eVar2;
        }
    }

    /* renamed from: m */
    private void m30214m() {
        ArrayBlockingQueue<C12586e> arrayBlockingQueue = this.f42273n;
        if (arrayBlockingQueue == null || arrayBlockingQueue.size() <= 9) {
            C12586e d = this.f42269j.mo27462d();
            if (d != null && d.m29312o() != null) {
                C12586e eVar = this.f42260a.get(d.m29331e());
                C12586e a = eVar != null ? this.f42269j.m28722a(eVar, d) : d;
                if (a == null) {
                    TXCLog.m29916e("TXReaderLone", "decodeAudioFrame, fixFrame is null, sampleTime = " + d.m29331e());
                    return;
                }
                if ((a.m29312o().flags & 4) != 0) {
                    TXCLog.m29915i("TXReaderLone", "==TXReaderLone Decode Audio End===");
                }
                if (this.f42271l == null) {
                    this.f42271l = d;
                }
                C12368a.AbstractC12369a aVar = this.f42266g;
                if (aVar != null) {
                    aVar.mo30281a(a);
                }
                this.f42271l = a;
                return;
            }
            return;
        }
        TXCLog.m29917d("TXReaderLone", "decodeAudioFrame, ignore because mAudioBlockingQueue size = " + this.f42273n.size());
    }

    /* renamed from: a */
    public void m30227a(ArrayBlockingQueue<C12586e> arrayBlockingQueue) {
        this.f42272m = arrayBlockingQueue;
    }

    /* renamed from: b */
    public void m30225b(ArrayBlockingQueue<C12586e> arrayBlockingQueue) {
        this.f42273n = arrayBlockingQueue;
    }
}
