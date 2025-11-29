package com.google.android.exoplayer2.mediacodec;

import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;

/* renamed from: com.google.android.exoplayer2.mediacodec.b */
/* loaded from: classes4.dex */
public interface AbstractC6263b {

    /* renamed from: a */
    public static final AbstractC6263b f19546a = new AbstractC6263b() { // from class: com.google.android.exoplayer2.mediacodec.b.1
        @Override // com.google.android.exoplayer2.mediacodec.AbstractC6263b
        /* renamed from: a */
        public C6262a mo49950a(String str, boolean z) throws MediaCodecUtil.DecoderQueryException {
            return MediaCodecUtil.m49980b(str, z);
        }

        @Override // com.google.android.exoplayer2.mediacodec.AbstractC6263b
        /* renamed from: a */
        public C6262a mo49951a() throws MediaCodecUtil.DecoderQueryException {
            return MediaCodecUtil.m49990a();
        }
    };

    /* renamed from: a */
    C6262a mo49951a() throws MediaCodecUtil.DecoderQueryException;

    /* renamed from: a */
    C6262a mo49950a(String str, boolean z) throws MediaCodecUtil.DecoderQueryException;
}
