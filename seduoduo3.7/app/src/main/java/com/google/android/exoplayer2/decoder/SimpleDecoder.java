package com.google.android.exoplayer2.decoder;

import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.decoder.DecoderException;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.decoder.OutputBuffer;
import com.google.android.exoplayer2.util.Assertions;
import java.util.ArrayDeque;

/* loaded from: classes.dex */
public abstract class SimpleDecoder<I extends DecoderInputBuffer, O extends OutputBuffer, E extends DecoderException> implements Decoder<I, O, E> {

    /* renamed from: a */
    public final Thread f14866a;

    /* renamed from: b */
    public final Object f14867b = new Object();

    /* renamed from: c */
    public final ArrayDeque<I> f14868c = new ArrayDeque<>();

    /* renamed from: d */
    public final ArrayDeque<O> f14869d = new ArrayDeque<>();

    /* renamed from: e */
    public final I[] f14870e;

    /* renamed from: f */
    public final O[] f14871f;

    /* renamed from: g */
    public int f14872g;

    /* renamed from: h */
    public int f14873h;

    /* renamed from: i */
    public I f14874i;

    /* renamed from: j */
    public E f14875j;

    /* renamed from: k */
    public boolean f14876k;

    /* renamed from: l */
    public boolean f14877l;

    /* renamed from: m */
    public int f14878m;

