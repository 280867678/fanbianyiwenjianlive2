package p063c.p099g.p100a.p101t;

import android.text.TextUtils;
import p063c.p099g.p100a.C1495p;

/* renamed from: c.g.a.t.f */
/* loaded from: classes.dex */
public class C1507f implements AbstractC1501c {
    /* renamed from: b */
    private String m7602b(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        return (lastIndexOf == -1 || lastIndexOf <= str.lastIndexOf(47) || (lastIndexOf + 2) + 4 <= str.length()) ? "" : str.substring(lastIndexOf + 1, str.length());
    }

    @Override // p063c.p099g.p100a.p101t.AbstractC1501c
    /* renamed from: a */
    public String mo6851a(String str) {
        String m7602b = m7602b(str);
        String m7572d = C1495p.m7572d(str);
        if (TextUtils.isEmpty(m7602b)) {
            return m7572d;
        }
        return m7572d + "." + m7602b;
    }
}
