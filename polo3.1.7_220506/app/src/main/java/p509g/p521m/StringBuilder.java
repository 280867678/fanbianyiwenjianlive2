package p509g.p521m;

import p509g.p514i.p515a.AbstractC6237b;
import p509g.p514i.p516b.Intrinsics;

/* renamed from: g.m.h */
/* loaded from: classes2.dex */
public class StringBuilder extends StringBuilderJVM {
    /* renamed from: a */
    public static final <T> void m335a(Appendable appendable, T t, AbstractC6237b<? super T, ? extends CharSequence> bVar) {
        Intrinsics.m373b(appendable, "$this$appendElement");
        if (bVar != null) {
            appendable.append((CharSequence) bVar.invoke(t));
            return;
        }
        if (t != null ? t instanceof CharSequence : true) {
            appendable.append((CharSequence) t);
        } else if (t instanceof Character) {
            appendable.append(((Character) t).charValue());
        } else {
            appendable.append(String.valueOf(t));
        }
    }
}
