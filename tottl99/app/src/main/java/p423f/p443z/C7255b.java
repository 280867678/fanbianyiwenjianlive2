package p423f.p443z;

import java.util.NoSuchElementException;
import p423f.p427s.AbstractC7157y;

/* renamed from: f.z.b */
/* loaded from: classes2.dex */
public final class C7255b extends AbstractC7157y {

    /* renamed from: a */
    private final int f26364a;

    /* renamed from: b */
    private boolean f26365b;

    /* renamed from: c */
    private int f26366c;

    /* renamed from: d */
    private final int f26367d;

    public C7255b(int i, int i2, int i3) {
        this.f26367d = i3;
        this.f26364a = i2;
        boolean z = true;
        if (i3 <= 0 ? i < i2 : i > i2) {
            z = false;
        }
        this.f26365b = z;
        this.f26366c = !z ? i2 : i;
    }

    @Override // p423f.p427s.AbstractC7157y
    /* renamed from: b */
    public int mo24980b() {
        int i = this.f26366c;
        if (i != this.f26364a) {
            this.f26366c = this.f26367d + i;
        } else if (!this.f26365b) {
            throw new NoSuchElementException();
        } else {
            this.f26365b = false;
        }
        return i;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f26365b;
    }
}
