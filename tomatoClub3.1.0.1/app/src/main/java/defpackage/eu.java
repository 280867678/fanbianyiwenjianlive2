package defpackage;

import java.util.Iterator;
import kotlin.jvm.internal.f;

/* compiled from: Progressions.kt */
/* renamed from: eu  reason: default package */
/* loaded from: classes2.dex */
public class eu implements Iterable<Integer>, yt {
    public static final a d = new a(null);
    private final int a;
    private final int b;
    private final int c;

    /* compiled from: Progressions.kt */
    /* renamed from: eu$a */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        public final eu a(int i, int i2, int i3) {
            return new eu(i, i2, i3);
        }

        public /* synthetic */ a(f fVar) {
            this();
        }
    }

    public eu(int i, int i2, int i3) {
        if (i3 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        } else if (i3 != Integer.MIN_VALUE) {
            this.a = i;
            this.b = st.b(i, i2, i3);
            this.c = i3;
        } else {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
    }

    public final int a() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (obj instanceof eu) {
            if (!isEmpty() || !((eu) obj).isEmpty()) {
                eu euVar = (eu) obj;
                if (!(this.a == euVar.a && this.b == euVar.b && this.c == euVar.c)) {
                }
            }
            return true;
        }
        return false;
    }

    public final int getFirst() {
        return this.a;
    }

    public final int getLast() {
        return this.b;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.a * 31) + this.b) * 31) + this.c;
    }

    public boolean isEmpty() {
        if (this.c > 0) {
            if (this.a > this.b) {
                return true;
            }
        } else if (this.a < this.b) {
            return true;
        }
        return false;
    }

    public String toString() {
        int i;
        StringBuilder sb;
        if (this.c > 0) {
            sb = new StringBuilder();
            sb.append(this.a);
            sb.append("..");
            sb.append(this.b);
            sb.append(" step ");
            i = this.c;
        } else {
            sb = new StringBuilder();
            sb.append(this.a);
            sb.append(" downTo ");
            sb.append(this.b);
            sb.append(" step ");
            i = -this.c;
        }
        sb.append(i);
        return sb.toString();
    }

    @Override // java.lang.Iterable
    public Iterator<Integer> iterator() {
        return new fu(this.a, this.b, this.c);
    }
}
