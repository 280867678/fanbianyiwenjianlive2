package com.google.android.exoplayer2.drm;

import android.annotation.TargetApi;
import android.support.annotation.AbstractC0209ag;
import android.text.TextUtils;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.drm.AbstractC6068g;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6812ad;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@TargetApi(18)
/* renamed from: com.google.android.exoplayer2.drm.j */
/* loaded from: classes4.dex */
public final class C6081j implements AbstractC6083l {

    /* renamed from: a */
    private static final int f17954a = 5;

    /* renamed from: b */
    private final HttpDataSource.AbstractC6737b f17955b;

    /* renamed from: c */
    private final String f17956c;

    /* renamed from: d */
    private final boolean f17957d;

    /* renamed from: e */
    private final Map<String, String> f17958e;

    public C6081j(String str, HttpDataSource.AbstractC6737b bVar) {
        this(str, false, bVar);
    }

    public C6081j(String str, boolean z, HttpDataSource.AbstractC6737b bVar) {
        this.f17955b = bVar;
        this.f17956c = str;
        this.f17957d = z;
        this.f17958e = new HashMap();
    }

    /* renamed from: a */
    public void m50639a(String str, String str2) {
        C6808a.m47828a(str);
        C6808a.m47828a(str2);
        synchronized (this.f17958e) {
            this.f17958e.put(str, str2);
        }
    }

    /* renamed from: a */
    public void m50640a(String str) {
        C6808a.m47828a(str);
        synchronized (this.f17958e) {
            this.f17958e.remove(str);
        }
    }

    /* renamed from: a */
    public void m50643a() {
        synchronized (this.f17958e) {
            this.f17958e.clear();
        }
    }

    @Override // com.google.android.exoplayer2.drm.AbstractC6083l
    /* renamed from: a */
    public byte[] mo50637a(UUID uuid, AbstractC6068g.AbstractC6076h hVar) throws IOException {
        return m50641a(this.f17955b, hVar.mo50663b() + "&signedRequest=" + C6812ad.m47767a(hVar.mo50664a()), new byte[0], null);
    }

    @Override // com.google.android.exoplayer2.drm.AbstractC6083l
    /* renamed from: a */
    public byte[] mo50638a(UUID uuid, AbstractC6068g.AbstractC6072d dVar, @AbstractC0209ag String str) throws Exception {
        String str2;
        String b = dVar.mo50669b();
        if (!TextUtils.isEmpty(b)) {
            str = b;
        }
        if (this.f17957d || TextUtils.isEmpty(str)) {
            str = this.f17956c;
        }
        HashMap hashMap = new HashMap();
        if (C6011c.f17760bl.equals(uuid)) {
            str2 = "text/xml";
        } else {
            str2 = C6011c.f17758bj.equals(uuid) ? "application/json" : "application/octet-stream";
        }
        hashMap.put("Content-Type", str2);
        if (C6011c.f17760bl.equals(uuid)) {
            hashMap.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
        }
        synchronized (this.f17958e) {
            hashMap.putAll(this.f17958e);
        }
        return m50641a(this.f17955b, str, dVar.mo50670a(), hashMap);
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
    private static byte[] m50641a(com.google.android.exoplayer2.upstream.HttpDataSource.AbstractC6737b r17, java.lang.String r18, byte[] r19, java.util.Map<java.lang.String, java.lang.String> r20) throws java.io.IOException {
        /*
            com.google.android.exoplayer2.upstream.HttpDataSource r1 = r17.mo48087b()
            if (r20 == 0) goto L2a
            java.util.Set r0 = r20.entrySet()
            java.util.Iterator r0 = r0.iterator()
        Le:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L2a
            java.lang.Object r2 = r0.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r2 = r2.getValue()
            java.lang.String r2 = (java.lang.String) r2
            r1.mo47877a(r3, r2)
            goto Le
        L2a:
            r2 = 0
            r0 = r18
            r3 = 0
        L2e:
            com.google.android.exoplayer2.upstream.j r15 = new com.google.android.exoplayer2.upstream.j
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
            byte[] r0 = com.google.android.exoplayer2.util.C6812ad.m47779a(r4)     // Catch: java.lang.Throwable -> L4f com.google.android.exoplayer2.upstream.HttpDataSource.InvalidResponseCodeException -> L51
            com.google.android.exoplayer2.util.C6812ad.m47781a(r4)
            return r0
        L4f:
            r0 = move-exception
            goto L7e
        L51:
            r0 = move-exception
            r5 = r0
            int r0 = r5.responseCode     // Catch: java.lang.Throwable -> L4f
            r6 = 307(0x133, float:4.3E-43)
            if (r0 == r6) goto L62
            int r0 = r5.responseCode     // Catch: java.lang.Throwable -> L4f
            r6 = 308(0x134, float:4.32E-43)
            if (r0 != r6) goto L60
            goto L62
        L60:
            r0 = r3
            goto L69
        L62:
            int r0 = r3 + 1
            r6 = 5
            if (r3 >= r6) goto L69
            r3 = 1
            goto L6a
        L69:
            r3 = 0
        L6a:
            if (r3 == 0) goto L71
            java.lang.String r3 = m50642a(r5)     // Catch: java.lang.Throwable -> L4f
            goto L72
        L71:
            r3 = 0
        L72:
            if (r3 == 0) goto L7d
            com.google.android.exoplayer2.util.C6812ad.m47781a(r4)
            r16 = r3
            r3 = r0
            r0 = r16
            goto L2e
        L7d:
            throw r5     // Catch: java.lang.Throwable -> L4f
        L7e:
            com.google.android.exoplayer2.util.C6812ad.m47781a(r4)
            goto L83
        L82:
            throw r0
        L83:
            goto L82
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.drm.C6081j.m50641a(com.google.android.exoplayer2.upstream.HttpDataSource$b, java.lang.String, byte[], java.util.Map):byte[]");
    }

    /* renamed from: a */
    private static String m50642a(HttpDataSource.InvalidResponseCodeException invalidResponseCodeException) {
        List<String> list;
        Map<String, List<String>> map = invalidResponseCodeException.headerFields;
        if (map == null || (list = map.get("Location")) == null || list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }
}
