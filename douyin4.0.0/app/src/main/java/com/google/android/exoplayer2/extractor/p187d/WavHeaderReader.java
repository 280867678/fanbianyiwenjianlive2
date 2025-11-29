package com.google.android.exoplayer2.extractor.p187d;

import android.util.Log;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.extractor.d.c */
/* loaded from: classes.dex */
final class WavHeaderReader {

    /* renamed from: a */
    private static final String f16037a = "WavHeaderReader";

    /* renamed from: b */
    private static final int f16038b = 1;

    /* renamed from: c */
    private static final int f16039c = 3;

    /* renamed from: d */
    private static final int f16040d = 65534;

    /* JADX WARN: Removed duplicated region for block: B:32:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e8  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.exoplayer2.extractor.p187d.WavHeader m25727a(com.google.android.exoplayer2.extractor.ExtractorInput r19) throws java.io.IOException, java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 281
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.p187d.WavHeaderReader.m25727a(com.google.android.exoplayer2.extractor.f):com.google.android.exoplayer2.extractor.d.b");
    }

    /* renamed from: a */
    public static void m25726a(ExtractorInput fVar, WavHeader bVar) throws IOException, InterruptedException {
        Assertions.m22991a(fVar);
        Assertions.m22991a(bVar);
        fVar.mo25724a();
        ParsableByteArray qVar = new ParsableByteArray(8);
        C2517a a = C2517a.m25725a(fVar, qVar);
        while (a.f16042b != C2855ab.m22906h("data")) {
            Log.w(f16037a, "Ignoring unknown WAV chunk: " + a.f16042b);
            long j = a.f16043c + 8;
            if (a.f16042b == C2855ab.m22906h("RIFF")) {
                j = 12;
            }
            if (j <= 2147483647L) {
                fVar.mo25717b((int) j);
                a = C2517a.m25725a(fVar, qVar);
            } else {
                throw new ParserException("Chunk is too large (~2GB+) to skip; id: " + a.f16042b);
            }
        }
        fVar.mo25717b(8);
        bVar.m25734a(fVar.mo25713c(), a.f16043c);
    }

    private WavHeaderReader() {
    }

    /* compiled from: WavHeaderReader.java */
    /* renamed from: com.google.android.exoplayer2.extractor.d.c$a */
    /* loaded from: classes.dex */
    private static final class C2517a {

        /* renamed from: a */
        public static final int f16041a = 8;

        /* renamed from: b */
        public final int f16042b;

        /* renamed from: c */
        public final long f16043c;

        private C2517a(int i, long j) {
            this.f16042b = i;
            this.f16043c = j;
        }

        /* renamed from: a */
        public static C2517a m25725a(ExtractorInput fVar, ParsableByteArray qVar) throws IOException, InterruptedException {
            fVar.mo25711c(qVar.f20508a, 0, 8);
            qVar.m22775c(0);
            return new C2517a(qVar.m22756s(), qVar.m22757r());
        }
    }
}
