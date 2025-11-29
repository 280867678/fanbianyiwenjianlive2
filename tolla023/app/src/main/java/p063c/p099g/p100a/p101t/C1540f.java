package p063c.p099g.p100a.p101t;

import android.text.TextUtils;
import p063c.p099g.p100a.C1528p;

/* renamed from: c.g.a.t.f */
/* loaded from: classes.dex */
public class C1540f implements AbstractC1534c {
    /* renamed from: b */
    private String m21484b(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        return (lastIndexOf == -1 || lastIndexOf <= str.lastIndexOf(47) || (lastIndexOf + 2) + 4 <= str.length()) ? "" : str.substring(lastIndexOf + 1, str.length());
    }

    @Override // p063c.p099g.p100a.p101t.AbstractC1534c
    /* renamed from: a */
    public String mo21485a(String str) {
        String m21484b = m21484b(str);
        String m21512d = C1528p.m21512d(str);
        if (TextUtils.isEmpty(m21484b)) {
            return m21512d;
        }
        return m21512d + "." + m21484b;
    }
}
