package b.b.a.c;

import b.b.a.c.a.c;
import b.b.a.c.a.f;
import b.b.a.c.a.j;
import b.b.a.c.a.n;
import b.b.a.c.b.i;
import b.b.a.p;
import b.b.a.u;
import com.koushikdutta.async.AsyncServer;
import com.koushikdutta.async.http.BodyDecoderException;
import com.koushikdutta.async.http.Protocol;
import com.koushikdutta.async.http.filter.ChunkedInputFilter;

/* loaded from: classes2.dex */
public class d {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class a extends u {
        public static a a(AsyncServer asyncServer, Exception exc) {
            a aVar = new a();
            asyncServer.a(new c(aVar, exc));
            return aVar;
        }
    }

    public static b.b.a.c.a.a a(p pVar, b.b.a.a.a aVar, b bVar) {
        String b2 = bVar.b("Content-Type");
        if (b2 == null) {
            return null;
        }
        String[] split = b2.split(";");
        for (int i = 0; i < split.length; i++) {
            split[i] = split[i].trim();
        }
        for (String str : split) {
            if ("application/x-www-form-urlencoded".equals(str)) {
                return new n();
            }
            if ("application/json".equals(str)) {
                return new c();
            }
            if ("text/plain".equals(str)) {
                return new j();
            }
            if (str != null && str.startsWith("multipart/")) {
                return new f(b2);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static p a(p pVar, Protocol protocol, b bVar, boolean z) {
        long j;
        u uVar;
        i iVar;
        b.b.a.c.b.c cVar;
        a a2;
        String b2;
        try {
            b2 = bVar.b("Content-Length");
        } catch (NumberFormatException unused) {
        }
        if (b2 != null) {
            j = Long.parseLong(b2);
            if (-1 == j) {
                int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                if (i < 0) {
                    a2 = a.a(pVar.c(), new BodyDecoderException("not using chunked encoding, and no content-length found."));
                    a2.a(pVar);
                    return a2;
                }
                if (i != 0) {
                    cVar = new b.b.a.c.b.c(j);
                    cVar.a(pVar);
                    uVar = cVar;
                    if ("gzip".equals(bVar.b("Content-Encoding"))) {
                        iVar = new i();
                    } else if (!"deflate".equals(bVar.b("Content-Encoding"))) {
                        return uVar;
                    } else {
                        iVar = new b.b.a.c.b.j();
                    }
                    iVar.a(uVar);
                    return iVar;
                }
                a2 = a.a(pVar.c(), (Exception) null);
                a2.a(pVar);
                return a2;
            } else if ("chunked".equalsIgnoreCase(bVar.b("Transfer-Encoding"))) {
                cVar = new ChunkedInputFilter();
                cVar.a(pVar);
                uVar = cVar;
                if ("gzip".equals(bVar.b("Content-Encoding"))) {
                }
                iVar.a(uVar);
                return iVar;
            } else {
                if (!z) {
                    uVar = pVar;
                    if ("gzip".equals(bVar.b("Content-Encoding"))) {
                    }
                    iVar.a(uVar);
                    return iVar;
                }
                a2 = a.a(pVar.c(), (Exception) null);
                a2.a(pVar);
                return a2;
            }
        }
        j = -1;
        if (-1 == j) {
        }
    }

    public static boolean a(Protocol protocol, b bVar) {
        String b2 = bVar.b("Connection");
        return b2 == null ? protocol == Protocol.HTTP_1_1 : "keep-alive".equalsIgnoreCase(b2);
    }

    public static boolean a(String str, b bVar) {
        String b2 = bVar.b("Connection");
        return b2 == null ? Protocol.a(str) == Protocol.HTTP_1_1 : "keep-alive".equalsIgnoreCase(b2);
    }
}
