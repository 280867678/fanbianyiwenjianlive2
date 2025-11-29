package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.AbstractC6138e;
import com.google.android.exoplayer2.util.C6809aa;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.hls.g */
/* loaded from: classes4.dex */
public interface AbstractC6488g {

    /* renamed from: j */
    public static final AbstractC6488g f20462j = new C6482d();

    /* renamed from: a */
    Pair<AbstractC6138e, Boolean> mo49202a(AbstractC6138e eVar, Uri uri, Format format, List<Format> list, DrmInitData drmInitData, C6809aa aaVar);
}
