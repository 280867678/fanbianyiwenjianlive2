package kotlin.ranges;

import java.util.Iterator;
import kotlin.internal.progressionUtil;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.markers.KMarkers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Progressions.kt */
/* loaded from: classes.dex */
public class LongProgression implements Iterable<Long>, KMarkers {
    @NotNull

    /* renamed from: a */
    public static final Companion f40647a = new Companion(null);

    /* renamed from: b */
    public final long f40648b;

    /* renamed from: c */
    public final long f40649c;

    /* renamed from: d */
    public final long f40650d;

    /* compiled from: Progressions.kt */
    /* loaded from: classes.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public LongProgression(long j, long j2, long j3) {
        if (j3 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        } else if (j3 != Long.MIN_VALUE) {
            this.f40648b = j;
            this.f40649c = progressionUtil.m3987b(j, j2, j3);
            this.f40650d = j3;
        } else {
            throw new IllegalArgumentException("Step must be greater than Long.MIN_VALUE to avoid overflow on negation.");
        }
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof LongProgression) {
            if (!isEmpty() || !((LongProgression) obj).isEmpty()) {
                LongProgression longProgression = (LongProgression) obj;
                if (!(this.f40648b == longProgression.f40648b && this.f40649c == longProgression.f40649c && this.f40650d == longProgression.f40650d)) {
                }
            }
            return true;
        }
        return false;
    }

    public final long getFirst() {
        return this.f40648b;
    }

    public final long getLast() {
        return this.f40649c;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        long j = 31;
        long j2 = this.f40648b;
        long j3 = this.f40649c;
        long j4 = j * (((j2 ^ (j2 >>> 32)) * j) + (j3 ^ (j3 >>> 32)));
        long j5 = this.f40650d;
        return (int) (j4 + (j5 ^ (j5 >>> 32)));
    }

    public boolean isEmpty() {
        if (this.f40650d > 0) {
            if (this.f40648b > this.f40649c) {
                return true;
            }
        } else if (this.f40648b < this.f40649c) {
            return true;
        }
        return false;
    }

    @NotNull
    public String toString() {
        long j;
        StringBuilder sb;
        if (this.f40650d > 0) {
            sb = new StringBuilder();
            sb.append(this.f40648b);
            sb.append("..");
            sb.append(this.f40649c);
            sb.append(" step ");
            j = this.f40650d;
        } else {
            sb = new StringBuilder();
            sb.append(this.f40648b);
            sb.append(" downTo ");
            sb.append(this.f40649c);
            sb.append(" step ");
            j = -this.f40650d;
        }
        sb.append(j);
        return sb.toString();
    }

    @Override // java.lang.Iterable
    @NotNull
    public Iterator<Long> iterator() {
        return new LongProgressionIterator(this.f40648b, this.f40649c, this.f40650d);
    }
}
