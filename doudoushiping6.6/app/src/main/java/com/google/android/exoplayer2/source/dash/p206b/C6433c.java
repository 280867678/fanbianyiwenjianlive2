package com.google.android.exoplayer2.source.dash.p206b;

import android.net.Uri;
import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.extractor.C6088a;
import com.google.android.exoplayer2.offline.AbstractC6336m;
import com.google.android.exoplayer2.offline.C6327f;
import com.google.android.exoplayer2.source.dash.AbstractC6449e;
import com.google.android.exoplayer2.source.dash.C6450f;
import com.google.android.exoplayer2.source.dash.C6451g;
import com.google.android.exoplayer2.source.dash.p205a.AbstractC6414h;
import com.google.android.exoplayer2.source.dash.p205a.C6406a;
import com.google.android.exoplayer2.source.dash.p205a.C6407b;
import com.google.android.exoplayer2.source.dash.p205a.C6412f;
import com.google.android.exoplayer2.source.dash.p205a.C6413g;
import com.google.android.exoplayer2.source.dash.p205a.C6418i;
import com.google.android.exoplayer2.upstream.AbstractC6782h;
import com.google.android.exoplayer2.upstream.C6785j;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.dash.b.c */
/* loaded from: classes4.dex */
public final class C6433c extends AbstractC6336m<C6407b, C6418i> {
    public C6433c(Uri uri, List<C6418i> list, C6327f fVar) {
        super(uri, list, fVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public C6407b mo48953a(AbstractC6782h hVar, Uri uri) throws IOException {
        return C6450f.m49338a(hVar, uri);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public List<AbstractC6336m.C6337a> mo48952a(AbstractC6782h hVar, C6407b bVar, boolean z) throws InterruptedException, IOException {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < bVar.m49507a(); i++) {
            C6412f a = bVar.m49506a(i);
            long b = C6011c.m50781b(a.f20148b);
            long c = bVar.m49502c(i);
            List<C6406a> list = a.f20149c;
            for (int i2 = 0; i2 < list.size(); i2++) {
                list = list;
                m49412a(hVar, list.get(i2), b, c, z, arrayList);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0081 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007c A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void m49412a(com.google.android.exoplayer2.upstream.AbstractC6782h r20, com.google.android.exoplayer2.source.dash.p205a.C6406a r21, long r22, long r24, boolean r26, java.util.ArrayList<com.google.android.exoplayer2.offline.AbstractC6336m.C6337a> r27) throws java.io.IOException, java.lang.InterruptedException {
        /*
            r1 = r21
            r2 = r22
            r4 = r27
            r0 = 0
            r5 = 0
        L8:
            java.util.List<com.google.android.exoplayer2.source.dash.a.h> r0 = r1.f20112d
            int r0 = r0.size()
            if (r5 >= r0) goto L82
            java.util.List<com.google.android.exoplayer2.source.dash.a.h> r0 = r1.f20112d
            java.lang.Object r0 = r0.get(r5)
            com.google.android.exoplayer2.source.dash.a.h r0 = (com.google.android.exoplayer2.source.dash.p205a.AbstractC6414h) r0
            int r6 = r1.f20111c     // Catch: java.io.IOException -> L75
            r7 = r20
            com.google.android.exoplayer2.source.dash.e r6 = m49413a(r7, r6, r0)     // Catch: java.io.IOException -> L73
            if (r6 == 0) goto L67
            r8 = r24
            int r10 = r6.mo49328c(r8)
            r11 = -1
            if (r10 == r11) goto L5f
            java.lang.String r11 = r0.f20159e
            com.google.android.exoplayer2.source.dash.a.g r12 = r0.m49440c()
            if (r12 == 0) goto L36
            m49414a(r2, r11, r12, r4)
        L36:
            com.google.android.exoplayer2.source.dash.a.g r0 = r0.mo49438d()
            if (r0 == 0) goto L3f
            m49414a(r2, r11, r0, r4)
        L3f:
            long r12 = r6.mo49334a()
            long r14 = (long) r10
            long r14 = r14 + r12
            r16 = 1
            long r14 = r14 - r16
        L49:
            int r0 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r0 > 0) goto L7c
            long r18 = r6.mo49333a(r12)
            long r0 = r2 + r18
            com.google.android.exoplayer2.source.dash.a.g r10 = r6.mo49330b(r12)
            m49414a(r0, r11, r10, r4)
            long r12 = r12 + r16
            r1 = r21
            goto L49
        L5f:
            com.google.android.exoplayer2.offline.DownloadException r0 = new com.google.android.exoplayer2.offline.DownloadException
            java.lang.String r1 = "Unbounded segment index"
            r0.<init>(r1)
            throw r0
        L67:
            r8 = r24
            com.google.android.exoplayer2.offline.DownloadException r0 = new com.google.android.exoplayer2.offline.DownloadException     // Catch: java.io.IOException -> L71
            java.lang.String r1 = "Missing segment index"
            r0.<init>(r1)     // Catch: java.io.IOException -> L71
            throw r0     // Catch: java.io.IOException -> L71
        L71:
            r0 = move-exception
            goto L7a
        L73:
            r0 = move-exception
            goto L78
        L75:
            r0 = move-exception
            r7 = r20
        L78:
            r8 = r24
        L7a:
            if (r26 == 0) goto L81
        L7c:
            int r5 = r5 + 1
            r1 = r21
            goto L8
        L81:
            throw r0
        L82:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.dash.p206b.C6433c.m49412a(com.google.android.exoplayer2.upstream.h, com.google.android.exoplayer2.source.dash.a.a, long, long, boolean, java.util.ArrayList):void");
    }

    /* renamed from: a */
    private static void m49414a(long j, String str, C6413g gVar, ArrayList<AbstractC6336m.C6337a> arrayList) {
        arrayList.add(new AbstractC6336m.C6337a(j, new C6785j(gVar.m49445a(str), gVar.f20151a, gVar.f20152b, null)));
    }

    @AbstractC0209ag
    /* renamed from: a */
    private static AbstractC6449e m49413a(AbstractC6782h hVar, int i, AbstractC6414h hVar2) throws IOException, InterruptedException {
        AbstractC6449e e = hVar2.mo49437e();
        if (e != null) {
            return e;
        }
        C6088a b = C6450f.m49335b(hVar, i, hVar2);
        if (b == null) {
            return null;
        }
        return new C6451g(b, hVar2.f20160f);
    }
}
