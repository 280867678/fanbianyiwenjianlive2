package kotlin.text;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Tuples;
import kotlin.TypeCastException;
import kotlin.jvm.internal.markers.KMarkers;
import kotlin.ranges.Ranges;
import kotlin.ranges._Ranges;

/* compiled from: Strings.kt */
public final class DelimitedRangesSequence$iterator$1 implements Iterator<Ranges>, KMarkers {
    private int counter;
    private int currentStartIndex;
    private Ranges nextItem;
    private int nextSearchIndex;
    private int nextState = -1;
    final /* synthetic */ Strings this$0;

    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX WARN: Incorrect args count in method signature: ()V */
    DelimitedRangesSequence$iterator$1(Strings delimitedRangesSequence) {
        this.this$0 = delimitedRangesSequence;
        this.currentStartIndex = _Ranges.coerceIn(Strings.access$getStartIndex$p(delimitedRangesSequence), 0, Strings.access$getInput$p(delimitedRangesSequence).length());
        this.nextSearchIndex = this.currentStartIndex;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0023, code lost:
        if (r6.counter < kotlin.text.Strings.access$getLimit$p(r6.this$0)) goto L_0x0025;
     */
    private final void calcNext() {
        int i = 0;
        if (this.nextSearchIndex < 0) {
            this.nextState = 0;
            this.nextItem = null;
            return;
        }
        if (Strings.access$getLimit$p(this.this$0) > 0) {
            this.counter++;
        }
        if (this.nextSearchIndex <= Strings.access$getInput$p(this.this$0).length()) {
            Tuples pair = (Tuples) Strings.access$getGetNextMatch$p(this.this$0).invoke(Strings.access$getInput$p(this.this$0), Integer.valueOf(this.nextSearchIndex));
            if (pair == null) {
                this.nextItem = new Ranges(this.currentStartIndex, StringsKt__StringsKt.getLastIndex(Strings.access$getInput$p(this.this$0)));
                this.nextSearchIndex = -1;
            } else {
                int intValue = ((Number) pair.component1()).intValue();
                int intValue2 = ((Number) pair.component2()).intValue();
                this.nextItem = _Ranges.until(this.currentStartIndex, intValue);
                this.currentStartIndex = intValue + intValue2;
                int i2 = this.currentStartIndex;
                if (intValue2 == 0) {
                    i = 1;
                }
                this.nextSearchIndex = i2 + i;
            }
            this.nextState = 1;
        }
        this.nextItem = new Ranges(this.currentStartIndex, StringsKt__StringsKt.getLastIndex(Strings.access$getInput$p(this.this$0)));
        this.nextSearchIndex = -1;
        this.nextState = 1;
    }

    @Override // java.util.Iterator
    public Ranges next() {
        if (this.nextState == -1) {
            calcNext();
        }
        if (this.nextState != 0) {
            Ranges intRange = this.nextItem;
            if (intRange != null) {
                this.nextItem = null;
                this.nextState = -1;
                return intRange;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.ranges.IntRange");
        }
        throw new NoSuchElementException();
    }

    public boolean hasNext() {
        if (this.nextState == -1) {
            calcNext();
        }
        return this.nextState == 1;
    }
}
