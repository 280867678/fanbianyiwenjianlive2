package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.mediacodec.MediaCodecInfo;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;

/* compiled from: lambda */
/* renamed from: com.google.android.exoplayer2.util.bk */
/* loaded from: classes6.dex */
public final /* synthetic */ class C1252bk implements MediaCodecUtil.ScoreProvider {
    public static final /* synthetic */ C1252bk OooO00o = new C1252bk();

    private /* synthetic */ C1252bk() {
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.ScoreProvider
    public final int getScore(Object obj) {
        return MediaCodecUtil.OooO00o((MediaCodecInfo) obj);
    }
}
