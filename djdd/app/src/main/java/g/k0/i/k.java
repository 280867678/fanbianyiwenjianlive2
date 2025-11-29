package g.k0.i;

import g.a0;
import g.e0;
import java.io.IOException;
import java.net.ProtocolException;

/* compiled from: StatusLine.java */
/* loaded from: classes.dex */
public final class k {
    public static final int HTTP_CONTINUE = 100;
    public static final int HTTP_PERM_REDIRECT = 308;
    public static final int HTTP_TEMP_REDIRECT = 307;

    /* renamed from: a  reason: collision with root package name */
    public final a0 f12034a;

    /* renamed from: b  reason: collision with root package name */
    public final int f12035b;

    /* renamed from: c  reason: collision with root package name */
    public final String f12036c;

    public k(a0 a0Var, int i2, String str) {
        this.f12034a = a0Var;
        this.f12035b = i2;
        this.f12036c = str;
    }

    public static k a(e0 e0Var) {
        return new k(e0Var.M(), e0Var.D(), e0Var.I());
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f12034a == a0.HTTP_1_0 ? "HTTP/1.0" : "HTTP/1.1");
        sb.append(' ');
        sb.append(this.f12035b);
        if (this.f12036c != null) {
            sb.append(' ');
            sb.append(this.f12036c);
        }
        return sb.toString();
    }

    public static k a(String str) throws IOException {
        a0 a0Var;
        String str2;
        int i2 = 9;
        if (str.startsWith("HTTP/1.")) {
            if (str.length() < 9 || str.charAt(8) != ' ') {
                throw new ProtocolException("Unexpected status line: " + str);
            }
            int charAt = str.charAt(7) - '0';
            if (charAt == 0) {
                a0Var = a0.HTTP_1_0;
            } else if (charAt == 1) {
                a0Var = a0.HTTP_1_1;
            } else {
                throw new ProtocolException("Unexpected status line: " + str);
            }
        } else if (str.startsWith("ICY ")) {
            a0Var = a0.HTTP_1_0;
            i2 = 4;
        } else {
            throw new ProtocolException("Unexpected status line: " + str);
        }
        int i3 = i2 + 3;
        if (str.length() >= i3) {
            try {
                int parseInt = Integer.parseInt(str.substring(i2, i3));
                if (str.length() <= i3) {
                    str2 = "";
                } else if (str.charAt(i3) == ' ') {
                    str2 = str.substring(i2 + 4);
                } else {
                    throw new ProtocolException("Unexpected status line: " + str);
                }
                return new k(a0Var, parseInt, str2);
            } catch (NumberFormatException unused) {
                throw new ProtocolException("Unexpected status line: " + str);
            }
        } else {
            throw new ProtocolException("Unexpected status line: " + str);
        }
    }
}
