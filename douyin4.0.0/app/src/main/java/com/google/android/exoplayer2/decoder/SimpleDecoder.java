package com.google.android.exoplayer2.decoder;

import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.decoder.OutputBuffer;
import com.google.android.exoplayer2.util.Assertions;
import java.lang.Exception;
import java.util.ArrayDeque;

/* renamed from: com.google.android.exoplayer2.decoder.f */
/* loaded from: classes.dex */
public abstract class SimpleDecoder<I extends DecoderInputBuffer, O extends OutputBuffer, E extends Exception> implements Decoder<I, O, E> {

    /* renamed from: a */
    private final Thread f15722a;

    /* renamed from: b */
    private final Object f15723b = new Object();

    /* renamed from: c */
    private final ArrayDeque<I> f15724c = new ArrayDeque<>();

    /* renamed from: d */
    private final ArrayDeque<O> f15725d = new ArrayDeque<>();

    /* renamed from: e */
    private final I[] f15726e;

    /* renamed from: f */
    private final O[] f15727f;

    /* renamed from: g */
    private int f15728g;

    /* renamed from: h */
    private int f15729h;

    /* renamed from: i */
    private I f15730i;

    /* renamed from: j */
    private E f15731j;

    /* renamed from: k */
    private boolean f15732k;

    /* renamed from: l */
    private boolean f15733l;

    /* renamed from: m */
    private int f15734m;

    /* renamed from: a */
    protected abstract E mo23907a(I i, O o, boolean z);

    /* renamed from: a */
    protected abstract E mo23903a(Throwable th);

    /* renamed from: h */
    protected abstract I mo23901h();

    /* renamed from: i */
    protected abstract O mo23900i();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.exoplayer2.decoder.Decoder
    /* renamed from: a */
    public /* bridge */ /* synthetic */ void mo23824a(Object obj) throws Exception {
        m25980a((SimpleDecoder<I, O, E>) ((DecoderInputBuffer) obj));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public SimpleDecoder(I[] iArr, O[] oArr) {
        this.f15726e = iArr;
        this.f15728g = iArr.length;
        for (int i = 0; i < this.f15728g; i++) {
            this.f15726e[i] = mo23901h();
        }
        this.f15727f = oArr;
        this.f15729h = oArr.length;
        for (int i2 = 0; i2 < this.f15729h; i2++) {
            this.f15727f[i2] = mo23900i();
        }
        this.f15722a = new Thread() { // from class: com.google.android.exoplayer2.decoder.f.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                SimpleDecoder.this.m25972l();
            }
        };
        this.f15722a.start();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final void m25981a(int i) {
        Assertions.m22985b(this.f15728g == this.f15726e.length);
        for (I i2 : this.f15726e) {
            i2.m26001e(i);
        }
    }

    /* renamed from: f */
    public final I mo23823b() throws Exception {
        I i;
        I i2;
        synchronized (this.f15723b) {
            m25974j();
            Assertions.m22985b(this.f15730i == null);
            if (this.f15728g == 0) {
                i = null;
            } else {
                I[] iArr = this.f15726e;
                int i3 = this.f15728g - 1;
                this.f15728g = i3;
                i = iArr[i3];
            }
            this.f15730i = i;
            i2 = this.f15730i;
        }
        return i2;
    }

    /* renamed from: a */
    public final void m25980a(I i) throws Exception {
        synchronized (this.f15723b) {
            m25974j();
            Assertions.m22987a(i == this.f15730i);
            this.f15724c.addLast(i);
            m25973k();
            this.f15730i = null;
        }
    }

    /* renamed from: g */
    public final O mo23821c() throws Exception {
        synchronized (this.f15723b) {
            m25974j();
            if (this.f15725d.isEmpty()) {
                return null;
            }
            return this.f15725d.removeFirst();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo23906a(O o) {
        synchronized (this.f15723b) {
            m25977b((SimpleDecoder<I, O, E>) o);
            m25973k();
        }
    }

    @Override // com.google.android.exoplayer2.decoder.Decoder
    /* renamed from: d */
    public final void mo23820d() {
        synchronized (this.f15723b) {
            this.f15732k = true;
            this.f15734m = 0;
            if (this.f15730i != null) {
                m25978b((SimpleDecoder<I, O, E>) this.f15730i);
                this.f15730i = null;
            }
            while (!this.f15724c.isEmpty()) {
                m25978b((SimpleDecoder<I, O, E>) this.f15724c.removeFirst());
            }
            while (!this.f15725d.isEmpty()) {
                m25977b((SimpleDecoder<I, O, E>) this.f15725d.removeFirst());
            }
        }
    }

    @Override // com.google.android.exoplayer2.decoder.Decoder
    /* renamed from: e */
    public void mo23819e() {
        synchronized (this.f15723b) {
            this.f15733l = true;
            this.f15723b.notify();
        }
        try {
            this.f15722a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    /* renamed from: j */
    private void m25974j() throws Exception {
        E e = this.f15731j;
        if (e != null) {
            throw e;
        }
    }

    /* renamed from: k */
    private void m25973k() {
        if (m25970n()) {
            this.f15723b.notify();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public void m25972l() {
        do {
            try {
            } catch (InterruptedException e) {
                throw new IllegalStateException(e);
            }
        } while (m25971m());
    }

    /* renamed from: m */
    private boolean m25971m() throws InterruptedException {
        synchronized (this.f15723b) {
            while (!this.f15733l && !m25970n()) {
                this.f15723b.wait();
            }
            if (this.f15733l) {
                return false;
            }
            I removeFirst = this.f15724c.removeFirst();
            O[] oArr = this.f15727f;
            int i = this.f15729h - 1;
            this.f15729h = i;
            O o = oArr[i];
            boolean z = this.f15732k;
            this.f15732k = false;
            if (removeFirst.m25995c()) {
                o.m25996b(4);
            } else {
                if (removeFirst.m25990j_()) {
                    o.m25996b(Integer.MIN_VALUE);
                }
                try {
                    this.f15731j = mo23907a(removeFirst, o, z);
                } catch (OutOfMemoryError e) {
                    this.f15731j = mo23903a((Throwable) e);
                } catch (RuntimeException e2) {
                    this.f15731j = mo23903a((Throwable) e2);
                }
                if (this.f15731j != null) {
                    synchronized (this.f15723b) {
                    }
                    return false;
                }
            }
            synchronized (this.f15723b) {
                if (this.f15732k) {
                    m25977b((SimpleDecoder<I, O, E>) o);
                } else if (o.m25990j_()) {
                    this.f15734m++;
                    m25977b((SimpleDecoder<I, O, E>) o);
                } else {
                    o.f15721b = this.f15734m;
                    this.f15734m = 0;
                    this.f15725d.addLast(o);
                }
                m25978b((SimpleDecoder<I, O, E>) removeFirst);
            }
            return true;
        }
    }

    /* renamed from: n */
    private boolean m25970n() {
        return !this.f15724c.isEmpty() && this.f15729h > 0;
    }

    /* renamed from: b */
    private void m25978b(I i) {
        i.mo23761a();
        I[] iArr = this.f15726e;
        int i2 = this.f15728g;
        this.f15728g = i2 + 1;
        iArr[i2] = i;
    }

    /* renamed from: b */
    private void m25977b(O o) {
        o.mo23761a();
        O[] oArr = this.f15727f;
        int i = this.f15729h;
        this.f15729h = i + 1;
        oArr[i] = o;
    }
}
