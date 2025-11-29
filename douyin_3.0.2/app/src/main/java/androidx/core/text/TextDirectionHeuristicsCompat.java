package androidx.core.text;

import java.nio.CharBuffer;
import java.util.Locale;

/* renamed from: androidx.core.text.f */
/* loaded from: classes.dex */
public final class TextDirectionHeuristicsCompat {

    /* renamed from: a */
    public static final TextDirectionHeuristicCompat f3709a = new C0454e(null, false);

    /* renamed from: b */
    public static final TextDirectionHeuristicCompat f3710b = new C0454e(null, true);

    /* renamed from: c */
    public static final TextDirectionHeuristicCompat f3711c = new C0454e(C0451b.f3720a, false);

    /* renamed from: d */
    public static final TextDirectionHeuristicCompat f3712d = new C0454e(C0451b.f3720a, true);

    /* renamed from: e */
    public static final TextDirectionHeuristicCompat f3713e = new C0454e(C0450a.f3718a, false);

    /* renamed from: f */
    public static final TextDirectionHeuristicCompat f3714f = C0455f.f3723a;

    /* renamed from: g */
    private static final int f3715g = 0;

    /* renamed from: h */
    private static final int f3716h = 1;

    /* renamed from: i */
    private static final int f3717i = 2;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TextDirectionHeuristicsCompat.java */
    /* renamed from: androidx.core.text.f$c */
    /* loaded from: classes.dex */
    public interface AbstractC0452c {
        /* renamed from: a */
        int mo35384a(CharSequence charSequence, int i, int i2);
    }

    /* renamed from: a */
    static int m35386a(int i) {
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
    static int m35385b(int i) {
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
    /* renamed from: androidx.core.text.f$d */
    /* loaded from: classes.dex */
    private static abstract class AbstractC0453d implements TextDirectionHeuristicCompat {

        /* renamed from: a */
        private final AbstractC0452c f3721a;

        /* renamed from: a */
        protected abstract boolean mo35380a();

        AbstractC0453d(AbstractC0452c cVar) {
            this.f3721a = cVar;
        }

        @Override // androidx.core.text.TextDirectionHeuristicCompat
        /* renamed from: a */
        public boolean mo35382a(char[] cArr, int i, int i2) {
            return mo35383a(CharBuffer.wrap(cArr), i, i2);
        }

        @Override // androidx.core.text.TextDirectionHeuristicCompat
        /* renamed from: a */
        public boolean mo35383a(CharSequence charSequence, int i, int i2) {
            if (charSequence == null || i < 0 || i2 < 0 || charSequence.length() - i2 < i) {
                throw new IllegalArgumentException();
            } else if (this.f3721a == null) {
                return mo35380a();
            } else {
                return m35381b(charSequence, i, i2);
            }
        }

        /* renamed from: b */
        private boolean m35381b(CharSequence charSequence, int i, int i2) {
            switch (this.f3721a.mo35384a(charSequence, i, i2)) {
                case 0:
                    return true;
                case 1:
                    return false;
                default:
                    return mo35380a();
            }
        }
    }

    /* compiled from: TextDirectionHeuristicsCompat.java */
    /* renamed from: androidx.core.text.f$e */
    /* loaded from: classes.dex */
    private static class C0454e extends AbstractC0453d {

        /* renamed from: a */
        private final boolean f3722a;

        C0454e(AbstractC0452c cVar, boolean z) {
            super(cVar);
            this.f3722a = z;
        }

        @Override // androidx.core.text.TextDirectionHeuristicsCompat.AbstractC0453d
        /* renamed from: a */
        protected boolean mo35380a() {
            return this.f3722a;
        }
    }

    /* compiled from: TextDirectionHeuristicsCompat.java */
    /* renamed from: androidx.core.text.f$b */
    /* loaded from: classes.dex */
    private static class C0451b implements AbstractC0452c {

        /* renamed from: a */
        static final C0451b f3720a = new C0451b();

        @Override // androidx.core.text.TextDirectionHeuristicsCompat.AbstractC0452c
        /* renamed from: a */
        public int mo35384a(CharSequence charSequence, int i, int i2) {
            int i3 = i2 + i;
            int i4 = 2;
            while (i < i3 && i4 == 2) {
                i4 = TextDirectionHeuristicsCompat.m35385b(Character.getDirectionality(charSequence.charAt(i)));
                i++;
            }
            return i4;
        }

        private C0451b() {
        }
    }

    /* compiled from: TextDirectionHeuristicsCompat.java */
    /* renamed from: androidx.core.text.f$a */
    /* loaded from: classes.dex */
    private static class C0450a implements AbstractC0452c {

        /* renamed from: a */
        static final C0450a f3718a = new C0450a(true);

        /* renamed from: b */
        private final boolean f3719b;

        @Override // androidx.core.text.TextDirectionHeuristicsCompat.AbstractC0452c
        /* renamed from: a */
        public int mo35384a(CharSequence charSequence, int i, int i2) {
            int i3 = i2 + i;
            boolean z = false;
            while (i < i3) {
                switch (TextDirectionHeuristicsCompat.m35386a(Character.getDirectionality(charSequence.charAt(i)))) {
                    case 0:
                        if (!this.f3719b) {
                            z = true;
                            break;
                        } else {
                            return 0;
                        }
                    case 1:
                        if (this.f3719b) {
                            z = true;
                            break;
                        } else {
                            return 1;
                        }
                }
                i++;
            }
            if (z) {
                return this.f3719b ? 1 : 0;
            }
            return 2;
        }

        private C0450a(boolean z) {
            this.f3719b = z;
        }
    }

    /* compiled from: TextDirectionHeuristicsCompat.java */
    /* renamed from: androidx.core.text.f$f */
    /* loaded from: classes.dex */
    private static class C0455f extends AbstractC0453d {

        /* renamed from: a */
        static final C0455f f3723a = new C0455f();

        C0455f() {
            super(null);
        }

        @Override // androidx.core.text.TextDirectionHeuristicsCompat.AbstractC0453d
        /* renamed from: a */
        protected boolean mo35380a() {
            return TextUtilsCompat.m35378a(Locale.getDefault()) == 1;
        }
    }

    private TextDirectionHeuristicsCompat() {
    }
}
