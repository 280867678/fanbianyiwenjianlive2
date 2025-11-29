package org.aspectj.p543b.p546b;

import com.tomatolive.library.utils.ConstantUtils;
import java.lang.reflect.Method;
import org.aspectj.lang.reflect.AbstractC20333b;

/* renamed from: org.aspectj.b.b.a */
/* loaded from: classes.dex */
class C20285a extends AbstractC20287c implements AbstractC20333b {

    /* renamed from: a */
    Class f62588a;

    /* renamed from: o */
    private Method f62589o = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C20285a(int i, String str, Class cls, Class[] clsArr, String[] strArr, Class[] clsArr2, Class cls2) {
        super(i, str, cls, clsArr, strArr, clsArr2);
        this.f62588a = cls2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C20285a(String str) {
        super(str);
    }

    @Override // org.aspectj.lang.reflect.AbstractC20333b
    /* renamed from: g */
    public Class mo7015g() {
        if (this.f62588a == null) {
            this.f62588a = m7133c(6);
        }
        return this.f62588a;
    }

    @Override // org.aspectj.p543b.p546b.AbstractC20298l
    /* renamed from: a */
    protected String mo7114a(C20302n nVar) {
        StringBuffer stringBuffer = new StringBuffer();
        if (nVar.f62638b) {
            stringBuffer.append(nVar.m7122a(mo7015g()));
        }
        if (nVar.f62638b) {
            stringBuffer.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        }
        stringBuffer.append(nVar.m7121a(mo7032e(), mo7031f()));
        stringBuffer.append(".");
        stringBuffer.append(m7187b(mo7034c()));
        nVar.m7116b(stringBuffer, mo6947i());
        nVar.m7115c(stringBuffer, mo6945k());
        return stringBuffer.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String m7187b(java.lang.String r4) {
        /*
            r3 = this;
            r0 = 36
            int r0 = r4.indexOf(r0)
            r1 = -1
            if (r0 != r1) goto La
            return r4
        La:
            java.util.StringTokenizer r0 = new java.util.StringTokenizer
            java.lang.String r1 = "$"
            r0.<init>(r4, r1)
        L11:
            boolean r1 = r0.hasMoreTokens()
            if (r1 == 0) goto L34
            java.lang.String r1 = r0.nextToken()
            java.lang.String r2 = "before"
            boolean r2 = r1.startsWith(r2)
            if (r2 != 0) goto L33
            java.lang.String r2 = "after"
            boolean r2 = r1.startsWith(r2)
            if (r2 != 0) goto L33
            java.lang.String r2 = "around"
            boolean r2 = r1.startsWith(r2)
            if (r2 == 0) goto L11
        L33:
            return r1
        L34:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.aspectj.p543b.p546b.C20285a.m7187b(java.lang.String):java.lang.String");
    }

    @Override // org.aspectj.lang.reflect.AbstractC20333b
    /* renamed from: h */
    public Method mo7014h() {
        if (this.f62589o == null) {
            try {
                this.f62589o = mo7032e().getDeclaredMethod(mo7034c(), mo6947i());
            } catch (Exception unused) {
            }
        }
        return this.f62589o;
    }
}
