package tencent.p765xs;

import java.util.NoSuchElementException;
import tencent.p486os.AbstractC4216g;

/* renamed from: tencent.xs.b */
/* loaded from: classes.dex */
public final class ProgressionIterators extends AbstractC4216g {

    /* renamed from: a */
    public final int f25603a;

    /* renamed from: b */
    public final int f25604b;

    /* renamed from: c */
    public boolean f25605c;

    /* renamed from: d */
    public int f25606d;

    public ProgressionIterators(int i, int i2, int i3) {
        this.f25603a = i3;
        this.f25604b = i2;
        boolean z = true;
        z = false;
        if (i3 <= 0 ? i < i2 : i > i2) {
        }
        this.f25605c = z;
        this.f25606d = !z ? i2 : i;
    }

    @Override // tencent.p486os.AbstractC4216g
    /* renamed from: a */
    public int mo1187a() {
        int i = this.f25606d;
        if (i != this.f25604b) {
            this.f25606d = this.f25603a + i;
        } else if (this.f25605c) {
            this.f25605c = false;
        } else {
            throw new NoSuchElementException();
        }
        return i;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f25605c;
    }
}
