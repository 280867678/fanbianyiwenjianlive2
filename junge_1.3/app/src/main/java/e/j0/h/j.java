package e.j0.h;

import b.a.a.a.a;
import d.j.b.d;
import d.m.e;
import e.b0;
import java.net.ProtocolException;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: a  reason: collision with root package name */
    public final b0 f3153a;

    /* renamed from: b  reason: collision with root package name */
    public final int f3154b;

    /* renamed from: c  reason: collision with root package name */
    public final String f3155c;

    public j(b0 b0Var, int i, String str) {
        d.d(b0Var, "protocol");
        d.d(str, "message");
        this.f3153a = b0Var;
        this.f3154b = i;
        this.f3155c = str;
    }

    public static final j a(String str) {
        String str2;
        b0 b0Var = b0.HTTP_1_0;
        d.d(str, "statusLine");
        int i = 9;
        if (e.v(str, "HTTP/1.", false, 2)) {
            if (str.length() < 9 || str.charAt(8) != ' ') {
                throw new ProtocolException(a.e("Unexpected status line: ", str));
            }
            int charAt = str.charAt(7) - '0';
            if (charAt != 0) {
                if (charAt == 1) {
                    b0Var = b0.HTTP_1_1;
                } else {
                    throw new ProtocolException(a.e("Unexpected status line: ", str));
                }
            }
        } else if (e.v(str, "ICY ", false, 2)) {
            i = 4;
        } else {
            throw new ProtocolException(a.e("Unexpected status line: ", str));
        }
        int i2 = i + 3;
        if (str.length() >= i2) {
            try {
                String substring = str.substring(i, i2);
                d.c(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                int parseInt = Integer.parseInt(substring);
                if (str.length() <= i2) {
                    str2 = "";
                } else if (str.charAt(i2) == ' ') {
                    str2 = str.substring(i + 4);
                    d.c(str2, "(this as java.lang.String).substring(startIndex)");
                } else {
                    throw new ProtocolException(a.e("Unexpected status line: ", str));
                }
                return new j(b0Var, parseInt, str2);
            } catch (NumberFormatException unused) {
                throw new ProtocolException(a.e("Unexpected status line: ", str));
            }
        } else {
            throw new ProtocolException(a.e("Unexpected status line: ", str));
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f3153a == b0.HTTP_1_0 ? "HTTP/1.0" : "HTTP/1.1");
        sb.append(' ');
        sb.append(this.f3154b);
        sb.append(' ');
        sb.append(this.f3155c);
        String sb2 = sb.toString();
        d.c(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }
}
