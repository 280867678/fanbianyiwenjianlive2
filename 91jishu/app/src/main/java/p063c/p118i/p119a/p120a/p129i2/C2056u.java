package p063c.p118i.p119a.p120a.p129i2;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p063c.p118i.p119a.p120a.p142k2.C2110a;
import p063c.p118i.p119a.p120a.p142k2.p147m.C2146f;
import p063c.p118i.p119a.p120a.p142k2.p147m.C2154j;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.i2.u */
/* loaded from: classes.dex */
public final class C2056u {

    /* renamed from: a */
    private static final Pattern f9019a = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");

    /* renamed from: b */
    public int f9020b = -1;

    /* renamed from: c */
    public int f9021c = -1;

    /* renamed from: b */
    private boolean m18887b(String str) {
        Matcher matcher = f9019a.matcher(str);
        if (matcher.find()) {
            try {
                int parseInt = Integer.parseInt((String) C2476p0.m17387i(matcher.group(1)), 16);
                int parseInt2 = Integer.parseInt((String) C2476p0.m17387i(matcher.group(2)), 16);
                if (parseInt <= 0 && parseInt2 <= 0) {
                    return false;
                }
                this.f9020b = parseInt;
                this.f9021c = parseInt2;
                return true;
            } catch (NumberFormatException unused) {
                return false;
            }
        }
        return false;
    }

    /* renamed from: a */
    public boolean m18888a() {
        return (this.f9020b == -1 || this.f9021c == -1) ? false : true;
    }

    /* renamed from: c */
    public boolean m18886c(C2110a c2110a) {
        for (int i = 0; i < c2110a.m18638E(); i++) {
            C2110a.AbstractC2112b m18639D = c2110a.m18639D(i);
            if (m18639D instanceof C2146f) {
                C2146f c2146f = (C2146f) m18639D;
                if ("iTunSMPB".equals(c2146f.f9274c) && m18887b(c2146f.f9275d)) {
                    return true;
                }
            } else if (m18639D instanceof C2154j) {
                C2154j c2154j = (C2154j) m18639D;
                if ("com.apple.iTunes".equals(c2154j.f9286b) && "iTunSMPB".equals(c2154j.f9287c) && m18887b(c2154j.f9288d)) {
                    return true;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    /* renamed from: d */
    public boolean m18885d(int i) {
        int i2 = i >> 12;
        int i3 = i & 4095;
        if (i2 > 0 || i3 > 0) {
            this.f9020b = i2;
            this.f9021c = i3;
            return true;
        }
        return false;
    }
}
