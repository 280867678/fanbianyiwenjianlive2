package p006b.p028g.p036j;

import java.util.Locale;

/* renamed from: b.g.j.e */
/* loaded from: classes.dex */
public final class C1048e {

    /* renamed from: c */
    public static final AbstractC1047d f5621c;

    /* renamed from: d */
    public static final AbstractC1047d f5622d;

    /* renamed from: a */
    public static final AbstractC1047d f5619a = new C1053e(null, false);

    /* renamed from: b */
    public static final AbstractC1047d f5620b = new C1053e(null, true);

    /* renamed from: e */
    public static final AbstractC1047d f5623e = new C1053e(C1049a.f5625a, false);

    /* renamed from: f */
    public static final AbstractC1047d f5624f = C1054f.f5630b;

    /* renamed from: b.g.j.e$a */
    /* loaded from: classes.dex */
    private static class C1049a implements AbstractC1051c {

        /* renamed from: a */
        static final C1049a f5625a = new C1049a(true);

        /* renamed from: b */
        private final boolean f5626b;

        private C1049a(boolean z) {
            this.f5626b = z;
        }

        @Override // p006b.p028g.p036j.C1048e.AbstractC1051c
        /* renamed from: a */
        public int mo5906a(CharSequence charSequence, int i, int i2) {
            int i3 = i2 + i;
            boolean z = false;
            while (i < i3) {
                int m5940a = C1048e.m5940a(Character.getDirectionality(charSequence.charAt(i)));
                if (m5940a != 0) {
                    if (m5940a != 1) {
                        continue;
                        i++;
                    } else if (!this.f5626b) {
                        return 1;
                    }
                } else if (this.f5626b) {
                    return 0;
                }
                z = true;
                i++;
            }
            if (z) {
                return this.f5626b ? 1 : 0;
            }
            return 2;
        }
    }

    /* renamed from: b.g.j.e$b */
    /* loaded from: classes.dex */
    private static class C1050b implements AbstractC1051c {

        /* renamed from: a */
        static final C1050b f5627a = new C1050b();

        private C1050b() {
        }

        @Override // p006b.p028g.p036j.C1048e.AbstractC1051c
        /* renamed from: a */
        public int mo5906a(CharSequence charSequence, int i, int i2) {
            int i3 = i2 + i;
            int i4 = 2;
            while (i < i3 && i4 == 2) {
                i4 = C1048e.m5941b(Character.getDirectionality(charSequence.charAt(i)));
                i++;
            }
            return i4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.g.j.e$c */
    /* loaded from: classes.dex */
    public interface AbstractC1051c {
        /* renamed from: a */
        int mo5906a(CharSequence charSequence, int i, int i2);
    }

    /* renamed from: b.g.j.e$d */
    /* loaded from: classes.dex */
    private static abstract class AbstractC1052d implements AbstractC1047d {

        /* renamed from: a */
        private final AbstractC1051c f5628a;

        AbstractC1052d(AbstractC1051c abstractC1051c) {
            this.f5628a = abstractC1051c;
        }

        /* renamed from: c */
        private boolean m5945c(CharSequence charSequence, int i, int i2) {
            int mo5906a = this.f5628a.mo5906a(charSequence, i, i2);
            if (mo5906a != 0) {
                if (mo5906a == 1) {
                    return false;
                }
                return mo5907b();
            }
            return true;
        }

        @Override // p006b.p028g.p036j.AbstractC1047d
        /* renamed from: a */
        public boolean mo5905a(CharSequence charSequence, int i, int i2) {
            if (charSequence == null || i < 0 || i2 < 0 || charSequence.length() - i2 < i) {
                throw new IllegalArgumentException();
            }
            return this.f5628a == null ? mo5907b() : m5945c(charSequence, i, i2);
        }

        /* renamed from: b */
        protected abstract boolean mo5907b();
    }

    /* renamed from: b.g.j.e$e */
    /* loaded from: classes.dex */
    private static class C1053e extends AbstractC1052d {

        /* renamed from: b */
        private final boolean f5629b;

        C1053e(AbstractC1051c abstractC1051c, boolean z) {
            super(abstractC1051c);
            this.f5629b = z;
        }

        @Override // p006b.p028g.p036j.C1048e.AbstractC1052d
        /* renamed from: b */
        protected boolean mo5907b() {
            return this.f5629b;
        }
    }

    /* renamed from: b.g.j.e$f */
    /* loaded from: classes.dex */
    private static class C1054f extends AbstractC1052d {

        /* renamed from: b */
        static final C1054f f5630b = new C1054f();

        C1054f() {
            super(null);
        }

        @Override // p006b.p028g.p036j.C1048e.AbstractC1052d
        /* renamed from: b */
        protected boolean mo5907b() {
            return C1055f.m5951b(Locale.getDefault()) == 1;
        }
    }

    static {
        C1050b c1050b = C1050b.f5627a;
        f5621c = new C1053e(c1050b, false);
        f5622d = new C1053e(c1050b, true);
    }

    /* renamed from: a */
    static int m5940a(int i) {
        if (i != 0) {
            return (i == 1 || i == 2) ? 0 : 2;
        }
        return 1;
    }

    /* renamed from: b */
    static int m5941b(int i) {
        if (i != 0) {
            if (i == 1 || i == 2) {
                return 0;
            }
            switch (i) {
                case 14:
                case 15:
                    break;
                case 16:
                case 17:
                    return 0;
                default:
                    return 2;
            }
        }
        return 1;
    }
}
