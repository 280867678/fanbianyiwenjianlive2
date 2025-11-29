package tencent.p060b9;

import tencent.p583s1.outline;
import tencent.p682v7.AnimatorSetCompat;

/* renamed from: tencent.b9.b */
/* loaded from: classes.dex */
public abstract class CharMatcher implements Predicate<Character> {

    /* compiled from: CharMatcher.java */
    /* renamed from: tencent.b9.b$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1044a extends CharMatcher {
        @Override // tencent.p060b9.Predicate
        @Deprecated
        public boolean apply(Character ch) {
            return mo9707b(ch.charValue());
        }
    }

    /* compiled from: CharMatcher.java */
    /* renamed from: tencent.b9.b$b */
    /* loaded from: classes.dex */
    public static final class C1045b extends AbstractC1044a {

        /* renamed from: a */
        public final char f5971a;

        public C1045b(char c) {
            this.f5971a = c;
        }

        @Override // tencent.p060b9.CharMatcher
        /* renamed from: b */
        public boolean mo9707b(char c) {
            return c == this.f5971a;
        }

        public String toString() {
            StringBuilder T = outline.m3646T("CharMatcher.is('");
            char c = this.f5971a;
            char[] cArr = {'\\', 'u', 0, 0, 0, 0};
            for (int i = 0; i < 4; i++) {
                cArr[5 - i] = "0123456789ABCDEF".charAt(c & 15);
                c = (char) (c >> 4);
            }
            T.append(String.copyValueOf(cArr));
            T.append("')");
            return T.toString();
        }
    }

    /* compiled from: CharMatcher.java */
    /* renamed from: tencent.b9.b$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1046c extends AbstractC1044a {

        /* renamed from: a */
        public final String f5972a;

        public AbstractC1046c(String str) {
            this.f5972a = str;
        }

        public final String toString() {
            return this.f5972a;
        }
    }

    /* compiled from: CharMatcher.java */
    /* renamed from: tencent.b9.b$d */
    /* loaded from: classes.dex */
    public static final class C1047d extends AbstractC1046c {

        /* renamed from: b */
        public static final C1047d f5973b = new C1047d();

        public C1047d() {
            super("CharMatcher.none()");
        }

        @Override // tencent.p060b9.CharMatcher
        /* renamed from: a */
        public int mo9708a(CharSequence charSequence, int i) {
            AnimatorSetCompat.m2332l(i, charSequence.length());
            return -1;
        }

        @Override // tencent.p060b9.CharMatcher
        /* renamed from: b */
        public boolean mo9707b(char c) {
            return false;
        }
    }

    /* renamed from: a */
    public int mo9708a(CharSequence charSequence, int i) {
        int length = charSequence.length();
        AnimatorSetCompat.m2332l(i, length);
        while (i < length) {
            if (mo9707b(charSequence.charAt(i))) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* renamed from: b */
    public abstract boolean mo9707b(char c);
}
