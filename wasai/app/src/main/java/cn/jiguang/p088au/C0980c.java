package cn.jiguang.p088au;

/* renamed from: cn.jiguang.au.c */
/* loaded from: classes.dex */
public class C0980c {
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002e, code lost:
        if (r5 != r1) goto L_0x0012;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0010, code lost:
        if (r1 == false) goto L_0x0012;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
        r3 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0031  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m20647a(android.content.Context r7) {
        /*
            java.lang.String r0 = cn.jiguang.p125o.C1229b.m19183c(r7)
            boolean r1 = cn.jiguang.p125o.C1229b.m19191b(r7)
            boolean r2 = android.text.TextUtils.isEmpty(r0)
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L_0x0014
            if (r1 != 0) goto L_0x0039
        L_0x0012:
            r3 = 1
            goto L_0x0039
        L_0x0014:
            java.lang.String r2 = "ON"
            boolean r2 = android.text.TextUtils.equals(r2, r0)
            if (r2 == 0) goto L_0x001f
            r2 = 0
        L_0x001d:
            r5 = 1
            goto L_0x002c
        L_0x001f:
            java.lang.String r2 = "OFF"
            boolean r2 = android.text.TextUtils.equals(r2, r0)
            if (r2 == 0) goto L_0x002a
            r2 = 0
            r5 = 0
            goto L_0x002c
        L_0x002a:
            r2 = 1
            goto L_0x001d
        L_0x002c:
            if (r2 != 0) goto L_0x0031
            if (r5 == r1) goto L_0x0039
            goto L_0x0012
        L_0x0031:
            java.lang.String r3 = "JWakeLocalState"
            java.lang.String r5 = "local wake state do not changed"
            cn.jiguang.p085ar.C0972a.m20678b(r3, r5)
            r3 = r2
        L_0x0039:
            java.lang.String r2 = "JWakeLocalState"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "lastCacheWakeState:"
            r5.append(r6)
            r5.append(r0)
            java.lang.String r0 = ",userWakeupEnable:"
            r5.append(r0)
            r5.append(r1)
            java.lang.String r0 = ",isNeedReport:"
            r5.append(r0)
            r5.append(r3)
            java.lang.String r0 = r5.toString()
            cn.jiguang.p085ar.C0972a.m20678b(r2, r0)
            if (r3 == 0) goto L_0x009e
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: Throwable -> 0x0082
            r0.<init>()     // Catch: Throwable -> 0x0082
            java.lang.String r2 = "status"
            if (r1 == 0) goto L_0x006b
            goto L_0x006c
        L_0x006b:
            r4 = 2
        L_0x006c:
            r0.put(r2, r4)     // Catch: Throwable -> 0x0082
            java.lang.String r2 = "aals"
            cn.jiguang.p125o.C1232d.m19122a(r7, r0, r2)     // Catch: Throwable -> 0x0082
            cn.jiguang.p125o.C1232d.m19127a(r7, r0)     // Catch: Throwable -> 0x0082
            if (r1 == 0) goto L_0x007c
            java.lang.String r0 = "ON"
            goto L_0x007e
        L_0x007c:
            java.lang.String r0 = "OFF"
        L_0x007e:
            cn.jiguang.p125o.C1229b.m19155o(r7, r0)     // Catch: Throwable -> 0x0082
            goto L_0x00a5
        L_0x0082:
            r7 = move-exception
            java.lang.String r0 = "JWakeLocalState"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "report local wake state failed, error:"
            r1.append(r2)
            java.lang.String r7 = r7.getMessage()
            r1.append(r7)
            java.lang.String r7 = r1.toString()
            cn.jiguang.p085ar.C0972a.m20675e(r0, r7)
            goto L_0x00a5
        L_0x009e:
            java.lang.String r7 = "JWakeLocalState"
            java.lang.String r0 = "do not need report local wake state"
            cn.jiguang.p085ar.C0972a.m20678b(r7, r0)
        L_0x00a5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.p088au.C0980c.m20647a(android.content.Context):void");
    }
}
