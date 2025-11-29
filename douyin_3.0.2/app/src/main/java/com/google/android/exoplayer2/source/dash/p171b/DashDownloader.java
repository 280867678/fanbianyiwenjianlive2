package com.google.android.exoplayer2.source.dash.p171b;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.extractor.ChunkIndex;
import com.google.android.exoplayer2.offline.DownloaderConstructorHelper;
import com.google.android.exoplayer2.offline.SegmentDownloader;
import com.google.android.exoplayer2.source.dash.DashSegmentIndex;
import com.google.android.exoplayer2.source.dash.DashUtil;
import com.google.android.exoplayer2.source.dash.DashWrappingSegmentIndex;
import com.google.android.exoplayer2.source.dash.p170a.AdaptationSet;
import com.google.android.exoplayer2.source.dash.p170a.DashManifest;
import com.google.android.exoplayer2.source.dash.p170a.Period;
import com.google.android.exoplayer2.source.dash.p170a.RangedUri;
import com.google.android.exoplayer2.source.dash.p170a.Representation;
import com.google.android.exoplayer2.source.dash.p170a.RepresentationKey;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.dash.b.c */
/* loaded from: classes.dex */
public final class DashDownloader extends SegmentDownloader<DashManifest, RepresentationKey> {
    public DashDownloader(Uri uri, List<RepresentationKey> list, DownloaderConstructorHelper eVar) {
        super(uri, list, eVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public DashManifest mo21528a(DataSource hVar, Uri uri) throws IOException {
        return DashUtil.m21914a(hVar, uri);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public List<SegmentDownloader.C2263a> mo21527a(DataSource hVar, DashManifest bVar, boolean z) throws InterruptedException, IOException {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < bVar.m22060a(); i++) {
            Period a = bVar.m22059a(i);
            long b = C2061C.m23804b(a.f16029b);
            long c = bVar.m22055c(i);
            int i2 = 0;
            for (List<AdaptationSet> list = a.f16030c; i2 < list.size(); list = list) {
                m21965a(hVar, list.get(i2), b, c, z, arrayList);
                i2++;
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
    private static void m21965a(com.google.android.exoplayer2.upstream.DataSource r20, com.google.android.exoplayer2.source.dash.p170a.AdaptationSet r21, long r22, long r24, boolean r26, java.util.ArrayList<com.google.android.exoplayer2.offline.SegmentDownloader.C2263a> r27) throws java.io.IOException, java.lang.InterruptedException {
        /*
            r1 = r21
            r2 = r22
            r4 = r27
            r0 = 0
            r5 = 0
        L_0x0008:
            java.util.List<com.google.android.exoplayer2.source.dash.a.h> r0 = r1.f15993d
            int r0 = r0.size()
            if (r5 >= r0) goto L_0x0082
            java.util.List<com.google.android.exoplayer2.source.dash.a.h> r0 = r1.f15993d
            java.lang.Object r0 = r0.get(r5)
            com.google.android.exoplayer2.source.dash.a.h r0 = (com.google.android.exoplayer2.source.dash.p170a.Representation) r0
            int r6 = r1.f15992c     // Catch: IOException -> 0x0075
            r7 = r20
            com.google.android.exoplayer2.source.dash.d r6 = m21966a(r7, r6, r0)     // Catch: IOException -> 0x0073
            if (r6 == 0) goto L_0x0067
            r8 = r24
            int r10 = r6.mo21904c(r8)
            r11 = -1
            if (r10 == r11) goto L_0x005f
            java.lang.String r11 = r0.f16040e
            com.google.android.exoplayer2.source.dash.a.g r12 = r0.m21993c()
            if (r12 == 0) goto L_0x0036
            m21967a(r2, r11, r12, r4)
        L_0x0036:
            com.google.android.exoplayer2.source.dash.a.g r0 = r0.mo21991d()
            if (r0 == 0) goto L_0x003f
            m21967a(r2, r11, r0, r4)
        L_0x003f:
            long r12 = r6.mo21910a()
            long r14 = (long) r10
            long r14 = r14 + r12
            r16 = 1
            long r14 = r14 - r16
        L_0x0049:
            int r0 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r0 > 0) goto L_0x007c
            long r18 = r6.mo21909a(r12)
            long r0 = r2 + r18
            com.google.android.exoplayer2.source.dash.a.g r10 = r6.mo21906b(r12)
            m21967a(r0, r11, r10, r4)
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.dash.p171b.DashDownloader.m21965a(com.google.android.exoplayer2.upstream.h, com.google.android.exoplayer2.source.dash.a.a, long, long, boolean, java.util.ArrayList):void");
    }

    /* renamed from: a */
    private static void m21967a(long j, String str, RangedUri gVar, ArrayList<SegmentDownloader.C2263a> arrayList) {
        arrayList.add(new SegmentDownloader.C2263a(j, new DataSpec(gVar.m21998a(str), gVar.f16032a, gVar.f16033b, null)));
    }

    @Nullable
    /* renamed from: a */
    private static DashSegmentIndex m21966a(DataSource hVar, int i, Representation hVar2) throws IOException, InterruptedException {
        DashSegmentIndex e = hVar2.mo21990e();
        if (e != null) {
            return e;
        }
        ChunkIndex b = DashUtil.m21911b(hVar, i, hVar2);
        if (b == null) {
            return null;
        }
        return new DashWrappingSegmentIndex(b, hVar2.f16041f);
    }
}
