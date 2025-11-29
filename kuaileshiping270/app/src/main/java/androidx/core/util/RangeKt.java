package androidx.core.util;

import android.util.Range;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.util.AbstractC1375ex;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.gms.measurement.api.AppMeasurementSdk;

/* loaded from: classes3.dex */
public final class RangeKt {
    @RequiresApi(21)
    public static final <T extends Comparable<? super T>> Range<T> and(Range<T> range, Range<T> range2) {
        C1907tw.OooO0o0(range, "<this>");
        C1907tw.OooO0o0(range2, "other");
        Range<T> intersect = range.intersect(range2);
        C1907tw.OooO0Oo(intersect, "intersect(other)");
        return intersect;
    }

    @RequiresApi(21)
    public static final <T extends Comparable<? super T>> Range<T> plus(Range<T> range, T t) {
        C1907tw.OooO0o0(range, "<this>");
        C1907tw.OooO0o0(t, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        Range<T> extend = range.extend((Range<T>) t);
        C1907tw.OooO0Oo(extend, "extend(value)");
        return extend;
    }

    @RequiresApi(21)
    public static final <T extends Comparable<? super T>> Range<T> rangeTo(T t, T t2) {
        C1907tw.OooO0o0(t, "<this>");
        C1907tw.OooO0o0(t2, "that");
        return new Range<>(t, t2);
    }

    @RequiresApi(21)
    public static final <T extends Comparable<? super T>> AbstractC1375ex<T> toClosedRange(final Range<T> range) {
        C1907tw.OooO0o0(range, "<this>");
        return (AbstractC1375ex<T>) new AbstractC1375ex<T>() { // from class: androidx.core.util.RangeKt$toClosedRange$1
            /* JADX WARN: Incorrect types in method signature: (TT;)Z */
            public boolean contains(Comparable comparable) {
                return AbstractC1375ex.OooO00o.OooO00o(this, comparable);
            }

            /* JADX WARN: Incorrect return type in method signature: ()TT; */
            @Override // com.google.android.exoplayer2.util.AbstractC1375ex
            public Comparable getEndInclusive() {
                return range.getUpper();
            }

            /* JADX WARN: Incorrect return type in method signature: ()TT; */
            @Override // com.google.android.exoplayer2.util.AbstractC1375ex
            public Comparable getStart() {
                return range.getLower();
            }

            public boolean isEmpty() {
                return AbstractC1375ex.OooO00o.OooO0O0(this);
            }
        };
    }

    @RequiresApi(21)
    public static final <T extends Comparable<? super T>> Range<T> toRange(AbstractC1375ex<T> exVar) {
        C1907tw.OooO0o0(exVar, "<this>");
        return new Range<>(exVar.getStart(), exVar.getEndInclusive());
    }

    @RequiresApi(21)
    public static final <T extends Comparable<? super T>> Range<T> plus(Range<T> range, Range<T> range2) {
        C1907tw.OooO0o0(range, "<this>");
        C1907tw.OooO0o0(range2, "other");
        Range<T> extend = range.extend(range2);
        C1907tw.OooO0Oo(extend, "extend(other)");
        return extend;
    }
}
