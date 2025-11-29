package p448h.p449i0.p454g;

import java.net.ProtocolException;
import p423f.p426c0.C7095p;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p448h.EnumC7271b0;

/* renamed from: h.i0.g.k */
/* loaded from: classes2.dex */
public final class C7381k {

    /* renamed from: a */
    public static final C7382a f26952a = new C7382a(null);

    /* renamed from: b */
    public final EnumC7271b0 f26953b;

    /* renamed from: c */
    public final int f26954c;

    /* renamed from: d */
    public final String f26955d;

    /* renamed from: h.i0.g.k$a */
    /* loaded from: classes2.dex */
    public static final class C7382a {
        private C7382a() {
        }

        public /* synthetic */ C7382a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final C7381k mo25543a(String str) {
            boolean m30328z;
            boolean m30328z2;
            EnumC7271b0 enumC7271b0;
            String str2;
            C7234l.m30617e(str, "statusLine");
            m30328z = C7095p.m30328z(str, "HTTP/1.", false, 2, null);
            int i = 9;
            if (!m30328z) {
                m30328z2 = C7095p.m30328z(str, "ICY ", false, 2, null);
                if (!m30328z2) {
                    throw new ProtocolException("Unexpected status line: " + str);
                }
                enumC7271b0 = EnumC7271b0.HTTP_1_0;
                i = 4;
            } else if (str.length() < 9 || str.charAt(8) != ' ') {
                throw new ProtocolException("Unexpected status line: " + str);
            } else {
                int charAt = str.charAt(7) - '0';
                if (charAt == 0) {
                    enumC7271b0 = EnumC7271b0.HTTP_1_0;
                } else if (charAt != 1) {
                    throw new ProtocolException("Unexpected status line: " + str);
                } else {
                    enumC7271b0 = EnumC7271b0.HTTP_1_1;
                }
            }
            int i2 = i + 3;
            if (str.length() < i2) {
                throw new ProtocolException("Unexpected status line: " + str);
            }
            try {
                String substring = str.substring(i, i2);
                C7234l.m30616d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                int parseInt = Integer.parseInt(substring);
                if (str.length() <= i2) {
                    str2 = "";
                } else if (str.charAt(i2) != ' ') {
                    throw new ProtocolException("Unexpected status line: " + str);
                } else {
                    str2 = str.substring(i + 4);
                    C7234l.m30616d(str2, "(this as java.lang.String).substring(startIndex)");
                }
                return new C7381k(enumC7271b0, parseInt, str2);
            } catch (NumberFormatException unused) {
                throw new ProtocolException("Unexpected status line: " + str);
            }
        }
    }

    public C7381k(EnumC7271b0 enumC7271b0, int i, String str) {
        C7234l.m30617e(enumC7271b0, "protocol");
        C7234l.m30617e(str, "message");
        this.f26953b = enumC7271b0;
        this.f26954c = i;
        this.f26955d = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f26953b == EnumC7271b0.HTTP_1_0 ? "HTTP/1.0" : "HTTP/1.1");
        sb.append(' ');
        sb.append(this.f26954c);
        sb.append(' ');
        sb.append(this.f26955d);
        String sb2 = sb.toString();
        C7234l.m30616d(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }
}
