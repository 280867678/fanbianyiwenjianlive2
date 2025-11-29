package p063c.p118i.p119a.p120a.p154n2;

import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p154n2.p155n.C2312c;
import p063c.p118i.p119a.p120a.p154n2.p155n.C2315d;
import p063c.p118i.p119a.p120a.p154n2.p156o.C2324a;
import p063c.p118i.p119a.p120a.p154n2.p157p.C2335a;
import p063c.p118i.p119a.p120a.p154n2.p159r.C2341a;
import p063c.p118i.p119a.p120a.p154n2.p160s.C2347a;
import p063c.p118i.p119a.p120a.p154n2.p161t.C2350b;
import p063c.p118i.p119a.p120a.p154n2.p162u.C2359a;
import p063c.p118i.p119a.p120a.p154n2.p163v.C2364d;
import p063c.p118i.p119a.p120a.p154n2.p163v.C2374i;

/* renamed from: c.i.a.a.n2.i */
/* loaded from: classes.dex */
public interface AbstractC2304i {

    /* renamed from: a */
    public static final AbstractC2304i f9841a = new C2305a();

    /* renamed from: c.i.a.a.n2.i$a */
    /* loaded from: classes.dex */
    class C2305a implements AbstractC2304i {
        C2305a() {
        }

        @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2304i
        /* renamed from: a */
        public boolean mo8597a(C2503v0 c2503v0) {
            String str = c2503v0.f10662l;
            return "text/vtt".equals(str) || "text/x-ssa".equals(str) || "application/ttml+xml".equals(str) || "application/x-mp4-vtt".equals(str) || "application/x-subrip".equals(str) || "application/x-quicktime-tx3g".equals(str) || "application/cea-608".equals(str) || "application/x-mp4-cea-608".equals(str) || "application/cea-708".equals(str) || "application/dvbsubs".equals(str) || "application/pgs".equals(str);
        }

        @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2304i
        /* renamed from: b */
        public AbstractC2302g mo8598b(C2503v0 c2503v0) {
            String str = c2503v0.f10662l;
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
                        return new C2324a(c2503v0.f10664n);
                    case 1:
                        return new C2335a();
                    case 2:
                        return new C2364d();
                    case 3:
                        return new C2374i();
                    case 4:
                        return new C2359a(c2503v0.f10664n);
                    case 5:
                        return new C2341a(c2503v0.f10664n);
                    case 6:
                    case 7:
                        return new C2312c(str, c2503v0.f10648D, 16000L);
                    case '\b':
                        return new C2315d(c2503v0.f10648D, c2503v0.f10664n);
                    case '\t':
                        return new C2347a();
                    case '\n':
                        return new C2350b();
                }
            }
            String valueOf = String.valueOf(str);
            throw new IllegalArgumentException(valueOf.length() != 0 ? "Attempted to create decoder for unsupported MIME type: ".concat(valueOf) : new String("Attempted to create decoder for unsupported MIME type: "));
        }
    }

    /* renamed from: a */
    boolean mo8597a(C2503v0 c2503v0);

    /* renamed from: b */
    AbstractC2302g mo8598b(C2503v0 c2503v0);
}
