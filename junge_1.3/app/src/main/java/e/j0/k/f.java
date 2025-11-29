package e.j0.k;

import d.j.b.c;
import d.j.b.d;
import e.b0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

/* loaded from: classes.dex */
public class f extends h {

    /* renamed from: d  reason: collision with root package name */
    public static final boolean f3338d;

    /* renamed from: e  reason: collision with root package name */
    public static final a f3339e = new a(null);

    /* loaded from: classes.dex */
    public static final class a {
        public a(c cVar) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0082, code lost:
        if (r1.intValue() < 9) goto L_0x0085;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0071 A[SYNTHETIC] */
    static {
        /*
            e.j0.k.f$a r0 = new e.j0.k.f$a
            r1 = 0
            r0.<init>(r1)
            e.j0.k.f.f3339e = r0
            java.lang.String r0 = "java.specification.version"
            java.lang.String r0 = java.lang.System.getProperty(r0)
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L_0x007a
            java.lang.String r4 = "$this$toIntOrNull"
            d.j.b.d.d(r0, r4)
            d.j.b.d.d(r0, r4)
            r4 = 10
            b.b.a.a.a.j(r4)
            int r5 = r0.length()
            if (r5 != 0) goto L_0x0026
            goto L_0x007a
        L_0x0026:
            char r6 = r0.charAt(r3)
            r7 = 48
            int r7 = d.j.b.d.e(r6, r7)
            r8 = -2147483647(0xffffffff80000001, float:-1.4E-45)
            if (r7 >= 0) goto L_0x0047
            if (r5 != r2) goto L_0x0038
            goto L_0x007a
        L_0x0038:
            r7 = 45
            if (r6 != r7) goto L_0x0041
            r8 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = 1
            r7 = 1
            goto L_0x0049
        L_0x0041:
            r7 = 43
            if (r6 != r7) goto L_0x007a
            r6 = 1
            goto L_0x0048
        L_0x0047:
            r6 = 0
        L_0x0048:
            r7 = 0
        L_0x0049:
            r9 = -59652323(0xfffffffffc71c71d, float:-5.0215282E36)
            r10 = 0
            r11 = -59652323(0xfffffffffc71c71d, float:-5.0215282E36)
        L_0x0050:
            if (r6 >= r5) goto L_0x0071
            char r12 = r0.charAt(r6)
            int r12 = java.lang.Character.digit(r12, r4)
            if (r12 >= 0) goto L_0x005d
            goto L_0x007a
        L_0x005d:
            if (r10 >= r11) goto L_0x0066
            if (r11 != r9) goto L_0x007a
            int r11 = r8 / 10
            if (r10 >= r11) goto L_0x0066
            goto L_0x007a
        L_0x0066:
            int r10 = r10 * 10
            int r13 = r8 + r12
            if (r10 >= r13) goto L_0x006d
            goto L_0x007a
        L_0x006d:
            int r10 = r10 - r12
            int r6 = r6 + 1
            goto L_0x0050
        L_0x0071:
            if (r7 == 0) goto L_0x0074
            goto L_0x0075
        L_0x0074:
            int r10 = -r10
        L_0x0075:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r10)
            r1 = r0
        L_0x007a:
            if (r1 == 0) goto L_0x0087
            int r0 = r1.intValue()
            r1 = 9
            if (r0 < r1) goto L_0x0085
            goto L_0x0090
        L_0x0085:
            r2 = 0
            goto L_0x0090
        L_0x0087:
            java.lang.Class<javax.net.ssl.SSLSocket> r0 = javax.net.ssl.SSLSocket.class
            java.lang.String r1 = "getApplicationProtocol"
            java.lang.Class[] r4 = new java.lang.Class[r3]     // Catch: NoSuchMethodException -> 0x0085
            r0.getMethod(r1, r4)     // Catch: NoSuchMethodException -> 0x0085
        L_0x0090:
            e.j0.k.f.f3338d = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j0.k.f.<clinit>():void");
    }

    @Override // e.j0.k.h
    public void d(SSLSocket sSLSocket, String str, List<b0> list) {
        d.d(sSLSocket, "sslSocket");
        d.d(list, "protocols");
        SSLParameters sSLParameters = sSLSocket.getSSLParameters();
        d.d(list, "protocols");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (true) {
            boolean z = false;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((b0) next) != b0.HTTP_1_0) {
                z = true;
            }
            if (z) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(b.b.a.a.a.l(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((b0) it2.next()).f2973b);
        }
        d.c(sSLParameters, "sslParameters");
        Object[] array = arrayList2.toArray(new String[0]);
        if (array != null) {
            sSLParameters.setApplicationProtocols((String[]) array);
            sSLSocket.setSSLParameters(sSLParameters);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    @Override // e.j0.k.h
    public String f(SSLSocket sSLSocket) {
        d.d(sSLSocket, "sslSocket");
        try {
            String applicationProtocol = sSLSocket.getApplicationProtocol();
            if (applicationProtocol != null) {
                if (applicationProtocol.hashCode() != 0) {
                    return applicationProtocol;
                }
                if (!applicationProtocol.equals("")) {
                    return applicationProtocol;
                }
            }
        } catch (UnsupportedOperationException unused) {
        }
        return null;
    }
}
