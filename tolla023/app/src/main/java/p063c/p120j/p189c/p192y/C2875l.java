package p063c.p120j.p189c.p192y;

import java.io.EOFException;
import java.io.IOException;
import java.io.Writer;
import p063c.p120j.p189c.AbstractC2819l;
import p063c.p120j.p189c.C2820m;
import p063c.p120j.p189c.C2821n;
import p063c.p120j.p189c.C2827t;
import p063c.p120j.p189c.p190a0.C2792a;
import p063c.p120j.p189c.p190a0.C2795c;
import p063c.p120j.p189c.p190a0.C2796d;
import p063c.p120j.p189c.p192y.p193n.C2911n;

/* renamed from: c.j.c.y.l */
/* loaded from: classes.dex */
public final class C2875l {

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.c.y.l$a */
    /* loaded from: classes.dex */
    public static final class C2876a extends Writer {

        /* renamed from: a */
        private final Appendable f12339a;

        /* renamed from: b */
        private final C2877a f12340b = new C2877a();

        /* renamed from: c.j.c.y.l$a$a */
        /* loaded from: classes.dex */
        static class C2877a implements CharSequence {

            /* renamed from: a */
            char[] f12341a;

            C2877a() {
            }

            @Override // java.lang.CharSequence
            public char charAt(int i) {
                return this.f12341a[i];
            }

            @Override // java.lang.CharSequence
            public int length() {
                return this.f12341a.length;
            }

            @Override // java.lang.CharSequence
            public CharSequence subSequence(int i, int i2) {
                return new String(this.f12341a, i, i2 - i);
            }
        }

        C2876a(Appendable appendable) {
            this.f12339a = appendable;
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }

        @Override // java.io.Writer
        public void write(int i) {
            this.f12339a.append((char) i);
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) {
            C2877a c2877a = this.f12340b;
            c2877a.f12341a = cArr;
            this.f12339a.append(c2877a, i, i2 + i);
        }
    }

    /* renamed from: a */
    public static AbstractC2819l m16921a(C2792a c2792a) {
        boolean z;
        try {
            try {
                c2792a.mo16897X();
                z = false;
            } catch (EOFException e) {
                e = e;
                z = true;
            }
            try {
                return C2911n.f12431X.mo16794d(c2792a);
            } catch (EOFException e2) {
                e = e2;
                if (!z) {
                    throw new C2827t(e);
                }
                return C2821n.f12260a;
            }
        } catch (C2796d e3) {
            throw new C2827t(e3);
        } catch (IOException e4) {
            throw new C2820m(e4);
        } catch (NumberFormatException e5) {
            throw new C2827t(e5);
        }
    }

    /* renamed from: b */
    public static void m16920b(AbstractC2819l abstractC2819l, C2795c c2795c) {
        C2911n.f12431X.mo16793f(c2795c, abstractC2819l);
    }

    /* renamed from: c */
    public static Writer m16919c(Appendable appendable) {
        return appendable instanceof Writer ? (Writer) appendable : new C2876a(appendable);
    }
}
