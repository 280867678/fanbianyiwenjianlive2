package androidx.core.text;

import java.nio.CharBuffer;
import java.util.Locale;

/* renamed from: androidx.core.text.f */
/* loaded from: classes.dex */
public final class TextDirectionHeuristicsCompat {

    /* renamed from: a */
    public static final TextDirectionHeuristicCompat f5089a = new C0574e(null, false);

    /* renamed from: b */
    public static final TextDirectionHeuristicCompat f5090b = new C0574e(null, true);

    /* renamed from: c */
    public static final TextDirectionHeuristicCompat f5091c = new C0574e(C0571b.f5100a, false);

    /* renamed from: d */
    public static final TextDirectionHeuristicCompat f5092d = new C0574e(C0571b.f5100a, true);

    /* renamed from: e */
    public static final TextDirectionHeuristicCompat f5093e = new C0574e(C0570a.f5098a, false);

    /* renamed from: f */
    public static final TextDirectionHeuristicCompat f5094f = C0575f.f5103a;

    /* renamed from: g */
    private static final int f5095g = 0;

    /* renamed from: h */
    private static final int f5096h = 1;

    /* renamed from: i */
    private static final int f5097i = 2;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TextDirectionHeuristicsCompat.java */
    /* renamed from: androidx.core.text.f$c */
    /* loaded from: classes.dex */
    public interface AbstractC0572c {
        /* renamed from: a */
        int mo39152a(CharSequence charSequence, int i, int i2);
    }

    /* renamed from: a */
    static int m39154a(int i) {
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
    static int m39153b(int i) {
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
    private static abstract class AbstractC0573d implements TextDirectionHeuristicCompat {

        /* renamed from: a */
        private final AbstractC0572c f5101a;

        /* renamed from: a */
        protected abstract boolean mo39148a();

        AbstractC0573d(AbstractC0572c cVar) {
            this.f5101a = cVar;
        }

        @Override // androidx.core.text.TextDirectionHeuristicCompat
        /* renamed from: a */
        public boolean mo39150a(char[] cArr, int i, int i2) {
            return mo39151a(CharBuffer.wrap(cArr), i, i2);
        }

        @Override // androidx.core.text.TextDirectionHeuristicCompat
        /* renamed from: a */
        public boolean mo39151a(CharSequence charSequence, int i, int i2) {
            if (charSequence == null || i < 0 || i2 < 0 || charSequence.length() - i2 < i) {
                throw new IllegalArgumentException();
            } else if (this.f5101a == null) {
                return mo39148a();
            } else {
                return m39149b(charSequence, i, i2);
            }
        }

        /* renamed from: b */
        private boolean m39149b(CharSequence charSequence, int i, int i2) {
            switch (this.f5101a.mo39152a(charSequence, i, i2)) {
                case 0:
                    return true;
                case 1:
                    return false;
                default:
                    return mo39148a();
            }
        }
    }

    /* compiled from: TextDirectionHeuristicsCompat.java */
    /* renamed from: androidx.core.text.f$e */
    /* loaded from: classes.dex */
    private static class C0574e extends AbstractC0573d {

        /* renamed from: a */
        private final boolean f5102a;

        C0574e(AbstractC0572c cVar, boolean z) {
            super(cVar);
            this.f5102a = z;
        }

        @Override // androidx.core.text.TextDirectionHeuristicsCompat.AbstractC0573d
        /* renamed from: a */
        protected boolean mo39148a() {
            return this.f5102a;
        }
    }

    /* compiled from: TextDirectionHeuristicsCompat.java */
    /* renamed from: androidx.core.text.f$b */
    /* loaded from: classes.dex */
    private static class C0571b implements AbstractC0572c {

        /* renamed from: a */
        static final C0571b f5100a = new C0571b();

        @Override // androidx.core.text.TextDirectionHeuristicsCompat.AbstractC0572c
        /* renamed from: a */
        public int mo39152a(CharSequence charSequence, int i, int i2) {
            int i3 = i2 + i;
            int i4 = 2;
            while (i < i3 && i4 == 2) {
                i4 = TextDirectionHeuristicsCompat.m39153b(Character.getDirectionality(charSequence.charAt(i)));
                i++;
            }
            return i4;
        }

        private C0571b() {
        }
    }

    /* compiled from: TextDirectionHeuristicsCompat.java */
    /* renamed from: androidx.core.text.f$a */
    /* loaded from: classes.dex */
    private static class C0570a implements AbstractC0572c {

        /* renamed from: a */
        static final C0570a f5098a = new C0570a(true);

        /* renamed from: b */
        private final boolean f5099b;

        @Override // androidx.core.text.TextDirectionHeuristicsCompat.AbstractC0572c
        /* renamed from: a */
        public int mo39152a(CharSequence charSequence, int i, int i2) {
            int i3 = i2 + i;
            boolean z = false;
            while (i < i3) {
                switch (TextDirectionHeuristicsCompat.m39154a(Character.getDirectionality(charSequence.charAt(i)))) {
                    case 0:
                        if (!this.f5099b) {
                            z = true;
                            break;
                        } else {
                            return 0;
                        }
                    case 1:
                        if (this.f5099b) {
                            z = true;
                            break;
                        } else {
                            return 1;
                        }
                }
                i++;
            }
            if (z) {
                return this.f5099b ? 1 : 0;
            }
            return 2;
        }

        private C0570a(boolean z) {
            this.f5099b = z;
        }
    }

    /* compiled from: TextDirectionHeuristicsCompat.java */
    /* renamed from: androidx.core.text.f$f */
    /* loaded from: classes.dex */
    private static class C0575f extends AbstractC0573d {

        /* renamed from: a */
        static final C0575f f5103a = new C0575f();

        C0575f() {
            super(null);
        }

        @Override // androidx.core.text.TextDirectionHeuristicsCompat.AbstractC0573d
        /* renamed from: a */
        protected boolean mo39148a() {
            return TextUtilsCompat.m39146a(Locale.getDefault()) == 1;
        }
    }

    private TextDirectionHeuristicsCompat() {
    }
}
