package p446h.p447i0.p452g;

import java.net.ProtocolException;
import p421f.p424c0.C7122p;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import p446h.EnumC7298b0;

/* renamed from: h.i0.g.k */
/* loaded from: classes2.dex */
public final class C7408k {

    /* renamed from: a */
    public static final C7409a f29801a = new C7409a(null);

    /* renamed from: b */
    public final EnumC7298b0 f29802b;

    /* renamed from: c */
    public final int f29803c;

    /* renamed from: d */
    public final String f29804d;

    /* renamed from: h.i0.g.k$a */
    /* loaded from: classes2.dex */
    public static final class C7409a {
        private C7409a() {
        }

        public /* synthetic */ C7409a(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final C7408k m1213a(String str) {
            boolean m2132z;
            boolean m2132z2;
            EnumC7298b0 enumC7298b0;
            String str2;
            C7261l.m1863e(str, "statusLine");
            m2132z = C7122p.m2132z(str, "HTTP/1.", false, 2, null);
            int i = 9;
            if (!m2132z) {
                m2132z2 = C7122p.m2132z(str, "ICY ", false, 2, null);
                if (!m2132z2) {
                    throw new ProtocolException("Unexpected status line: " + str);
                }
                enumC7298b0 = EnumC7298b0.HTTP_1_0;
                i = 4;
            } else if (str.length() < 9 || str.charAt(8) != ' ') {
                throw new ProtocolException("Unexpected status line: " + str);
            } else {
                int charAt = str.charAt(7) - '0';
                if (charAt == 0) {
                    enumC7298b0 = EnumC7298b0.HTTP_1_0;
                } else if (charAt != 1) {
                    throw new ProtocolException("Unexpected status line: " + str);
                } else {
                    enumC7298b0 = EnumC7298b0.HTTP_1_1;
                }
            }
            int i2 = i + 3;
            if (str.length() < i2) {
                throw new ProtocolException("Unexpected status line: " + str);
            }
            try {
                String substring = str.substring(i, i2);
                C7261l.m1864d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                int parseInt = Integer.parseInt(substring);
                if (str.length() <= i2) {
                    str2 = "";
                } else if (str.charAt(i2) != ' ') {
                    throw new ProtocolException("Unexpected status line: " + str);
                } else {
                    str2 = str.substring(i + 4);
                    C7261l.m1864d(str2, "(this as java.lang.String).substring(startIndex)");
                }
                return new C7408k(enumC7298b0, parseInt, str2);
            } catch (NumberFormatException unused) {
                throw new ProtocolException("Unexpected status line: " + str);
            }
        }
    }

    public C7408k(EnumC7298b0 enumC7298b0, int i, String str) {
        C7261l.m1863e(enumC7298b0, "protocol");
        C7261l.m1863e(str, "message");
        this.f29802b = enumC7298b0;
        this.f29803c = i;
        this.f29804d = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f29802b == EnumC7298b0.HTTP_1_0 ? "HTTP/1.0" : "HTTP/1.1");
        sb.append(' ');
        sb.append(this.f29803c);
        sb.append(' ');
        sb.append(this.f29804d);
        String sb2 = sb.toString();
        C7261l.m1864d(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }
}
