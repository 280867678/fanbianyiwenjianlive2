package p063c.p118i.p119a.p120a.p129i2;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p063c.p118i.p119a.p120a.p142k2.C2092a;
import p063c.p118i.p119a.p120a.p142k2.p147m.C2128f;
import p063c.p118i.p119a.p120a.p142k2.p147m.C2136j;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.i2.u */
/* loaded from: classes.dex */
public final class C2038u {

    /* renamed from: a */
    private static final Pattern f9013a = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");

    /* renamed from: b */
    public int f9014b = -1;

    /* renamed from: c */
    public int f9015c = -1;

    /* renamed from: b */
    private boolean m9851b(String str) {
        Matcher matcher = f9013a.matcher(str);
        if (matcher.find()) {
            try {
                int parseInt = Integer.parseInt((String) C2458p0.m11962i(matcher.group(1)), 16);
                int parseInt2 = Integer.parseInt((String) C2458p0.m11962i(matcher.group(2)), 16);
                if (parseInt <= 0 && parseInt2 <= 0) {
                    return false;
                }
                this.f9014b = parseInt;
                this.f9015c = parseInt2;
                return true;
            } catch (NumberFormatException unused) {
                return false;
            }
        }
        return false;
    }

    /* renamed from: a */
    public boolean mo7836a() {
        return (this.f9014b == -1 || this.f9015c == -1) ? false : true;
    }

    /* renamed from: c */
    public boolean mo7837c(C2092a c2092a) {
        for (int i = 0; i < c2092a.mo7970E(); i++) {
            C2092a.AbstractC2094b mo7969D = c2092a.mo7969D(i);
            if (mo7969D instanceof C2128f) {
                C2128f c2128f = (C2128f) mo7969D;
                if ("iTunSMPB".equals(c2128f.f9268c) && m9851b(c2128f.f9269d)) {
                    return true;
                }
            } else if (mo7969D instanceof C2136j) {
                C2136j c2136j = (C2136j) mo7969D;
                if ("com.apple.iTunes".equals(c2136j.f9280b) && "iTunSMPB".equals(c2136j.f9281c) && m9851b(c2136j.f9282d)) {
                    return true;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    /* renamed from: d */
    public boolean mo7838d(int i) {
        int i2 = i >> 12;
        int i3 = i & 4095;
        if (i2 > 0 || i3 > 0) {
            this.f9014b = i2;
            this.f9015c = i3;
            return true;
        }
        return false;
    }
}
