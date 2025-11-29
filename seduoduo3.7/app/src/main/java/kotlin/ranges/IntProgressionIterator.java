package kotlin.ranges;

import java.util.NoSuchElementException;
import kotlin.collections.IntIterator;

/* compiled from: ProgressionIterators.kt */
/* loaded from: classes.dex */
public final class IntProgressionIterator extends IntIterator {

    /* renamed from: a */
    public final int f40641a;

    /* renamed from: b */
    public boolean f40642b;

    /* renamed from: c */
    public int f40643c;

    /* renamed from: d */
    public final int f40644d;

    public IntProgressionIterator(int i, int i2, int i3) {
        this.f40644d = i3;
        this.f40641a = i2;
        boolean z = true;
        if (this.f40644d <= 0 ? i < i2 : i > i2) {
            z = false;
        }
        this.f40642b = z;
        this.f40643c = !this.f40642b ? this.f40641a : i;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f40642b;
    }

    @Override // kotlin.collections.IntIterator
    public int nextInt() {
        int i = this.f40643c;
        if (i != this.f40641a) {
            this.f40643c = this.f40644d + i;
        } else if (this.f40642b) {
            this.f40642b = false;
        } else {
            throw new NoSuchElementException();
        }
        return i;
    }
}
