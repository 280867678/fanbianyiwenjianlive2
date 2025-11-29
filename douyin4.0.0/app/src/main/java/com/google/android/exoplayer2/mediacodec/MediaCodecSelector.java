package com.google.android.exoplayer2.mediacodec;

import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;

/* renamed from: com.google.android.exoplayer2.mediacodec.b */
/* loaded from: classes.dex */
public interface MediaCodecSelector {

    /* renamed from: a */
    public static final MediaCodecSelector f17419a = new MediaCodecSelector() { // from class: com.google.android.exoplayer2.mediacodec.b.1
        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecSelector
        /* renamed from: a */
        public MediaCodecInfo mo25134a(String str, boolean z) throws MediaCodecUtil.DecoderQueryException {
            return MediaCodecUtil.m25164b(str, z);
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecSelector
        /* renamed from: a */
        public MediaCodecInfo mo25135a() throws MediaCodecUtil.DecoderQueryException {
            return MediaCodecUtil.m25174a();
        }
    };

    /* renamed from: a */
    MediaCodecInfo mo25135a() throws MediaCodecUtil.DecoderQueryException;

    /* renamed from: a */
    MediaCodecInfo mo25134a(String str, boolean z) throws MediaCodecUtil.DecoderQueryException;
}
