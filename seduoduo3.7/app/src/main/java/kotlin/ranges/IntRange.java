package kotlin.ranges;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Ranges.kt */
/* loaded from: classes.dex */
public final class IntRange extends IntProgression implements Range<Integer> {
    @NotNull

    /* renamed from: f */
    public static final Companion f40646f = new Companion(null);
    @NotNull

    /* renamed from: e */
    public static final IntRange f40645e = new IntRange(1, 0);

    /* compiled from: Ranges.kt */
    /* loaded from: classes.dex */
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        /* renamed from: a */
        public final IntRange m3846a() {
            return IntRange.f40645e;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public IntRange(int i, int i2) {
        super(i, i2, 1);
    }

    @Override // kotlin.ranges.IntProgression
    public boolean equals(@Nullable Object obj) {
        if (obj instanceof IntRange) {
            if (!isEmpty() || !((IntRange) obj).isEmpty()) {
                IntRange intRange = (IntRange) obj;
                if (!(getFirst() == intRange.getFirst() && getLast() == intRange.getLast())) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // kotlin.ranges.IntProgression
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (getFirst() * 31) + getLast();
    }

    @Override // kotlin.ranges.IntProgression
    public boolean isEmpty() {
        return getFirst() > getLast();
    }

    @Override // kotlin.ranges.IntProgression
    @NotNull
    public String toString() {
        return getFirst() + ".." + getLast();
    }

    @Override // kotlin.ranges.Range
    @NotNull
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Integer mo3832a() {
        return Integer.valueOf(getFirst());
    }

    @Override // kotlin.ranges.Range
    @NotNull
    /* renamed from: e  reason: avoid collision after fix types in other method */
    public Integer mo3831e() {
        return Integer.valueOf(getLast());
    }
}
