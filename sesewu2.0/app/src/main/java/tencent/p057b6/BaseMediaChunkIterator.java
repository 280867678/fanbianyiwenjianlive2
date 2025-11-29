package tencent.p057b6;

import java.util.NoSuchElementException;

/* renamed from: tencent.b6.c */
/* loaded from: classes.dex */
public abstract class BaseMediaChunkIterator implements MediaChunkIterator {

    /* renamed from: b */
    public final long f5862b;

    /* renamed from: c */
    public final long f5863c;

    /* renamed from: d */
    public long f5864d;

    public BaseMediaChunkIterator(long j, long j2) {
        this.f5862b = j;
        this.f5863c = j2;
        this.f5864d = j - 1;
    }

    /* renamed from: c */
    public final void m9735c() {
        long j = this.f5864d;
        if (j < this.f5862b || j > this.f5863c) {
            throw new NoSuchElementException();
        }
    }

    @Override // tencent.p057b6.MediaChunkIterator
    public boolean next() {
        long j = this.f5864d + 1;
        this.f5864d = j;
        return !(j > this.f5863c);
    }
}
