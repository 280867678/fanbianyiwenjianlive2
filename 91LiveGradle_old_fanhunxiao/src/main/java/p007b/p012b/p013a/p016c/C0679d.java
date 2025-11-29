package p007b.p012b.p013a.p016c;

import com.koushikdutta.async.AsyncServer;
import com.koushikdutta.async.http.BodyDecoderException;
import com.koushikdutta.async.http.Protocol;
import com.koushikdutta.async.http.filter.ChunkedInputFilter;
import p007b.p012b.p013a.AbstractC0710p;
import p007b.p012b.p013a.C0716u;
import p007b.p012b.p013a.p014a.AbstractC0603a;
import p007b.p012b.p013a.p016c.p017a.AbstractC0627a;
import p007b.p012b.p013a.p016c.p017a.C0629c;
import p007b.p012b.p013a.p016c.p017a.C0632f;
import p007b.p012b.p013a.p016c.p017a.C0637j;
import p007b.p012b.p013a.p016c.p017a.C0641n;
import p007b.p012b.p013a.p016c.p018b.C0645c;
import p007b.p012b.p013a.p016c.p018b.C0651i;
import p007b.p012b.p013a.p016c.p018b.C0652j;

/* renamed from: b.b.a.c.d */
public class C0679d {

    /* renamed from: b.b.a.c.d$a */
    static class C0680a extends C0716u {
        /* renamed from: a */
        public static C0680a m290a(AsyncServer asyncServer, Exception exc) {
            C0680a aVar = new C0680a();
            asyncServer.mo34553a(new RunnableC0653c(aVar, exc));
            return aVar;
        }
    }

    /* renamed from: a */
    public static AbstractC0627a m286a(AbstractC0710p pVar, AbstractC0603a aVar, C0642b bVar) {
        String b = bVar.mo11333b("Content-Type");
        if (b == null) {
            return null;
        }
        String[] split = b.split(";");
        for (int i = 0; i < split.length; i++) {
            split[i] = split[i].trim();
        }
        for (String str : split) {
            if ("application/x-www-form-urlencoded".equals(str)) {
                return new C0641n();
            }
            if ("application/json".equals(str)) {
                return new C0629c();
            }
            if ("text/plain".equals(str)) {
                return new C0637j();
            }
            if (str != null && str.startsWith("multipart/")) {
                return new C0632f(b);
            }
        }
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0041  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x006e  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0077  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0016  */
    /* renamed from: a */
    public static AbstractC0710p m287a(AbstractC0710p pVar, Protocol protocol, C0642b bVar, boolean z) {
        long j;
        C0716u uVar;
        C0651i iVar;
        C0645c cVar;
        C0680a a;
        try {
            String b = bVar.mo11333b("Content-Length");
            if (b != null) {
                j = Long.parseLong(b);
                if (-1 == j) {
                    int i = (j > 0 ? 1 : (j == 0 ? 0 : -1));
                    if (i < 0) {
                        a = C0680a.m290a(pVar.mo11393c(), new BodyDecoderException("not using chunked encoding, and no content-length found."));
                    } else {
                        if (i != 0) {
                            cVar = new C0645c(j);
                            cVar.mo11474a(pVar);
                            uVar = cVar;
                            if ("gzip".equals(bVar.mo11333b("Content-Encoding"))) {
                                iVar = new C0651i();
                            } else if (!"deflate".equals(bVar.mo11333b("Content-Encoding"))) {
                                return uVar;
                            } else {
                                iVar = new C0652j();
                            }
                            iVar.mo11474a(uVar);
                            return iVar;
                        }
                        a = C0680a.m290a(pVar.mo11393c(), (Exception) null);
                    }
                } else if ("chunked".equalsIgnoreCase(bVar.mo11333b("Transfer-Encoding"))) {
                    cVar = new ChunkedInputFilter();
                    cVar.mo11474a(pVar);
                    uVar = cVar;
                    if ("gzip".equals(bVar.mo11333b("Content-Encoding"))) {
                    }
                    iVar.mo11474a(uVar);
                    return iVar;
                } else {
                    if (!z) {
                        uVar = pVar;
                        if ("gzip".equals(bVar.mo11333b("Content-Encoding"))) {
                        }
                        iVar.mo11474a(uVar);
                        return iVar;
                    }
                    a = C0680a.m290a(pVar.mo11393c(), (Exception) null);
                }
                a.mo11474a(pVar);
                return a;
            }
        } catch (NumberFormatException unused) {
        }
        j = -1;
        if (-1 == j) {
        }
        a.mo11474a(pVar);
        return a;
    }

    /* renamed from: a */
    public static boolean m288a(Protocol protocol, C0642b bVar) {
        String b = bVar.mo11333b("Connection");
        return b == null ? protocol == Protocol.HTTP_1_1 : "keep-alive".equalsIgnoreCase(b);
    }

    /* renamed from: a */
    public static boolean m289a(String str, C0642b bVar) {
        String b = bVar.mo11333b("Connection");
        return b == null ? Protocol.m1979a(str) == Protocol.HTTP_1_1 : "keep-alive".equalsIgnoreCase(b);
    }
}
