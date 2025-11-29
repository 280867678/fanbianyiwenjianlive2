package p044b.p050d;

import p044b.p045a.AbstractC0808o;

/* renamed from: b.d.b */
/* loaded from: classes.dex */
public final class ProgressionIterators extends AbstractC0808o {

    /* renamed from: a */
    private int f4376a;

    /* renamed from: b */
    private final int f4377b;

    /* renamed from: c */
    private boolean f4378c;

    /* renamed from: d */
    private final int f4379d;

    public ProgressionIterators(int i, int i2, int i3) {
        this.f4379d = i3;
        this.f4376a = i;
        this.f4377b = i2;
        boolean z = true;
        if (this.f4379d <= 0 ? i < i2 : i > i2) {
            z = false;
        }
        this.f4378c = z;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f4378c;
    }

    @Override // p044b.p045a.AbstractC0808o
    /* renamed from: b */
    public int mo21609b() {
        int i = this.f4376a;
        if (i == this.f4377b) {
            this.f4378c = false;
        } else {
            this.f4376a = this.f4379d + i;
        }
        return i;
    }
}
