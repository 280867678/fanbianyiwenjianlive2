package androidx.core.text;

import java.util.Locale;

/* loaded from: classes.dex */
public final class TextDirectionHeuristicsCompat {

    /* renamed from: a */
    public static final TextDirectionHeuristicCompat f3486a = new TextDirectionHeuristicInternal(null, false);

    /* renamed from: b */
    public static final TextDirectionHeuristicCompat f3487b = new TextDirectionHeuristicInternal(null, true);

    /* renamed from: c */
    public static final TextDirectionHeuristicCompat f3488c = new TextDirectionHeuristicInternal(FirstStrong.f3494a, false);

    /* renamed from: d */
    public static final TextDirectionHeuristicCompat f3489d = new TextDirectionHeuristicInternal(FirstStrong.f3494a, true);

    /* renamed from: e */
    public static final TextDirectionHeuristicCompat f3490e = new TextDirectionHeuristicInternal(AnyStrong.f3492a, false);

    /* renamed from: f */
    public static final TextDirectionHeuristicCompat f3491f = TextDirectionHeuristicLocale.f3497b;

    /* loaded from: classes.dex */
    private static class AnyStrong implements TextDirectionAlgorithm {

        /* renamed from: a */
        public static final AnyStrong f3492a = new AnyStrong(true);

        /* renamed from: b */
        public final boolean f3493b;

        public AnyStrong(boolean z) {
            this.f3493b = z;
        }

        @Override // androidx.core.text.TextDirectionHeuristicsCompat.TextDirectionAlgorithm
        /* renamed from: a */
        public int mo39800a(CharSequence charSequence, int i, int i2) {
            int i3 = i2 + i;
            boolean z = false;
            while (i < i3) {
                int a = TextDirectionHeuristicsCompat.m39802a(Character.getDirectionality(charSequence.charAt(i)));
                if (a != 0) {
                    if (a != 1) {
                        continue;
                        i++;
                    } else if (!this.f3493b) {
                        return 1;
                    }
                } else if (this.f3493b) {
                    return 0;
                }
                z = true;
                i++;
            }
            if (z) {
                return this.f3493b ? 1 : 0;
            }
            return 2;
        }
    }

    /* loaded from: classes.dex */
    private static class FirstStrong implements TextDirectionAlgorithm {

        /* renamed from: a */
        public static final FirstStrong f3494a = new FirstStrong();

        @Override // androidx.core.text.TextDirectionHeuristicsCompat.TextDirectionAlgorithm
        /* renamed from: a */
        public int mo39800a(CharSequence charSequence, int i, int i2) {
            int i3 = i2 + i;
            int i4 = 2;
            while (i < i3 && i4 == 2) {
                i4 = TextDirectionHeuristicsCompat.m39801b(Character.getDirectionality(charSequence.charAt(i)));
                i++;
            }
            return i4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public interface TextDirectionAlgorithm {
        /* renamed from: a */
        int mo39800a(CharSequence charSequence, int i, int i2);
    }

    /* loaded from: classes.dex */
    private static abstract class TextDirectionHeuristicImpl implements TextDirectionHeuristicCompat {

        /* renamed from: a */
        public final TextDirectionAlgorithm f3495a;

        public TextDirectionHeuristicImpl(TextDirectionAlgorithm textDirectionAlgorithm) {
            this.f3495a = textDirectionAlgorithm;
        }

        /* renamed from: a */
        public abstract boolean mo39798a();

        /* renamed from: a */
        public final boolean m39799a(CharSequence charSequence, int i, int i2) {
            int a = this.f3495a.mo39800a(charSequence, i, i2);
            if (a == 0) {
                return true;
            }
            if (a != 1) {
                return mo39798a();
            }
            return false;
        }

        @Override // androidx.core.text.TextDirectionHeuristicCompat
        public boolean isRtl(CharSequence charSequence, int i, int i2) {
            if (charSequence == null || i < 0 || i2 < 0 || charSequence.length() - i2 < i) {
                throw new IllegalArgumentException();
            } else if (this.f3495a == null) {
                return mo39798a();
            } else {
                return m39799a(charSequence, i, i2);
            }
        }
    }

    /* loaded from: classes.dex */
    private static class TextDirectionHeuristicInternal extends TextDirectionHeuristicImpl {

        /* renamed from: b */
        public final boolean f3496b;

        public TextDirectionHeuristicInternal(TextDirectionAlgorithm textDirectionAlgorithm, boolean z) {
            super(textDirectionAlgorithm);
            this.f3496b = z;
        }

        @Override // androidx.core.text.TextDirectionHeuristicsCompat.TextDirectionHeuristicImpl
        /* renamed from: a */
        public boolean mo39798a() {
            return this.f3496b;
        }
    }

    /* loaded from: classes.dex */
    private static class TextDirectionHeuristicLocale extends TextDirectionHeuristicImpl {

        /* renamed from: b */
        public static final TextDirectionHeuristicLocale f3497b = new TextDirectionHeuristicLocale();

        public TextDirectionHeuristicLocale() {
            super(null);
        }

        @Override // androidx.core.text.TextDirectionHeuristicsCompat.TextDirectionHeuristicImpl
        /* renamed from: a */
        public boolean mo39798a() {
            return TextUtilsCompat.m39796b(Locale.getDefault()) == 1;
        }
    }

    /* renamed from: a */
    public static int m39802a(int i) {
        if (i != 0) {
            return (i == 1 || i == 2) ? 0 : 2;
        }
        return 1;
    }

    /* renamed from: b */
    public static int m39801b(int i) {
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
