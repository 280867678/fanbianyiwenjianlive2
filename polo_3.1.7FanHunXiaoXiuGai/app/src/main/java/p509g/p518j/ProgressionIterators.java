package p509g.p518j;

import java.util.NoSuchElementException;
import p509g.p510f.Iterators;

/* renamed from: g.j.b */
/* loaded from: classes2.dex */
public final class ProgressionIterators extends Iterators {

    /* renamed from: b */
    public final int f20881b;

    /* renamed from: c */
    public boolean f20882c;

    /* renamed from: d */
    public int f20883d;

    /* renamed from: e */
    public final int f20884e;

    public ProgressionIterators(char c, char c2, int i) {
        this.f20884e = i;
        this.f20881b = c2;
        boolean z = true;
        if (this.f20884e <= 0 ? c < c2 : c > c2) {
            z = false;
        }
        this.f20882c = z;
        this.f20883d = !this.f20882c ? this.f20881b : c;
    }

    @Override // p509g.p510f.Iterators
    /* renamed from: a */
    public char mo367a() {
        int i = this.f20883d;
        if (i != this.f20881b) {
            this.f20883d = this.f20884e + i;
        } else if (this.f20882c) {
            this.f20882c = false;
        } else {
            throw new NoSuchElementException();
        }
        return (char) i;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f20882c;
    }
}
