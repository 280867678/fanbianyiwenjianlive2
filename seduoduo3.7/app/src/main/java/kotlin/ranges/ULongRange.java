package kotlin.ranges;

import kotlin.ULong;
import kotlin.UnsignedUtils;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ULongRange.kt */
/* loaded from: classes.dex */
public final class ULongRange extends ULongProgression implements Range<ULong> {
    @NotNull

    /* renamed from: f */
    public static final Companion f40676f = new Companion(null);
    @NotNull

    /* renamed from: e */
    public static final ULongRange f40675e = new ULongRange(-1, 0);

    /* compiled from: ULongRange.kt */
    /* loaded from: classes.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public ULongRange(long j, long j2) {
        super(j, j2, 1L, null);
    }

    @Override // kotlin.ranges.Range
    /* renamed from: a */
    public /* bridge */ /* synthetic */ ULong mo3832a() {
        return ULong.m4363a(m3829k());
    }

    @Override // kotlin.ranges.Range
    /* renamed from: e */
    public /* bridge */ /* synthetic */ ULong mo3831e() {
        return ULong.m4363a(m3830j());
    }

    @Override // kotlin.ranges.ULongProgression
    public boolean equals(@Nullable Object obj) {
        if (obj instanceof ULongRange) {
            if (!isEmpty() || !((ULongRange) obj).isEmpty()) {
                ULongRange uLongRange = (ULongRange) obj;
                if (!(m3835h() == uLongRange.m3835h() && m3834i() == uLongRange.m3834i())) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // kotlin.ranges.ULongProgression
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        long h = m3835h();
        long h2 = m3835h() >>> 32;
        ULong.m4359c(h2);
        long j = h ^ h2;
        ULong.m4359c(j);
        long i = m3834i();
        long i2 = m3834i() >>> 32;
        ULong.m4359c(i2);
        long j2 = i ^ i2;
        ULong.m4359c(j2);
        return ((int) j2) + (((int) j) * 31);
    }

    @Override // kotlin.ranges.ULongProgression
    public boolean isEmpty() {
        return UnsignedUtils.m4320a(m3835h(), m3834i()) > 0;
    }

    /* renamed from: j */
    public long m3830j() {
        return m3834i();
    }

    /* renamed from: k */
    public long m3829k() {
        return m3835h();
    }

    @Override // kotlin.ranges.ULongProgression
    @NotNull
    public String toString() {
        return ULong.m4357e(m3835h()) + ".." + ULong.m4357e(m3834i());
    }
}
