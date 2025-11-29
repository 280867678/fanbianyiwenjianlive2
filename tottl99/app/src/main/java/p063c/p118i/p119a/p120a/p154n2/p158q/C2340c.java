package p063c.p118i.p119a.p120a.p154n2.p158q;

import android.text.Spannable;

/* renamed from: c.i.a.a.n2.q.c */
/* loaded from: classes.dex */
public final class C2340c {
    /* renamed from: a */
    public static void m11282a(Spannable spannable, Object obj, int i, int i2, int i3) {
        Object[] spans;
        for (Object obj2 : spannable.getSpans(i, i2, obj.getClass())) {
            if (spannable.getSpanStart(obj2) == i && spannable.getSpanEnd(obj2) == i2 && spannable.getSpanFlags(obj2) == i3) {
                spannable.removeSpan(obj2);
            }
        }
        spannable.setSpan(obj, i, i2, i3);
    }
}
