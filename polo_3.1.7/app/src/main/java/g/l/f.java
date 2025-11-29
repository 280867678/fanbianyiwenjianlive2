package g.l;

import g.i.a.b;
import g.i.b.d;
import g.m.h;

/* compiled from: _Sequences.kt */
/* loaded from: classes2.dex */
public class f extends e {
    public static final <T, R> a<R> a(a<? extends T> aVar, b<? super T, ? extends R> bVar) {
        d.b(aVar, "$this$map");
        d.b(bVar, "transform");
        return new g(aVar, bVar);
    }

    public static final <T, A extends Appendable> A a(a<? extends T> aVar, A a2, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i2, CharSequence charSequence4, b<? super T, ? extends CharSequence> bVar) {
        d.b(aVar, "$this$joinTo");
        d.b(a2, "buffer");
        d.b(charSequence, "separator");
        d.b(charSequence2, "prefix");
        d.b(charSequence3, "postfix");
        d.b(charSequence4, "truncated");
        a2.append(charSequence2);
        int i3 = 0;
        for (Object obj : aVar) {
            i3++;
            if (i3 > 1) {
                a2.append(charSequence);
            }
            if (i2 >= 0 && i3 > i2) {
                break;
            }
            h.a(a2, obj, bVar);
        }
        if (i2 >= 0 && i3 > i2) {
            a2.append(charSequence4);
        }
        a2.append(charSequence3);
        return a2;
    }

    public static /* synthetic */ String a(a aVar, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i2, CharSequence charSequence4, b bVar, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = "";
        CharSequence charSequence6 = (i3 & 2) != 0 ? charSequence5 : charSequence2;
        if ((i3 & 4) == 0) {
            charSequence5 = charSequence3;
        }
        int i4 = (i3 & 8) != 0 ? -1 : i2;
        if ((i3 & 16) != 0) {
            charSequence4 = "...";
        }
        if ((i3 & 32) != 0) {
            bVar = null;
        }
        return a(aVar, charSequence, charSequence6, charSequence5, i4, charSequence4, bVar);
    }

    public static final <T> String a(a<? extends T> aVar, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i2, CharSequence charSequence4, b<? super T, ? extends CharSequence> bVar) {
        d.b(aVar, "$this$joinToString");
        d.b(charSequence, "separator");
        d.b(charSequence2, "prefix");
        d.b(charSequence3, "postfix");
        d.b(charSequence4, "truncated");
        StringBuilder sb = new StringBuilder();
        a(aVar, sb, charSequence, charSequence2, charSequence3, i2, charSequence4, bVar);
        String sb2 = sb.toString();
        d.a((Object) sb2, "joinTo(StringBuilder(), …ed, transform).toString()");
        return sb2;
    }
}
