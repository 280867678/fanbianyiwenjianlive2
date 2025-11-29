package p063c.p118i.p187c.p190y;

import java.io.EOFException;
import java.io.IOException;
import java.io.Writer;
import p063c.p118i.p187c.AbstractC2795l;
import p063c.p118i.p187c.C2796m;
import p063c.p118i.p187c.C2797n;
import p063c.p118i.p187c.C2803t;
import p063c.p118i.p187c.p188a0.C2768a;
import p063c.p118i.p187c.p188a0.C2771c;
import p063c.p118i.p187c.p188a0.C2772d;
import p063c.p118i.p187c.p190y.p191n.C2887n;

/* renamed from: c.i.c.y.l */
/* loaded from: classes.dex */
public final class C2851l {

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.c.y.l$a */
    /* loaded from: classes.dex */
    public static final class C2852a extends Writer {

        /* renamed from: a */
        private final Appendable f12311a;

        /* renamed from: b */
        private final C2853a f12312b = new C2853a();

        /* renamed from: c.i.c.y.l$a$a */
        /* loaded from: classes.dex */
        static class C2853a implements CharSequence {

            /* renamed from: a */
            char[] f12313a;

            C2853a() {
            }

            @Override // java.lang.CharSequence
            public char charAt(int i) {
                return this.f12313a[i];
            }

            @Override // java.lang.CharSequence
            public int length() {
                return this.f12313a.length;
            }

            @Override // java.lang.CharSequence
            public CharSequence subSequence(int i, int i2) {
                return new String(this.f12313a, i, i2 - i);
            }
        }

        C2852a(Appendable appendable) {
            this.f12311a = appendable;
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }

        @Override // java.io.Writer
        public void write(int i) {
            this.f12311a.append((char) i);
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) {
            C2853a c2853a = this.f12312b;
            c2853a.f12313a = cArr;
            this.f12311a.append(c2853a, i, i2 + i);
        }
    }

    /* renamed from: a */
    public static AbstractC2795l m15914a(C2768a c2768a) {
        boolean z;
        try {
            try {
                c2768a.mo15890V();
                z = false;
            } catch (EOFException e) {
                e = e;
                z = true;
            }
            try {
                return C2887n.f12403X.mo15787d(c2768a);
            } catch (EOFException e2) {
                e = e2;
                if (!z) {
                    throw new C2803t(e);
                }
                return C2797n.f12232a;
            }
        } catch (C2772d e3) {
            throw new C2803t(e3);
        } catch (IOException e4) {
            throw new C2796m(e4);
        } catch (NumberFormatException e5) {
            throw new C2803t(e5);
        }
    }

    /* renamed from: b */
    public static void m15913b(AbstractC2795l abstractC2795l, C2771c c2771c) {
        C2887n.f12403X.mo15786f(c2771c, abstractC2795l);
    }

    /* renamed from: c */
    public static Writer m15912c(Appendable appendable) {
        return appendable instanceof Writer ? (Writer) appendable : new C2852a(appendable);
    }
}
