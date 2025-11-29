package p063c.p118i.p119a.p120a.p154n2;

import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p154n2.p155n.C2330c;
import p063c.p118i.p119a.p120a.p154n2.p155n.C2333d;
import p063c.p118i.p119a.p120a.p154n2.p156o.C2342a;
import p063c.p118i.p119a.p120a.p154n2.p157p.C2353a;
import p063c.p118i.p119a.p120a.p154n2.p159r.C2359a;
import p063c.p118i.p119a.p120a.p154n2.p160s.C2365a;
import p063c.p118i.p119a.p120a.p154n2.p161t.C2368b;
import p063c.p118i.p119a.p120a.p154n2.p162u.C2377a;
import p063c.p118i.p119a.p120a.p154n2.p163v.C2382d;
import p063c.p118i.p119a.p120a.p154n2.p163v.C2392i;

/* renamed from: c.i.a.a.n2.i */
/* loaded from: classes.dex */
public interface AbstractC2322i {

    /* renamed from: a */
    public static final AbstractC2322i f9847a = new C2323a();

    /* renamed from: c.i.a.a.n2.i$a */
    /* loaded from: classes.dex */
    class C2323a implements AbstractC2322i {
        C2323a() {
        }

        @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2322i
        /* renamed from: a */
        public boolean mo18115a(C2521v0 c2521v0) {
            String str = c2521v0.f10668l;
            return "text/vtt".equals(str) || "text/x-ssa".equals(str) || "application/ttml+xml".equals(str) || "application/x-mp4-vtt".equals(str) || "application/x-subrip".equals(str) || "application/x-quicktime-tx3g".equals(str) || "application/cea-608".equals(str) || "application/x-mp4-cea-608".equals(str) || "application/cea-708".equals(str) || "application/dvbsubs".equals(str) || "application/pgs".equals(str);
        }

        @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2322i
        /* renamed from: b */
        public AbstractC2320g mo18114b(C2521v0 c2521v0) {
            String str = c2521v0.f10668l;
            if (str != null) {
                char c = 65535;
                switch (str.hashCode()) {
                    case -1351681404:
                        if (str.equals("application/dvbsubs")) {
                            c = 0;
                            break;
                        }
                        break;
                    case -1248334819:
                        if (str.equals("application/pgs")) {
                            c = 1;
                            break;
                        }
                        break;
                    case -1026075066:
                        if (str.equals("application/x-mp4-vtt")) {
                            c = 2;
                            break;
                        }
                        break;
                    case -1004728940:
                        if (str.equals("text/vtt")) {
                            c = 3;
                            break;
                        }
                        break;
                    case 691401887:
                        if (str.equals("application/x-quicktime-tx3g")) {
                            c = 4;
                            break;
                        }
                        break;
                    case 822864842:
                        if (str.equals("text/x-ssa")) {
                            c = 5;
                            break;
                        }
                        break;
                    case 930165504:
                        if (str.equals("application/x-mp4-cea-608")) {
                            c = 6;
                            break;
                        }
                        break;
                    case 1566015601:
                        if (str.equals("application/cea-608")) {
                            c = 7;
                            break;
                        }
                        break;
                    case 1566016562:
                        if (str.equals("application/cea-708")) {
                            c = '\b';
                            break;
                        }
                        break;
                    case 1668750253:
                        if (str.equals("application/x-subrip")) {
                            c = '\t';
                            break;
                        }
                        break;
                    case 1693976202:
                        if (str.equals("application/ttml+xml")) {
                            c = '\n';
                            break;
                        }
                        break;
                }
                switch (c) {
                    case 0:
                        return new C2342a(c2521v0.f10670n);
                    case 1:
                        return new C2353a();
                    case 2:
                        return new C2382d();
                    case 3:
                        return new C2392i();
                    case 4:
                        return new C2377a(c2521v0.f10670n);
                    case 5:
                        return new C2359a(c2521v0.f10670n);
                    case 6:
                    case 7:
                        return new C2330c(str, c2521v0.f10654D, 16000L);
                    case '\b':
                        return new C2333d(c2521v0.f10654D, c2521v0.f10670n);
                    case '\t':
                        return new C2365a();
                    case '\n':
                        return new C2368b();
                }
            }
            String valueOf = String.valueOf(str);
            throw new IllegalArgumentException(valueOf.length() != 0 ? "Attempted to create decoder for unsupported MIME type: ".concat(valueOf) : new String("Attempted to create decoder for unsupported MIME type: "));
        }
    }

    /* renamed from: a */
    boolean mo18115a(C2521v0 c2521v0);

    /* renamed from: b */
    AbstractC2320g mo18114b(C2521v0 c2521v0);
}
