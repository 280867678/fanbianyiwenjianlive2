package com.google.android.exoplayer2.drm;

import android.annotation.TargetApi;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.drm.ExoMediaDrm;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2855ab;
import com.lzy.okgo.model.HttpHeaders;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@TargetApi(18)
/* renamed from: com.google.android.exoplayer2.drm.j */
/* loaded from: classes.dex */
public final class HttpMediaDrmCallback implements MediaDrmCallback {

    /* renamed from: a */
    private static final int f15836a = 5;

    /* renamed from: b */
    private final HttpDataSource.AbstractC2834b f15837b;

    /* renamed from: c */
    private final String f15838c;

    /* renamed from: d */
    private final boolean f15839d;

    /* renamed from: e */
    private final Map<String, String> f15840e;

    public HttpMediaDrmCallback(String str, HttpDataSource.AbstractC2834b bVar) {
        this(str, false, bVar);
    }

    public HttpMediaDrmCallback(String str, boolean z, HttpDataSource.AbstractC2834b bVar) {
        this.f15837b = bVar;
        this.f15838c = str;
        this.f15839d = z;
        this.f15840e = new HashMap();
    }

    /* renamed from: a */
    public void m25859a(String str, String str2) {
        Assertions.m22991a(str);
        Assertions.m22991a(str2);
        synchronized (this.f15840e) {
            this.f15840e.put(str, str2);
        }
    }

    /* renamed from: a */
    public void m25860a(String str) {
        Assertions.m22991a(str);
        synchronized (this.f15840e) {
            this.f15840e.remove(str);
        }
    }

    /* renamed from: a */
    public void m25863a() {
        synchronized (this.f15840e) {
            this.f15840e.clear();
        }
    }

    @Override // com.google.android.exoplayer2.drm.MediaDrmCallback
    /* renamed from: a */
    public byte[] mo25857a(UUID uuid, ExoMediaDrm.AbstractC2499h hVar) throws IOException {
        return m25861a(this.f15837b, hVar.mo25885b() + "&signedRequest=" + C2855ab.m22944a(hVar.mo25886a()), new byte[0], null);
    }

    @Override // com.google.android.exoplayer2.drm.MediaDrmCallback
    /* renamed from: a */
    public byte[] mo25858a(UUID uuid, ExoMediaDrm.AbstractC2495d dVar, @Nullable String str) throws Exception {
        String str2;
        String b = dVar.mo25891b();
        if (!TextUtils.isEmpty(b)) {
            str = b;
        }
        if (this.f15839d || TextUtils.isEmpty(str)) {
            str = this.f15838c;
        }
        HashMap hashMap = new HashMap();
        if (C2423C.f15154bl.equals(uuid)) {
            str2 = "text/xml";
        } else {
            str2 = C2423C.f15152bj.equals(uuid) ? "application/json" : "application/octet-stream";
        }
        hashMap.put(HttpHeaders.HEAD_KEY_CONTENT_TYPE, str2);
        if (C2423C.f15154bl.equals(uuid)) {
            hashMap.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
        }
        synchronized (this.f15840e) {
            hashMap.putAll(this.f15840e);
        }
        return m25861a(this.f15837b, str, dVar.mo25892a(), hashMap);
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006c A[Catch: all -> 0x004f, TRY_LEAVE, TryCatch #1 {all -> 0x004f, blocks: (B:10:0x0047, B:16:0x0053, B:18:0x0059, B:22:0x0062, B:27:0x006c, B:31:0x007d), top: B:34:0x0047, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0074 A[LOOP:1: B:9:0x002e->B:30:0x0074, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007d A[EDGE_INSN: B:39:0x007d->B:31:0x007d ?: BREAK  , SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static byte[] m25861a(com.google.android.exoplayer2.upstream.HttpDataSource.AbstractC2834b r17, java.lang.String r18, byte[] r19, java.util.Map<java.lang.String, java.lang.String> r20) throws java.io.IOException {
        /*
            com.google.android.exoplayer2.upstream.HttpDataSource r1 = r17.mo23241b()
            if (r20 == 0) goto L_0x002a
            java.util.Set r0 = r20.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L_0x000e:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x002a
            java.lang.Object r2 = r0.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r2 = r2.getValue()
            java.lang.String r2 = (java.lang.String) r2
            r1.mo11332a(r3, r2)
            goto L_0x000e
        L_0x002a:
            r2 = 0
            r0 = r18
            r3 = 0
        L_0x002e:
            com.google.android.exoplayer2.upstream.DataSpec r15 = new com.google.android.exoplayer2.upstream.DataSpec
            android.net.Uri r5 = android.net.Uri.parse(r0)
            r7 = 0
            r9 = 0
            r11 = -1
            r13 = 0
            r14 = 1
            r4 = r15
            r6 = r19
            r4.<init>(r5, r6, r7, r9, r11, r13, r14)
            com.google.android.exoplayer2.upstream.i r4 = new com.google.android.exoplayer2.upstream.i
            r4.<init>(r1, r15)
            byte[] r0 = com.google.android.exoplayer2.util.C2855ab.m22956a(r4)     // Catch: all -> 0x004f, InvalidResponseCodeException -> 0x0051
            com.google.android.exoplayer2.util.C2855ab.m22958a(r4)
            return r0
        L_0x004f:
            r0 = move-exception
            goto L_0x007e
        L_0x0051:
            r0 = move-exception
            r5 = r0
            int r0 = r5.responseCode     // Catch: all -> 0x004f
            r6 = 307(0x133, float:4.3E-43)
            if (r0 == r6) goto L_0x0062
            int r0 = r5.responseCode     // Catch: all -> 0x004f
            r6 = 308(0x134, float:4.32E-43)
            if (r0 != r6) goto L_0x0060
            goto L_0x0062
        L_0x0060:
            r0 = r3
            goto L_0x0069
        L_0x0062:
            int r0 = r3 + 1
            r6 = 5
            if (r3 >= r6) goto L_0x0069
            r3 = 1
            goto L_0x006a
        L_0x0069:
            r3 = 0
        L_0x006a:
            if (r3 == 0) goto L_0x0071
            java.lang.String r3 = m25862a(r5)     // Catch: all -> 0x004f
            goto L_0x0072
        L_0x0071:
            r3 = 0
        L_0x0072:
            if (r3 == 0) goto L_0x007d
            com.google.android.exoplayer2.util.C2855ab.m22958a(r4)
            r16 = r3
            r3 = r0
            r0 = r16
            goto L_0x002e
        L_0x007d:
            throw r5     // Catch: all -> 0x004f
        L_0x007e:
            com.google.android.exoplayer2.util.C2855ab.m22958a(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.drm.HttpMediaDrmCallback.m25861a(com.google.android.exoplayer2.upstream.HttpDataSource$b, java.lang.String, byte[], java.util.Map):byte[]");
    }

    /* renamed from: a */
    private static String m25862a(HttpDataSource.InvalidResponseCodeException invalidResponseCodeException) {
        List<String> list;
        Map<String, List<String>> map = invalidResponseCodeException.headerFields;
        if (map == null || (list = map.get(HttpHeaders.HEAD_KEY_LOCATION)) == null || list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }
}
