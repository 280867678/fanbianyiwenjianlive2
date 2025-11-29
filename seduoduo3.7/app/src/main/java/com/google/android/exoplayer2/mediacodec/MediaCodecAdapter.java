package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.decoder.CryptoInfo;
import com.google.android.exoplayer2.mediacodec.SynchronousMediaCodecAdapter;
import java.io.IOException;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public interface MediaCodecAdapter {

    /* loaded from: classes.dex */
    public static final class Configuration {

        /* renamed from: a */
        public final MediaCodecInfo f16085a;

        /* renamed from: b */
        public final MediaFormat f16086b;

        /* renamed from: c */
        public final Format f16087c;
        @Nullable

        /* renamed from: d */
        public final Surface f16088d;
        @Nullable

        /* renamed from: e */
        public final MediaCrypto f16089e;

        /* renamed from: f */
        public final int f16090f;

        public Configuration(MediaCodecInfo mediaCodecInfo, MediaFormat mediaFormat, Format format, @Nullable Surface surface, @Nullable MediaCrypto mediaCrypto, int i) {
            this.f16085a = mediaCodecInfo;
            this.f16086b = mediaFormat;
            this.f16087c = format;
            this.f16088d = surface;
            this.f16089e = mediaCrypto;
            this.f16090f = i;
        }
    }

    /* loaded from: classes.dex */
    public interface Factory {

        /* renamed from: a */
        public static final Factory f16091a = new SynchronousMediaCodecAdapter.Factory();

        /* renamed from: a */
        MediaCodecAdapter mo28505a(Configuration configuration) throws IOException;
    }

    /* loaded from: classes.dex */
    public interface OnFrameRenderedListener {
        /* renamed from: a */
        void mo25125a(MediaCodecAdapter mediaCodecAdapter, long j, long j2);
    }

    /* renamed from: a */
    int mo28513a(MediaCodec.BufferInfo bufferInfo);

    /* renamed from: a */
    MediaFormat mo28519a();

    /* renamed from: a */
    void mo28518a(int i);

    /* renamed from: a */
    void mo28517a(int i, int i2, int i3, long j, int i4);

    /* renamed from: a */
    void mo28516a(int i, int i2, CryptoInfo cryptoInfo, long j, int i3);

    /* renamed from: a */
    void mo28515a(int i, long j);

    /* renamed from: a */
    void mo28514a(int i, boolean z);

    /* renamed from: a */
    void mo28512a(Bundle bundle);

    /* renamed from: a */
    void mo28511a(Surface surface);

    /* renamed from: a */
    void mo28509a(OnFrameRenderedListener onFrameRenderedListener, Handler handler);

    /* renamed from: b */
    int mo28508b();

    @Nullable
    /* renamed from: b */
    ByteBuffer mo28507b(int i);

    @Nullable
    /* renamed from: c */
    ByteBuffer mo28506c(int i);

    void flush();

    void release();
}
