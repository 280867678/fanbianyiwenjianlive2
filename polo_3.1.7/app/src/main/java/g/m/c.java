package g.m;

import g.i.b.d;
import g.j.j;
import g.j.p;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Pair;
import kotlin.TypeCastException;

/* compiled from: Strings.kt */
/* loaded from: classes2.dex */
public final class c implements g.l.a<j> {

    /* renamed from: a  reason: collision with root package name */
    public final CharSequence f14630a;

    /* renamed from: b  reason: collision with root package name */
    public final int f14631b;

    /* renamed from: c  reason: collision with root package name */
    public final int f14632c;

    /* renamed from: d  reason: collision with root package name */
    public final g.i.a.c<CharSequence, Integer, Pair<Integer, Integer>> f14633d;

    /* compiled from: Strings.kt */
    /* loaded from: classes2.dex */
    public static final class a implements Iterator<j>, g.i.b.h.a {

        /* renamed from: b  reason: collision with root package name */
        public int f14634b = -1;

        /* renamed from: c  reason: collision with root package name */
        public int f14635c;

        /* renamed from: d  reason: collision with root package name */
        public int f14636d;

        /* renamed from: e  reason: collision with root package name */
        public j f14637e;

        /* renamed from: f  reason: collision with root package name */
        public int f14638f;

        public a() {
            this.f14635c = p.a(c.this.f14631b, 0, c.this.f14630a.length());
            this.f14636d = this.f14635c;
        }

        /* JADX WARN: Code restructure failed: missing block: B:8:0x0023, code lost:
            if (r6.f14638f < r6.f14639g.f14632c) goto L_0x0025;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void a() {
            /*
                r6 = this;
                int r0 = r6.f14636d
                r1 = 0
                if (r0 >= 0) goto L_0x000c
                r6.f14634b = r1
                r0 = 0
                r6.f14637e = r0
                goto L_0x00a2
            L_0x000c:
                g.m.c r0 = g.m.c.this
                int r0 = g.m.c.c(r0)
                r2 = -1
                r3 = 1
                if (r0 <= 0) goto L_0x0025
                int r0 = r6.f14638f
                int r0 = r0 + r3
                r6.f14638f = r0
                int r0 = r6.f14638f
                g.m.c r4 = g.m.c.this
                int r4 = g.m.c.c(r4)
                if (r0 >= r4) goto L_0x0033
            L_0x0025:
                int r0 = r6.f14636d
                g.m.c r4 = g.m.c.this
                java.lang.CharSequence r4 = g.m.c.b(r4)
                int r4 = r4.length()
                if (r0 <= r4) goto L_0x0049
            L_0x0033:
                int r0 = r6.f14635c
                g.j.j r1 = new g.j.j
                g.m.c r4 = g.m.c.this
                java.lang.CharSequence r4 = g.m.c.b(r4)
                int r4 = kotlin.text.StringsKt__StringsKt.a(r4)
                r1.<init>(r0, r4)
                r6.f14637e = r1
                r6.f14636d = r2
                goto L_0x00a0
            L_0x0049:
                g.m.c r0 = g.m.c.this
                g.i.a.c r0 = g.m.c.a(r0)
                g.m.c r4 = g.m.c.this
                java.lang.CharSequence r4 = g.m.c.b(r4)
                int r5 = r6.f14636d
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                java.lang.Object r0 = r0.invoke(r4, r5)
                kotlin.Pair r0 = (kotlin.Pair) r0
                if (r0 != 0) goto L_0x0079
                int r0 = r6.f14635c
                g.j.j r1 = new g.j.j
                g.m.c r4 = g.m.c.this
                java.lang.CharSequence r4 = g.m.c.b(r4)
                int r4 = kotlin.text.StringsKt__StringsKt.a(r4)
                r1.<init>(r0, r4)
                r6.f14637e = r1
                r6.f14636d = r2
                goto L_0x00a0
            L_0x0079:
                java.lang.Object r2 = r0.component1()
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                java.lang.Object r0 = r0.component2()
                java.lang.Number r0 = (java.lang.Number) r0
                int r0 = r0.intValue()
                int r4 = r6.f14635c
                g.j.j r4 = g.j.p.d(r4, r2)
                r6.f14637e = r4
                int r2 = r2 + r0
                r6.f14635c = r2
                int r2 = r6.f14635c
                if (r0 != 0) goto L_0x009d
                r1 = 1
            L_0x009d:
                int r2 = r2 + r1
                r6.f14636d = r2
            L_0x00a0:
                r6.f14634b = r3
            L_0x00a2:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: g.m.c.a.a():void");
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f14634b == -1) {
                a();
            }
            return this.f14634b == 1;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        public j next() {
            if (this.f14634b == -1) {
                a();
            }
            if (this.f14634b != 0) {
                j jVar = this.f14637e;
                if (jVar != null) {
                    this.f14637e = null;
                    this.f14634b = -1;
                    return jVar;
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.ranges.IntRange");
            }
            throw new NoSuchElementException();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c(CharSequence charSequence, int i2, int i3, g.i.a.c<? super CharSequence, ? super Integer, Pair<Integer, Integer>> cVar) {
        d.b(charSequence, "input");
        d.b(cVar, "getNextMatch");
        this.f14630a = charSequence;
        this.f14631b = i2;
        this.f14632c = i3;
        this.f14633d = cVar;
    }

    @Override // g.l.a
    public Iterator<j> iterator() {
        return new a();
    }
}
