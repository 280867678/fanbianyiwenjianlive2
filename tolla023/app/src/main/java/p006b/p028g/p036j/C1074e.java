package p006b.p028g.p036j;

import java.util.Locale;

/* renamed from: b.g.j.e */
/* loaded from: classes.dex */
public final class C1074e {

    /* renamed from: c */
    public static final AbstractC1073d f5612c;

    /* renamed from: d */
    public static final AbstractC1073d f5613d;

    /* renamed from: a */
    public static final AbstractC1073d f5610a = new C1079e(null, false);

    /* renamed from: b */
    public static final AbstractC1073d f5611b = new C1079e(null, true);

    /* renamed from: e */
    public static final AbstractC1073d f5614e = new C1079e(C1075a.f5616a, false);

    /* renamed from: f */
    public static final AbstractC1073d f5615f = C1080f.f5621b;

    /* renamed from: b.g.j.e$a */
    /* loaded from: classes.dex */
    private static class C1075a implements AbstractC1077c {

        /* renamed from: a */
        static final C1075a f5616a = new C1075a(true);

        /* renamed from: b */
        private final boolean f5617b;

        private C1075a(boolean z) {
            this.f5617b = z;
        }

        @Override // p006b.p028g.p036j.C1074e.AbstractC1077c
        /* renamed from: a */
        public int mo22909a(CharSequence charSequence, int i, int i2) {
            int i3 = i2 + i;
            boolean z = false;
            while (i < i3) {
                int m22911a = C1074e.m22911a(Character.getDirectionality(charSequence.charAt(i)));
                if (m22911a != 0) {
                    if (m22911a != 1) {
                        continue;
                        i++;
                    } else if (!this.f5617b) {
                        return 1;
                    }
                } else if (this.f5617b) {
                    return 0;
                }
                z = true;
                i++;
            }
            if (z) {
                return this.f5617b ? 1 : 0;
            }
            return 2;
        }
    }

    /* renamed from: b.g.j.e$b */
    /* loaded from: classes.dex */
    private static class C1076b implements AbstractC1077c {

        /* renamed from: a */
        static final C1076b f5618a = new C1076b();

        private C1076b() {
        }

        @Override // p006b.p028g.p036j.C1074e.AbstractC1077c
        /* renamed from: a */
        public int mo22909a(CharSequence charSequence, int i, int i2) {
            int i3 = i2 + i;
            int i4 = 2;
            while (i < i3 && i4 == 2) {
                i4 = C1074e.m22910b(Character.getDirectionality(charSequence.charAt(i)));
                i++;
            }
            return i4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.g.j.e$c */
    /* loaded from: classes.dex */
    public interface AbstractC1077c {
        /* renamed from: a */
        int mo22909a(CharSequence charSequence, int i, int i2);
    }

    /* renamed from: b.g.j.e$d */
    /* loaded from: classes.dex */
    private static abstract class AbstractC1078d implements AbstractC1073d {

        /* renamed from: a */
        private final AbstractC1077c f5619a;

        AbstractC1078d(AbstractC1077c abstractC1077c) {
            this.f5619a = abstractC1077c;
        }

        /* renamed from: c */
        private boolean m22907c(CharSequence charSequence, int i, int i2) {
            int mo22909a = this.f5619a.mo22909a(charSequence, i, i2);
            if (mo22909a != 0) {
                if (mo22909a == 1) {
                    return false;
                }
                return mo22906b();
            }
            return true;
        }

        @Override // p006b.p028g.p036j.AbstractC1073d
        /* renamed from: a */
        public boolean mo22908a(CharSequence charSequence, int i, int i2) {
            if (charSequence == null || i < 0 || i2 < 0 || charSequence.length() - i2 < i) {
                throw new IllegalArgumentException();
            }
            return this.f5619a == null ? mo22906b() : m22907c(charSequence, i, i2);
        }

        /* renamed from: b */
        protected abstract boolean mo22906b();
    }

    /* renamed from: b.g.j.e$e */
    /* loaded from: classes.dex */
    private static class C1079e extends AbstractC1078d {

        /* renamed from: b */
        private final boolean f5620b;

        C1079e(AbstractC1077c abstractC1077c, boolean z) {
            super(abstractC1077c);
            this.f5620b = z;
        }

        @Override // p006b.p028g.p036j.C1074e.AbstractC1078d
        /* renamed from: b */
        protected boolean mo22906b() {
            return this.f5620b;
        }
    }

    /* renamed from: b.g.j.e$f */
    /* loaded from: classes.dex */
    private static class C1080f extends AbstractC1078d {

        /* renamed from: b */
        static final C1080f f5621b = new C1080f();

        C1080f() {
            super(null);
        }

        @Override // p006b.p028g.p036j.C1074e.AbstractC1078d
        /* renamed from: b */
        protected boolean mo22906b() {
            return C1081f.m22904b(Locale.getDefault()) == 1;
        }
    }

    static {
        C1076b c1076b = C1076b.f5618a;
        f5612c = new C1079e(c1076b, false);
        f5613d = new C1079e(c1076b, true);
    }

    /* renamed from: a */
    static int m22911a(int i) {
        if (i != 0) {
            return (i == 1 || i == 2) ? 0 : 2;
        }
        return 1;
    }

    /* renamed from: b */
    static int m22910b(int i) {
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
