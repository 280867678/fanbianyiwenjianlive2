package p426f.p429c0;

import p426f.p440x.p441b.AbstractC7578l;
import p426f.p440x.p442c.C7603l;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: f.c0.h */
/* loaded from: classes2.dex */
public class C7454h {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Object] */
    /* renamed from: a */
    public static <T> void m2286a(Appendable appendable, T t, AbstractC7578l<? super T, ? extends CharSequence> abstractC7578l) {
        CharSequence valueOf;
        C7603l.m1980e(appendable, "$this$appendElement");
        if (abstractC7578l != null) {
            t = (T) abstractC7578l.mo368a(t);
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
