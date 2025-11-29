package p421f.p423b0;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p421f.p424c0.C7112h;
import p421f.p425s.C7170l;
import p421f.p435x.p436b.AbstractC7236l;
import p421f.p435x.p437c.C7261l;
import p421f.p435x.p437c.p438v.AbstractC7272a;

/* renamed from: f.b0.i */
/* loaded from: classes2.dex */
public class C7098i extends C7097h {

    /* renamed from: f.b0.i$a */
    /* loaded from: classes2.dex */
    public static final class C7099a implements Iterable<T>, AbstractC7272a {

        /* renamed from: a */
        final /* synthetic */ AbstractC7092c f29099a;

        public C7099a(AbstractC7092c abstractC7092c) {
            this.f29099a = abstractC7092c;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return this.f29099a.iterator();
        }
    }

    /* renamed from: a */
    public static <T> Iterable<T> m2214a(AbstractC7092c<? extends T> abstractC7092c) {
        C7261l.m1863e(abstractC7092c, "$this$asIterable");
        return new C7099a(abstractC7092c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static <T> AbstractC7092c<T> m2213b(AbstractC7092c<? extends T> abstractC7092c, int i) {
        C7261l.m1863e(abstractC7092c, "$this$drop");
        if (i >= 0) {
            return i == 0 ? abstractC7092c : abstractC7092c instanceof AbstractC7091b ? ((AbstractC7091b) abstractC7092c).mo2220a(i) : new C7089a(abstractC7092c, i);
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    /* renamed from: c */
    public static final <T, A extends Appendable> A m2212c(AbstractC7092c<? extends T> abstractC7092c, A a, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, AbstractC7236l<? super T, ? extends CharSequence> abstractC7236l) {
        C7261l.m1863e(abstractC7092c, "$this$joinTo");
        C7261l.m1863e(a, "buffer");
        C7261l.m1863e(charSequence, "separator");
        C7261l.m1863e(charSequence2, "prefix");
        C7261l.m1863e(charSequence3, "postfix");
        C7261l.m1863e(charSequence4, "truncated");
        a.append(charSequence2);
        int i2 = 0;
        for (T t : abstractC7092c) {
            i2++;
            if (i2 > 1) {
                a.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            C7112h.m2159a(a, t, abstractC7236l);
        }
        if (i >= 0 && i2 > i) {
            a.append(charSequence4);
        }
        a.append(charSequence3);
        return a;
    }

    /* renamed from: d */
    public static final <T> String m2211d(AbstractC7092c<? extends T> abstractC7092c, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, AbstractC7236l<? super T, ? extends CharSequence> abstractC7236l) {
        C7261l.m1863e(abstractC7092c, "$this$joinToString");
        C7261l.m1863e(charSequence, "separator");
        C7261l.m1863e(charSequence2, "prefix");
        C7261l.m1863e(charSequence3, "postfix");
        C7261l.m1863e(charSequence4, "truncated");
        String sb = ((StringBuilder) m2212c(abstractC7092c, new StringBuilder(), charSequence, charSequence2, charSequence3, i, charSequence4, abstractC7236l)).toString();
        C7261l.m1864d(sb, "joinTo(StringBuilder(), …ed, transform).toString()");
        return sb;
    }

    /* renamed from: e */
    public static /* synthetic */ String m2210e(AbstractC7092c abstractC7092c, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, AbstractC7236l abstractC7236l, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = "";
        CharSequence charSequence6 = (i2 & 2) != 0 ? charSequence5 : charSequence2;
        if ((i2 & 4) == 0) {
            charSequence5 = charSequence3;
        }
        int i3 = (i2 & 8) != 0 ? -1 : i;
        if ((i2 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i2 & 32) != 0) {
            abstractC7236l = null;
        }
        return m2211d(abstractC7092c, charSequence, charSequence6, charSequence5, i3, charSequence7, abstractC7236l);
    }

    /* renamed from: f */
    public static <T, R> AbstractC7092c<R> m2209f(AbstractC7092c<? extends T> abstractC7092c, AbstractC7236l<? super T, ? extends R> abstractC7236l) {
        C7261l.m1863e(abstractC7092c, "$this$map");
        C7261l.m1863e(abstractC7236l, "transform");
        return new C7100j(abstractC7092c, abstractC7236l);
    }

    /* renamed from: g */
    public static final <T, C extends Collection<? super T>> C m2208g(AbstractC7092c<? extends T> abstractC7092c, C c) {
        C7261l.m1863e(abstractC7092c, "$this$toCollection");
        C7261l.m1863e(c, "destination");
        for (T t : abstractC7092c) {
            c.add(t);
        }
        return c;
    }

    /* renamed from: h */
    public static <T> List<T> m2207h(AbstractC7092c<? extends T> abstractC7092c) {
        List<T> m1975l;
        C7261l.m1863e(abstractC7092c, "$this$toList");
        m1975l = C7170l.m1975l(m2206i(abstractC7092c));
        return m1975l;
    }

    /* renamed from: i */
    public static final <T> List<T> m2206i(AbstractC7092c<? extends T> abstractC7092c) {
        C7261l.m1863e(abstractC7092c, "$this$toMutableList");
        return (List) m2208g(abstractC7092c, new ArrayList());
    }
}
