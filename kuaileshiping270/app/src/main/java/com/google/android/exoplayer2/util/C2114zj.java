package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.mediacodec.MediaCodecInfo;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;

/* compiled from: lambda */
/* renamed from: com.google.android.exoplayer2.util.zj */
/* loaded from: classes6.dex */
public final /* synthetic */ class C2114zj implements MediaCodecUtil.ScoreProvider {
    public static final /* synthetic */ C2114zj OooO00o = new C2114zj();

    private /* synthetic */ C2114zj() {
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.ScoreProvider
    public final int getScore(Object obj) {
        return MediaCodecUtil.OooO0O0((MediaCodecInfo) obj);
    }
}
