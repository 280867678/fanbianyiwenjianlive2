package kotlin.ranges;

import java.util.Iterator;
import kotlin.ULong;
import kotlin.UnsignedUtils;
import kotlin.internal.UProgressionUtil;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.markers.KMarkers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ULongRange.kt */
/* loaded from: classes.dex */
public class ULongProgression implements Iterable<ULong>, KMarkers {
    @NotNull

    /* renamed from: a */
    public static final Companion f40667a = new Companion(null);

    /* renamed from: b */
    public final long f40668b;

    /* renamed from: c */
    public final long f40669c;

    /* renamed from: d */
    public final long f40670d;

    /* compiled from: ULongRange.kt */
    /* loaded from: classes.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ ULongProgression(long j, long j2, long j3, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, j3);
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof ULongProgression) {
            if (!isEmpty() || !((ULongProgression) obj).isEmpty()) {
                ULongProgression uLongProgression = (ULongProgression) obj;
                if (!(this.f40668b == uLongProgression.f40668b && this.f40669c == uLongProgression.f40669c && this.f40670d == uLongProgression.f40670d)) {
                }
            }
            return true;
        }
        return false;
    }

    /* renamed from: h */
    public final long m3835h() {
        return this.f40668b;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        long j = this.f40668b;
        long j2 = j >>> 32;
        ULong.m4359c(j2);
        long j3 = j ^ j2;
        ULong.m4359c(j3);
        long j4 = this.f40669c;
        long j5 = j4 >>> 32;
        ULong.m4359c(j5);
        long j6 = j4 ^ j5;
        ULong.m4359c(j6);
        long j7 = this.f40670d;
        return ((int) (j7 ^ (j7 >>> 32))) + (((((int) j3) * 31) + ((int) j6)) * 31);
    }

    /* renamed from: i */
    public final long m3834i() {
        return this.f40669c;
    }

    public boolean isEmpty() {
        if (this.f40670d > 0) {
            if (UnsignedUtils.m4320a(this.f40668b, this.f40669c) > 0) {
                return true;
            }
        } else if (UnsignedUtils.m4320a(this.f40668b, this.f40669c) < 0) {
            return true;
        }
        return false;
    }

    @Override // java.lang.Iterable
    @NotNull
    public final Iterator<ULong> iterator() {
        return new ULongProgressionIterator(this.f40668b, this.f40669c, this.f40670d, null);
    }

    @NotNull
    public String toString() {
        long j;
        StringBuilder sb;
        if (this.f40670d > 0) {
            sb = new StringBuilder();
            sb.append(ULong.m4357e(this.f40668b));
            sb.append("..");
            sb.append(ULong.m4357e(this.f40669c));
            sb.append(" step ");
            j = this.f40670d;
        } else {
            sb = new StringBuilder();
            sb.append(ULong.m4357e(this.f40668b));
            sb.append(" downTo ");
            sb.append(ULong.m4357e(this.f40669c));
            sb.append(" step ");
            j = -this.f40670d;
        }
        sb.append(j);
        return sb.toString();
    }

    public ULongProgression(long j, long j2, long j3) {
        if (j3 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        } else if (j3 != Long.MIN_VALUE) {
            this.f40668b = j;
            this.f40669c = UProgressionUtil.m3983b(j, j2, j3);
            this.f40670d = j3;
        } else {
            throw new IllegalArgumentException("Step must be greater than Long.MIN_VALUE to avoid overflow on negation.");
        }
    }
}
