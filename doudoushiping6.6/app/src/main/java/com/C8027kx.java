package com;

import java.net.ProtocolException;
import org.eclipse.jetty.http.C20559q;

/* compiled from: ۖۖۖۖۢۢۖۖۢۖۖۢۢۢۖۢۖۢۢۢۢۖۖۖۢۢۢۢۖۖ */
/* renamed from: com.kx */
/* loaded from: classes6.dex */
public final class C8027kx {

    /* renamed from: a */
    public final EnumC5155fm f26164a;

    /* renamed from: b */
    public final int f26165b;

    /* renamed from: c */
    public final String f26166c;

    public C8027kx(EnumC5155fm fmVar, int i, String str) {
        this.f26164a = fmVar;
        this.f26165b = i;
        this.f26166c = str;
    }

    /* renamed from: a */
    public static C8027kx m43581a(String str) {
        EnumC5155fm fmVar;
        String str2;
        int i = 9;
        if (str.startsWith("HTTP/1.")) {
            if (str.length() < 9 || str.charAt(8) != ' ') {
                throw new ProtocolException(C7565hQ.m44560a("Unexpected status line: ", str));
            }
            int charAt = str.charAt(7) - '0';
            if (charAt == 0) {
                fmVar = EnumC5155fm.HTTP_1_0;
            } else if (charAt == 1) {
                fmVar = EnumC5155fm.HTTP_1_1;
            } else {
                throw new ProtocolException(C7565hQ.m44560a("Unexpected status line: ", str));
            }
        } else if (str.startsWith("ICY ")) {
            fmVar = EnumC5155fm.HTTP_1_0;
            i = 4;
        } else {
            throw new ProtocolException(C7565hQ.m44560a("Unexpected status line: ", str));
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
                    throw new ProtocolException(C7565hQ.m44560a("Unexpected status line: ", str));
                }
                return new C8027kx(fmVar, parseInt, str2);
            } catch (NumberFormatException unused) {
                throw new ProtocolException(C7565hQ.m44560a("Unexpected status line: ", str));
            }
        } else {
            throw new ProtocolException(C7565hQ.m44560a("Unexpected status line: ", str));
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f26164a == EnumC5155fm.HTTP_1_0 ? C20559q.f63753b : C20559q.f63754c);
        sb.append(' ');
        sb.append(this.f26165b);
        if (this.f26166c != null) {
            sb.append(' ');
            sb.append(this.f26166c);
        }
        return sb.toString();
    }
}
