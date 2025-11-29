package android.support.p025v4.p032e;

import java.util.Locale;

/* renamed from: android.support.v4.e.d */
/* loaded from: classes.dex */
public final class TextDirectionHeuristicsCompat {

    /* renamed from: a */
    public static final TextDirectionHeuristicCompat f2018a = new C0348e(null, false);

    /* renamed from: b */
    public static final TextDirectionHeuristicCompat f2019b = new C0348e(null, true);

    /* renamed from: c */
    public static final TextDirectionHeuristicCompat f2020c = new C0348e(C0345b.f2027a, false);

    /* renamed from: d */
    public static final TextDirectionHeuristicCompat f2021d = new C0348e(C0345b.f2027a, true);

    /* renamed from: e */
    public static final TextDirectionHeuristicCompat f2022e = new C0348e(C0344a.f2024a, false);

    /* renamed from: f */
    public static final TextDirectionHeuristicCompat f2023f = C0349f.f2030a;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TextDirectionHeuristicsCompat.java */
    /* renamed from: android.support.v4.e.d$c */
    /* loaded from: classes.dex */
    public interface AbstractC0346c {
        /* renamed from: a */
        int mo24334a(CharSequence charSequence, int i, int i2);
    }

    /* renamed from: a */
    static int m24336a(int i) {
        switch (i) {
            case 0:
                return 1;
            case 1:
            case 2:
                return 0;
            default:
                return 2;
        }
    }

    /* renamed from: b */
    static int m24335b(int i) {
        switch (i) {
            case 0:
                return 1;
            case 1:
            case 2:
                return 0;
            default:
                switch (i) {
                    case 14:
                    case 15:
                        return 1;
                    case 16:
                    case 17:
                        return 0;
                    default:
                        return 2;
                }
        }
    }

    /* compiled from: TextDirectionHeuristicsCompat.java */
    /* renamed from: android.support.v4.e.d$d */
    /* loaded from: classes.dex */
    private static abstract class AbstractC0347d implements TextDirectionHeuristicCompat {

        /* renamed from: a */
        private final AbstractC0346c f2028a;

        /* renamed from: a */
        protected abstract boolean mo24331a();

        AbstractC0347d(AbstractC0346c cVar) {
            this.f2028a = cVar;
        }

        @Override // android.support.p025v4.p032e.TextDirectionHeuristicCompat
        /* renamed from: a */
        public boolean mo24333a(CharSequence charSequence, int i, int i2) {
            if (charSequence == null || i < 0 || i2 < 0 || charSequence.length() - i2 < i) {
                throw new IllegalArgumentException();
            } else if (this.f2028a == null) {
                return mo24331a();
            } else {
                return m24332b(charSequence, i, i2);
            }
        }

        /* renamed from: b */
        private boolean m24332b(CharSequence charSequence, int i, int i2) {
            switch (this.f2028a.mo24334a(charSequence, i, i2)) {
                case 0:
                    return true;
                case 1:
                    return false;
                default:
                    return mo24331a();
            }
        }
    }

    /* compiled from: TextDirectionHeuristicsCompat.java */
    /* renamed from: android.support.v4.e.d$e */
    /* loaded from: classes.dex */
    private static class C0348e extends AbstractC0347d {

        /* renamed from: a */
        private final boolean f2029a;

        C0348e(AbstractC0346c cVar, boolean z) {
            super(cVar);
            this.f2029a = z;
        }

        @Override // android.support.p025v4.p032e.TextDirectionHeuristicsCompat.AbstractC0347d
        /* renamed from: a */
        protected boolean mo24331a() {
            return this.f2029a;
        }
    }

    /* compiled from: TextDirectionHeuristicsCompat.java */
    /* renamed from: android.support.v4.e.d$b */
    /* loaded from: classes.dex */
    private static class C0345b implements AbstractC0346c {

        /* renamed from: a */
        static final C0345b f2027a = new C0345b();

        @Override // android.support.p025v4.p032e.TextDirectionHeuristicsCompat.AbstractC0346c
        /* renamed from: a */
        public int mo24334a(CharSequence charSequence, int i, int i2) {
            int i3 = i2 + i;
            int i4 = 2;
            while (i < i3 && i4 == 2) {
                i4 = TextDirectionHeuristicsCompat.m24335b(Character.getDirectionality(charSequence.charAt(i)));
                i++;
            }
            return i4;
        }

        private C0345b() {
        }
    }

    /* compiled from: TextDirectionHeuristicsCompat.java */
    /* renamed from: android.support.v4.e.d$a */
    /* loaded from: classes.dex */
    private static class C0344a implements AbstractC0346c {

        /* renamed from: a */
        static final C0344a f2024a = new C0344a(true);

        /* renamed from: b */
        static final C0344a f2025b = new C0344a(false);

        /* renamed from: c */
        private final boolean f2026c;

        @Override // android.support.p025v4.p032e.TextDirectionHeuristicsCompat.AbstractC0346c
        /* renamed from: a */
        public int mo24334a(CharSequence charSequence, int i, int i2) {
            int i3 = i2 + i;
            boolean z = false;
            while (i < i3) {
                switch (TextDirectionHeuristicsCompat.m24336a(Character.getDirectionality(charSequence.charAt(i)))) {
                    case 0:
                        if (!this.f2026c) {
                            z = true;
                            break;
                        } else {
                            return 0;
                        }
                    case 1:
                        if (this.f2026c) {
                            z = true;
                            break;
                        } else {
                            return 1;
                        }
                }
                i++;
            }
            if (z) {
                return this.f2026c ? 1 : 0;
            }
            return 2;
        }

        private C0344a(boolean z) {
            this.f2026c = z;
        }
    }

    /* compiled from: TextDirectionHeuristicsCompat.java */
    /* renamed from: android.support.v4.e.d$f */
    /* loaded from: classes.dex */
    private static class C0349f extends AbstractC0347d {

        /* renamed from: a */
        static final C0349f f2030a = new C0349f();

        C0349f() {
            super(null);
        }

        @Override // android.support.p025v4.p032e.TextDirectionHeuristicsCompat.AbstractC0347d
        /* renamed from: a */
        protected boolean mo24331a() {
            return TextUtilsCompat.m24330a(Locale.getDefault()) == 1;
        }
    }
}
