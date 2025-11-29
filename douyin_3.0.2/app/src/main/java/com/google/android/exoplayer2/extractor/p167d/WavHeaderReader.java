package com.google.android.exoplayer2.extractor.p167d;

import android.util.Log;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.extractor.d.c */
/* loaded from: classes.dex */
final class WavHeaderReader {

    /* renamed from: a */
    private static final String f14011a = "WavHeaderReader";

    /* renamed from: b */
    private static final int f14012b = 1;

    /* renamed from: c */
    private static final int f14013c = 3;

    /* renamed from: d */
    private static final int f14014d = 65534;

    /* JADX WARN: Removed duplicated region for block: B:32:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e8  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.exoplayer2.extractor.p167d.WavHeader m23142a(com.google.android.exoplayer2.extractor.ExtractorInput r19) throws java.io.IOException, java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 281
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.p167d.WavHeaderReader.m23142a(com.google.android.exoplayer2.extractor.f):com.google.android.exoplayer2.extractor.d.b");
    }

    /* renamed from: a */
    public static void m23141a(ExtractorInput fVar, WavHeader bVar) throws IOException, InterruptedException {
        Assertions.m20406a(fVar);
        Assertions.m20406a(bVar);
        fVar.mo23139a();
        ParsableByteArray qVar = new ParsableByteArray(8);
        C2155a a = C2155a.m23140a(fVar, qVar);
        while (a.f14016b != C2493ab.m20321h("data")) {
            Log.w(f14011a, "Ignoring unknown WAV chunk: " + a.f14016b);
            long j = a.f14017c + 8;
            if (a.f14016b == C2493ab.m20321h("RIFF")) {
                j = 12;
            }
            if (j <= 2147483647L) {
                fVar.mo23132b((int) j);
                a = C2155a.m23140a(fVar, qVar);
            } else {
                throw new ParserException("Chunk is too large (~2GB+) to skip; id: " + a.f14016b);
            }
        }
        fVar.mo23132b(8);
        bVar.m23149a(fVar.mo23128c(), a.f14017c);
    }

    private WavHeaderReader() {
    }

    /* compiled from: WavHeaderReader.java */
    /* renamed from: com.google.android.exoplayer2.extractor.d.c$a */
    /* loaded from: classes.dex */
    private static final class C2155a {

        /* renamed from: a */
        public static final int f14015a = 8;

        /* renamed from: b */
        public final int f14016b;

        /* renamed from: c */
        public final long f14017c;

        private C2155a(int i, long j) {
            this.f14016b = i;
            this.f14017c = j;
        }

        /* renamed from: a */
        public static C2155a m23140a(ExtractorInput fVar, ParsableByteArray qVar) throws IOException, InterruptedException {
            fVar.mo23126c(qVar.f18482a, 0, 8);
            qVar.m20190c(0);
            return new C2155a(qVar.m20171s(), qVar.m20172r());
        }
    }
}
