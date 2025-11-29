package kotlin.text;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.AbstractC19741t;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.p510a.AbstractC19550a;
import kotlin.jvm.p509a.AbstractC19529m;
import kotlin.p505i.C19448k;
import kotlin.p505i.C19455o;
import kotlin.sequences.AbstractC19710m;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

/* JADX INFO: Access modifiers changed from: package-private */
@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010(\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BY\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012:\u0010\b\u001a6\u0012\u0004\u0012\u00020\u0004\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r0\t¢\u0006\u0002\b\u000e¢\u0006\u0002\u0010\u000fJ\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u0011H\u0096\u0002RB\u0010\b\u001a6\u0012\u0004\u0012\u00020\u0004\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r0\t¢\u0006\u0002\b\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m10020e = {"Lkotlin/text/DelimitedRangesSequence;", "Lkotlin/sequences/Sequence;", "Lkotlin/ranges/IntRange;", "input", "", "startIndex", "", "limit", "getNextMatch", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "currentIndex", "Lkotlin/Pair;", "Lkotlin/ExtensionFunctionType;", "(Ljava/lang/CharSequence;IILkotlin/jvm/functions/Function2;)V", "iterator", "", "kotlin-stdlib"})
/* renamed from: kotlin.text.f */
/* loaded from: classes.dex */
public final class C19755f implements AbstractC19710m<C19448k> {

    /* renamed from: a */
    private final CharSequence f60387a;

    /* renamed from: b */
    private final int f60388b;

    /* renamed from: c */
    private final int f60389c;

    /* renamed from: d */
    private final AbstractC19529m<CharSequence, Integer, Pair<Integer, Integer>> f60390d;

