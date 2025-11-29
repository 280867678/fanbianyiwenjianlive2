package p426f.p428b0;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p426f.p429c0.C7454h;
import p426f.p430s.C7512l;
import p426f.p440x.p441b.AbstractC7578l;
import p426f.p440x.p442c.C7603l;
import p426f.p440x.p442c.p443w.AbstractC7615a;

/* renamed from: f.b0.i */
/* loaded from: classes2.dex */
public class C7440i extends C7439h {

    /* renamed from: f.b0.i$a */
    /* loaded from: classes2.dex */
    public static final class C7441a implements Iterable<T>, AbstractC7615a {

        /* renamed from: a */
        final /* synthetic */ AbstractC7434c f29857a;

        public C7441a(AbstractC7434c abstractC7434c) {
            this.f29857a = abstractC7434c;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return this.f29857a.iterator();
        }
    }

    /* renamed from: a */
    public static <T> Iterable<T> m2343a(AbstractC7434c<? extends T> abstractC7434c) {
        C7603l.m1980e(abstractC7434c, "$this$asIterable");
        return new C7441a(abstractC7434c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static <T> AbstractC7434c<T> m2342b(AbstractC7434c<? extends T> abstractC7434c, int i) {
        C7603l.m1980e(abstractC7434c, "$this$drop");
        if (i >= 0) {
            return i == 0 ? abstractC7434c : abstractC7434c instanceof AbstractC7433b ? ((AbstractC7433b) abstractC7434c).mo2349a(i) : new C7431a(abstractC7434c, i);
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    /* renamed from: c */
    public static final <T, A extends Appendable> A m2341c(AbstractC7434c<? extends T> abstractC7434c, A a, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, AbstractC7578l<? super T, ? extends CharSequence> abstractC7578l) {
        C7603l.m1980e(abstractC7434c, "$this$joinTo");
        C7603l.m1980e(a, "buffer");
        C7603l.m1980e(charSequence, "separator");
        C7603l.m1980e(charSequence2, "prefix");
        C7603l.m1980e(charSequence3, "postfix");
        C7603l.m1980e(charSequence4, "truncated");
        a.append(charSequence2);
        int i2 = 0;
        for (T t : abstractC7434c) {
            i2++;
            if (i2 > 1) {
                a.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            C7454h.m2286a(a, t, abstractC7578l);
        }
        if (i >= 0 && i2 > i) {
            a.append(charSequence4);
        }
        a.append(charSequence3);
        return a;
    }

    /* renamed from: d */
    public static final <T> String m2340d(AbstractC7434c<? extends T> abstractC7434c, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, AbstractC7578l<? super T, ? extends CharSequence> abstractC7578l) {
        C7603l.m1980e(abstractC7434c, "$this$joinToString");
        C7603l.m1980e(charSequence, "separator");
        C7603l.m1980e(charSequence2, "prefix");
        C7603l.m1980e(charSequence3, "postfix");
        C7603l.m1980e(charSequence4, "truncated");
        String sb = ((StringBuilder) m2341c(abstractC7434c, new StringBuilder(), charSequence, charSequence2, charSequence3, i, charSequence4, abstractC7578l)).toString();
        C7603l.m1981d(sb, "joinTo(StringBuilder(), …ed, transform).toString()");
        return sb;
    }

    /* renamed from: e */
    public static /* synthetic */ String m2339e(AbstractC7434c abstractC7434c, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, AbstractC7578l abstractC7578l, int i2, Object obj) {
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
            abstractC7578l = null;
        }
        return m2340d(abstractC7434c, charSequence, charSequence6, charSequence5, i3, charSequence7, abstractC7578l);
    }

    /* renamed from: f */
    public static <T, R> AbstractC7434c<R> m2338f(AbstractC7434c<? extends T> abstractC7434c, AbstractC7578l<? super T, ? extends R> abstractC7578l) {
        C7603l.m1980e(abstractC7434c, "$this$map");
        C7603l.m1980e(abstractC7578l, "transform");
        return new C7442j(abstractC7434c, abstractC7578l);
    }

    /* renamed from: g */
    public static final <T, C extends Collection<? super T>> C m2337g(AbstractC7434c<? extends T> abstractC7434c, C c) {
        C7603l.m1980e(abstractC7434c, "$this$toCollection");
        C7603l.m1980e(c, "destination");
        for (T t : abstractC7434c) {
            c.add(t);
        }
        return c;
    }

    /* renamed from: h */
    public static <T> List<T> m2336h(AbstractC7434c<? extends T> abstractC7434c) {
        List<T> m2094m;
        C7603l.m1980e(abstractC7434c, "$this$toList");
        m2094m = C7512l.m2094m(m2335i(abstractC7434c));
        return m2094m;
    }

    /* renamed from: i */
    public static final <T> List<T> m2335i(AbstractC7434c<? extends T> abstractC7434c) {
        C7603l.m1980e(abstractC7434c, "$this$toMutableList");
        return (List) m2337g(abstractC7434c, new ArrayList());
    }
}
