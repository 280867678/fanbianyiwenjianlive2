package com.google.android.exoplayer2.extractor.p203g;

import android.util.Log;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.AbstractC6140f;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.C6836r;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.extractor.g.c */
/* loaded from: classes4.dex */
final class C6191c {

    /* renamed from: a */
    private static final String f18935a = "WavHeaderReader";

    /* renamed from: b */
    private static final int f18936b = 1;

    /* renamed from: c */
    private static final int f18937c = 3;

    /* renamed from: d */
    private static final int f18938d = 65534;

    /* JADX WARN: Removed duplicated region for block: B:32:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e4  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.exoplayer2.extractor.p203g.C6190b m50294a(com.google.android.exoplayer2.extractor.AbstractC6140f r17) throws java.io.IOException, java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 275
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.p203g.C6191c.m50294a(com.google.android.exoplayer2.extractor.f):com.google.android.exoplayer2.extractor.g.b");
    }

    /* renamed from: a */
    public static void m50293a(AbstractC6140f fVar, C6190b bVar) throws IOException, InterruptedException {
        C6808a.m47828a(fVar);
        C6808a.m47828a(bVar);
        fVar.mo50447a();
        C6836r rVar = new C6836r(8);
        C6192a a = C6192a.m50292a(fVar, rVar);
        while (a.f18940b != C6812ad.m47729h("data")) {
            Log.w(f18935a, "Ignoring unknown WAV chunk: " + a.f18940b);
            long j = a.f18941c + 8;
            if (a.f18940b == C6812ad.m47729h("RIFF")) {
                j = 12;
            }
            if (j <= 2147483647L) {
                fVar.mo50440b((int) j);
                a = C6192a.m50292a(fVar, rVar);
            } else {
                throw new ParserException("Chunk is too large (~2GB+) to skip; id: " + a.f18940b);
            }
        }
        fVar.mo50440b(8);
        bVar.m50301a(fVar.mo50436c(), a.f18941c);
    }

    private C6191c() {
    }

    /* renamed from: com.google.android.exoplayer2.extractor.g.c$a */
    /* loaded from: classes4.dex */
    private static final class C6192a {

        /* renamed from: a */
        public static final int f18939a = 8;

        /* renamed from: b */
        public final int f18940b;

        /* renamed from: c */
        public final long f18941c;

        private C6192a(int i, long j) {
            this.f18940b = i;
            this.f18941c = j;
        }

        /* renamed from: a */
        public static C6192a m50292a(AbstractC6140f fVar, C6836r rVar) throws IOException, InterruptedException {
            fVar.mo50434c(rVar.f22633a, 0, 8);
            rVar.m47596c(0);
            return new C6192a(rVar.m47577s(), rVar.m47578r());
        }
    }
}
