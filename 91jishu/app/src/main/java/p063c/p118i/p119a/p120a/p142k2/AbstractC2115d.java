package p063c.p118i.p119a.p120a.p142k2;

import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p142k2.p143i.C2123b;
import p063c.p118i.p119a.p120a.p142k2.p144j.C2126b;
import p063c.p118i.p119a.p120a.p142k2.p146l.C2132a;
import p063c.p118i.p119a.p120a.p142k2.p147m.C2150h;
import p063c.p118i.p119a.p120a.p142k2.p149o.C2178c;

/* renamed from: c.i.a.a.k2.d */
/* loaded from: classes.dex */
public interface AbstractC2115d {

    /* renamed from: a */
    public static final AbstractC2115d f9209a = new C2116a();

    /* renamed from: c.i.a.a.k2.d$a */
    /* loaded from: classes.dex */
    class C2116a implements AbstractC2115d {
        C2116a() {
        }

        @Override // p063c.p118i.p119a.p120a.p142k2.AbstractC2115d
        /* renamed from: a */
        public boolean mo18632a(C2521v0 c2521v0) {
            String str = c2521v0.f10668l;
            return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
        }

        @Override // p063c.p118i.p119a.p120a.p142k2.AbstractC2115d
        /* renamed from: b */
        public AbstractC2114c mo18631b(C2521v0 c2521v0) {
            String str = c2521v0.f10668l;
            if (str != null) {
                char c = 65535;
                switch (str.hashCode()) {
                    case -1354451219:
                        if (str.equals("application/vnd.dvb.ait")) {
                            c = 0;
                            break;
                        }
                        break;
                    case -1348231605:
                        if (str.equals("application/x-icy")) {
                            c = 1;
                            break;
                        }
                        break;
                    case -1248341703:
                        if (str.equals("application/id3")) {
                            c = 2;
                            break;
                        }
                        break;
                    case 1154383568:
                        if (str.equals("application/x-emsg")) {
                            c = 3;
                            break;
                        }
                        break;
                    case 1652648887:
                        if (str.equals("application/x-scte35")) {
                            c = 4;
                            break;
                        }
                        break;
                }
                switch (c) {
                    case 0:
                        return new C2123b();
                    case 1:
                        return new C2132a();
                    case 2:
                        return new C2150h();
                    case 3:
                        return new C2126b();
                    case 4:
                        return new C2178c();
                }
            }
            String valueOf = String.valueOf(str);
            throw new IllegalArgumentException(valueOf.length() != 0 ? "Attempted to create decoder for unsupported MIME type: ".concat(valueOf) : new String("Attempted to create decoder for unsupported MIME type: "));
        }
    }

    /* renamed from: a */
    boolean mo18632a(C2521v0 c2521v0);

    /* renamed from: b */
    AbstractC2114c mo18631b(C2521v0 c2521v0);
}
