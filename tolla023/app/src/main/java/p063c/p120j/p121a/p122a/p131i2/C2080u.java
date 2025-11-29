package p063c.p120j.p121a.p122a.p131i2;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p063c.p120j.p121a.p122a.p144k2.C2134a;
import p063c.p120j.p121a.p122a.p144k2.p149m.C2170f;
import p063c.p120j.p121a.p122a.p144k2.p149m.C2178j;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.i2.u */
/* loaded from: classes.dex */
public final class C2080u {

    /* renamed from: a */
    private static final Pattern f9047a = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");

    /* renamed from: b */
    public int f9048b = -1;

    /* renamed from: c */
    public int f9049c = -1;

    /* renamed from: b */
    private boolean m19894b(String str) {
        Matcher matcher = f9047a.matcher(str);
        if (matcher.find()) {
            try {
                int parseInt = Integer.parseInt((String) C2500p0.m18394i(matcher.group(1)), 16);
                int parseInt2 = Integer.parseInt((String) C2500p0.m18394i(matcher.group(2)), 16);
                if (parseInt <= 0 && parseInt2 <= 0) {
                    return false;
                }
                this.f9048b = parseInt;
                this.f9049c = parseInt2;
                return true;
            } catch (NumberFormatException unused) {
                return false;
            }
        }
        return false;
    }

    /* renamed from: a */
    public boolean m19895a() {
        return (this.f9048b == -1 || this.f9049c == -1) ? false : true;
    }

    /* renamed from: c */
    public boolean m19893c(C2134a c2134a) {
        for (int i = 0; i < c2134a.m19645E(); i++) {
            C2134a.AbstractC2136b m19646D = c2134a.m19646D(i);
            if (m19646D instanceof C2170f) {
                C2170f c2170f = (C2170f) m19646D;
                if ("iTunSMPB".equals(c2170f.f9302c) && m19894b(c2170f.f9303d)) {
                    return true;
                }
            } else if (m19646D instanceof C2178j) {
                C2178j c2178j = (C2178j) m19646D;
                if ("com.apple.iTunes".equals(c2178j.f9314b) && "iTunSMPB".equals(c2178j.f9315c) && m19894b(c2178j.f9316d)) {
                    return true;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    /* renamed from: d */
    public boolean m19892d(int i) {
        int i2 = i >> 12;
        int i3 = i & 4095;
        if (i2 > 0 || i3 > 0) {
            this.f9048b = i2;
            this.f9049c = i3;
            return true;
        }
        return false;
    }
}
