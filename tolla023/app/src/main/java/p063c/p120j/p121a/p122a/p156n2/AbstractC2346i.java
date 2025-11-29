package p063c.p120j.p121a.p122a.p156n2;

import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p156n2.p157n.C2354c;
import p063c.p120j.p121a.p122a.p156n2.p157n.C2357d;
import p063c.p120j.p121a.p122a.p156n2.p158o.C2366a;
import p063c.p120j.p121a.p122a.p156n2.p159p.C2377a;
import p063c.p120j.p121a.p122a.p156n2.p161r.C2383a;
import p063c.p120j.p121a.p122a.p156n2.p162s.C2389a;
import p063c.p120j.p121a.p122a.p156n2.p163t.C2392b;
import p063c.p120j.p121a.p122a.p156n2.p164u.C2401a;
import p063c.p120j.p121a.p122a.p156n2.p165v.C2406d;
import p063c.p120j.p121a.p122a.p156n2.p165v.C2416i;

/* renamed from: c.j.a.a.n2.i */
/* loaded from: classes.dex */
public interface AbstractC2346i {

    /* renamed from: a */
    public static final AbstractC2346i f9875a = new C2347a();

    /* renamed from: c.j.a.a.n2.i$a */
    /* loaded from: classes.dex */
    class C2347a implements AbstractC2346i {
        C2347a() {
        }

        @Override // p063c.p120j.p121a.p122a.p156n2.AbstractC2346i
        /* renamed from: a */
        public boolean mo19122a(C2545v0 c2545v0) {
            String str = c2545v0.f10696l;
            return "text/vtt".equals(str) || "text/x-ssa".equals(str) || "application/ttml+xml".equals(str) || "application/x-mp4-vtt".equals(str) || "application/x-subrip".equals(str) || "application/x-quicktime-tx3g".equals(str) || "application/cea-608".equals(str) || "application/x-mp4-cea-608".equals(str) || "application/cea-708".equals(str) || "application/dvbsubs".equals(str) || "application/pgs".equals(str);
        }

        @Override // p063c.p120j.p121a.p122a.p156n2.AbstractC2346i
        /* renamed from: b */
        public AbstractC2344g mo19121b(C2545v0 c2545v0) {
            String str = c2545v0.f10696l;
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
                        return new C2366a(c2545v0.f10698n);
                    case 1:
                        return new C2377a();
                    case 2:
                        return new C2406d();
                    case 3:
                        return new C2416i();
                    case 4:
                        return new C2401a(c2545v0.f10698n);
                    case 5:
                        return new C2383a(c2545v0.f10698n);
                    case 6:
                    case 7:
                        return new C2354c(str, c2545v0.f10682D, 16000L);
                    case '\b':
                        return new C2357d(c2545v0.f10682D, c2545v0.f10698n);
                    case '\t':
                        return new C2389a();
                    case '\n':
                        return new C2392b();
                }
            }
            String valueOf = String.valueOf(str);
            throw new IllegalArgumentException(valueOf.length() != 0 ? "Attempted to create decoder for unsupported MIME type: ".concat(valueOf) : new String("Attempted to create decoder for unsupported MIME type: "));
        }
    }

    /* renamed from: a */
    boolean mo19122a(C2545v0 c2545v0);

    /* renamed from: b */
    AbstractC2344g mo19121b(C2545v0 c2545v0);
}
