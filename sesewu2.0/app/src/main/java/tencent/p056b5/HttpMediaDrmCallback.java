package tencent.p056b5;

import android.net.Uri;
import android.text.TextUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import tencent.p056b5.ExoMediaDrm;
import tencent.p092c9.RegularImmutableMap;
import tencent.p583s1.outline;
import tencent.p679v4.C;
import tencent.p681v6.C5817h0;
import tencent.p712w6.DataSpec;
import tencent.p712w6.HttpDataSource;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.b5.f0 */
/* loaded from: classes.dex */
public final class HttpMediaDrmCallback implements MediaDrmCallback {

    /* renamed from: a */
    public final HttpDataSource.AbstractC6137c f5757a;

    /* renamed from: b */
    public final String f5758b;

    /* renamed from: c */
    public final boolean f5759c;

    /* renamed from: d */
    public final Map<String, String> f5760d;

    public HttpMediaDrmCallback(String str, boolean z, HttpDataSource.AbstractC6137c cVar) {
        C5817h0.m2460f(!z || !TextUtils.isEmpty(str));
        this.f5757a = cVar;
        this.f5758b = str;
        this.f5759c = z;
        this.f5760d = new HashMap();
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0072, code lost:
        r4 = r4 + 1;
        r0 = r3.m1884a();
        r0.f23484a = android.net.Uri.parse(r7);
        r3 = r0.m1879a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0082, code lost:
        r0 = tencent.p774y6.C6958m0.f26345a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0084, code lost:
        r5.close();
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] m9792b(tencent.p712w6.HttpDataSource.AbstractC6137c r17, java.lang.String r18, byte[] r19, java.util.Map<java.lang.String, java.lang.String> r20) {
        /*
            tencent.w6.b0 r1 = new tencent.w6.b0
            tencent.w6.u r0 = r17.createDataSource()
            r1.<init>(r0)
            java.util.Collections.emptyMap()
            android.net.Uri r3 = android.net.Uri.parse(r18)
            java.lang.String r0 = "The uri must be set."
            tencent.p681v6.C5817h0.m2416w(r3, r0)
            tencent.w6.m r16 = new tencent.w6.m
            r4 = 0
            r6 = 2
            r9 = 0
            r11 = -1
            r13 = 0
            r14 = 1
            r15 = 0
            r2 = r16
            r7 = r19
            r8 = r20
            r2.<init>(r3, r4, r6, r7, r8, r9, r11, r13, r14, r15)
            r2 = 0
            r4 = r2
            r3 = r16
        L2e:
            com.google.android.exoplayer2.upstream.DataSourceInputStream r5 = new com.google.android.exoplayer2.upstream.DataSourceInputStream     // Catch: java.lang.Exception -> L8f
            r5.<init>(r1, r3)     // Catch: java.lang.Exception -> L8f
            byte[] r0 = tencent.p774y6.C6958m0.m631V(r5)     // Catch: java.lang.Throwable -> L3d tencent.p712w6.HttpDataSource.C6140f -> L3f
            int r2 = tencent.p774y6.C6958m0.f26345a     // Catch: java.lang.Exception -> L8f
            r5.close()     // Catch: java.io.IOException -> L3c java.lang.Exception -> L8f
        L3c:
            return r0
        L3d:
            r0 = move-exception
            goto L89
        L3f:
            r0 = move-exception
            r6 = r0
            int r0 = r6.responseCode     // Catch: java.lang.Throwable -> L3d
            r7 = 307(0x133, float:4.3E-43)
            if (r0 == r7) goto L4b
            r7 = 308(0x134, float:4.32E-43)
            if (r0 != r7) goto L50
        L4b:
            r0 = 5
            if (r4 >= r0) goto L50
            r0 = 1
            goto L51
        L50:
            r0 = r2
        L51:
            r7 = 0
            if (r0 != 0) goto L55
            goto L70
        L55:
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> r0 = r6.headerFields     // Catch: java.lang.Throwable -> L3d
            if (r0 == 0) goto L70
            java.lang.String r8 = "Location"
            java.lang.Object r0 = r0.get(r8)     // Catch: java.lang.Throwable -> L3d
            java.util.List r0 = (java.util.List) r0     // Catch: java.lang.Throwable -> L3d
            if (r0 == 0) goto L70
            boolean r8 = r0.isEmpty()     // Catch: java.lang.Throwable -> L3d
            if (r8 != 0) goto L70
            java.lang.Object r0 = r0.get(r2)     // Catch: java.lang.Throwable -> L3d
            r7 = r0
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Throwable -> L3d
        L70:
            if (r7 == 0) goto L88
            int r4 = r4 + 1
            tencent.w6.m$b r0 = r3.m1884a()     // Catch: java.lang.Throwable -> L3d
            android.net.Uri r3 = android.net.Uri.parse(r7)     // Catch: java.lang.Throwable -> L3d
            r0.f23484a = r3     // Catch: java.lang.Throwable -> L3d
            tencent.w6.m r3 = r0.m1879a()     // Catch: java.lang.Throwable -> L3d
            int r0 = tencent.p774y6.C6958m0.f26345a     // Catch: java.lang.Exception -> L8f
            r5.close()     // Catch: java.io.IOException -> L2e java.lang.Exception -> L8f
            goto L2e
        L88:
            throw r6     // Catch: java.lang.Throwable -> L3d
        L89:
            int r2 = tencent.p774y6.C6958m0.f26345a     // Catch: java.lang.Exception -> L8f
            r5.close()     // Catch: java.io.IOException -> L8e java.lang.Exception -> L8f
        L8e:
            throw r0     // Catch: java.lang.Exception -> L8f
        L8f:
            r0 = move-exception
            r10 = r0
            tencent.b5.i0 r0 = new tencent.b5.i0
            android.net.Uri r6 = r1.f23433c
            java.util.Objects.requireNonNull(r6)
            java.util.Map r7 = r1.mo224i()
            long r8 = r1.f23432b
            r4 = r0
            r5 = r16
            r4.<init>(r5, r6, r7, r8, r10)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p056b5.HttpMediaDrmCallback.m9792b(tencent.w6.u$c, java.lang.String, byte[], java.util.Map):byte[]");
    }

    /* renamed from: a */
    public byte[] m9793a(UUID uuid, ExoMediaDrm.C0995a aVar) {
        String str;
        String str2 = aVar.f5742b;
        if (this.f5759c || TextUtils.isEmpty(str2)) {
            str2 = this.f5758b;
        }
        if (!TextUtils.isEmpty(str2)) {
            HashMap hashMap = new HashMap();
            UUID uuid2 = C.f21916e;
            if (uuid2.equals(uuid)) {
                str = "text/xml";
            } else {
                str = C.f21914c.equals(uuid) ? "application/json" : "application/octet-stream";
            }
            hashMap.put("Content-Type", str);
            if (uuid2.equals(uuid)) {
                hashMap.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
            }
            synchronized (this.f5760d) {
                hashMap.putAll(this.f5760d);
            }
            return m9792b(this.f5757a, str2, aVar.f5741a, hashMap);
        }
        Map emptyMap = Collections.emptyMap();
        Uri uri = Uri.EMPTY;
        C5817h0.m2416w(uri, "The uri must be set.");
        throw new MediaDrmCallbackException(new DataSpec(uri, 0L, 1, null, emptyMap, 0L, -1L, null, 0, null), Uri.EMPTY, RegularImmutableMap.f6714g, 0L, new IllegalStateException("No license URL"));
    }

    /* renamed from: c */
    public byte[] m9791c(UUID uuid, ExoMediaDrm.C0998d dVar) {
        String str = dVar.f5744b;
        String o = C6958m0.m614o(dVar.f5743a);
        return m9792b(this.f5757a, outline.m3603s(o.length() + outline.m3657I(str, 15), str, "&signedRequest=", o), null, Collections.emptyMap());
    }
}