    /* JADX WARN: Multi-variable type inference failed */
    public C19755f(@AbstractC21186d CharSequence input, int i, int i2, @AbstractC21186d AbstractC19529m<? super CharSequence, ? super Integer, Pair<Integer, Integer>> getNextMatch) {
        C19563ae.m10736f(input, "input");
        C19563ae.m10736f(getNextMatch, "getNextMatch");
        this.f60387a = input;
        this.f60388b = i;
        this.f60389c = i2;
        this.f60390d = getNextMatch;
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000%\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\b\u0010\u0017\u001a\u00020\u0018H\u0002J\t\u0010\u0019\u001a\u00020\u001aH\u0096\u0002J\t\u0010\u001b\u001a\u00020\u0002H\u0096\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0002X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0006\"\u0004\b\u0013\u0010\bR\u001a\u0010\u0014\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0006\"\u0004\b\u0016\u0010\b¨\u0006\u001c"}, m10020e = {"kotlin/text/DelimitedRangesSequence$iterator$1", "", "Lkotlin/ranges/IntRange;", "counter", "", "getCounter", "()I", "setCounter", "(I)V", "currentStartIndex", "getCurrentStartIndex", "setCurrentStartIndex", "nextItem", "getNextItem", "()Lkotlin/ranges/IntRange;", "setNextItem", "(Lkotlin/ranges/IntRange;)V", "nextSearchIndex", "getNextSearchIndex", "setNextSearchIndex", "nextState", "getNextState", "setNextState", "calcNext", "", "hasNext", "", "next", "kotlin-stdlib"})
    /* renamed from: kotlin.text.f$a */
    /* loaded from: classes.dex */
    public static final class C19756a implements Iterator<C19448k>, AbstractC19550a {

        /* renamed from: b */
        private int f60392b = -1;

        /* renamed from: c */
        private int f60393c;

        /* renamed from: d */
        private int f60394d;
        @AbstractC21187e

        /* renamed from: e */
        private C19448k f60395e;

        /* renamed from: f */
        private int f60396f;

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        C19756a() {
            this.f60393c = C19455o.m11159a(C19755f.this.f60388b, 0, C19755f.this.f60387a.length());
            this.f60394d = this.f60393c;
        }

        /* renamed from: a */
        public final int m9951a() {
            return this.f60392b;
        }

        /* renamed from: a */
        public final void m9950a(int i) {
            this.f60392b = i;
        }

        /* renamed from: b */
        public final int m9948b() {
            return this.f60393c;
        }

        /* renamed from: b */
        public final void m9947b(int i) {
            this.f60393c = i;
        }

        /* renamed from: c */
        public final int m9946c() {
            return this.f60394d;
        }

        /* renamed from: c */
        public final void m9945c(int i) {
            this.f60394d = i;
        }

        /* renamed from: a */
        public final void m9949a(@AbstractC21187e C19448k kVar) {
            this.f60395e = kVar;
        }

        @AbstractC21187e
        /* renamed from: d */
        public final C19448k m9944d() {
            return this.f60395e;
        }

        /* renamed from: d */
        public final void m9943d(int i) {
            this.f60396f = i;
        }

        /* renamed from: e */
        public final int m9942e() {
            return this.f60396f;
        }

        /* JADX WARN: Code restructure failed: missing block: B:8:0x0025, code lost:
            if (r6.f60396f < r6.f60391a.f60389c) goto L9;
         */
        /* renamed from: g */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private final void m9940g() {
            /*
                r6 = this;
                int r0 = r6.f60394d
                r1 = 0
                if (r0 >= 0) goto Le
                r6.f60392b = r1
                r0 = 0
                kotlin.i.k r0 = (kotlin.p505i.C19448k) r0
                r6.f60395e = r0
                goto La4
            Le:
                kotlin.text.f r0 = kotlin.text.C19755f.this
                int r0 = kotlin.text.C19755f.m9955a(r0)
                r2 = -1
                r3 = 1
                if (r0 <= 0) goto L27
                int r0 = r6.f60396f
                int r0 = r0 + r3
                r6.f60396f = r0
                int r0 = r6.f60396f
                kotlin.text.f r4 = kotlin.text.C19755f.this
                int r4 = kotlin.text.C19755f.m9955a(r4)
                if (r0 >= r4) goto L35
            L27:
                int r0 = r6.f60394d
                kotlin.text.f r4 = kotlin.text.C19755f.this
                java.lang.CharSequence r4 = kotlin.text.C19755f.m9954b(r4)
                int r4 = r4.length()
                if (r0 <= r4) goto L4b
            L35:
                int r0 = r6.f60393c
                kotlin.i.k r1 = new kotlin.i.k
                kotlin.text.f r4 = kotlin.text.C19755f.this
                java.lang.CharSequence r4 = kotlin.text.C19755f.m9954b(r4)
                int r4 = kotlin.text.C19769o.m9591g(r4)
                r1.<init>(r0, r4)
                r6.f60395e = r1
                r6.f60394d = r2
                goto La2
            L4b:
                kotlin.text.f r0 = kotlin.text.C19755f.this
                kotlin.jvm.a.m r0 = kotlin.text.C19755f.m9953c(r0)
                kotlin.text.f r4 = kotlin.text.C19755f.this
                java.lang.CharSequence r4 = kotlin.text.C19755f.m9954b(r4)
                int r5 = r6.f60394d
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                java.lang.Object r0 = r0.invoke(r4, r5)
                kotlin.Pair r0 = (kotlin.Pair) r0
                if (r0 != 0) goto L7b
                int r0 = r6.f60393c
                kotlin.i.k r1 = new kotlin.i.k
                kotlin.text.f r4 = kotlin.text.C19755f.this
                java.lang.CharSequence r4 = kotlin.text.C19755f.m9954b(r4)
                int r4 = kotlin.text.C19769o.m9591g(r4)
                r1.<init>(r0, r4)
                r6.f60395e = r1
                r6.f60394d = r2
                goto La2
            L7b:
                java.lang.Object r2 = r0.component1()
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                java.lang.Object r0 = r0.component2()
                java.lang.Number r0 = (java.lang.Number) r0
                int r0 = r0.intValue()
                int r4 = r6.f60393c
                kotlin.i.k r4 = kotlin.p505i.C19455o.m11107b(r4, r2)
                r6.f60395e = r4
                int r2 = r2 + r0
                r6.f60393c = r2
                int r2 = r6.f60393c
                if (r0 != 0) goto L9f
                r1 = 1
            L9f:
                int r2 = r2 + r1
                r6.f60394d = r2
            La2:
                r6.f60392b = r3
            La4:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.text.C19755f.C19756a.m9940g():void");
        }

        @AbstractC21186d
        /* renamed from: f */
        public C19448k next() {
            if (this.f60392b == -1) {
                m9940g();
            }
            if (this.f60392b != 0) {
                C19448k kVar = this.f60395e;
                if (kVar != null) {
                    this.f60395e = null;
                    this.f60392b = -1;
                    return kVar;
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.ranges.IntRange");
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f60392b == -1) {
                m9940g();
            }
            return this.f60392b == 1;
        }
    }

    @Override // kotlin.sequences.AbstractC19710m
    @AbstractC21186d
    /* renamed from: a */
    public Iterator<C19448k> mo9448a() {
        return new C19756a();
    }
}
