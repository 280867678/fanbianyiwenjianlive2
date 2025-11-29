package defpackage;

import java.lang.Comparable;

/* compiled from: Range.java */
/* renamed from: z4  reason: default package */
/* loaded from: classes.dex */
public final class z4<T extends Comparable<? super T>> {
    private T a;
    private T b;

    public z4(T t, T t2) {
        if (t.compareTo(t2) <= 0) {
            this.a = t;
            this.b = t2;
            return;
        }
        throw new IllegalArgumentException("lower must be less than or equal to upper");
    }

    public boolean a(T t) {
        return (t.compareTo(this.a) >= 0) && (t.compareTo(this.b) <= 0);
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z4)) {
            return false;
        }
        z4 z4Var = (z4) obj;
        return this.a.equals(z4Var.a) && this.b.equals(z4Var.b);
    }

    public String toString() {
        return String.format("[%s, %s]", this.a, this.b);
    }
}
