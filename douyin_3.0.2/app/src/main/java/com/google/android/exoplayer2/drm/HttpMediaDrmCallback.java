package com.google.android.exoplayer2.drm;

import android.annotation.TargetApi;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.drm.ExoMediaDrm;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2493ab;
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
    private static final int f13810a = 5;

    /* renamed from: b */
    private final HttpDataSource.AbstractC2472b f13811b;

    /* renamed from: c */
    private final String f13812c;

    /* renamed from: d */
    private final boolean f13813d;

    /* renamed from: e */
    private final Map<String, String> f13814e;

    public HttpMediaDrmCallback(String str, HttpDataSource.AbstractC2472b bVar) {
        this(str, false, bVar);
    }

    public HttpMediaDrmCallback(String str, boolean z, HttpDataSource.AbstractC2472b bVar) {
        this.f13811b = bVar;
        this.f13812c = str;
        this.f13813d = z;
        this.f13814e = new HashMap();
    }

    /* renamed from: a */
    public void m23274a(String str, String str2) {
        Assertions.m20406a(str);
        Assertions.m20406a(str2);
        synchronized (this.f13814e) {
            this.f13814e.put(str, str2);
        }
    }

    /* renamed from: a */
    public void m23275a(String str) {
        Assertions.m20406a(str);
        synchronized (this.f13814e) {
            this.f13814e.remove(str);
        }
    }

    /* renamed from: a */
    public void m23278a() {
        synchronized (this.f13814e) {
            this.f13814e.clear();
        }
    }

    @Override // com.google.android.exoplayer2.drm.MediaDrmCallback
    /* renamed from: a */
    public byte[] mo23272a(UUID uuid, ExoMediaDrm.AbstractC2137h hVar) throws IOException {
        return m23276a(this.f13811b, hVar.mo23300b() + "&signedRequest=" + C2493ab.m20359a(hVar.mo23301a()), new byte[0], null);
    }

    @Override // com.google.android.exoplayer2.drm.MediaDrmCallback
    /* renamed from: a */
    public byte[] mo23273a(UUID uuid, ExoMediaDrm.AbstractC2133d dVar, @Nullable String str) throws Exception {
        String str2;
        String b = dVar.mo23306b();
        if (!TextUtils.isEmpty(b)) {
            str = b;
        }
        if (this.f13813d || TextUtils.isEmpty(str)) {
            str = this.f13812c;
        }
        HashMap hashMap = new HashMap();
        if (C2061C.f13128bl.equals(uuid)) {
            str2 = "text/xml";
        } else {
            str2 = C2061C.f13126bj.equals(uuid) ? "application/json" : "application/octet-stream";
        }
        hashMap.put(HttpHeaders.HEAD_KEY_CONTENT_TYPE, str2);
        if (C2061C.f13128bl.equals(uuid)) {
            hashMap.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
        }
        synchronized (this.f13814e) {
            hashMap.putAll(this.f13814e);
        }
        return m23276a(this.f13811b, str, dVar.mo23307a(), hashMap);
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
    private static byte[] m23276a(com.google.android.exoplayer2.upstream.HttpDataSource.AbstractC2472b r17, java.lang.String r18, byte[] r19, java.util.Map<java.lang.String, java.lang.String> r20) throws java.io.IOException {
        /*
            com.google.android.exoplayer2.upstream.HttpDataSource r1 = r17.mo20656b()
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
            r1.mo9035a(r3, r2)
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
            byte[] r0 = com.google.android.exoplayer2.util.C2493ab.m20371a(r4)     // Catch: all -> 0x004f, InvalidResponseCodeException -> 0x0051
            com.google.android.exoplayer2.util.C2493ab.m20373a(r4)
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
            java.lang.String r3 = m23277a(r5)     // Catch: all -> 0x004f
            goto L_0x0072
        L_0x0071:
            r3 = 0
        L_0x0072:
            if (r3 == 0) goto L_0x007d
            com.google.android.exoplayer2.util.C2493ab.m20373a(r4)
            r16 = r3
            r3 = r0
            r0 = r16
            goto L_0x002e
        L_0x007d:
            throw r5     // Catch: all -> 0x004f
        L_0x007e:
            com.google.android.exoplayer2.util.C2493ab.m20373a(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.drm.HttpMediaDrmCallback.m23276a(com.google.android.exoplayer2.upstream.HttpDataSource$b, java.lang.String, byte[], java.util.Map):byte[]");
    }

    /* renamed from: a */
    private static String m23277a(HttpDataSource.InvalidResponseCodeException invalidResponseCodeException) {
        List<String> list;
        Map<String, List<String>> map = invalidResponseCodeException.headerFields;
        if (map == null || (list = map.get(HttpHeaders.HEAD_KEY_LOCATION)) == null || list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }
}
