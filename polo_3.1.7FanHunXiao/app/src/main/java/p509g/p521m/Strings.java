package p509g.p521m;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Pair;
import kotlin.TypeCastException;
import p509g.p514i.p515a.AbstractC6238c;
import p509g.p514i.p516b.Intrinsics;
import p509g.p514i.p516b.p517h.KMarkers;
import p509g.p518j.C6248j;
import p509g.p518j._Ranges;
import p509g.p520l.Sequence;

/* renamed from: g.m.c */
/* loaded from: classes2.dex */
public final class Strings implements Sequence<C6248j> {

    /* renamed from: a */
    public final CharSequence f20910a;

    /* renamed from: b */
    public final int f20911b;

    /* renamed from: c */
    public final int f20912c;

    /* renamed from: d */
    public final AbstractC6238c<CharSequence, Integer, Pair<Integer, Integer>> f20913d;

    /* compiled from: Strings.kt */
    /* renamed from: g.m.c$a */
    /* loaded from: classes2.dex */
    public static final class C6259a implements Iterator<C6248j>, KMarkers {

        /* renamed from: b */
        public int f20914b = -1;

        /* renamed from: c */
        public int f20915c;

        /* renamed from: d */
        public int f20916d;

        /* renamed from: e */
        public C6248j f20917e;

        /* renamed from: f */
        public int f20918f;

        public C6259a() {
            this.f20915c = _Ranges.m351a(Strings.this.f20911b, 0, Strings.this.f20910a.length());
            this.f20916d = this.f20915c;
        }

        /* JADX WARN: Code restructure failed: missing block: B:8:0x0023, code lost:
            if (r6.f20918f < r6.f20919g.f20912c) goto L_0x0025;
         */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void m336a() {
            /*
                r6 = this;
                int r0 = r6.f20916d
                r1 = 0
                if (r0 >= 0) goto L_0x000c
                r6.f20914b = r1
                r0 = 0
                r6.f20917e = r0
                goto L_0x00a2
            L_0x000c:
                g.m.c r0 = p509g.p521m.Strings.this
                int r0 = p509g.p521m.Strings.m338c(r0)
                r2 = -1
                r3 = 1
                if (r0 <= 0) goto L_0x0025
                int r0 = r6.f20918f
                int r0 = r0 + r3
                r6.f20918f = r0
                int r0 = r6.f20918f
                g.m.c r4 = p509g.p521m.Strings.this
                int r4 = p509g.p521m.Strings.m338c(r4)
                if (r0 >= r4) goto L_0x0033
            L_0x0025:
                int r0 = r6.f20916d
                g.m.c r4 = p509g.p521m.Strings.this
                java.lang.CharSequence r4 = p509g.p521m.Strings.m339b(r4)
                int r4 = r4.length()
                if (r0 <= r4) goto L_0x0049
            L_0x0033:
                int r0 = r6.f20915c
                g.j.j r1 = new g.j.j
                g.m.c r4 = p509g.p521m.Strings.this
                java.lang.CharSequence r4 = p509g.p521m.Strings.m339b(r4)
                int r4 = kotlin.text.StringsKt__StringsKt.m81a(r4)
                r1.<init>(r0, r4)
                r6.f20917e = r1
                r6.f20916d = r2
                goto L_0x00a0
            L_0x0049:
                g.m.c r0 = p509g.p521m.Strings.this
                g.i.a.c r0 = p509g.p521m.Strings.m340a(r0)
                g.m.c r4 = p509g.p521m.Strings.this
                java.lang.CharSequence r4 = p509g.p521m.Strings.m339b(r4)
                int r5 = r6.f20916d
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                java.lang.Object r0 = r0.invoke(r4, r5)
                kotlin.Pair r0 = (kotlin.Pair) r0
                if (r0 != 0) goto L_0x0079
                int r0 = r6.f20915c
                g.j.j r1 = new g.j.j
                g.m.c r4 = p509g.p521m.Strings.this
                java.lang.CharSequence r4 = p509g.p521m.Strings.m339b(r4)
                int r4 = kotlin.text.StringsKt__StringsKt.m81a(r4)
                r1.<init>(r0, r4)
                r6.f20917e = r1
                r6.f20916d = r2
                goto L_0x00a0
            L_0x0079:
                java.lang.Object r2 = r0.component1()
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                java.lang.Object r0 = r0.component2()
                java.lang.Number r0 = (java.lang.Number) r0
                int r0 = r0.intValue()
                int r4 = r6.f20915c
                g.j.j r4 = p509g.p518j._Ranges.m348d(r4, r2)
                r6.f20917e = r4
                int r2 = r2 + r0
                r6.f20915c = r2
                int r2 = r6.f20915c
                if (r0 != 0) goto L_0x009d
                r1 = 1
            L_0x009d:
                int r2 = r2 + r1
                r6.f20916d = r2
            L_0x00a0:
                r6.f20914b = r3
            L_0x00a2:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: p509g.p521m.Strings.C6259a.m336a():void");
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f20914b == -1) {
                m336a();
            }
            return this.f20914b == 1;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        public C6248j next() {
            if (this.f20914b == -1) {
                m336a();
            }
            if (this.f20914b != 0) {
                C6248j jVar = this.f20917e;
                if (jVar != null) {
                    this.f20917e = null;
                    this.f20914b = -1;
                    return jVar;
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.ranges.IntRange");
            }
            throw new NoSuchElementException();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Strings(CharSequence charSequence, int i, int i2, AbstractC6238c<? super CharSequence, ? super Integer, Pair<Integer, Integer>> cVar) {
        Intrinsics.m373b(charSequence, "input");
        Intrinsics.m373b(cVar, "getNextMatch");
        this.f20910a = charSequence;
        this.f20911b = i;
        this.f20912c = i2;
        this.f20913d = cVar;
    }

    @Override // p509g.p520l.Sequence
    public Iterator<C6248j> iterator() {
        return new C6259a();
    }
}
