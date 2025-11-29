package p509g.p520l;

import p509g.p514i.p515a.AbstractC6237b;
import p509g.p514i.p516b.Intrinsics;
import p509g.p521m.StringBuilder;

/* renamed from: g.l.f */
/* loaded from: classes2.dex */
public class _Sequences extends _SequencesJvm {
    /* renamed from: a */
    public static final <T, R> Sequence<R> m347a(Sequence<? extends T> aVar, AbstractC6237b<? super T, ? extends R> bVar) {
        Intrinsics.m373b(aVar, "$this$map");
        Intrinsics.m373b(bVar, "transform");
        return new C6257g(aVar, bVar);
    }

    /* renamed from: a */
    public static final <T, A extends Appendable> A m346a(Sequence<? extends T> aVar, A a, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, AbstractC6237b<? super T, ? extends CharSequence> bVar) {
        Intrinsics.m373b(aVar, "$this$joinTo");
        Intrinsics.m373b(a, "buffer");
        Intrinsics.m373b(charSequence, "separator");
        Intrinsics.m373b(charSequence2, "prefix");
        Intrinsics.m373b(charSequence3, "postfix");
        Intrinsics.m373b(charSequence4, "truncated");
        a.append(charSequence2);
        int i2 = 0;
        for (Object obj : aVar) {
            i2++;
            if (i2 > 1) {
                a.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            StringBuilder.m335a(a, obj, bVar);
        }
        if (i >= 0 && i2 > i) {
            a.append(charSequence4);
        }
        a.append(charSequence3);
        return a;
    }

    /* renamed from: a */
    public static /* synthetic */ String m344a(Sequence aVar, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, AbstractC6237b bVar, int i2, Object obj) {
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
        if ((i2 & 32) != 0) {
            bVar = null;
        }
        return m345a(aVar, charSequence, charSequence6, charSequence5, i3, charSequence4, bVar);
    }

    /* renamed from: a */
    public static final <T> String m345a(Sequence<? extends T> aVar, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, AbstractC6237b<? super T, ? extends CharSequence> bVar) {
        Intrinsics.m373b(aVar, "$this$joinToString");
        Intrinsics.m373b(charSequence, "separator");
        Intrinsics.m373b(charSequence2, "prefix");
        Intrinsics.m373b(charSequence3, "postfix");
        Intrinsics.m373b(charSequence4, "truncated");
        StringBuilder sb = new StringBuilder();
        m346a(aVar, sb, charSequence, charSequence2, charSequence3, i, charSequence4, bVar);
        String sb2 = sb.toString();
        Intrinsics.m377a((Object) sb2, "joinTo(StringBuilder(), …ed, transform).toString()");
        return sb2;
    }
}
