package tencent.p456nt;

import java.net.ProtocolException;
import tencent.p332jt.Protocol;
import tencent.p583s1.outline;

/* renamed from: tencent.nt.i */
/* loaded from: classes.dex */
public final class StatusLine {

    /* renamed from: a */
    public final Protocol f15049a;

    /* renamed from: b */
    public final int f15050b;

    /* renamed from: c */
    public final String f15051c;

    public StatusLine(Protocol b0Var, int i, String str) {
        this.f15049a = b0Var;
        this.f15050b = i;
        this.f15051c = str;
    }

    /* renamed from: a */
    public static StatusLine m6684a(String str) {
        String str2;
        Protocol b0Var = Protocol.HTTP_1_0;
        int i = 9;
        if (str.startsWith("HTTP/1.")) {
            if (str.length() < 9 || str.charAt(8) != ' ') {
                throw new ProtocolException(outline.m3662D("Unexpected status line: ", str));
            }
            int charAt = str.charAt(7) - '0';
            if (charAt != 0) {
                if (charAt == 1) {
                    b0Var = Protocol.HTTP_1_1;
                } else {
                    throw new ProtocolException(outline.m3662D("Unexpected status line: ", str));
                }
            }
        } else if (str.startsWith("ICY ")) {
            i = 4;
        } else {
            throw new ProtocolException(outline.m3662D("Unexpected status line: ", str));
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
                    throw new ProtocolException(outline.m3662D("Unexpected status line: ", str));
                }
                return new StatusLine(b0Var, parseInt, str2);
            } catch (NumberFormatException unused) {
                throw new ProtocolException(outline.m3662D("Unexpected status line: ", str));
            }
        } else {
            throw new ProtocolException(outline.m3662D("Unexpected status line: ", str));
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f15049a == Protocol.HTTP_1_0 ? "HTTP/1.0" : "HTTP/1.1");
        sb.append(' ');
        sb.append(this.f15050b);
        if (this.f15051c != null) {
            sb.append(' ');
            sb.append(this.f15051c);
        }
        return sb.toString();
    }
}
