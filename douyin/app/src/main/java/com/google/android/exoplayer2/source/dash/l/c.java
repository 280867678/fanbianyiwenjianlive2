package com.google.android.exoplayer2.source.dash.l;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.offline.e;
import com.google.android.exoplayer2.offline.l;
import com.google.android.exoplayer2.source.dash.d;
import com.google.android.exoplayer2.source.dash.k.a;
import com.google.android.exoplayer2.source.dash.k.b;
import com.google.android.exoplayer2.source.dash.k.f;
import com.google.android.exoplayer2.source.dash.k.g;
import com.google.android.exoplayer2.source.dash.k.i;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.h;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* compiled from: DashDownloader.java */
/* loaded from: classes.dex */
public final class c extends l<b, i> {
    public c(Uri uri, List<i> list, e eVar) {
        super(uri, list, eVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.offline.l
    public b a(h hVar, Uri uri) throws IOException {
        return com.google.android.exoplayer2.source.dash.e.a(hVar, uri);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public List<l.a> a(h hVar, b bVar, boolean z) throws InterruptedException, IOException {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < bVar.a(); i++) {
            f a2 = bVar.a(i);
            long a3 = C.a(a2.f5170b);
            long c2 = bVar.c(i);
            int i2 = 0;
            for (List<a> list = a2.f5171c; i2 < list.size(); list = list) {
                a(hVar, list.get(i2), a3, c2, z, arrayList);
                i2++;
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0081 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(com.google.android.exoplayer2.upstream.h r20, com.google.android.exoplayer2.source.dash.k.a r21, long r22, long r24, boolean r26, java.util.ArrayList<com.google.android.exoplayer2.offline.l.a> r27) throws java.io.IOException, java.lang.InterruptedException {
        /*
            r1 = r21
            r2 = r22
            r4 = r27
            r0 = 0
            r5 = 0
        L_0x0008:
            java.util.List<com.google.android.exoplayer2.source.dash.k.h> r0 = r1.f5148c
            int r0 = r0.size()
            if (r5 >= r0) goto L_0x0082
            java.util.List<com.google.android.exoplayer2.source.dash.k.h> r0 = r1.f5148c
            java.lang.Object r0 = r0.get(r5)
            com.google.android.exoplayer2.source.dash.k.h r0 = (com.google.android.exoplayer2.source.dash.k.h) r0
            int r6 = r1.f5147b     // Catch: IOException -> 0x0075
            r7 = r20
            com.google.android.exoplayer2.source.dash.d r6 = a(r7, r6, r0)     // Catch: IOException -> 0x0073
            if (r6 == 0) goto L_0x0067
            r8 = r24
            int r10 = r6.c(r8)
            r11 = -1
            if (r10 == r11) goto L_0x005f
            java.lang.String r11 = r0.e
            com.google.android.exoplayer2.source.dash.k.g r12 = r0.f()
            if (r12 == 0) goto L_0x0036
            a(r2, r11, r12, r4)
        L_0x0036:
            com.google.android.exoplayer2.source.dash.k.g r0 = r0.e()
            if (r0 == 0) goto L_0x003f
            a(r2, r11, r0, r4)
        L_0x003f:
            long r12 = r6.b()
            long r14 = (long) r10
            long r14 = r14 + r12
            r16 = 1
            long r14 = r14 - r16
        L_0x0049:
            int r0 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r0 > 0) goto L_0x007c
            long r18 = r6.a(r12)
            long r0 = r2 + r18
            com.google.android.exoplayer2.source.dash.k.g r10 = r6.b(r12)
            a(r0, r11, r10, r4)
            long r12 = r12 + r16
            r1 = r21
            goto L_0x0049
        L_0x005f:
            com.google.android.exoplayer2.offline.DownloadException r0 = new com.google.android.exoplayer2.offline.DownloadException
            java.lang.String r1 = "Unbounded segment index"
            r0.<init>(r1)
            throw r0
        L_0x0067:
            r8 = r24
            com.google.android.exoplayer2.offline.DownloadException r0 = new com.google.android.exoplayer2.offline.DownloadException     // Catch: IOException -> 0x0071
            java.lang.String r1 = "Missing segment index"
            r0.<init>(r1)     // Catch: IOException -> 0x0071
            throw r0     // Catch: IOException -> 0x0071
        L_0x0071:
            r0 = move-exception
            goto L_0x007a
        L_0x0073:
            r0 = move-exception
            goto L_0x0078
        L_0x0075:
            r0 = move-exception
            r7 = r20
        L_0x0078:
            r8 = r24
        L_0x007a:
            if (r26 == 0) goto L_0x0081
        L_0x007c:
            int r5 = r5 + 1
            r1 = r21
            goto L_0x0008
        L_0x0081:
            throw r0
        L_0x0082:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.dash.l.c.a(com.google.android.exoplayer2.upstream.h, com.google.android.exoplayer2.source.dash.k.a, long, long, boolean, java.util.ArrayList):void");
    }

    private static void a(long j, String str, g gVar, ArrayList<l.a> arrayList) {
        arrayList.add(new l.a(j, new DataSpec(gVar.a(str), gVar.f5173a, gVar.f5174b, null)));
    }

    @Nullable
    private static d a(h hVar, int i, com.google.android.exoplayer2.source.dash.k.h hVar2) throws IOException, InterruptedException {
        d d2 = hVar2.d();
        if (d2 != null) {
            return d2;
        }
        com.google.android.exoplayer2.e0.a a2 = com.google.android.exoplayer2.source.dash.e.a(hVar, i, hVar2);
        if (a2 == null) {
            return null;
        }
        return new com.google.android.exoplayer2.source.dash.f(a2, hVar2.f);
    }
}
