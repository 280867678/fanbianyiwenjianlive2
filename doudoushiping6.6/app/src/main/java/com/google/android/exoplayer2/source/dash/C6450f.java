package com.google.android.exoplayer2.source.dash;

import android.net.Uri;
import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.C6088a;
import com.google.android.exoplayer2.extractor.mp4.C6215d;
import com.google.android.exoplayer2.extractor.p198b.C6098d;
import com.google.android.exoplayer2.source.dash.p205a.AbstractC6414h;
import com.google.android.exoplayer2.source.dash.p205a.C6407b;
import com.google.android.exoplayer2.source.dash.p205a.C6408c;
import com.google.android.exoplayer2.source.dash.p205a.C6412f;
import com.google.android.exoplayer2.source.dash.p205a.C6413g;
import com.google.android.exoplayer2.source.p204a.C6359d;
import com.google.android.exoplayer2.source.p204a.C6370k;
import com.google.android.exoplayer2.upstream.AbstractC6782h;
import com.google.android.exoplayer2.upstream.C6785j;
import com.google.android.exoplayer2.upstream.C6800t;
import com.google.android.exoplayer2.util.C6828n;
import java.io.IOException;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.dash.f */
/* loaded from: classes4.dex */
public final class C6450f {
    /* renamed from: a */
    public static C6407b m49338a(AbstractC6782h hVar, Uri uri) throws IOException {
        return (C6407b) C6800t.m47857a(hVar, new C6408c(), uri);
    }

    @AbstractC0209ag
    /* renamed from: a */
    public static DrmInitData m49337a(AbstractC6782h hVar, C6412f fVar) throws IOException, InterruptedException {
        int i = 2;
        AbstractC6414h a = m49341a(fVar, 2);
        if (a == null) {
            i = 1;
            a = m49341a(fVar, 1);
            if (a == null) {
                return null;
            }
        }
        Format format = a.f20158d;
        Format a2 = m49340a(hVar, i, a);
        if (a2 == null) {
            return format.f17202k;
        }
        return a2.m51142a(format).f17202k;
    }

    @AbstractC0209ag
    /* renamed from: a */
    public static Format m49340a(AbstractC6782h hVar, int i, AbstractC6414h hVar2) throws IOException, InterruptedException {
        C6359d a = m49339a(hVar, i, hVar2, false);
        if (a == null) {
            return null;
        }
        return a.m49620c()[0];
    }

    @AbstractC0209ag
    /* renamed from: b */
    public static C6088a m49335b(AbstractC6782h hVar, int i, AbstractC6414h hVar2) throws IOException, InterruptedException {
        C6359d a = m49339a(hVar, i, hVar2, true);
        if (a == null) {
            return null;
        }
        return (C6088a) a.m49621b();
    }

    @AbstractC0209ag
    /* renamed from: a */
    private static C6359d m49339a(AbstractC6782h hVar, int i, AbstractC6414h hVar2, boolean z) throws IOException, InterruptedException {
        C6413g c = hVar2.m49440c();
        if (c == null) {
            return null;
        }
        C6359d a = m49342a(i, hVar2.f20158d);
        if (z) {
            C6413g d = hVar2.mo49438d();
            if (d == null) {
                return null;
            }
            C6413g a2 = c.m49446a(d, hVar2.f20159e);
            if (a2 == null) {
                m49336a(hVar, hVar2, a, c);
                c = d;
            } else {
                c = a2;
            }
        }
        m49336a(hVar, hVar2, a, c);
        return a;
    }

    /* renamed from: a */
    private static void m49336a(AbstractC6782h hVar, AbstractC6414h hVar2, C6359d dVar, C6413g gVar) throws IOException, InterruptedException {
        new C6370k(hVar, new C6785j(gVar.m49445a(hVar2.f20159e), gVar.f20151a, gVar.f20152b, hVar2.mo49436f()), hVar2.f20158d, 0, null, dVar).mo47856b();
    }

    /* renamed from: a */
    private static C6359d m49342a(int i, Format format) {
        String str = format.f17198g;
        return new C6359d(str != null && (str.startsWith(C6828n.f22577f) || str.startsWith(C6828n.f22590s)) ? new C6098d() : new C6215d(), i, format);
    }

    @AbstractC0209ag
    /* renamed from: a */
    private static AbstractC6414h m49341a(C6412f fVar, int i) {
        int a = fVar.m49447a(i);
        if (a == -1) {
            return null;
        }
        List<AbstractC6414h> list = fVar.f20149c.get(a).f20112d;
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    private C6450f() {
    }
}
