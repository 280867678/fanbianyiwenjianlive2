package kotlin.ranges;

import java.util.Iterator;
import kotlin.internal.progressionUtil;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.markers.KMarkers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Progressions.kt */
/* loaded from: classes.dex */
public class IntProgression implements Iterable<Integer>, KMarkers {
    @NotNull

    /* renamed from: a */
    public static final Companion f40637a = new Companion(null);

    /* renamed from: b */
    public final int f40638b;

    /* renamed from: c */
    public final int f40639c;

    /* renamed from: d */
    public final int f40640d;

    /* compiled from: Progressions.kt */
    /* loaded from: classes.dex */
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        /* renamed from: a */
        public final IntProgression m3848a(int i, int i2, int i3) {
            return new IntProgression(i, i2, i3);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public IntProgression(int i, int i2, int i3) {
        if (i3 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        } else if (i3 != Integer.MIN_VALUE) {
            this.f40638b = i;
            this.f40639c = progressionUtil.m3988b(i, i2, i3);
            this.f40640d = i3;
        } else {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof IntProgression) {
            if (!isEmpty() || !((IntProgression) obj).isEmpty()) {
                IntProgression intProgression = (IntProgression) obj;
                if (!(this.f40638b == intProgression.f40638b && this.f40639c == intProgression.f40639c && this.f40640d == intProgression.f40640d)) {
                }
            }
            return true;
        }
        return false;
    }

    public final int getFirst() {
        return this.f40638b;
    }

    public final int getLast() {
        return this.f40639c;
    }

    /* renamed from: h */
    public final int m3849h() {
        return this.f40640d;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f40638b * 31) + this.f40639c) * 31) + this.f40640d;
    }

    public boolean isEmpty() {
        if (this.f40640d > 0) {
            if (this.f40638b > this.f40639c) {
                return true;
            }
        } else if (this.f40638b < this.f40639c) {
            return true;
        }
        return false;
    }

    @NotNull
    public String toString() {
        int i;
        StringBuilder sb;
        if (this.f40640d > 0) {
            sb = new StringBuilder();
            sb.append(this.f40638b);
            sb.append("..");
            sb.append(this.f40639c);
            sb.append(" step ");
            i = this.f40640d;
        } else {
            sb = new StringBuilder();
            sb.append(this.f40638b);
            sb.append(" downTo ");
            sb.append(this.f40639c);
            sb.append(" step ");
            i = -this.f40640d;
        }
        sb.append(i);
        return sb.toString();
    }

    @Override // java.lang.Iterable
    @NotNull
    public Iterator<Integer> iterator() {
        return new IntProgressionIterator(this.f40638b, this.f40639c, this.f40640d);
    }
}
