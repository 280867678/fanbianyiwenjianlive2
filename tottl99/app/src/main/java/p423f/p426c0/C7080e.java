package p423f.p426c0;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import p423f.C7108j;
import p423f.p425b0.AbstractC7065c;
import p423f.p437x.p438b.AbstractC7213p;
import p423f.p437x.p439c.C7234l;
import p423f.p437x.p439c.p440v.AbstractC7245a;
import p423f.p443z.C7256c;
import p423f.p443z.C7260f;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: f.c0.e */
/* loaded from: classes2.dex */
public final class C7080e implements AbstractC7065c<C7256c> {

    /* renamed from: a */
    private final CharSequence f26264a;

    /* renamed from: b */
    private final int f26265b;

    /* renamed from: c */
    private final int f26266c;

    /* renamed from: d */
    private final AbstractC7213p<CharSequence, Integer, C7108j<Integer, Integer>> f26267d;

    /* renamed from: f.c0.e$a */
    /* loaded from: classes2.dex */
    public static final class C7081a implements Iterator<C7256c>, AbstractC7245a {

        /* renamed from: a */
        private int f26268a = -1;

        /* renamed from: b */
        private int f26269b;

        /* renamed from: c */
        private int f26270c;

        /* renamed from: d */
        private C7256c f26271d;

        /* renamed from: e */
        private int f26272e;

        C7081a() {
            int m30690d;
            m30690d = C7260f.m30690d(C7080e.this.f26265b, 0, C7080e.this.f26264a.length());
            this.f26269b = m30690d;
            this.f26270c = m30690d;
        }

        /* JADX WARN: Code restructure failed: missing block: B:9:0x0021, code lost:
            if (r0 < r6.f26273f.f26266c) goto L15;
         */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private final void m30266a() {
            C7256c m30694h;
            C7256c c7256c;
            int i = 0;
            if (this.f26270c < 0) {
                this.f26268a = 0;
                this.f26271d = null;
                return;
            }
            int i2 = -1;
            if (C7080e.this.f26266c > 0) {
                int i3 = this.f26272e + 1;
                this.f26272e = i3;
            }
            if (this.f26270c <= C7080e.this.f26264a.length()) {
                C7108j c7108j = (C7108j) C7080e.this.f26267d.mo6776c(C7080e.this.f26264a, Integer.valueOf(this.f26270c));
                if (c7108j == null) {
                    c7256c = new C7256c(this.f26269b, C7096q.m30338J(C7080e.this.f26264a));
                    this.f26271d = c7256c;
                    this.f26270c = i2;
                    this.f26268a = 1;
                }
                int intValue = ((Number) c7108j.mo24821a()).intValue();
                int intValue2 = ((Number) c7108j.mo24822b()).intValue();
                m30694h = C7260f.m30694h(this.f26269b, intValue);
                this.f26271d = m30694h;
                int i4 = intValue + intValue2;
                this.f26269b = i4;
                if (intValue2 == 0) {
                    i = 1;
                }
                i2 = i4 + i;
                this.f26270c = i2;
                this.f26268a = 1;
            }
            c7256c = new C7256c(this.f26269b, C7096q.m30338J(C7080e.this.f26264a));
            this.f26271d = c7256c;
            this.f26270c = i2;
            this.f26268a = 1;
        }

        @Override // java.util.Iterator
        /* renamed from: b */
        public C7256c next() {
            if (this.f26268a == -1) {
                m30266a();
            }
            if (this.f26268a != 0) {
                C7256c c7256c = this.f26271d;
                Objects.requireNonNull(c7256c, "null cannot be cast to non-null type kotlin.ranges.IntRange");
                this.f26271d = null;
                this.f26268a = -1;
                return c7256c;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f26268a == -1) {
                m30266a();
            }
            return this.f26268a == 1;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C7080e(CharSequence charSequence, int i, int i2, AbstractC7213p<? super CharSequence, ? super Integer, C7108j<Integer, Integer>> abstractC7213p) {
        C7234l.m30617e(charSequence, "input");
        C7234l.m30617e(abstractC7213p, "getNextMatch");
        this.f26264a = charSequence;
        this.f26265b = i;
        this.f26266c = i2;
        this.f26267d = abstractC7213p;
    }

    @Override // p423f.p425b0.AbstractC7065c
    public Iterator<C7256c> iterator() {
        return new C7081a();
    }
}
