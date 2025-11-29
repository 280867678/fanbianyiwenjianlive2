package kotlin.ranges;

import java.util.Iterator;
import kotlin.UInt;
import kotlin.UnsignedUtils;
import kotlin.internal.UProgressionUtil;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.markers.KMarkers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: UIntRange.kt */
/* loaded from: classes.dex */
public class UIntProgression implements Iterable<UInt>, KMarkers {
    @NotNull

    /* renamed from: a */
    public static final Companion f40657a = new Companion(null);

    /* renamed from: b */
    public final int f40658b;

    /* renamed from: c */
    public final int f40659c;

    /* renamed from: d */
    public final int f40660d;

    /* compiled from: UIntRange.kt */
    /* loaded from: classes.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ UIntProgression(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, i3);
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof UIntProgression) {
            if (!isEmpty() || !((UIntProgression) obj).isEmpty()) {
                UIntProgression uIntProgression = (UIntProgression) obj;
                if (!(this.f40658b == uIntProgression.f40658b && this.f40659c == uIntProgression.f40659c && this.f40660d == uIntProgression.f40660d)) {
                }
            }
            return true;
        }
        return false;
    }

    /* renamed from: h */
    public final int m3840h() {
        return this.f40658b;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f40658b * 31) + this.f40659c) * 31) + this.f40660d;
    }

    /* renamed from: i */
    public final int m3839i() {
        return this.f40659c;
    }

    public boolean isEmpty() {
        if (this.f40660d > 0) {
            if (UnsignedUtils.m4323a(this.f40658b, this.f40659c) > 0) {
                return true;
            }
        } else if (UnsignedUtils.m4323a(this.f40658b, this.f40659c) < 0) {
            return true;
        }
        return false;
    }

    @Override // java.lang.Iterable
    @NotNull
    public final Iterator<UInt> iterator() {
        return new UIntProgressionIterator(this.f40658b, this.f40659c, this.f40660d, null);
    }

    @NotNull
    public String toString() {
        int i;
        StringBuilder sb;
        if (this.f40660d > 0) {
            sb = new StringBuilder();
            sb.append(UInt.m4377e(this.f40658b));
            sb.append("..");
            sb.append(UInt.m4377e(this.f40659c));
            sb.append(" step ");
            i = this.f40660d;
        } else {
            sb = new StringBuilder();
            sb.append(UInt.m4377e(this.f40658b));
            sb.append(" downTo ");
            sb.append(UInt.m4377e(this.f40659c));
            sb.append(" step ");
            i = -this.f40660d;
        }
        sb.append(i);
        return sb.toString();
    }

    public UIntProgression(int i, int i2, int i3) {
        if (i3 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        } else if (i3 != Integer.MIN_VALUE) {
            this.f40658b = i;
            this.f40659c = UProgressionUtil.m3984b(i, i2, i3);
            this.f40660d = i3;
        } else {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
    }
}
