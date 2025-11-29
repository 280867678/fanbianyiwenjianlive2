package org.apache.http.client;

/* loaded from: classes3.dex */
public class HttpResponseException extends ClientProtocolException {

    /* renamed from: a */
    public final int f42614a;

    /* renamed from: b */
    public final String f42615b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public HttpResponseException(int r5, java.lang.String r6) {
        /*
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "status code: %d"
            r0.append(r1)
            boolean r1 = org.apache.http.util.TextUtils.m426b(r6)
            if (r1 == 0) goto L13
            java.lang.String r1 = ""
            goto L15
        L13:
            java.lang.String r1 = ", reason phrase: %s"
        L15:
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r1 = 2
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r2 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r5)
            r1[r2] = r3
            r2 = 1
            r1[r2] = r6
            java.lang.String r0 = java.lang.String.format(r0, r1)
            r4.<init>(r0)
            r4.f42614a = r5
            r4.f42615b = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.http.client.HttpResponseException.<init>(int, java.lang.String):void");
    }
}
