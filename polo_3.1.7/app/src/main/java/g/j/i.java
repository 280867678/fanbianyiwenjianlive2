package g.j;

import g.f.s;
import java.util.NoSuchElementException;

/* compiled from: ProgressionIterators.kt */
/* loaded from: classes2.dex */
public final class i extends s {

    /* renamed from: b  reason: collision with root package name */
    public final int f14613b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f14614c;

    /* renamed from: d  reason: collision with root package name */
    public int f14615d;

    /* renamed from: e  reason: collision with root package name */
    public final int f14616e;

    public i(int i2, int i3, int i4) {
        this.f14616e = i4;
        this.f14613b = i3;
        boolean z = true;
        if (this.f14616e <= 0 ? i2 < i3 : i2 > i3) {
            z = false;
        }
        this.f14614c = z;
        this.f14615d = !this.f14614c ? this.f14613b : i2;
    }

    @Override // g.f.s
    public int a() {
        int i2 = this.f14615d;
        if (i2 != this.f14613b) {
            this.f14615d = this.f14616e + i2;
        } else if (this.f14614c) {
            this.f14614c = false;
        } else {
            throw new NoSuchElementException();
        }
        return i2;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f14614c;
    }
}
