package okhttp3.internal.p322c;

import java.io.IOException;
import java.net.ProtocolException;
import okhttp3.C6415ad;
import okhttp3.Protocol;

/* renamed from: okhttp3.internal.c.k */
/* loaded from: classes2.dex */
public final class StatusLine {

    /* renamed from: a */
    public static final int f33279a = 307;

    /* renamed from: b */
    public static final int f33280b = 308;

    /* renamed from: c */
    public static final int f33281c = 100;

    /* renamed from: d */
    public final Protocol f33282d;

    /* renamed from: e */
    public final int f33283e;

    /* renamed from: f */
    public final String f33284f;

    public StatusLine(Protocol protocol, int i, String str) {
        this.f33282d = protocol;
        this.f33283e = i;
        this.f33284f = str;
    }

    /* renamed from: a */
    public static StatusLine m1554a(C6415ad adVar) {
        return new StatusLine(adVar.m1853b(), adVar.m1851c(), adVar.m1849e());
    }

    /* renamed from: a */
    public static StatusLine m1555a(String str) throws IOException {
        Protocol protocol;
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
                String str2 = "";
                if (str.length() > i2) {
                    if (str.charAt(i2) == ' ') {
                        str2 = str.substring(i + 4);
                    } else {
                        throw new ProtocolException("Unexpected status line: " + str);
                    }
                }
                return new StatusLine(protocol, parseInt, str2);
            } catch (NumberFormatException unused) {
                throw new ProtocolException("Unexpected status line: " + str);
            }
        } else {
            throw new ProtocolException("Unexpected status line: " + str);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f33282d == Protocol.HTTP_1_0 ? "HTTP/1.0" : "HTTP/1.1");
        sb.append(' ');
        sb.append(this.f33283e);
        if (this.f33284f != null) {
            sb.append(' ');
            sb.append(this.f33284f);
        }
        return sb.toString();
    }
}
