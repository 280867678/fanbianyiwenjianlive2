package kotlin.ranges;

import java.util.NoSuchElementException;
import kotlin.collections.LongIterator;

/* compiled from: ProgressionIterators.kt */
/* loaded from: classes.dex */
public final class LongProgressionIterator extends LongIterator {

    /* renamed from: a */
    public final long f40651a;

    /* renamed from: b */
    public boolean f40652b;

    /* renamed from: c */
    public long f40653c;

    /* renamed from: d */
    public final long f40654d;

    public LongProgressionIterator(long j, long j2, long j3) {
        this.f40654d = j3;
        this.f40651a = j2;
        boolean z = true;
        if (this.f40654d <= 0 ? j < j2 : j > j2) {
            z = false;
        }
        this.f40652b = z;
        this.f40653c = !this.f40652b ? this.f40651a : j;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f40652b;
    }

    @Override // kotlin.collections.LongIterator
    public long nextLong() {
        long j = this.f40653c;
        if (j != this.f40651a) {
            this.f40653c = this.f40654d + j;
        } else if (this.f40652b) {
            this.f40652b = false;
        } else {
            throw new NoSuchElementException();
        }
        return j;
    }
}
