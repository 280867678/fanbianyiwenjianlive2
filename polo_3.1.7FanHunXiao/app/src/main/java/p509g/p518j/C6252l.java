package p509g.p518j;

import java.util.NoSuchElementException;
import p509g.p510f.AbstractC6232t;

/* compiled from: ProgressionIterators.kt */
/* renamed from: g.j.l */
/* loaded from: classes2.dex */
public final class C6252l extends AbstractC6232t {

    /* renamed from: b */
    public final long f20902b;

    /* renamed from: c */
    public boolean f20903c;

    /* renamed from: d */
    public long f20904d;

    /* renamed from: e */
    public final long f20905e;

    public C6252l(long j, long j2, long j3) {
        this.f20905e = j3;
        this.f20902b = j2;
        boolean z = true;
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        if (this.f20905e <= 0 ? i < 0 : i > 0) {
            z = false;
        }
        this.f20903c = z;
        this.f20904d = !this.f20903c ? this.f20902b : j;
    }

    @Override // p509g.p510f.AbstractC6232t
    /* renamed from: a */
    public long mo353a() {
        long j = this.f20904d;
        if (j != this.f20902b) {
            this.f20904d = this.f20905e + j;
        } else if (this.f20903c) {
            this.f20903c = false;
        } else {
            throw new NoSuchElementException();
        }
        return j;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f20903c;
    }
}
