package d.k;

import d.g.k;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class b extends k {

    /* renamed from: b  reason: collision with root package name */
    public final int f2913b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f2914c;

    /* renamed from: d  reason: collision with root package name */
    public int f2915d;

    /* renamed from: e  reason: collision with root package name */
    public final int f2916e;

    public b(int i, int i2, int i3) {
        this.f2916e = i3;
        this.f2913b = i2;
        boolean z = true;
        if (i3 <= 0 ? i < i2 : i > i2) {
            z = false;
        }
        this.f2914c = z;
        this.f2915d = !z ? i2 : i;
    }

    @Override // d.g.k
    public int a() {
        int i = this.f2915d;
        if (i != this.f2913b) {
            this.f2915d = this.f2916e + i;
        } else if (this.f2914c) {
            this.f2914c = false;
        } else {
            throw new NoSuchElementException();
        }
        return i;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f2914c;
    }
}
