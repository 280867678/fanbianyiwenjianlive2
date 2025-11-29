package kotlin.text;

import kotlin.jvm.internal.h;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: StringBuilder.kt */
/* loaded from: classes2.dex */
public class o extends n {
    public static <T> void a(Appendable appendable, T t, wt<? super T, ? extends CharSequence> wtVar) {
        h.b(appendable, "$this$appendElement");
        if (wtVar != null) {
            appendable.append(wtVar.invoke(t));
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
