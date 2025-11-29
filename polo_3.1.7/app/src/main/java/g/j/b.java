package g.j;

import g.f.g;
import java.util.NoSuchElementException;

/* compiled from: ProgressionIterators.kt */
/* loaded from: classes2.dex */
public final class b extends g {

    /* renamed from: b  reason: collision with root package name */
    public final int f14601b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f14602c;

    /* renamed from: d  reason: collision with root package name */
    public int f14603d;

    /* renamed from: e  reason: collision with root package name */
    public final int f14604e;

    public b(char c2, char c3, int i2) {
        this.f14604e = i2;
        this.f14601b = c3;
        boolean z = true;
        if (this.f14604e <= 0 ? c2 < c3 : c2 > c3) {
            z = false;
        }
        this.f14602c = z;
        this.f14603d = !this.f14602c ? this.f14601b : c2;
    }

    @Override // g.f.g
    public char a() {
        int i2 = this.f14603d;
        if (i2 != this.f14601b) {
            this.f14603d = this.f14604e + i2;
        } else if (this.f14602c) {
            this.f14602c = false;
        } else {
            throw new NoSuchElementException();
        }
        return (char) i2;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f14602c;
    }
}
