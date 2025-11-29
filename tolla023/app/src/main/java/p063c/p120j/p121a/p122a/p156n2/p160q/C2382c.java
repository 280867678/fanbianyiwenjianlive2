package p063c.p120j.p121a.p122a.p156n2.p160q;

import android.text.Spannable;

/* renamed from: c.j.a.a.n2.q.c */
/* loaded from: classes.dex */
public final class C2382c {
    /* renamed from: a */
    public static void m18982a(Spannable spannable, Object obj, int i, int i2, int i3) {
        Object[] spans;
        for (Object obj2 : spannable.getSpans(i, i2, obj.getClass())) {
            if (spannable.getSpanStart(obj2) == i && spannable.getSpanEnd(obj2) == i2 && spannable.getSpanFlags(obj2) == i3) {
                spannable.removeSpan(obj2);
            }
        }
        spannable.setSpan(obj, i, i2, i3);
    }
}
