package p509g.p518j;

import java.util.NoSuchElementException;
import p509g.p510f.AbstractC6231s;

/* compiled from: ProgressionIterators.kt */
/* renamed from: g.j.i */
/* loaded from: classes2.dex */
public final class C6247i extends AbstractC6231s {

    /* renamed from: b */
    public final int f20893b;

    /* renamed from: c */
    public boolean f20894c;

    /* renamed from: d */
    public int f20895d;

    /* renamed from: e */
    public final int f20896e;

    public C6247i(int i, int i2, int i3) {
        this.f20896e = i3;
        this.f20893b = i2;
        boolean z = true;
        if (this.f20896e <= 0 ? i < i2 : i > i2) {
            z = false;
        }
        this.f20894c = z;
        this.f20895d = !this.f20894c ? this.f20893b : i;
    }

    @Override // p509g.p510f.AbstractC6231s
    /* renamed from: a */
    public int mo360a() {
        int i = this.f20895d;
        if (i != this.f20893b) {
            this.f20895d = this.f20896e + i;
        } else if (this.f20894c) {
            this.f20894c = false;
        } else {
            throw new NoSuchElementException();
        }
        return i;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f20894c;
    }
}
