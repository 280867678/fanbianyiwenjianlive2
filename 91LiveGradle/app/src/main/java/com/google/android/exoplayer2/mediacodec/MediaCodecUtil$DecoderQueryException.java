package com.google.android.exoplayer2.mediacodec;

/* loaded from: classes3.dex */
public class MediaCodecUtil$DecoderQueryException extends Exception {
    private MediaCodecUtil$DecoderQueryException(Throwable th) {
        super("Failed to query underlying media codecs", th);
    }
}
