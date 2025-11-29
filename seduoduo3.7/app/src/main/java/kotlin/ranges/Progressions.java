package kotlin.ranges;

import java.util.Iterator;
import kotlin.internal.progressionUtil;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMarkers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: kotlin.ranges.CharProgression */
/* loaded from: classes.dex */
public class Progressions implements Iterable<Character>, KMarkers {
    @NotNull

    /* renamed from: a */
    public static final Companion f40621a = new Companion(null);

    /* renamed from: b */
    public final char f40622b;

    /* renamed from: c */
    public final char f40623c;

    /* renamed from: d */
    public final int f40624d;

    /* compiled from: Progressions.kt */
    /* renamed from: kotlin.ranges.CharProgression$Companion */
    /* loaded from: classes.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public Progressions(char c, char c2, int i) {
        if (i == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        } else if (i != Integer.MIN_VALUE) {
            this.f40622b = c;
            this.f40623c = (char) progressionUtil.m3988b((int) c, (int) c2, i);
            this.f40624d = i;
        } else {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof Progressions) {
            if (!isEmpty() || !((Progressions) obj).isEmpty()) {
                Progressions charProgression = (Progressions) obj;
                if (!(this.f40622b == charProgression.f40622b && this.f40623c == charProgression.f40623c && this.f40624d == charProgression.f40624d)) {
                }
            }
            return true;
        }
        return false;
    }

    public final char getFirst() {
        return this.f40622b;
    }

    public final char getLast() {
        return this.f40623c;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f40622b * 31) + this.f40623c) * 31) + this.f40624d;
    }

    public boolean isEmpty() {
        if (this.f40624d > 0) {
            if (Intrinsics.m3936a(this.f40622b, this.f40623c) > 0) {
                return true;
            }
        } else if (Intrinsics.m3936a(this.f40622b, this.f40623c) < 0) {
            return true;
        }
        return false;
    }

    @NotNull
    public String toString() {
        int i;
        StringBuilder sb;
        if (this.f40624d > 0) {
            sb = new StringBuilder();
            sb.append(this.f40622b);
            sb.append("..");
            sb.append(this.f40623c);
            sb.append(" step ");
            i = this.f40624d;
        } else {
            sb = new StringBuilder();
            sb.append(this.f40622b);
            sb.append(" downTo ");
            sb.append(this.f40623c);
            sb.append(" step ");
            i = -this.f40624d;
        }
        sb.append(i);
        return sb.toString();
    }

    @Override // java.lang.Iterable
    @NotNull
    public Iterator<Character> iterator() {
        return new ProgressionIterators(this.f40622b, this.f40623c, this.f40624d);
    }
}
