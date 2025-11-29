package p063c.p254o.p255a.p258d;

import android.text.TextUtils;
import p063c.p254o.p255a.p260f.C3184g;
import p063c.p254o.p255a.p260f.C3187h;
import p063c.p254o.p261b.p262a.p263a.C3189b;

/* renamed from: c.o.a.d.b */
/* loaded from: classes.dex */
public class C3169b {
    /* renamed from: a */
    public static String m14910a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return new String(C3189b.m14973d(C3184g.m14954c(str.getBytes()), 2), "UTF-8");
        } catch (Exception e) {
            C3187h.m14958d("", e, new Object[0]);
            return "";
        }
    }
}
