package p063c.p118i.p182b.p183a;

/* renamed from: c.i.b.a.b */
/* loaded from: classes.dex */
public abstract class AbstractC2636b implements AbstractC2646h<Character> {

    /* renamed from: c.i.b.a.b$a */
    /* loaded from: classes.dex */
    static abstract class AbstractC2637a extends AbstractC2636b {
        AbstractC2637a() {
        }

        @Override // p063c.p118i.p182b.p183a.AbstractC2646h
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return super.m16402b(ch);
        }
    }

    /* renamed from: c.i.b.a.b$b */
    /* loaded from: classes.dex */
    private static final class C2638b extends AbstractC2637a {

        /* renamed from: a */
        private final char f11983a;

        C2638b(char c) {
            this.f11983a = c;
        }

        @Override // p063c.p118i.p182b.p183a.AbstractC2636b
        /* renamed from: e */
        public boolean mo16397e(char c) {
            return c == this.f11983a;
        }

        public String toString() {
            return "CharMatcher.is('" + AbstractC2636b.m16399g(this.f11983a) + "')";
        }
    }

    /* renamed from: c.i.b.a.b$c */
    /* loaded from: classes.dex */
    static abstract class AbstractC2639c extends AbstractC2637a {

        /* renamed from: a */
        private final String f11984a;

        AbstractC2639c(String str) {
            this.f11984a = (String) C2645g.m16386i(str);
        }

        public final String toString() {
            return this.f11984a;
        }
    }

    /* renamed from: c.i.b.a.b$d */
    /* loaded from: classes.dex */
    private static final class C2640d extends AbstractC2639c {

        /* renamed from: b */
        static final C2640d f11985b = new C2640d();

        private C2640d() {
            super("CharMatcher.none()");
        }

        @Override // p063c.p118i.p182b.p183a.AbstractC2636b
        /* renamed from: c */
        public int mo16398c(CharSequence charSequence, int i) {
            C2645g.m16385j(i, charSequence.length());
            return -1;
        }

        @Override // p063c.p118i.p182b.p183a.AbstractC2636b
        /* renamed from: e */
        public boolean mo16397e(char c) {
            return false;
        }
    }

    protected AbstractC2636b() {
    }

    /* renamed from: d */
    public static AbstractC2636b m16401d(char c) {
        return new C2638b(c);
    }

    /* renamed from: f */
    public static AbstractC2636b m16400f() {
        return C2640d.f11985b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static String m16399g(char c) {
        char[] cArr = {'\\', 'u', 0, 0, 0, 0};
        for (int i = 0; i < 4; i++) {
            cArr[5 - i] = "0123456789ABCDEF".charAt(c & 15);
            c = (char) (c >> 4);
        }
        return String.copyValueOf(cArr);
    }

    @Deprecated
    /* renamed from: b */
    public boolean m16402b(Character ch) {
        return mo16397e(ch.charValue());
    }

    /* renamed from: c */
    public int mo16398c(CharSequence charSequence, int i) {
        int length = charSequence.length();
        C2645g.m16385j(i, length);
        while (i < length) {
            if (mo16397e(charSequence.charAt(i))) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* renamed from: e */
    public abstract boolean mo16397e(char c);
}
