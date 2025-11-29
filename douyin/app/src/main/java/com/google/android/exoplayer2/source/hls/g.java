package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.e0.e;
import com.google.android.exoplayer2.util.y;
import java.util.List;

/* compiled from: HlsExtractorFactory.java */
/* loaded from: classes.dex */
public interface g {

    /* renamed from: a  reason: collision with root package name */
    public static final g f5241a = new d();

    Pair<e, Boolean> a(e eVar, Uri uri, Format format, List<Format> list, DrmInitData drmInitData, y yVar);
}
