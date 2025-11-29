package p054c.p055a.p058c;

import java.io.IOException;
import java.net.ProtocolException;
import org.apache.mina.proxy.handlers.http.HttpProxyConstants;
import p054c.Protocol;

/* renamed from: c.a.c.k */
/* loaded from: classes.dex */
public final class StatusLine {

    /* renamed from: a */
    public final Protocol f4555a;

    /* renamed from: b */
    public final int f4556b;

    /* renamed from: c */
    public final String f4557c;

    public StatusLine(Protocol yVar, int i, String str) {
        this.f4555a = yVar;
        this.f4556b = i;
        this.f4557c = str;
    }

    /* renamed from: a */
    public static StatusLine m21425a(String str) throws IOException {
        Protocol yVar;
        int i = 9;
        if (str.startsWith("HTTP/1.")) {
            if (str.length() < 9 || str.charAt(8) != ' ') {
                throw new ProtocolException("Unexpected status line: " + str);
            }
            int charAt = str.charAt(7) - '0';
            if (charAt == 0) {
                yVar = Protocol.HTTP_1_0;
            } else if (charAt == 1) {
                yVar = Protocol.HTTP_1_1;
            } else {
                throw new ProtocolException("Unexpected status line: " + str);
            }
        } else if (str.startsWith("ICY ")) {
            yVar = Protocol.HTTP_1_0;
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
                return new StatusLine(yVar, parseInt, str2);
            } catch (NumberFormatException unused) {
                throw new ProtocolException("Unexpected status line: " + str);
            }
        } else {
            throw new ProtocolException("Unexpected status line: " + str);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f4555a == Protocol.HTTP_1_0 ? HttpProxyConstants.HTTP_1_0 : HttpProxyConstants.HTTP_1_1);
        sb.append(' ');
        sb.append(this.f4556b);
        if (this.f4557c != null) {
            sb.append(' ');
            sb.append(this.f4557c);
        }
        return sb.toString();
    }
}
