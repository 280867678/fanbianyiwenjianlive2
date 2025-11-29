package p451h.p452k0.p457g;

import java.net.ProtocolException;
import p426f.p429c0.C7464p;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p451h.EnumC7641b0;

/* renamed from: h.k0.g.k */
/* loaded from: classes2.dex */
public final class C7756k {

    /* renamed from: a */
    public static final C7757a f30564a = new C7757a(null);

    /* renamed from: b */
    public final EnumC7641b0 f30565b;

    /* renamed from: c */
    public final int f30566c;

    /* renamed from: d */
    public final String f30567d;

    /* renamed from: h.k0.g.k$a */
    /* loaded from: classes2.dex */
    public static final class C7757a {
        private C7757a() {
        }

        public /* synthetic */ C7757a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final C7756k m1312a(String str) {
            boolean m2274A;
            boolean m2274A2;
            EnumC7641b0 enumC7641b0;
            String str2;
            C7603l.m1980e(str, "statusLine");
            m2274A = C7464p.m2274A(str, "HTTP/1.", false, 2, null);
            int i = 9;
            if (!m2274A) {
                m2274A2 = C7464p.m2274A(str, "ICY ", false, 2, null);
                if (!m2274A2) {
                    throw new ProtocolException("Unexpected status line: " + str);
                }
                enumC7641b0 = EnumC7641b0.HTTP_1_0;
                i = 4;
            } else if (str.length() < 9 || str.charAt(8) != ' ') {
                throw new ProtocolException("Unexpected status line: " + str);
            } else {
                int charAt = str.charAt(7) - '0';
                if (charAt == 0) {
                    enumC7641b0 = EnumC7641b0.HTTP_1_0;
                } else if (charAt != 1) {
                    throw new ProtocolException("Unexpected status line: " + str);
                } else {
                    enumC7641b0 = EnumC7641b0.HTTP_1_1;
                }
            }
            int i2 = i + 3;
            if (str.length() < i2) {
                throw new ProtocolException("Unexpected status line: " + str);
            }
            try {
                String substring = str.substring(i, i2);
                C7603l.m1981d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                int parseInt = Integer.parseInt(substring);
                if (str.length() <= i2) {
                    str2 = "";
                } else if (str.charAt(i2) != ' ') {
                    throw new ProtocolException("Unexpected status line: " + str);
                } else {
                    str2 = str.substring(i + 4);
                    C7603l.m1981d(str2, "(this as java.lang.String).substring(startIndex)");
                }
                return new C7756k(enumC7641b0, parseInt, str2);
            } catch (NumberFormatException unused) {
                throw new ProtocolException("Unexpected status line: " + str);
            }
        }
    }

    public C7756k(EnumC7641b0 enumC7641b0, int i, String str) {
        C7603l.m1980e(enumC7641b0, "protocol");
        C7603l.m1980e(str, "message");
        this.f30565b = enumC7641b0;
        this.f30566c = i;
        this.f30567d = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f30565b == EnumC7641b0.HTTP_1_0 ? "HTTP/1.0" : "HTTP/1.1");
        sb.append(' ');
        sb.append(this.f30566c);
        sb.append(' ');
        sb.append(this.f30567d);
        String sb2 = sb.toString();
        C7603l.m1981d(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }
}
