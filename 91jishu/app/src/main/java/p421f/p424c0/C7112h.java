package p421f.p424c0;

import p421f.p435x.p436b.AbstractC7236l;
import p421f.p435x.p437c.C7261l;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: f.c0.h */
/* loaded from: classes2.dex */
public class C7112h {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Object] */
    /* renamed from: a */
    public static <T> void m2159a(Appendable appendable, T t, AbstractC7236l<? super T, ? extends CharSequence> abstractC7236l) {
        CharSequence valueOf;
        C7261l.m1863e(appendable, "$this$appendElement");
        if (abstractC7236l != null) {
            t = (T) abstractC7236l.mo336a(t);
        } else {
            if (!(t != 0 ? t instanceof CharSequence : true)) {
                if (t instanceof Character) {
                    appendable.append(((Character) t).charValue());
                    return;
                }
                valueOf = String.valueOf((Object) t);
                appendable.append(valueOf);
            }
        }
        valueOf = (CharSequence) t;
        appendable.append(valueOf);
    }
}
