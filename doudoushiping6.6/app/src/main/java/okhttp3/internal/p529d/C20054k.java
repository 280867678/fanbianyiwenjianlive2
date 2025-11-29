package okhttp3.internal.p529d;

import java.io.IOException;
import java.net.ProtocolException;
import okhttp3.C19977ad;
import okhttp3.Protocol;
import org.eclipse.jetty.http.C20559q;

/* renamed from: okhttp3.internal.d.k */
/* loaded from: classes.dex */
public final class C20054k {

    /* renamed from: a */
    public static final int f61796a = 307;

    /* renamed from: b */
    public static final int f61797b = 308;

    /* renamed from: c */
    public static final int f61798c = 100;

    /* renamed from: d */
    public final Protocol f61799d;

    /* renamed from: e */
    public final int f61800e;

    /* renamed from: f */
    public final String f61801f;

    public C20054k(Protocol protocol, int i, String str) {
        this.f61799d = protocol;
        this.f61800e = i;
        this.f61801f = str;
    }

    /* renamed from: a */
    public static C20054k m8190a(C19977ad adVar) {
        return new C20054k(adVar.m8538b(), adVar.m8536c(), adVar.m8534e());
    }

    /* renamed from: a */
    public static C20054k m8191a(String str) throws IOException {
        Protocol protocol;
        String str2;
        int i = 9;
        if (str.startsWith("HTTP/1.")) {
            if (str.length() < 9 || str.charAt(8) != ' ') {
                throw new ProtocolException("Unexpected status line: " + str);
            }
            int charAt = str.charAt(7) - '0';
            if (charAt == 0) {
                protocol = Protocol.HTTP_1_0;
            } else if (charAt == 1) {
                protocol = Protocol.HTTP_1_1;
            } else {
                throw new ProtocolException("Unexpected status line: " + str);
            }
        } else if (str.startsWith("ICY ")) {
            protocol = Protocol.HTTP_1_0;
            i = 4;
        } else {
            throw new ProtocolException("Unexpected status line: " + str);
        }
        int i2 = i + 3;
        if (str.length() >= i2) {
            try {
                int parseInt = Integer.parseInt(str.substring(i, i2));
                if (str.length() <= i2) {
                    str2 = "";
                } else if (str.charAt(i2) == ' ') {
                    str2 = str.substring(i + 4);
                } else {
                    throw new ProtocolException("Unexpected status line: " + str);
                }
                return new C20054k(protocol, parseInt, str2);
            } catch (NumberFormatException unused) {
                throw new ProtocolException("Unexpected status line: " + str);
            }
        } else {
            throw new ProtocolException("Unexpected status line: " + str);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f61799d == Protocol.HTTP_1_0 ? C20559q.f63753b : C20559q.f63754c);
        sb.append(' ');
        sb.append(this.f61800e);
        if (this.f61801f != null) {
            sb.append(' ');
            sb.append(this.f61801f);
        }
        return sb.toString();
    }
}
