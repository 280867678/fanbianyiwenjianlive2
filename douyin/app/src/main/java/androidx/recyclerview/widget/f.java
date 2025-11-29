package androidx.recyclerview.widget;

import androidx.annotation.NonNull;

/* compiled from: BatchingListUpdateCallback.java */
/* loaded from: classes.dex */
public class f implements t {
    private static final int t0 = 0;
    private static final int u0 = 1;
    private static final int v0 = 2;
    private static final int w0 = 3;
    final t o0;
    int p0 = 0;
    int q0 = -1;
    int r0 = -1;
    Object s0 = null;

    public f(@NonNull t tVar) {
        this.o0 = tVar;
    }

    public void a() {
        int i = this.p0;
        if (i != 0) {
            if (i == 1) {
                this.o0.b(this.q0, this.r0);
            } else if (i == 2) {
                this.o0.c(this.q0, this.r0);
            } else if (i == 3) {
                this.o0.a(this.q0, this.r0, this.s0);
            }
            this.s0 = null;
            this.p0 = 0;
        }
    }

    @Override // androidx.recyclerview.widget.t
    public void b(int i, int i2) {
        int i3;
        if (this.p0 == 1 && i >= (i3 = this.q0)) {
            int i4 = this.r0;
            if (i <= i3 + i4) {
                this.r0 = i4 + i2;
                this.q0 = Math.min(i, i3);
                return;
            }
        }
        a();
        this.q0 = i;
        this.r0 = i2;
        this.p0 = 1;
    }

    @Override // androidx.recyclerview.widget.t
    public void c(int i, int i2) {
        int i3;
        if (this.p0 != 2 || (i3 = this.q0) < i || i3 > i + i2) {
            a();
            this.q0 = i;
            this.r0 = i2;
            this.p0 = 2;
            return;
        }
        this.r0 += i2;
        this.q0 = i;
    }

    @Override // androidx.recyclerview.widget.t
    public void a(int i, int i2) {
        a();
        this.o0.a(i, i2);
    }

    @Override // androidx.recyclerview.widget.t
    public void a(int i, int i2, Object obj) {
        int i3;
        if (this.p0 == 3) {
            int i4 = this.q0;
            int i5 = this.r0;
            if (i <= i4 + i5 && (i3 = i + i2) >= i4 && this.s0 == obj) {
                this.q0 = Math.min(i, i4);
                this.r0 = Math.max(i5 + i4, i3) - this.q0;
                return;
            }
        }
        a();
        this.q0 = i;
        this.r0 = i2;
        this.s0 = obj;
        this.p0 = 3;
    }
}
