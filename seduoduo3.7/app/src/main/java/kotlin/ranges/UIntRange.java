package kotlin.ranges;

import kotlin.UInt;
import kotlin.UnsignedUtils;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: UIntRange.kt */
/* loaded from: classes.dex */
public final class UIntRange extends UIntProgression implements Range<UInt> {
    @NotNull

    /* renamed from: f */
    public static final Companion f40666f = new Companion(null);
    @NotNull

    /* renamed from: e */
    public static final UIntRange f40665e = new UIntRange(-1, 0);

    /* compiled from: UIntRange.kt */
    /* loaded from: classes.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public UIntRange(int i, int i2) {
        super(i, i2, 1, null);
    }

    @Override // kotlin.ranges.Range
    /* renamed from: a */
    public /* bridge */ /* synthetic */ UInt mo3832a() {
        return UInt.m4383a(m3836k());
    }

    @Override // kotlin.ranges.Range
    /* renamed from: e */
    public /* bridge */ /* synthetic */ UInt mo3831e() {
        return UInt.m4383a(m3837j());
    }

    @Override // kotlin.ranges.UIntProgression
    public boolean equals(@Nullable Object obj) {
        if (obj instanceof UIntRange) {
            if (!isEmpty() || !((UIntRange) obj).isEmpty()) {
                UIntRange uIntRange = (UIntRange) obj;
                if (!(m3840h() == uIntRange.m3840h() && m3839i() == uIntRange.m3839i())) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // kotlin.ranges.UIntProgression
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (m3840h() * 31) + m3839i();
    }

    @Override // kotlin.ranges.UIntProgression
    public boolean isEmpty() {
        return UnsignedUtils.m4323a(m3840h(), m3839i()) > 0;
    }

    /* renamed from: j */
    public int m3837j() {
        return m3839i();
    }

    /* renamed from: k */
    public int m3836k() {
        return m3840h();
    }

    @Override // kotlin.ranges.UIntProgression
    @NotNull
    public String toString() {
        return UInt.m4377e(m3840h()) + ".." + UInt.m4377e(m3839i());
    }
}
