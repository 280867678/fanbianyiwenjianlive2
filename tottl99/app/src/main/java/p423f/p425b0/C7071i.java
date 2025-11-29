package p423f.p425b0;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p423f.p426c0.C7085h;
import p423f.p427s.C7143l;
import p423f.p437x.p438b.AbstractC7209l;
import p423f.p437x.p439c.C7234l;
import p423f.p437x.p439c.p440v.AbstractC7245a;

/* renamed from: f.b0.i */
/* loaded from: classes2.dex */
public class C7071i extends C7070h {

    /* renamed from: f.b0.i$a */
    /* loaded from: classes2.dex */
    public static final class C7072a implements Iterable<T>, AbstractC7245a {

        /* renamed from: a */
        final /* synthetic */ AbstractC7065c f26250a;

        public C7072a(AbstractC7065c abstractC7065c) {
            this.f26250a = abstractC7065c;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return this.f26250a.iterator();
        }
    }

    /* renamed from: a */
    public static <T> Iterable<T> m30244a(AbstractC7065c<? extends T> abstractC7065c) {
        C7234l.m30617e(abstractC7065c, "$this$asIterable");
        return new C7072a(abstractC7065c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static <T> AbstractC7065c<T> m30245b(AbstractC7065c<? extends T> abstractC7065c, int i) {
        C7234l.m30617e(abstractC7065c, "$this$drop");
        if (i >= 0) {
            return i == 0 ? abstractC7065c : abstractC7065c instanceof AbstractC7064b ? ((AbstractC7064b) abstractC7065c).mo24796a(i) : new C7062a(abstractC7065c, i);
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    /* renamed from: c */
    public static final <T, A extends Appendable> A m30246c(AbstractC7065c<? extends T> abstractC7065c, A a, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, AbstractC7209l<? super T, ? extends CharSequence> abstractC7209l) {
        C7234l.m30617e(abstractC7065c, "$this$joinTo");
        C7234l.m30617e(a, "buffer");
        C7234l.m30617e(charSequence, "separator");
        C7234l.m30617e(charSequence2, "prefix");
        C7234l.m30617e(charSequence3, "postfix");
        C7234l.m30617e(charSequence4, "truncated");
        a.append(charSequence2);
        int i2 = 0;
        for (T t : abstractC7065c) {
            i2++;
            if (i2 > 1) {
                a.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            C7085h.m30299a(a, t, abstractC7209l);
        }
        if (i >= 0 && i2 > i) {
            a.append(charSequence4);
        }
        a.append(charSequence3);
        return a;
    }

    /* renamed from: d */
    public static final <T> String m30247d(AbstractC7065c<? extends T> abstractC7065c, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, AbstractC7209l<? super T, ? extends CharSequence> abstractC7209l) {
        C7234l.m30617e(abstractC7065c, "$this$joinToString");
        C7234l.m30617e(charSequence, "separator");
        C7234l.m30617e(charSequence2, "prefix");
        C7234l.m30617e(charSequence3, "postfix");
        C7234l.m30617e(charSequence4, "truncated");
        String sb = ((StringBuilder) m30246c(abstractC7065c, new StringBuilder(), charSequence, charSequence2, charSequence3, i, charSequence4, abstractC7209l)).toString();
        C7234l.m30616d(sb, "joinTo(StringBuilder(), …ed, transform).toString()");
        return sb;
    }

    /* renamed from: e */
    public static /* synthetic */ String m30248e(AbstractC7065c abstractC7065c, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, AbstractC7209l abstractC7209l, int i2, Object obj) {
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
            abstractC7209l = null;
        }
        return m30247d(abstractC7065c, charSequence, charSequence6, charSequence5, i3, charSequence7, abstractC7209l);
    }

    /* renamed from: f */
    public static <T, R> AbstractC7065c<R> m30249f(AbstractC7065c<? extends T> abstractC7065c, AbstractC7209l<? super T, ? extends R> abstractC7209l) {
        C7234l.m30617e(abstractC7065c, "$this$map");
        C7234l.m30617e(abstractC7209l, "transform");
        return new C7073j(abstractC7065c, abstractC7209l);
    }

    /* renamed from: g */
    public static final <T, C extends Collection<? super T>> C m30250g(AbstractC7065c<? extends T> abstractC7065c, C c) {
        C7234l.m30617e(abstractC7065c, "$this$toCollection");
        C7234l.m30617e(c, "destination");
        for (T t : abstractC7065c) {
            c.add(t);
        }
        return c;
    }

    /* renamed from: h */
    public static <T> List<T> m30251h(AbstractC7065c<? extends T> abstractC7065c) {
        List<T> m30491l;
        C7234l.m30617e(abstractC7065c, "$this$toList");
        m30491l = C7143l.m30491l(m30252i(abstractC7065c));
        return m30491l;
    }

    /* renamed from: i */
    public static final <T> List<T> m30252i(AbstractC7065c<? extends T> abstractC7065c) {
        C7234l.m30617e(abstractC7065c, "$this$toMutableList");
        return (List) m30250g(abstractC7065c, new ArrayList());
    }
}
