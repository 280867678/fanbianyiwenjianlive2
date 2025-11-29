package com.google.android.exoplayer2.e0.s;

import android.util.Log;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.e0.f;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.util.q;
import java.io.IOException;

/* compiled from: WavHeaderReader.java */
/* loaded from: classes.dex */
final class c {

    /* renamed from: a  reason: collision with root package name */
    private static final String f4697a = "WavHeaderReader";

    /* renamed from: b  reason: collision with root package name */
    private static final int f4698b = 1;

    /* renamed from: c  reason: collision with root package name */
    private static final int f4699c = 3;

    /* renamed from: d  reason: collision with root package name */
    private static final int f4700d = 65534;

    /* compiled from: WavHeaderReader.java */
    /* loaded from: classes.dex */
    private static final class a {

        /* renamed from: c  reason: collision with root package name */
        public static final int f4701c = 8;

        /* renamed from: a  reason: collision with root package name */
        public final int f4702a;

        /* renamed from: b  reason: collision with root package name */
        public final long f4703b;

        private a(int i, long j) {
            this.f4702a = i;
            this.f4703b = j;
        }

        public static a a(f fVar, q qVar) throws IOException, InterruptedException {
            fVar.a(qVar.f5683a, 0, 8);
            qVar.e(0);
            return new a(qVar.i(), qVar.p());
        }
    }

    private c() {
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.exoplayer2.e0.s.b a(com.google.android.exoplayer2.e0.f r17) throws java.io.IOException, java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 273
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.e0.s.c.a(com.google.android.exoplayer2.e0.f):com.google.android.exoplayer2.e0.s.b");
    }

    public static void a(f fVar, b bVar) throws IOException, InterruptedException {
        com.google.android.exoplayer2.util.a.a(fVar);
        com.google.android.exoplayer2.util.a.a(bVar);
        fVar.c();
        q qVar = new q(8);
        a a2 = a.a(fVar, qVar);
        while (a2.f4702a != b0.d("data")) {
            Log.w(f4697a, "Ignoring unknown WAV chunk: " + a2.f4702a);
            long j = a2.f4703b + 8;
            if (a2.f4702a == b0.d("RIFF")) {
                j = 12;
            }
            if (j <= 2147483647L) {
                fVar.c((int) j);
                a2 = a.a(fVar, qVar);
            } else {
                throw new ParserException("Chunk is too large (~2GB+) to skip; id: " + a2.f4702a);
            }
        }
        fVar.c(8);
        bVar.a(fVar.getPosition(), a2.f4703b);
    }
}
