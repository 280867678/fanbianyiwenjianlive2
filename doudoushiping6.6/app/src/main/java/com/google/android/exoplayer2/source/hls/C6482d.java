package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.AbstractC6138e;
import com.google.android.exoplayer2.extractor.mp4.C6215d;
import com.google.android.exoplayer2.extractor.p199c.C6108b;
import com.google.android.exoplayer2.extractor.p202f.C6141a;
import com.google.android.exoplayer2.extractor.p202f.C6144c;
import com.google.android.exoplayer2.extractor.p202f.C6147e;
import com.google.android.exoplayer2.extractor.p202f.C6172v;
import com.google.android.exoplayer2.util.C6809aa;
import com.google.android.exoplayer2.util.C6828n;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.hls.d */
/* loaded from: classes4.dex */
public final class C6482d implements AbstractC6488g {

    /* renamed from: a */
    public static final String f20427a = ".aac";

    /* renamed from: b */
    public static final String f20428b = ".ac3";

    /* renamed from: c */
    public static final String f20429c = ".ec3";

    /* renamed from: d */
    public static final String f20430d = ".mp3";

    /* renamed from: e */
    public static final String f20431e = ".mp4";

    /* renamed from: f */
    public static final String f20432f = ".m4";

    /* renamed from: g */
    public static final String f20433g = ".mp4";

    /* renamed from: h */
    public static final String f20434h = ".vtt";

    /* renamed from: i */
    public static final String f20435i = ".webvtt";

    @Override // com.google.android.exoplayer2.source.hls.AbstractC6488g
    /* renamed from: a */
    public Pair<AbstractC6138e, Boolean> mo49202a(AbstractC6138e eVar, Uri uri, Format format, List<Format> list, DrmInitData drmInitData, C6809aa aaVar) {
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            lastPathSegment = "";
        }
        boolean z = false;
        if (C6828n.f22548O.equals(format.f17199h) || lastPathSegment.endsWith(f20435i) || lastPathSegment.endsWith(f20434h)) {
            eVar = new C6502p(format.f17191A, aaVar);
        } else {
            if (lastPathSegment.endsWith(f20427a)) {
                eVar = new C6144c();
            } else if (lastPathSegment.endsWith(f20428b) || lastPathSegment.endsWith(f20429c)) {
                eVar = new C6141a();
            } else if (lastPathSegment.endsWith(f20430d)) {
                eVar = new C6108b(0, 0L);
            } else if (eVar == null) {
                if (lastPathSegment.endsWith(".mp4") || lastPathSegment.startsWith(f20432f, lastPathSegment.length() - 4) || lastPathSegment.startsWith(".mp4", lastPathSegment.length() - 5)) {
                    if (list == null) {
                        list = Collections.emptyList();
                    }
                    eVar = new C6215d(0, aaVar, null, drmInitData, list);
                } else {
                    int i = 16;
                    if (list != null) {
                        i = 48;
                    } else {
                        list = Collections.emptyList();
                    }
                    String str = format.f17196e;
                    if (!TextUtils.isEmpty(str)) {
                        if (!C6828n.f22589r.equals(C6828n.m47650f(str))) {
                            i |= 2;
                        }
                        if (!"video/avc".equals(C6828n.m47651e(str))) {
                            i |= 4;
                        }
                    }
                    eVar = new C6172v(2, aaVar, new C6147e(i, list));
                }
            }
            z = true;
        }
        return Pair.create(eVar, Boolean.valueOf(z));
    }
}
