package p063c.p254o.p255a.p258d;

import android.text.TextUtils;
import p063c.p254o.p255a.p260f.C3202g;
import p063c.p254o.p255a.p260f.C3205h;
import p063c.p254o.p261b.p262a.p263a.C3207b;

/* renamed from: c.o.a.d.b */
/* loaded from: classes.dex */
public class C3187b {
    /* renamed from: a */
    public static String m14870a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return new String(C3207b.m14807d(C3202g.m14826c(str.getBytes()), 2), "UTF-8");
        } catch (Exception e) {
            C3205h.m14822d("", e, new Object[0]);
            return "";
        }
    }
}
