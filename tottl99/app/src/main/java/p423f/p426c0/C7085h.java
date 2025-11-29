package p423f.p426c0;

import p423f.p437x.p438b.AbstractC7209l;
import p423f.p437x.p439c.C7234l;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: f.c0.h */
/* loaded from: classes2.dex */
public class C7085h {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Object] */
    /* renamed from: a */
    public static <T> void m30299a(Appendable appendable, T t, AbstractC7209l<? super T, ? extends CharSequence> abstractC7209l) {
        CharSequence valueOf;
        C7234l.m30617e(appendable, "$this$appendElement");
        if (abstractC7209l != null) {
            t = (T) abstractC7209l.mo21298a(t);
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
