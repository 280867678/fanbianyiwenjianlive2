package p426f.p446z;

import java.util.NoSuchElementException;
import p426f.p430s.AbstractC7526y;

/* renamed from: f.z.b */
/* loaded from: classes2.dex */
public final class C7625b extends AbstractC7526y {

    /* renamed from: a */
    private final int f29972a;

    /* renamed from: b */
    private boolean f29973b;

    /* renamed from: c */
    private int f29974c;

    /* renamed from: d */
    private final int f29975d;

    public C7625b(int i, int i2, int i3) {
        this.f29975d = i3;
        this.f29972a = i2;
        boolean z = true;
        if (i3 <= 0 ? i < i2 : i > i2) {
            z = false;
        }
        this.f29973b = z;
        this.f29974c = !z ? i2 : i;
    }

    @Override // p426f.p430s.AbstractC7526y
    /* renamed from: b */
    public int mo1932b() {
        int i = this.f29974c;
        if (i != this.f29972a) {
            this.f29974c = this.f29975d + i;
        } else if (!this.f29973b) {
            throw new NoSuchElementException();
        } else {
            this.f29973b = false;
        }
        return i;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f29973b;
    }
}
