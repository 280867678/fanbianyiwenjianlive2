package p063c.p099g.p100a.p101t;

import android.text.TextUtils;
import p063c.p099g.p100a.C1513p;

/* renamed from: c.g.a.t.f */
/* loaded from: classes.dex */
public class C1525f implements AbstractC1519c {
    /* renamed from: b */
    private String m20454b(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        return (lastIndexOf == -1 || lastIndexOf <= str.lastIndexOf(47) || (lastIndexOf + 2) + 4 <= str.length()) ? "" : str.substring(lastIndexOf + 1, str.length());
    }

    @Override // p063c.p099g.p100a.p101t.AbstractC1519c
    /* renamed from: a */
    public String mo20455a(String str) {
        String m20454b = m20454b(str);
        String m20482d = C1513p.m20482d(str);
        if (TextUtils.isEmpty(m20454b)) {
            return m20482d;
        }
        return m20482d + "." + m20454b;
    }
}
