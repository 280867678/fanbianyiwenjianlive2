package p509g.p521m;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.text.StringsKt__StringsKt;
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
        */
        public final void m336a() {
            int i = 0;
            if (this.f20916d < 0) {
                this.f20914b = 0;
                this.f20917e = null;
                return;
            }
            if (Strings.this.f20912c > 0) {
                this.f20918f++;
            }
            if (this.f20916d <= Strings.this.f20910a.length()) {
                Pair pair = (Pair) Strings.this.f20913d.invoke(Strings.this.f20910a, Integer.valueOf(this.f20916d));
                if (pair == null) {
                    this.f20917e = new C6248j(this.f20915c, StringsKt__StringsKt.m81a(Strings.this.f20910a));
                    this.f20916d = -1;
                } else {
                    int intValue = ((Number) pair.component1()).intValue();
                    int intValue2 = ((Number) pair.component2()).intValue();
                    this.f20917e = _Ranges.m348d(this.f20915c, intValue);
                    this.f20915c = intValue + intValue2;
                    int i2 = this.f20915c;
                    if (intValue2 == 0) {
                        i = 1;
                    }
                    this.f20916d = i2 + i;
                }
                this.f20914b = 1;
            }
            this.f20917e = new C6248j(this.f20915c, StringsKt__StringsKt.m81a(Strings.this.f20910a));
            this.f20916d = -1;
            this.f20914b = 1;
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
