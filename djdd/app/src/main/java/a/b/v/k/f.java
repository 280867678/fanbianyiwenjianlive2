package a.b.v.k;

import java.nio.CharBuffer;
import java.util.Locale;

/* compiled from: TextDirectionHeuristicsCompat.java */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    private static final int f544a = 0;

    /* renamed from: b  reason: collision with root package name */
    private static final int f545b = 1;

    /* renamed from: c  reason: collision with root package name */
    private static final int f546c = 2;
    public static final a.b.v.k.e LTR = new e(null, false);
    public static final a.b.v.k.e RTL = new e(null, true);
    public static final a.b.v.k.e FIRSTSTRONG_LTR = new e(b.f550a, false);
    public static final a.b.v.k.e FIRSTSTRONG_RTL = new e(b.f550a, true);
    public static final a.b.v.k.e ANYRTL_LTR = new e(a.f547b, false);
    public static final a.b.v.k.e LOCALE = C0031f.f553b;

    /* compiled from: TextDirectionHeuristicsCompat.java */
    /* loaded from: classes.dex */
    private static class a implements c {

        /* renamed from: b  reason: collision with root package name */
        static final a f547b = new a(true);

        /* renamed from: c  reason: collision with root package name */
        static final a f548c = new a(false);

        /* renamed from: a  reason: collision with root package name */
        private final boolean f549a;

        private a(boolean z) {
            this.f549a = z;
        }

        @Override // a.b.v.k.f.c
        public int a(CharSequence charSequence, int i2, int i3) {
            int i4 = i3 + i2;
            boolean z = false;
            while (i2 < i4) {
                int a2 = f.a(Character.getDirectionality(charSequence.charAt(i2)));
                if (a2 != 0) {
                    if (a2 != 1) {
                        continue;
                        i2++;
                    } else if (!this.f549a) {
                        return 1;
                    }
                } else if (this.f549a) {
                    return 0;
                }
                z = true;
                i2++;
            }
            if (z) {
                return this.f549a ? 1 : 0;
            }
            return 2;
        }
    }

    /* compiled from: TextDirectionHeuristicsCompat.java */
    /* loaded from: classes.dex */
    private static class b implements c {

        /* renamed from: a  reason: collision with root package name */
        static final b f550a = new b();

        private b() {
        }

        @Override // a.b.v.k.f.c
        public int a(CharSequence charSequence, int i2, int i3) {
            int i4 = i3 + i2;
            int i5 = 2;
            while (i2 < i4 && i5 == 2) {
                i5 = f.b(Character.getDirectionality(charSequence.charAt(i2)));
                i2++;
            }
            return i5;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TextDirectionHeuristicsCompat.java */
    /* loaded from: classes.dex */
    public interface c {
        int a(CharSequence charSequence, int i2, int i3);
    }

    /* compiled from: TextDirectionHeuristicsCompat.java */
    /* loaded from: classes.dex */
    private static abstract class d implements a.b.v.k.e {

        /* renamed from: a  reason: collision with root package name */
        private final c f551a;

        d(c cVar) {
            this.f551a = cVar;
        }

        private boolean b(CharSequence charSequence, int i2, int i3) {
            int a2 = this.f551a.a(charSequence, i2, i3);
            if (a2 == 0) {
                return true;
            }
            if (a2 != 1) {
                return a();
            }
            return false;
        }

        protected abstract boolean a();

        @Override // a.b.v.k.e
        public boolean a(char[] cArr, int i2, int i3) {
            return a(CharBuffer.wrap(cArr), i2, i3);
        }

        @Override // a.b.v.k.e
        public boolean a(CharSequence charSequence, int i2, int i3) {
            if (charSequence == null || i2 < 0 || i3 < 0 || charSequence.length() - i3 < i2) {
                throw new IllegalArgumentException();
            } else if (this.f551a == null) {
                return a();
            } else {
                return b(charSequence, i2, i3);
            }
        }
    }

    /* compiled from: TextDirectionHeuristicsCompat.java */
    /* loaded from: classes.dex */
    private static class e extends d {

        /* renamed from: b  reason: collision with root package name */
        private final boolean f552b;

        e(c cVar, boolean z) {
            super(cVar);
            this.f552b = z;
        }

        @Override // a.b.v.k.f.d
        protected boolean a() {
            return this.f552b;
        }
    }

    /* compiled from: TextDirectionHeuristicsCompat.java */
    /* renamed from: a.b.v.k.f$f  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static class C0031f extends d {

        /* renamed from: b  reason: collision with root package name */
        static final C0031f f553b = new C0031f();

        C0031f() {
            super(null);
        }

        @Override // a.b.v.k.f.d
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
