package kotlin.ranges;

import java.lang.Comparable;
import org.jetbrains.annotations.NotNull;

/* renamed from: kotlin.ranges.ClosedRange */
/* loaded from: classes.dex */
public interface Range<T extends Comparable<? super T>> {

    /* compiled from: Range.kt */
    /* renamed from: kotlin.ranges.ClosedRange$DefaultImpls */
    /* loaded from: classes.dex */
    public static final class DefaultImpls {
        /* renamed from: a */
        public static <T extends Comparable<? super T>> boolean m3851a(@NotNull Range<T> closedRange) {
            return closedRange.mo3832a().compareTo(closedRange.mo3831e()) > 0;
        }
    }

    @NotNull
    /* renamed from: a */
    T mo3832a();

    @NotNull
    /* renamed from: e */
    T mo3831e();
}
