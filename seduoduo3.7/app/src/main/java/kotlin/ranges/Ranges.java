package kotlin.ranges;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: kotlin.ranges.CharRange */
/* loaded from: classes.dex */
public final class Ranges extends Progressions implements Range<Character> {
    @NotNull

    /* renamed from: f */
    public static final Companion f40630f = new Companion(null);
    @NotNull

    /* renamed from: e */
    public static final Ranges f40629e = new Ranges((char) 1, (char) 0);

    /* compiled from: Ranges.kt */
    /* renamed from: kotlin.ranges.CharRange$Companion */
    /* loaded from: classes.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public Ranges(char c, char c2) {
        super(c, c2, 1);
    }

    @Override // kotlin.ranges.Progressions
    public boolean equals(@Nullable Object obj) {
        if (obj instanceof Ranges) {
            if (!isEmpty() || !((Ranges) obj).isEmpty()) {
                Ranges charRange = (Ranges) obj;
                if (!(getFirst() == charRange.getFirst() && getLast() == charRange.getLast())) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // kotlin.ranges.Progressions
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (getFirst() * 31) + getLast();
    }

    @Override // kotlin.ranges.Progressions
    public boolean isEmpty() {
        return Intrinsics.m3936a(getFirst(), getLast()) > 0;
    }

    @Override // kotlin.ranges.Progressions
    @NotNull
    public String toString() {
        return getFirst() + ".." + getLast();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.ranges.Range
    @NotNull
    /* renamed from: a */
    public Character mo3832a() {
        return Character.valueOf(getFirst());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.ranges.Range
    @NotNull
    /* renamed from: e */
    public Character mo3831e() {
        return Character.valueOf(getLast());
    }
}
