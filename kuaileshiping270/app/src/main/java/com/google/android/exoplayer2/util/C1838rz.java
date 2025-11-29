package com.google.android.exoplayer2.util;

/* renamed from: com.google.android.exoplayer2.util.rz */
/* loaded from: classes5.dex */
public final class C1838rz {
    public static final boolean OooO00o;

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0028, code lost:
        if (r0.equals("on") != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0031, code lost:
        if (r0.equals("") != false) goto L17;
     */
    static {
        /*
            java.lang.String r0 = "kotlinx.coroutines.scheduler"
            java.lang.String r0 = com.google.android.exoplayer2.util.n30.OooO0Oo(r0)
            if (r0 != 0) goto L9
            goto L33
        L9:
            int r1 = r0.hashCode()
            if (r1 == 0) goto L2b
            r2 = 3551(0xddf, float:4.976E-42)
            if (r1 == r2) goto L22
            r2 = 109935(0x1ad6f, float:1.54052E-40)
            if (r1 != r2) goto L37
            java.lang.String r1 = "off"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L37
            r0 = 0
            goto L34
        L22:
            java.lang.String r1 = "on"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L37
            goto L33
        L2b:
            java.lang.String r1 = ""
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L37
        L33:
            r0 = 1
        L34:
            com.google.android.exoplayer2.util.C1838rz.OooO00o = r0
            return
        L37:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "System property 'kotlinx.coroutines.scheduler' has unrecognized value '"
            r1.append(r2)
            r1.append(r0)
            r0 = 39
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.util.C1838rz.<clinit>():void");
    }

    public static final AbstractC1875sz OooO00o() {
        return OooO00o ? y30.OooOO0 : C1516iz.OooO0o;
    }

    public static final String OooO0O0(AbstractC1582ku kuVar) {
        C1983vz vzVar;
        String str;
        if (!c00.OooO0OO() || (vzVar = (C1983vz) kuVar.get(C1983vz.OooO0o0)) == null) {
            return null;
        }
        C2019wz wzVar = (C2019wz) kuVar.get(C2019wz.OooO0o0);
        if (wzVar == null || (str = wzVar.OooOOOo()) == null) {
            str = "coroutine";
        }
        return str + '#' + vzVar.OooOOOo();
    }

    public static final AbstractC1582ku OooO0OO(AbstractC2056xz xzVar, AbstractC1582ku kuVar) {
        AbstractC1582ku plus = xzVar.getCoroutineContext().plus(kuVar);
        AbstractC1582ku plus2 = c00.OooO0OO() ? plus.plus(new C1983vz(c00.OooO0O0().incrementAndGet())) : plus;
        return (plus == l00.OooO00o() || plus.get(AbstractC1511iu.OooO00o) != null) ? plus2 : plus2.plus(l00.OooO00o());
    }
}
