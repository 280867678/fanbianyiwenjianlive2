package kotlin.text;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.markers.KMarkers;
import kotlin.ranges.IntRange;
import kotlin.ranges._Ranges;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Strings.kt */
/* loaded from: classes.dex */
public final class DelimitedRangesSequence$iterator$1 implements Iterator<IntRange>, KMarkers {

    /* renamed from: a */
    public int f40917a = -1;

    /* renamed from: b */
    public int f40918b;

    /* renamed from: c */
    public int f40919c;
    @Nullable

    /* renamed from: d */
    public IntRange f40920d;

    /* renamed from: e */
    public int f40921e;
    public final /* synthetic */ Strings this$0;

    public DelimitedRangesSequence$iterator$1(Strings delimitedRangesSequence) {
        int i;
        CharSequence charSequence;
        this.this$0 = delimitedRangesSequence;
        i = delimitedRangesSequence.f40914b;
        charSequence = delimitedRangesSequence.f40913a;
        this.f40918b = _Ranges.m3844a(i, 0, charSequence.length());
        this.f40919c = this.f40918b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0023, code lost:
        if (r0 < r4) goto L9;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m3733a() {
        /*
            r6 = this;
            int r0 = r6.f40919c
            r1 = 0
            if (r0 >= 0) goto Lc
            r6.f40917a = r1
            r0 = 0
            r6.f40920d = r0
            goto La2
        Lc:
            kotlin.text.DelimitedRangesSequence r0 = r6.this$0
            int r0 = kotlin.text.Strings.m3735c(r0)
            r2 = -1
            r3 = 1
            if (r0 <= 0) goto L25
            int r0 = r6.f40921e
            int r0 = r0 + r3
            r6.f40921e = r0
            int r0 = r6.f40921e
            kotlin.text.DelimitedRangesSequence r4 = r6.this$0
            int r4 = kotlin.text.Strings.m3735c(r4)
            if (r0 >= r4) goto L33
        L25:
            int r0 = r6.f40919c
            kotlin.text.DelimitedRangesSequence r4 = r6.this$0
            java.lang.CharSequence r4 = kotlin.text.Strings.m3736b(r4)
            int r4 = r4.length()
            if (r0 <= r4) goto L49
        L33:
            int r0 = r6.f40918b
            kotlin.ranges.IntRange r1 = new kotlin.ranges.IntRange
            kotlin.text.DelimitedRangesSequence r4 = r6.this$0
            java.lang.CharSequence r4 = kotlin.text.Strings.m3736b(r4)
            int r4 = kotlin.text.StringsKt__StringsKt.m3672c(r4)
            r1.<init>(r0, r4)
            r6.f40920d = r1
            r6.f40919c = r2
            goto La0
        L49:
            kotlin.text.DelimitedRangesSequence r0 = r6.this$0
            kotlin.jvm.functions.Function2 r0 = kotlin.text.Strings.m3737a(r0)
            kotlin.text.DelimitedRangesSequence r4 = r6.this$0
            java.lang.CharSequence r4 = kotlin.text.Strings.m3736b(r4)
            int r5 = r6.f40919c
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Object r0 = r0.mo3665b(r4, r5)
            kotlin.Pair r0 = (kotlin.Tuples) r0
            if (r0 != 0) goto L79
            int r0 = r6.f40918b
            kotlin.ranges.IntRange r1 = new kotlin.ranges.IntRange
            kotlin.text.DelimitedRangesSequence r4 = r6.this$0
            java.lang.CharSequence r4 = kotlin.text.Strings.m3736b(r4)
            int r4 = kotlin.text.StringsKt__StringsKt.m3672c(r4)
            r1.<init>(r0, r4)
            r6.f40920d = r1
            r6.f40919c = r2
            goto La0
        L79:
            java.lang.Object r2 = r0.m4422b()
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.Object r0 = r0.m4421c()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            int r4 = r6.f40918b
            kotlin.ranges.IntRange r4 = kotlin.ranges._Ranges.m3841d(r4, r2)
            r6.f40920d = r4
            int r2 = r2 + r0
            r6.f40918b = r2
            int r2 = r6.f40918b
            if (r0 != 0) goto L9d
            r1 = 1
        L9d:
            int r2 = r2 + r1
            r6.f40919c = r2
        La0:
            r6.f40917a = r3
        La2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.text.DelimitedRangesSequence$iterator$1.m3733a():void");
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.f40917a == -1) {
            m3733a();
        }
        return this.f40917a == 1;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Iterator
    @NotNull
    public IntRange next() {
        if (this.f40917a == -1) {
            m3733a();
        }
        if (this.f40917a != 0) {
            IntRange intRange = this.f40920d;
            if (intRange != null) {
                this.f40920d = null;
                this.f40917a = -1;
                return intRange;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.ranges.IntRange");
        }
        throw new NoSuchElementException();
    }
}
