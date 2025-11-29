package p006b.p028g.p036j;

import java.util.Locale;

/* renamed from: b.g.j.e */
/* loaded from: classes.dex */
public final class C1066e {

    /* renamed from: c */
    public static final AbstractC1065d f5627c;

    /* renamed from: d */
    public static final AbstractC1065d f5628d;

    /* renamed from: a */
    public static final AbstractC1065d f5625a = new C1071e(null, false);

    /* renamed from: b */
    public static final AbstractC1065d f5626b = new C1071e(null, true);

    /* renamed from: e */
    public static final AbstractC1065d f5629e = new C1071e(C1067a.f5631a, false);

    /* renamed from: f */
    public static final AbstractC1065d f5630f = C1072f.f5636b;

    /* renamed from: b.g.j.e$a */
    /* loaded from: classes.dex */
    private static class C1067a implements AbstractC1069c {

        /* renamed from: a */
        static final C1067a f5631a = new C1067a(true);

        /* renamed from: b */
        private final boolean f5632b;

        private C1067a(boolean z) {
            this.f5632b = z;
        }

        @Override // p006b.p028g.p036j.C1066e.AbstractC1069c
        /* renamed from: a */
        public int mo21864a(CharSequence charSequence, int i, int i2) {
            int i3 = i2 + i;
            boolean z = false;
            while (i < i3) {
                int m21866a = C1066e.m21866a(Character.getDirectionality(charSequence.charAt(i)));
                if (m21866a != 0) {
                    if (m21866a != 1) {
                        continue;
                        i++;
                    } else if (!this.f5632b) {
                        return 1;
                    }
                } else if (this.f5632b) {
                    return 0;
                }
                z = true;
                i++;
            }
            if (z) {
                return this.f5632b ? 1 : 0;
            }
            return 2;
        }
    }

    /* renamed from: b.g.j.e$b */
    /* loaded from: classes.dex */
    private static class C1068b implements AbstractC1069c {

        /* renamed from: a */
        static final C1068b f5633a = new C1068b();

        private C1068b() {
        }

        @Override // p006b.p028g.p036j.C1066e.AbstractC1069c
        /* renamed from: a */
        public int mo21864a(CharSequence charSequence, int i, int i2) {
            int i3 = i2 + i;
            int i4 = 2;
            while (i < i3 && i4 == 2) {
                i4 = C1066e.m21865b(Character.getDirectionality(charSequence.charAt(i)));
                i++;
            }
            return i4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.g.j.e$c */
    /* loaded from: classes.dex */
    public interface AbstractC1069c {
        /* renamed from: a */
        int mo21864a(CharSequence charSequence, int i, int i2);
    }

    /* renamed from: b.g.j.e$d */
    /* loaded from: classes.dex */
    private static abstract class AbstractC1070d implements AbstractC1065d {

        /* renamed from: a */
        private final AbstractC1069c f5634a;

        AbstractC1070d(AbstractC1069c abstractC1069c) {
            this.f5634a = abstractC1069c;
        }

        /* renamed from: c */
        private boolean m21862c(CharSequence charSequence, int i, int i2) {
            int mo21864a = this.f5634a.mo21864a(charSequence, i, i2);
            if (mo21864a != 0) {
                if (mo21864a == 1) {
                    return false;
                }
                return mo21861b();
            }
            return true;
        }

        @Override // p006b.p028g.p036j.AbstractC1065d
        /* renamed from: a */
        public boolean mo21863a(CharSequence charSequence, int i, int i2) {
            if (charSequence == null || i < 0 || i2 < 0 || charSequence.length() - i2 < i) {
                throw new IllegalArgumentException();
            }
            return this.f5634a == null ? mo21861b() : m21862c(charSequence, i, i2);
        }

        /* renamed from: b */
        protected abstract boolean mo21861b();
    }

    /* renamed from: b.g.j.e$e */
    /* loaded from: classes.dex */
    private static class C1071e extends AbstractC1070d {

        /* renamed from: b */
        private final boolean f5635b;

        C1071e(AbstractC1069c abstractC1069c, boolean z) {
            super(abstractC1069c);
            this.f5635b = z;
        }

        @Override // p006b.p028g.p036j.C1066e.AbstractC1070d
        /* renamed from: b */
        protected boolean mo21861b() {
            return this.f5635b;
        }
    }

    /* renamed from: b.g.j.e$f */
    /* loaded from: classes.dex */
    private static class C1072f extends AbstractC1070d {

        /* renamed from: b */
        static final C1072f f5636b = new C1072f();

        C1072f() {
            super(null);
        }

        @Override // p006b.p028g.p036j.C1066e.AbstractC1070d
        /* renamed from: b */
        protected boolean mo21861b() {
            return C1073f.m21859b(Locale.getDefault()) == 1;
        }
    }

    static {
        C1068b c1068b = C1068b.f5633a;
        f5627c = new C1071e(c1068b, false);
        f5628d = new C1071e(c1068b, true);
    }

    /* renamed from: a */
    static int m21866a(int i) {
        if (i != 0) {
            return (i == 1 || i == 2) ? 0 : 2;
        }
        return 1;
    }

    /* renamed from: b */
    static int m21865b(int i) {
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
