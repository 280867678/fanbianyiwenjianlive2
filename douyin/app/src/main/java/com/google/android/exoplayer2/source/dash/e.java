package com.google.android.exoplayer2.source.dash;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.e0.a;
import com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor;
import com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor;
import com.google.android.exoplayer2.source.d0.d;
import com.google.android.exoplayer2.source.d0.k;
import com.google.android.exoplayer2.source.dash.k.b;
import com.google.android.exoplayer2.source.dash.k.c;
import com.google.android.exoplayer2.source.dash.k.f;
import com.google.android.exoplayer2.source.dash.k.g;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.h;
import com.google.android.exoplayer2.upstream.s;
import com.google.android.exoplayer2.util.n;
import java.io.IOException;
import java.util.List;

/* compiled from: DashUtil.java */
/* loaded from: classes.dex */
public final class e {
    private e() {
    }

    public static b a(h hVar, Uri uri) throws IOException {
        return (b) s.a(hVar, new c(), uri);
    }

    @Nullable
    public static Format b(h hVar, int i, com.google.android.exoplayer2.source.dash.k.h hVar2) throws IOException, InterruptedException {
        d a2 = a(hVar, i, hVar2, false);
        if (a2 == null) {
            return null;
        }
        return a2.b()[0];
    }

    @Nullable
    public static DrmInitData a(h hVar, f fVar) throws IOException, InterruptedException {
        int i = 2;
        com.google.android.exoplayer2.source.dash.k.h a2 = a(fVar, 2);
        if (a2 == null) {
            i = 1;
            a2 = a(fVar, 1);
            if (a2 == null) {
                return null;
            }
        }
        Format format = a2.f5179d;
        Format b2 = b(hVar, i, a2);
        if (b2 == null) {
            return format.w0;
        }
        return b2.a(format).w0;
    }

    @Nullable
    public static a a(h hVar, int i, com.google.android.exoplayer2.source.dash.k.h hVar2) throws IOException, InterruptedException {
        d a2 = a(hVar, i, hVar2, true);
        if (a2 == null) {
            return null;
        }
        return (a) a2.c();
    }

    @Nullable
    private static d a(h hVar, int i, com.google.android.exoplayer2.source.dash.k.h hVar2, boolean z) throws IOException, InterruptedException {
        g f = hVar2.f();
        if (f == null) {
            return null;
        }
        d a2 = a(i, hVar2.f5179d);
        if (z) {
            g e = hVar2.e();
            if (e == null) {
                return null;
            }
            g a3 = f.a(e, hVar2.e);
            if (a3 == null) {
                a(hVar, hVar2, a2, f);
                f = e;
            } else {
                f = a3;
            }
        }
        a(hVar, hVar2, a2, f);
        return a2;
    }

    private static void a(h hVar, com.google.android.exoplayer2.source.dash.k.h hVar2, d dVar, g gVar) throws IOException, InterruptedException {
        new k(hVar, new DataSpec(gVar.a(hVar2.e), gVar.f5173a, gVar.f5174b, hVar2.c()), hVar2.f5179d, 0, null, dVar).a();
    }

    private static d a(int i, Format format) {
        String str = format.s0;
        return new d(str != null && (str.startsWith(n.f) || str.startsWith(n.s)) ? new MatroskaExtractor() : new FragmentedMp4Extractor(), i, format);
    }

    @Nullable
    private static com.google.android.exoplayer2.source.dash.k.h a(f fVar, int i) {
        int a2 = fVar.a(i);
        if (a2 == -1) {
            return null;
        }
        List<com.google.android.exoplayer2.source.dash.k.h> list = fVar.f5171c.get(a2).f5148c;
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }
}
