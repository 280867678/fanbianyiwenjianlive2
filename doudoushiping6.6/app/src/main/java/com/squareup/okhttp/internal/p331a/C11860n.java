package com.squareup.okhttp.internal.p331a;

import com.squareup.okhttp.C11958u;
import com.squareup.okhttp.Protocol;
import java.io.IOException;
import java.net.ProtocolException;
import org.eclipse.jetty.http.C20559q;

/* renamed from: com.squareup.okhttp.internal.a.n */
/* loaded from: classes5.dex */
public final class C11860n {

    /* renamed from: a */
    public static final int f40295a = 307;

    /* renamed from: b */
    public static final int f40296b = 100;

    /* renamed from: c */
    public final Protocol f40297c;

    /* renamed from: d */
    public final int f40298d;

    /* renamed from: e */
    public final String f40299e;

    public C11860n(Protocol protocol, int i, String str) {
        this.f40297c = protocol;
        this.f40298d = i;
        this.f40299e = str;
    }

    /* renamed from: a */
    public static C11860n m32515a(C11958u uVar) {
        return new C11860n(uVar.m31939b(), uVar.m31936c(), uVar.m31932e());
    }

    /* renamed from: a */
    public static C11860n m32514a(String str) throws IOException {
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
                return new C11860n(protocol, parseInt, str2);
            } catch (NumberFormatException unused) {
                throw new ProtocolException("Unexpected status line: " + str);
            }
        } else {
            throw new ProtocolException("Unexpected status line: " + str);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f40297c == Protocol.HTTP_1_0 ? C20559q.f63753b : C20559q.f63754c);
        sb.append(' ');
        sb.append(this.f40298d);
        if (this.f40299e != null) {
            sb.append(' ');
            sb.append(this.f40299e);
        }
        return sb.toString();
    }
}
