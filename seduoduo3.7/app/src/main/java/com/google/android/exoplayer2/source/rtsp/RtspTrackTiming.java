package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;

/* loaded from: classes.dex */
public final class RtspTrackTiming {

    /* renamed from: a */
    public final long f17833a;

    /* renamed from: b */
    public final int f17834b;

    /* renamed from: c */
    public final Uri f17835c;

    public RtspTrackTiming(long j, int i, Uri uri) {
        this.f17833a = j;
        this.f17834b = i;
        this.f17835c = uri;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0084 A[Catch: Exception -> 0x0091, TRY_LEAVE, TryCatch #0 {Exception -> 0x0091, blocks: (B:7:0x0028, B:14:0x004c, B:17:0x0056, B:20:0x0060, B:28:0x0072, B:29:0x0078, B:30:0x007d, B:31:0x007e, B:32:0x0084), top: B:51:0x0028 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.common.collect.ImmutableList<com.google.android.exoplayer2.source.rtsp.RtspTrackTiming> m27104a(java.lang.String r18) throws com.google.android.exoplayer2.ParserException {
        /*
            com.google.common.collect.ImmutableList$Builder r0 = new com.google.common.collect.ImmutableList$Builder
            r0.<init>()
            java.lang.String r1 = ","
            r2 = r18
            java.lang.String[] r1 = com.google.android.exoplayer2.util.Util.m25330a(r2, r1)
            int r2 = r1.length
            r3 = 0
            r4 = 0
        L10:
            if (r4 >= r2) goto Lc7
            r5 = r1[r4]
            r6 = 0
            java.lang.String r7 = ";"
            java.lang.String[] r7 = com.google.android.exoplayer2.util.Util.m25330a(r5, r7)
            int r8 = r7.length
            r12 = r6
            r6 = 0
            r13 = -1
            r14 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L24:
            if (r6 >= r8) goto L98
            r9 = r7[r6]
            java.lang.String r10 = "="
            java.lang.String[] r10 = com.google.android.exoplayer2.util.Util.m25294b(r9, r10)     // Catch: java.lang.Exception -> L91
            r11 = r10[r3]     // Catch: java.lang.Exception -> L91
            r3 = 1
            r10 = r10[r3]     // Catch: java.lang.Exception -> L91
            int r3 = r11.hashCode()     // Catch: java.lang.Exception -> L91
            r16 = r1
            r1 = 113759(0x1bc5f, float:1.5941E-40)
            r17 = r2
            r2 = 2
            if (r3 == r1) goto L60
            r1 = 116079(0x1c56f, float:1.62661E-40)
            if (r3 == r1) goto L56
            r1 = 1524180539(0x5ad9263b, float:3.05610524E16)
            if (r3 == r1) goto L4c
            goto L6a
        L4c:
            java.lang.String r1 = "rtptime"
            boolean r1 = r11.equals(r1)     // Catch: java.lang.Exception -> L91
            if (r1 == 0) goto L6a
            r1 = 2
            goto L6b
        L56:
            java.lang.String r1 = "url"
            boolean r1 = r11.equals(r1)     // Catch: java.lang.Exception -> L91
            if (r1 == 0) goto L6a
            r1 = 0
            goto L6b
        L60:
            java.lang.String r1 = "seq"
            boolean r1 = r11.equals(r1)     // Catch: java.lang.Exception -> L91
            if (r1 == 0) goto L6a
            r1 = 1
            goto L6b
        L6a:
            r1 = -1
        L6b:
            if (r1 == 0) goto L84
            r3 = 1
            if (r1 == r3) goto L7e
            if (r1 != r2) goto L78
            long r1 = java.lang.Long.parseLong(r10)     // Catch: java.lang.Exception -> L91
            r14 = r1
            goto L89
        L78:
            com.google.android.exoplayer2.ParserException r0 = new com.google.android.exoplayer2.ParserException     // Catch: java.lang.Exception -> L91
            r0.<init>()     // Catch: java.lang.Exception -> L91
            throw r0     // Catch: java.lang.Exception -> L91
        L7e:
            int r1 = java.lang.Integer.parseInt(r10)     // Catch: java.lang.Exception -> L91
            r13 = r1
            goto L89
        L84:
            android.net.Uri r1 = android.net.Uri.parse(r10)     // Catch: java.lang.Exception -> L91
            r12 = r1
        L89:
            int r6 = r6 + 1
            r1 = r16
            r2 = r17
            r3 = 0
            goto L24
        L91:
            r0 = move-exception
            com.google.android.exoplayer2.ParserException r1 = new com.google.android.exoplayer2.ParserException
            r1.<init>(r9, r0)
            throw r1
        L98:
            r16 = r1
            r17 = r2
            if (r12 == 0) goto Lc1
            java.lang.String r1 = r12.getScheme()
            if (r1 == 0) goto Lc1
            r1 = -1
            if (r13 != r1) goto Lb0
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r3 = (r14 > r1 ? 1 : (r14 == r1 ? 0 : -1))
            if (r3 == 0) goto Lc1
        Lb0:
            com.google.android.exoplayer2.source.rtsp.RtspTrackTiming r1 = new com.google.android.exoplayer2.source.rtsp.RtspTrackTiming
            r1.<init>(r14, r13, r12)
            r0.mo18319a(r1)
            int r4 = r4 + 1
            r1 = r16
            r2 = r17
            r3 = 0
            goto L10
        Lc1:
            com.google.android.exoplayer2.ParserException r0 = new com.google.android.exoplayer2.ParserException
            r0.<init>(r5)
            throw r0
        Lc7:
            com.google.common.collect.ImmutableList r0 = r0.m18411a()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.rtsp.RtspTrackTiming.m27104a(java.lang.String):com.google.common.collect.ImmutableList");
    }
}