    public SimpleDecoder(I[] iArr, O[] oArr) {
        this.f14870e = iArr;
        this.f14872g = iArr.length;
        for (int i = 0; i < this.f14872g; i++) {
            this.f14870e[i] = mo26954d();
        }
        this.f14871f = oArr;
        this.f14873h = oArr.length;
        for (int i2 = 0; i2 < this.f14873h; i2++) {
            this.f14871f[i2] = mo26953e();
        }
        this.f14866a = new Thread("ExoPlayer:SimpleDecoder") { // from class: com.google.android.exoplayer2.decoder.SimpleDecoder.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                SimpleDecoder.this.m29566i();
            }
        };
        this.f14866a.start();
    }

    @Nullable
    /* renamed from: a */
    public abstract E mo26957a(I i, O o, boolean z);

    /* renamed from: a */
    public abstract E mo26955a(Throwable th);

    /* renamed from: c */
    public final boolean m29570c() {
        return !this.f14868c.isEmpty() && this.f14873h > 0;
    }

    /* renamed from: d */
    public abstract I mo26954d();

    /* renamed from: e */
    public abstract O mo26953e();

    /* renamed from: f */
    public final boolean m29569f() throws InterruptedException {
        E e;
        synchronized (this.f14867b) {
            while (!this.f14877l && !m29570c()) {
                this.f14867b.wait();
            }
            if (this.f14877l) {
                return false;
            }
            I removeFirst = this.f14868c.removeFirst();
            O[] oArr = this.f14871f;
            int i = this.f14873h - 1;
            this.f14873h = i;
            O o = oArr[i];
            boolean z = this.f14876k;
            this.f14876k = false;
            if (removeFirst.m29593f()) {
                o.m29599b(4);
            } else {
                if (removeFirst.m29595e()) {
                    o.m29599b(Integer.MIN_VALUE);
                }
                try {
                    e = mo26957a(removeFirst, o, z);
                } catch (OutOfMemoryError e2) {
                    e = mo26955a((Throwable) e2);
                } catch (RuntimeException e3) {
                    e = mo26955a((Throwable) e3);
                }
                if (e != null) {
                    synchronized (this.f14867b) {
                        this.f14875j = e;
                    }
                    return false;
                }
            }
            synchronized (this.f14867b) {
                if (this.f14876k) {
                    o.mo25122h();
                } else if (o.m29595e()) {
                    this.f14878m++;
                    o.mo25122h();
                } else {
                    o.f14865c = this.f14878m;
                    this.f14878m = 0;
                    this.f14869d.addLast(o);
                }
                m29572b((SimpleDecoder<I, O, E>) removeFirst);
            }
            return true;
        }
    }

    @Override // com.google.android.exoplayer2.decoder.Decoder
    public final void flush() {
        synchronized (this.f14867b) {
            this.f14876k = true;
            this.f14878m = 0;
            if (this.f14874i != null) {
                m29572b((SimpleDecoder<I, O, E>) this.f14874i);
                this.f14874i = null;
            }
            while (!this.f14868c.isEmpty()) {
                m29572b((SimpleDecoder<I, O, E>) this.f14868c.removeFirst());
            }
            while (!this.f14869d.isEmpty()) {
                this.f14869d.removeFirst().mo25122h();
            }
        }
    }

    /* renamed from: g */
    public final void m29568g() {
        if (m29570c()) {
            this.f14867b.notify();
        }
    }

    /* renamed from: h */
    public final void m29567h() throws DecoderException {
        E e = this.f14875j;
        if (e != null) {
            throw e;
        }
    }

    /* renamed from: i */
    public final void m29566i() {
        do {
            try {
            } catch (InterruptedException e) {
                throw new IllegalStateException(e);
            }
        } while (m29569f());
    }

    @Override // com.google.android.exoplayer2.decoder.Decoder
    @CallSuper
    public void release() {
        synchronized (this.f14867b) {
            this.f14877l = true;
            this.f14867b.notify();
        }
        try {
            this.f14866a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.exoplayer2.decoder.Decoder
    /* renamed from: a */
    public /* bridge */ /* synthetic */ void mo26852a(Object obj) throws DecoderException {
        m29575a((SimpleDecoder<I, O, E>) ((DecoderInputBuffer) obj));
    }

    @Override // com.google.android.exoplayer2.decoder.Decoder
    @Nullable
    /* renamed from: b */
    public final I mo26851b() throws DecoderException {
        I i;
        I i2;
        synchronized (this.f14867b) {
            m29567h();
            Assertions.m25710b(this.f14874i == null);
            if (this.f14872g == 0) {
                i = null;
            } else {
                I[] iArr = this.f14870e;
                int i3 = this.f14872g - 1;
                this.f14872g = i3;
                i = iArr[i3];
            }
            this.f14874i = i;
            i2 = this.f14874i;
        }
        return i2;
    }

    /* renamed from: a */
    public final void m29576a(int i) {
        Assertions.m25710b(this.f14872g == this.f14870e.length);
        for (I i2 : this.f14870e) {
            i2.m29582g(i);
        }
    }

    /* renamed from: a */
    public final void m29575a(I i) throws DecoderException {
        synchronized (this.f14867b) {
            m29567h();
            Assertions.m25714a(i == this.f14874i);
            this.f14868c.addLast(i);
            m29568g();
            this.f14874i = null;
        }
    }

    /* renamed from: b */
    public final void m29572b(I i) {
        i.mo26949c();
        I[] iArr = this.f14870e;
        int i2 = this.f14872g;
        this.f14872g = i2 + 1;
        iArr[i2] = i;
    }

    /* renamed from: b */
    public final void m29571b(O o) {
        o.mo26949c();
        O[] oArr = this.f14871f;
        int i = this.f14873h;
        this.f14873h = i + 1;
        oArr[i] = o;
    }

    @Override // com.google.android.exoplayer2.decoder.Decoder
    @Nullable
    /* renamed from: a */
    public final O mo26857a() throws DecoderException {
        synchronized (this.f14867b) {
            m29567h();
            if (this.f14869d.isEmpty()) {
                return null;
            }
            return this.f14869d.removeFirst();
        }
    }

    @CallSuper
    /* renamed from: a */
    public void m29574a(O o) {
        synchronized (this.f14867b) {
            m29571b((SimpleDecoder<I, O, E>) o);
            m29568g();
        }
    }
}
