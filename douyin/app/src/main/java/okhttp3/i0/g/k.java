package okhttp3.i0.g;

import java.io.IOException;
import java.net.ProtocolException;
import okhttp3.Protocol;
import okhttp3.d0;

/* compiled from: StatusLine.java */
/* loaded from: classes2.dex */
public final class k {

    /* renamed from: d  reason: collision with root package name */
    public static final int f10389d = 307;
    public static final int e = 308;
    public static final int f = 100;

    /* renamed from: a  reason: collision with root package name */
    public final Protocol f10390a;

    /* renamed from: b  reason: collision with root package name */
    public final int f10391b;

    /* renamed from: c  reason: collision with root package name */
    public final String f10392c;

    public k(Protocol protocol, int i, String str) {
        this.f10390a = protocol;
        this.f10391b = i;
        this.f10392c = str;
    }

    public static k a(d0 d0Var) {
        return new k(d0Var.d0(), d0Var.U(), d0Var.Z());
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f10390a == Protocol.HTTP_1_0 ? "HTTP/1.0" : "HTTP/1.1");
        sb.append(' ');
        sb.append(this.f10391b);
        if (this.f10392c != null) {
            sb.append(' ');
            sb.append(this.f10392c);
        }
        return sb.toString();
    }

    public static k a(String str) throws IOException {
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
                return new k(protocol, parseInt, str2);
            } catch (NumberFormatException unused) {
                throw new ProtocolException("Unexpected status line: " + str);
            }
        } else {
            throw new ProtocolException("Unexpected status line: " + str);
        }
    }
}
