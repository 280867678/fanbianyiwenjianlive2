package p063c.p120j.p121a.p122a.p144k2;

import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p144k2.p145i.C2147b;
import p063c.p120j.p121a.p122a.p144k2.p146j.C2150b;
import p063c.p120j.p121a.p122a.p144k2.p148l.C2156a;
import p063c.p120j.p121a.p122a.p144k2.p149m.C2174h;
import p063c.p120j.p121a.p122a.p144k2.p151o.C2202c;

/* renamed from: c.j.a.a.k2.d */
/* loaded from: classes.dex */
public interface AbstractC2139d {

    /* renamed from: a */
    public static final AbstractC2139d f9237a = new C2140a();

    /* renamed from: c.j.a.a.k2.d$a */
    /* loaded from: classes.dex */
    class C2140a implements AbstractC2139d {
        C2140a() {
        }

        @Override // p063c.p120j.p121a.p122a.p144k2.AbstractC2139d
        /* renamed from: a */
        public boolean mo19639a(C2545v0 c2545v0) {
            String str = c2545v0.f10696l;
            return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
        }

        @Override // p063c.p120j.p121a.p122a.p144k2.AbstractC2139d
        /* renamed from: b */
        public AbstractC2138c mo19638b(C2545v0 c2545v0) {
            String str = c2545v0.f10696l;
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
                        return new C2147b();
                    case 1:
                        return new C2156a();
                    case 2:
                        return new C2174h();
                    case 3:
                        return new C2150b();
                    case 4:
                        return new C2202c();
                }
            }
            String valueOf = String.valueOf(str);
            throw new IllegalArgumentException(valueOf.length() != 0 ? "Attempted to create decoder for unsupported MIME type: ".concat(valueOf) : new String("Attempted to create decoder for unsupported MIME type: "));
        }
    }

    /* renamed from: a */
    boolean mo19639a(C2545v0 c2545v0);

    /* renamed from: b */
    AbstractC2138c mo19638b(C2545v0 c2545v0);
}
