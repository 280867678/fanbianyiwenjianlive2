package org.eclipse.jetty.server.handler;

import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.eclipse.jetty.http.PathMap;
import org.eclipse.jetty.p561io.AbstractC20604n;
import org.eclipse.jetty.server.AbstractC20675b;
import org.eclipse.jetty.server.C20801s;
import org.eclipse.jetty.util.IPAddressMap;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.server.handler.n */
/* loaded from: classes.dex */
public class C20771n extends C20769l {

    /* renamed from: c */
    private static final AbstractC20904e f64588c = C20902d.m3444a(C20771n.class);

    /* renamed from: a */
    IPAddressMap<PathMap> f64589a = new IPAddressMap<>();

    /* renamed from: b */
    IPAddressMap<PathMap> f64590b = new IPAddressMap<>();

    public C20771n() {
    }

    public C20771n(String[] strArr, String[] strArr2) {
        if (strArr != null && strArr.length > 0) {
            m4356a(strArr);
        }
        if (strArr2 != null && strArr2.length > 0) {
            m4353b(strArr2);
        }
    }

    /* renamed from: a */
    public void m4360a(String str) {
        m4358a(str, this.f64589a);
    }

    /* renamed from: b */
    public void m4354b(String str) {
        m4358a(str, this.f64590b);
    }

    /* renamed from: a */
    public void m4356a(String[] strArr) {
        m4355a(strArr, this.f64589a);
    }

    /* renamed from: b */
    public void m4353b(String[] strArr) {
        m4355a(strArr, this.f64590b);
    }

    @Override // org.eclipse.jetty.server.handler.C20769l, org.eclipse.jetty.server.AbstractC20789k
    /* renamed from: a */
    public void mo3899a(String str, C20801s sVar, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws IOException, ServletException {
        AbstractC20604n q;
        String p;
        AbstractC20675b aa = sVar.m4167aa();
        if (aa == null || (q = aa.m5474q()) == null || (p = q.mo5385p()) == null || m4359a(p, sVar.mo3909F())) {
            m4366J().mo3899a(str, sVar, httpServletRequest, httpServletResponse);
            return;
        }
        httpServletResponse.mo3954c(403);
        sVar.m4139c(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void m4358a(java.lang.String r7, org.eclipse.jetty.util.IPAddressMap<org.eclipse.jetty.http.PathMap> r8) {
        /*
            r6 = this;
            if (r7 == 0) goto L8f
            int r0 = r7.length()
            if (r0 <= 0) goto L8f
            r0 = 124(0x7c, float:1.74E-43)
            int r1 = r7.indexOf(r0)
            r2 = 1
            r3 = 0
            if (r1 <= 0) goto L18
            int r0 = r7.indexOf(r0)
        L16:
            r1 = 0
            goto L21
        L18:
            r0 = 47
            int r0 = r7.indexOf(r0)
            if (r0 < 0) goto L16
            r1 = 1
        L21:
            if (r0 <= 0) goto L28
            java.lang.String r4 = r7.substring(r3, r0)
            goto L29
        L28:
            r4 = r7
        L29:
            if (r0 <= 0) goto L30
            java.lang.String r0 = r7.substring(r0)
            goto L32
        L30:
            java.lang.String r0 = "/*"
        L32:
            java.lang.String r5 = "."
            boolean r5 = r4.endsWith(r5)
            if (r5 == 0) goto L3b
            r1 = 1
        L3b:
            if (r0 == 0) goto L51
            java.lang.String r5 = "|"
            boolean r5 = r0.startsWith(r5)
            if (r5 != 0) goto L4d
            java.lang.String r5 = "/*."
            boolean r5 = r0.startsWith(r5)
            if (r5 == 0) goto L51
        L4d:
            java.lang.String r0 = r0.substring(r2)
        L51:
            java.lang.Object r5 = r8.get(r4)
            org.eclipse.jetty.http.PathMap r5 = (org.eclipse.jetty.http.PathMap) r5
            if (r5 != 0) goto L61
            org.eclipse.jetty.http.PathMap r5 = new org.eclipse.jetty.http.PathMap
            r5.<init>(r2)
            r8.put(r4, r5)
        L61:
            if (r0 == 0) goto L6e
            java.lang.String r8 = ""
            boolean r8 = r8.equals(r0)
            if (r8 != 0) goto L6e
            r5.put(r0, r0)
        L6e:
            if (r1 == 0) goto L8f
            org.eclipse.jetty.util.c.e r8 = org.eclipse.jetty.server.handler.C20771n.f64588c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r6.toString()
            r0.append(r1)
            java.lang.String r1 = " - deprecated specification syntax: "
            r0.append(r1)
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            java.lang.Object[] r0 = new java.lang.Object[r3]
            r8.mo3394c(r7, r0)
        L8f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.server.handler.C20771n.m4358a(java.lang.String, org.eclipse.jetty.util.IPAddressMap):void");
    }

    /* renamed from: a */
    protected void m4355a(String[] strArr, IPAddressMap<PathMap> iPAddressMap) {
        iPAddressMap.clear();
        if (strArr != null && strArr.length > 0) {
            for (String str : strArr) {
                m4358a(str, iPAddressMap);
            }
        }
    }

    /* renamed from: a */
    protected boolean m4359a(String str, String str2) {
        Object lazyMatches;
        boolean z;
        if (this.f64589a.size() > 0) {
            Object lazyMatches2 = this.f64589a.getLazyMatches(str);
            if (lazyMatches2 != null) {
                z = false;
                for (Map.Entry entry : lazyMatches2 instanceof List ? (List) lazyMatches2 : Collections.singletonList(lazyMatches2)) {
                    PathMap pathMap = (PathMap) entry.getValue();
                    if (pathMap == null || (pathMap.size() != 0 && pathMap.match(str2) == null)) {
                        z = false;
                        continue;
                    } else {
                        z = true;
                        continue;
                    }
                    if (z) {
                        break;
                    }
                }
            } else {
                z = false;
            }
            if (!z) {
                return false;
            }
        }
        if (this.f64590b.size() > 0 && (lazyMatches = this.f64590b.getLazyMatches(str)) != null) {
            for (Map.Entry entry2 : lazyMatches instanceof List ? (List) lazyMatches : Collections.singletonList(lazyMatches)) {
                PathMap pathMap2 = (PathMap) entry2.getValue();
                if (pathMap2 != null && (pathMap2.size() == 0 || pathMap2.match(str2) != null)) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.server.handler.C20769l, org.eclipse.jetty.server.handler.AbstractC20742a, org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStart() throws Exception {
        super.doStart();
        if (f64588c.mo3403b()) {
            System.err.println(mo3150m());
        }
    }

    @Override // org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20893e
    /* renamed from: m */
    public String mo3150m() {
        StringBuilder sb = new StringBuilder();
        sb.append(toString());
        sb.append(" WHITELIST:\n");
        m4357a(sb, this.f64589a);
        sb.append(toString());
        sb.append(" BLACKLIST:\n");
        m4357a(sb, this.f64590b);
        return sb.toString();
    }

    /* renamed from: a */
    protected void m4357a(StringBuilder sb, IPAddressMap<PathMap> iPAddressMap) {
        for (String str : iPAddressMap.keySet()) {
            for (Object obj : iPAddressMap.get(str).values()) {
                sb.append("# ");
                sb.append(str);
                sb.append("|");
                sb.append(obj);
                sb.append("\n");
            }
        }
    }
}
