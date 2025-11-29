package p421f.p441z;

import java.util.NoSuchElementException;
import p421f.p425s.AbstractC7184y;

/* renamed from: f.z.b */
/* loaded from: classes2.dex */
public final class C7282b extends AbstractC7184y {

    /* renamed from: a */
    private final int f29213a;

    /* renamed from: b */
    private boolean f29214b;

    /* renamed from: c */
    private int f29215c;

    /* renamed from: d */
    private final int f29216d;

    public C7282b(int i, int i2, int i3) {
        this.f29216d = i3;
        this.f29213a = i2;
        boolean z = true;
        if (i3 <= 0 ? i < i2 : i > i2) {
            z = false;
        }
        this.f29214b = z;
        this.f29215c = !z ? i2 : i;
    }

    @Override // p421f.p425s.AbstractC7184y
    /* renamed from: b */
    public int mo1815b() {
        int i = this.f29215c;
        if (i != this.f29213a) {
            this.f29215c = this.f29216d + i;
        } else if (!this.f29214b) {
            throw new NoSuchElementException();
        } else {
            this.f29214b = false;
        }
        return i;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f29214b;
    }
}
