package e.j.a.a.r0.k0;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.luck.picture.lib.tools.PictureFileUtils;
import e.j.a.a.m0.g;
import e.j.a.a.m0.h;
import e.j.a.a.m0.y.d0;
import e.j.a.a.m0.y.i;
import e.j.a.a.w0.f0;
import e.j.a.a.w0.r;
import java.io.EOFException;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* compiled from: DefaultHlsExtractorFactory.java */
/* loaded from: classes.dex */
public final class e implements h {

    /* renamed from: b  reason: collision with root package name */
    public final int f10138b;

    public e() {
        this(0);
    }

    @Override // e.j.a.a.r0.k0.h
    public Pair<g, Boolean> a(g gVar, Uri uri, Format format, List<Format> list, DrmInitData drmInitData, f0 f0Var, Map<String, List<String>> map, h hVar) throws InterruptedException, IOException {
        if (gVar == null) {
            g a2 = a(uri, format, list, drmInitData, f0Var);
            hVar.c();
            if (a(a2, hVar)) {
                return a(a2);
            }
            if (!(a2 instanceof p)) {
                p pVar = new p(format.A, f0Var);
                if (a(pVar, hVar)) {
                    return a(pVar);
                }
            }
            if (!(a2 instanceof e.j.a.a.m0.y.g)) {
                e.j.a.a.m0.y.g gVar2 = new e.j.a.a.m0.y.g();
                if (a(gVar2, hVar)) {
                    return a(gVar2);
                }
            }
            if (!(a2 instanceof e.j.a.a.m0.y.e)) {
                e.j.a.a.m0.y.e eVar = new e.j.a.a.m0.y.e();
                if (a(eVar, hVar)) {
                    return a(eVar);
                }
            }
            if (!(a2 instanceof e.j.a.a.m0.u.e)) {
                e.j.a.a.m0.u.e eVar2 = new e.j.a.a.m0.u.e(0, 0L);
                if (a(eVar2, hVar)) {
                    return a(eVar2);
                }
            }
            if (!(a2 instanceof e.j.a.a.m0.v.g)) {
                e.j.a.a.m0.v.g gVar3 = new e.j.a.a.m0.v.g(0, f0Var, null, drmInitData, list != null ? list : Collections.emptyList());
                if (a(gVar3, hVar)) {
                    return a(gVar3);
                }
            }
            if (!(a2 instanceof d0)) {
                d0 a3 = a(this.f10138b, format, list, f0Var);
                if (a(a3, hVar)) {
                    return a(a3);
                }
            }
            return a(a2);
        } else if ((gVar instanceof d0) || (gVar instanceof e.j.a.a.m0.v.g)) {
            return a(gVar);
        } else {
            if (gVar instanceof p) {
                return a(new p(format.A, f0Var));
            }
            if (gVar instanceof e.j.a.a.m0.y.g) {
                return a(new e.j.a.a.m0.y.g());
            }
            if (gVar instanceof e.j.a.a.m0.y.e) {
                return a(new e.j.a.a.m0.y.e());
            }
            if (gVar instanceof e.j.a.a.m0.u.e) {
                return a(new e.j.a.a.m0.u.e());
            }
            throw new IllegalArgumentException("Unexpected previousExtractor type: " + gVar.getClass().getSimpleName());
        }
    }

    public e(int i2) {
        this.f10138b = i2;
    }

    public final g a(Uri uri, Format format, List<Format> list, DrmInitData drmInitData, f0 f0Var) {
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            lastPathSegment = "";
        }
        if ("text/vtt".equals(format.f2379h) || lastPathSegment.endsWith(".webvtt") || lastPathSegment.endsWith(".vtt")) {
            return new p(format.A, f0Var);
        }
        if (lastPathSegment.endsWith(".aac")) {
            return new e.j.a.a.m0.y.g();
        }
        if (lastPathSegment.endsWith(".ac3") || lastPathSegment.endsWith(".ec3")) {
            return new e.j.a.a.m0.y.e();
        }
        if (lastPathSegment.endsWith(".mp3")) {
            return new e.j.a.a.m0.u.e(0, 0L);
        }
        if (!lastPathSegment.endsWith(PictureFileUtils.POST_VIDEO) && !lastPathSegment.startsWith(".m4", lastPathSegment.length() - 4) && !lastPathSegment.startsWith(PictureFileUtils.POST_VIDEO, lastPathSegment.length() - 5) && !lastPathSegment.startsWith(".cmf", lastPathSegment.length() - 5)) {
            return a(this.f10138b, format, list, f0Var);
        }
        if (list == null) {
            list = Collections.emptyList();
        }
        return new e.j.a.a.m0.v.g(0, f0Var, null, drmInitData, list);
    }

    public static d0 a(int i2, Format format, List<Format> list, f0 f0Var) {
        int i3 = i2 | 16;
        if (list != null) {
            i3 |= 32;
        } else {
            list = Collections.singletonList(Format.a(null, "application/cea-608", 0, null));
        }
        String str = format.f2376e;
        if (!TextUtils.isEmpty(str)) {
            if (!"audio/mp4a-latm".equals(r.a(str))) {
                i3 |= 2;
            }
            if (!"video/avc".equals(r.i(str))) {
                i3 |= 4;
            }
        }
        return new d0(2, f0Var, new i(i3, list));
    }

    public static Pair<g, Boolean> a(g gVar) {
        return new Pair<>(gVar, Boolean.valueOf((gVar instanceof e.j.a.a.m0.y.g) || (gVar instanceof e.j.a.a.m0.y.e) || (gVar instanceof e.j.a.a.m0.u.e)));
    }

    /* JADX WARN: Finally extract failed */
    public static boolean a(g gVar, h hVar) throws InterruptedException, IOException {
        try {
            boolean a2 = gVar.a(hVar);
            hVar.c();
            return a2;
        } catch (EOFException unused) {
            hVar.c();
            return false;
        } catch (Throwable th) {
            hVar.c();
            throw th;
        }
    }
}
