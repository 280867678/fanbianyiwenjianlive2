package com;

import com.fasterxml.jackson.core.C4781d;
import com.xiaomi.mipush.sdk.C16737c;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ۖۖۢۢۖۢۖۖۖۢۢۖۢۢۖۖۖۖۖۢۢۖۖۖۢۖۖۢۖۢ */
/* renamed from: com.dc */
/* loaded from: classes6.dex */
public final class C4489dc {

    /* renamed from: a */
    public String f13094a;

    /* renamed from: d */
    public String f13097d;

    /* renamed from: f */
    public final List<String> f13099f;

    /* renamed from: g */
    public List<String> f13100g;

    /* renamed from: h */
    public String f13101h;

    /* renamed from: b */
    public String f13095b = "";

    /* renamed from: c */
    public String f13096c = "";

    /* renamed from: e */
    public int f13098e = -1;

    public C4489dc() {
        ArrayList arrayList = new ArrayList();
        this.f13099f = arrayList;
        arrayList.add("");
    }

    /* renamed from: a */
    public static String m55577a(String str, int i, int i2) {
        int i3 = 0;
        String a = C4490dd.m55570a(str, i, i2, false);
        if (!a.contains(C16737c.f52579I)) {
            return C8600oh.m42077a(a);
        }
        InetAddress b = (!a.startsWith("[") || !a.endsWith("]")) ? m55576b(a, 0, a.length()) : m55576b(a, 1, a.length() - 1);
        if (b == null) {
            return null;
        }
        byte[] address = b.getAddress();
        if (address.length == 16) {
            int i4 = -1;
            int i5 = 0;
            int i6 = 0;
            while (i5 < address.length) {
                int i7 = i5;
                while (i7 < 16 && address[i7] == 0 && address[i7 + 1] == 0) {
                    i7 += 2;
                }
                int i8 = i7 - i5;
                if (i8 > i6 && i8 >= 4) {
                    i4 = i5;
                    i6 = i8;
                }
                i5 = i7 + 2;
            }
            C13445tf tfVar = new C13445tf();
            while (i3 < address.length) {
                if (i3 == i4) {
                    tfVar.writeByte(58);
                    i3 += i6;
                    if (i3 == 16) {
                        tfVar.writeByte(58);
                    }
                } else {
                    if (i3 > 0) {
                        tfVar.writeByte(58);
                    }
                    tfVar.mo26151a(((address[i3] & 255) << 8) | (address[i3 + 1] & 255));
                    i3 += 2;
                }
            }
            return tfVar.m26125l();
        }
        throw new AssertionError();
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x00d7, code lost:
        if (r7 == 16) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00da, code lost:
        if (r8 != (-1)) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00dc, code lost:
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00dd, code lost:
        r1 = r7 - r8;
        java.lang.System.arraycopy(r3, r8, r3, 16 - r1, r1);
        java.util.Arrays.fill(r3, r8, (16 - r7) + r8, (byte) 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00ef, code lost:
        return java.net.InetAddress.getByAddress(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00f6, code lost:
        throw new java.lang.AssertionError();
     */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a6  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.net.InetAddress m55576b(java.lang.String r16, int r17, int r18) {
        /*
            Method dump skipped, instructions count: 248
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.C4489dc.m55576b(java.lang.String, int, int):java.net.InetAddress");
    }

    /* renamed from: a */
    public C4489dc m55578a(String str) {
        this.f13100g = str != null ? C4490dd.m55564b(C4490dd.m55569a(str, " \"'<>#", true, false, true, true)) : null;
        return this;
    }

    /* renamed from: a */
    public C4490dd m55580a() {
        if (this.f13094a == null) {
            throw new IllegalStateException("scheme == null");
        } else if (this.f13097d != null) {
            return new C4490dd(this);
        } else {
            throw new IllegalStateException("host == null");
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f13094a);
        sb.append("://");
        if (!this.f13095b.isEmpty() || !this.f13096c.isEmpty()) {
            sb.append(this.f13095b);
            if (!this.f13096c.isEmpty()) {
                sb.append(':');
                sb.append(this.f13096c);
            }
            sb.append('@');
        }
        if (this.f13097d.indexOf(58) != -1) {
            sb.append('[');
            sb.append(this.f13097d);
            sb.append(']');
        } else {
            sb.append(this.f13097d);
        }
        int i = this.f13098e;
        if (i == -1) {
            i = C4490dd.m55573a(this.f13094a);
        }
        if (i != C4490dd.m55573a(this.f13094a)) {
            sb.append(':');
            sb.append(i);
        }
        List<String> list = this.f13099f;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            sb.append(C4781d.f14060a);
            sb.append(list.get(i2));
        }
        if (this.f13100g != null) {
            sb.append('?');
            C4490dd.m55567a(sb, this.f13100g);
        }
        if (this.f13101h != null) {
            sb.append('#');
            sb.append(this.f13101h);
        }
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x01e4, code lost:
        if (r1 <= 65535) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005c, code lost:
        if (r7 == ':') goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x01cd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x01c2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01a8  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:121:0x0236 -> B:122:0x0237). Please submit an issue!!! */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.EnumC4488db m55579a(com.C4490dd r31, java.lang.String r32) {
        /*
            Method dump skipped, instructions count: 830
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.C4489dc.m55579a(com.dd, java.lang.String):com.db");
    }
}
