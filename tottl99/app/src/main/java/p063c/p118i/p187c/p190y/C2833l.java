package p063c.p118i.p187c.p190y;

import java.io.EOFException;
import java.io.IOException;
import java.io.Writer;
import p063c.p118i.p187c.AbstractC2777l;
import p063c.p118i.p187c.C2778m;
import p063c.p118i.p187c.C2779n;
import p063c.p118i.p187c.C2785t;
import p063c.p118i.p187c.p188a0.C2750a;
import p063c.p118i.p187c.p188a0.C2753c;
import p063c.p118i.p187c.p188a0.C2754d;
import p063c.p118i.p187c.p190y.p191n.C2869n;

/* renamed from: c.i.c.y.l */
/* loaded from: classes.dex */
public final class C2833l {

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.c.y.l$a */
    /* loaded from: classes.dex */
    public static final class C2834a extends Writer {

        /* renamed from: a */
        private final Appendable f12305a;

        /* renamed from: b */
        private final C2835a f12306b = new C2835a();

        /* renamed from: c.i.c.y.l$a$a */
        /* loaded from: classes.dex */
        static class C2835a implements CharSequence {

            /* renamed from: a */
            char[] f12307a;

            C2835a() {
            }

            @Override // java.lang.CharSequence
            public char charAt(int i) {
                return this.f12307a[i];
            }

            @Override // java.lang.CharSequence
            public int length() {
                return this.f12307a.length;
            }

            @Override // java.lang.CharSequence
            public CharSequence subSequence(int i, int i2) {
                return new String(this.f12307a, i, i2 - i);
            }
        }

        C2834a(Appendable appendable) {
            this.f12305a = appendable;
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }

        @Override // java.io.Writer
        public void write(int i) {
            this.f12305a.append((char) i);
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) {
            C2835a c2835a = this.f12306b;
            c2835a.f12307a = cArr;
            this.f12305a.append(c2835a, i, i2 + i);
        }
    }

    /* renamed from: a */
    public static AbstractC2777l m13689a(C2750a c2750a) {
        boolean z;
        try {
            try {
                c2750a.mo9835V();
                z = false;
            } catch (EOFException e) {
                e = e;
                z = true;
            }
            try {
                return C2869n.f12397X.mo9816d(c2750a);
            } catch (EOFException e2) {
                e = e2;
                if (!z) {
                    throw new C2785t(e);
                }
                return C2779n.f12226a;
            }
        } catch (C2754d e3) {
            throw new C2785t(e3);
        } catch (IOException e4) {
            throw new C2778m(e4);
        } catch (NumberFormatException e5) {
            throw new C2785t(e5);
        }
    }

    /* renamed from: b */
    public static void m13690b(AbstractC2777l abstractC2777l, C2753c c2753c) {
        C2869n.f12397X.mo9817f(c2753c, abstractC2777l);
    }

    /* renamed from: c */
    public static Writer m13691c(Appendable appendable) {
        return appendable instanceof Writer ? (Writer) appendable : new C2834a(appendable);
    }
}
