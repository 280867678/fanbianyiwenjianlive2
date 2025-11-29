package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.decoder.CryptoInfo;
import com.google.android.exoplayer2.mediacodec.MediaCodecAdapter;
import com.google.android.exoplayer2.mediacodec.SynchronousMediaCodecAdapter;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.TraceUtil;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public class SynchronousMediaCodecAdapter implements MediaCodecAdapter {

    /* renamed from: a */
    public final MediaCodec f16194a;
    @Nullable

    /* renamed from: b */
    public ByteBuffer[] f16195b;
    @Nullable

    /* renamed from: c */
    public ByteBuffer[] f16196c;

    /* loaded from: classes.dex */
    public static class Factory implements MediaCodecAdapter.Factory {
        /* JADX WARN: Removed duplicated region for block: B:11:0x0033  */
        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter.Factory
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public com.google.android.exoplayer2.mediacodec.MediaCodecAdapter mo28505a(com.google.android.exoplayer2.mediacodec.MediaCodecAdapter.Configuration r6) throws java.io.IOException {
            /*
                r5 = this;
                r0 = 0
                android.media.MediaCodec r1 = r5.mo26477b(r6)     // Catch: java.lang.RuntimeException -> L2d java.io.IOException -> L2f
                java.lang.String r2 = "configureCodec"
                com.google.android.exoplayer2.util.TraceUtil.m25372a(r2)     // Catch: java.lang.RuntimeException -> L29 java.io.IOException -> L2b
                android.media.MediaFormat r2 = r6.f16086b     // Catch: java.lang.RuntimeException -> L29 java.io.IOException -> L2b
                android.view.Surface r3 = r6.f16088d     // Catch: java.lang.RuntimeException -> L29 java.io.IOException -> L2b
                android.media.MediaCrypto r4 = r6.f16089e     // Catch: java.lang.RuntimeException -> L29 java.io.IOException -> L2b
                int r6 = r6.f16090f     // Catch: java.lang.RuntimeException -> L29 java.io.IOException -> L2b
                r1.configure(r2, r3, r4, r6)     // Catch: java.lang.RuntimeException -> L29 java.io.IOException -> L2b
                com.google.android.exoplayer2.util.TraceUtil.m25373a()     // Catch: java.lang.RuntimeException -> L29 java.io.IOException -> L2b
                java.lang.String r6 = "startCodec"
                com.google.android.exoplayer2.util.TraceUtil.m25372a(r6)     // Catch: java.lang.RuntimeException -> L29 java.io.IOException -> L2b
                r1.start()     // Catch: java.lang.RuntimeException -> L29 java.io.IOException -> L2b
                com.google.android.exoplayer2.util.TraceUtil.m25373a()     // Catch: java.lang.RuntimeException -> L29 java.io.IOException -> L2b
                com.google.android.exoplayer2.mediacodec.SynchronousMediaCodecAdapter r6 = new com.google.android.exoplayer2.mediacodec.SynchronousMediaCodecAdapter     // Catch: java.lang.RuntimeException -> L29 java.io.IOException -> L2b
                r6.<init>(r1)     // Catch: java.lang.RuntimeException -> L29 java.io.IOException -> L2b
                return r6
            L29:
                r6 = move-exception
                goto L31
            L2b:
                r6 = move-exception
                goto L31
            L2d:
                r6 = move-exception
                goto L30
            L2f:
                r6 = move-exception
            L30:
                r1 = r0
            L31:
                if (r1 == 0) goto L36
                r1.release()
            L36:
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.mediacodec.SynchronousMediaCodecAdapter.Factory.mo28505a(com.google.android.exoplayer2.mediacodec.MediaCodecAdapter$Configuration):com.google.android.exoplayer2.mediacodec.MediaCodecAdapter");
        }

        /* renamed from: b */
        public MediaCodec mo26477b(MediaCodecAdapter.Configuration configuration) throws IOException {
            Assertions.m25717a(configuration.f16085a);
            String str = configuration.f16085a.f16094a;
            String valueOf = String.valueOf(str);
            TraceUtil.m25372a(valueOf.length() != 0 ? "createCodec:".concat(valueOf) : new String("createCodec:"));
            MediaCodec createByCodecName = MediaCodec.createByCodecName(str);
            TraceUtil.m25373a();
            return createByCodecName;
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    /* renamed from: a */
    public int mo28513a(MediaCodec.BufferInfo bufferInfo) {
        int dequeueOutputBuffer;
        do {
            dequeueOutputBuffer = this.f16194a.dequeueOutputBuffer(bufferInfo, 0L);
            if (dequeueOutputBuffer == -3 && Util.f19577a < 21) {
                this.f16196c = this.f16194a.getOutputBuffers();
                continue;
            }
        } while (dequeueOutputBuffer == -3);
        return dequeueOutputBuffer;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    /* renamed from: b */
    public int mo28508b() {
        return this.f16194a.dequeueInputBuffer(0L);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    @Nullable
    /* renamed from: c */
    public ByteBuffer mo28506c(int i) {
        if (Util.f19577a >= 21) {
            return this.f16194a.getOutputBuffer(i);
        }
        ByteBuffer[] byteBufferArr = this.f16196c;
        Util.m25335a(byteBufferArr);
        return byteBufferArr[i];
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    public void flush() {
        this.f16194a.flush();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    public void release() {
        this.f16195b = null;
        this.f16196c = null;
        this.f16194a.release();
    }

    public SynchronousMediaCodecAdapter(MediaCodec mediaCodec) {
        this.f16194a = mediaCodec;
        if (Util.f19577a < 21) {
            this.f16195b = this.f16194a.getInputBuffers();
            this.f16196c = this.f16194a.getOutputBuffers();
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    @Nullable
    /* renamed from: b */
    public ByteBuffer mo28507b(int i) {
        if (Util.f19577a >= 21) {
            return this.f16194a.getInputBuffer(i);
        }
        ByteBuffer[] byteBufferArr = this.f16195b;
        Util.m25335a(byteBufferArr);
        return byteBufferArr[i];
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    /* renamed from: a */
    public MediaFormat mo28519a() {
        return this.f16194a.getOutputFormat();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    /* renamed from: a */
    public void mo28517a(int i, int i2, int i3, long j, int i4) {
        this.f16194a.queueInputBuffer(i, i2, i3, j, i4);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    /* renamed from: a */
    public void mo28516a(int i, int i2, CryptoInfo cryptoInfo, long j, int i3) {
        this.f16194a.queueSecureInputBuffer(i, i2, cryptoInfo.m29591a(), j, i3);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    /* renamed from: a */
    public void mo28514a(int i, boolean z) {
        this.f16194a.releaseOutputBuffer(i, z);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    /* renamed from: a */
    public void mo28515a(int i, long j) {
        this.f16194a.releaseOutputBuffer(i, j);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    /* renamed from: a */
    public void mo28509a(final MediaCodecAdapter.OnFrameRenderedListener onFrameRenderedListener, Handler handler) {
        this.f16194a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: c.b.a.a.f.i
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
                SynchronousMediaCodecAdapter.this.m28510a(onFrameRenderedListener, mediaCodec, j, j2);
            }
        }, handler);
    }

    /* renamed from: a */
    public /* synthetic */ void m28510a(MediaCodecAdapter.OnFrameRenderedListener onFrameRenderedListener, MediaCodec mediaCodec, long j, long j2) {
        onFrameRenderedListener.mo25125a(this, j, j2);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    /* renamed from: a */
    public void mo28511a(Surface surface) {
        this.f16194a.setOutputSurface(surface);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    /* renamed from: a */
    public void mo28512a(Bundle bundle) {
        this.f16194a.setParameters(bundle);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter
    /* renamed from: a */
    public void mo28518a(int i) {
        this.f16194a.setVideoScalingMode(i);
    }
}
