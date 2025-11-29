package androidx.core.h;

import java.nio.CharBuffer;
import java.util.Locale;

/* compiled from: TextDirectionHeuristicsCompat.java */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    public static final androidx.core.h.e f957a = new e(null, false);

    /* renamed from: b  reason: collision with root package name */
    public static final androidx.core.h.e f958b = new e(null, true);

    /* renamed from: c  reason: collision with root package name */
    public static final androidx.core.h.e f959c = new e(b.f963a, false);

    /* renamed from: d  reason: collision with root package name */
    public static final androidx.core.h.e f960d = new e(b.f963a, true);
    public static final androidx.core.h.e e = new e(a.f961b, false);
    public static final androidx.core.h.e f = C0024f.f966b;
    private static final int g = 0;
    private static final int h = 1;
    private static final int i = 2;

    /* compiled from: TextDirectionHeuristicsCompat.java */
    /* loaded from: classes.dex */
    private static class a implements c {

        /* renamed from: b  reason: collision with root package name */
        static final a f961b = new a(true);

        /* renamed from: a  reason: collision with root package name */
        private final boolean f962a;

        private a(boolean z) {
            this.f962a = z;
        }

        @Override // androidx.core.h.f.c
        public int a(CharSequence charSequence, int i, int i2) {
            int i3 = i2 + i;
            boolean z = false;
            while (i < i3) {
                int a2 = f.a(Character.getDirectionality(charSequence.charAt(i)));
                if (a2 != 0) {
                    if (a2 != 1) {
                        continue;
                        i++;
                    } else if (!this.f962a) {
                        return 1;
                    }
                } else if (this.f962a) {
                    return 0;
                }
                z = true;
                i++;
            }
            if (z) {
                return this.f962a ? 1 : 0;
            }
            return 2;
        }
    }

    /* compiled from: TextDirectionHeuristicsCompat.java */
    /* loaded from: classes.dex */
    private static class b implements c {

        /* renamed from: a  reason: collision with root package name */
        static final b f963a = new b();

        private b() {
        }

        @Override // androidx.core.h.f.c
        public int a(CharSequence charSequence, int i, int i2) {
            int i3 = i2 + i;
            int i4 = 2;
            while (i < i3 && i4 == 2) {
                i4 = f.b(Character.getDirectionality(charSequence.charAt(i)));
                i++;
            }
            return i4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TextDirectionHeuristicsCompat.java */
    /* loaded from: classes.dex */
    public interface c {
        int a(CharSequence charSequence, int i, int i2);
    }

    /* compiled from: TextDirectionHeuristicsCompat.java */
    /* loaded from: classes.dex */
    private static abstract class d implements androidx.core.h.e {

        /* renamed from: a  reason: collision with root package name */
        private final c f964a;

        d(c cVar) {
            this.f964a = cVar;
        }

        private boolean b(CharSequence charSequence, int i, int i2) {
            int a2 = this.f964a.a(charSequence, i, i2);
            if (a2 == 0) {
                return true;
            }
            if (a2 != 1) {
                return a();
            }
            return false;
        }

        protected abstract boolean a();

        @Override // androidx.core.h.e
        public boolean a(char[] cArr, int i, int i2) {
            return a(CharBuffer.wrap(cArr), i, i2);
        }

        @Override // androidx.core.h.e
        public boolean a(CharSequence charSequence, int i, int i2) {
            if (charSequence == null || i < 0 || i2 < 0 || charSequence.length() - i2 < i) {
                throw new IllegalArgumentException();
            } else if (this.f964a == null) {
                return a();
            } else {
                return b(charSequence, i, i2);
            }
        }
    }

    /* compiled from: TextDirectionHeuristicsCompat.java */
    /* loaded from: classes.dex */
    private static class e extends d {

        /* renamed from: b  reason: collision with root package name */
        private final boolean f965b;

        e(c cVar, boolean z) {
            super(cVar);
            this.f965b = z;
        }

        @Override // androidx.core.h.f.d
        protected boolean a() {
            return this.f965b;
        }
    }

    /* compiled from: TextDirectionHeuristicsCompat.java */
    /* renamed from: androidx.core.h.f$f  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static class C0024f extends d {

        /* renamed from: b  reason: collision with root package name */
        static final C0024f f966b = new C0024f();

        C0024f() {
            super(null);
        }

        @Override // androidx.core.h.f.d
        protected boolean a() {
            return g.b(Locale.getDefault()) == 1;
        }
    }

    private f() {
    }

    static int a(int i2) {
        if (i2 != 0) {
            return (i2 == 1 || i2 == 2) ? 0 : 2;
        }
        return 1;
    }

    static int b(int i2) {
        if (i2 != 0) {
            if (i2 == 1 || i2 == 2) {
                return 0;
            }
            switch (i2) {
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
