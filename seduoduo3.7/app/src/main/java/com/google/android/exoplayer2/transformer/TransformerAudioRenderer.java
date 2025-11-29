package com.google.android.exoplayer2.transformer;

import android.media.MediaCodec;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.audio.AudioProcessor;
import com.google.android.exoplayer2.audio.SonicAudioProcessor;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.util.Assertions;
import com.lody.virtual.remote.VParceledListSlice;
import java.io.IOException;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class TransformerAudioRenderer extends TransformerBaseRenderer {

    /* renamed from: B */
    public boolean f18646B;

    /* renamed from: C */
    public boolean f18647C;

    /* renamed from: D */
    public boolean f18648D;
    @Nullable

    /* renamed from: t */
    public MediaCodecAdapterWrapper f18652t;
    @Nullable

    /* renamed from: u */
    public MediaCodecAdapterWrapper f18653u;
    @Nullable

    /* renamed from: v */
    public SpeedProvider f18654v;
    @Nullable

    /* renamed from: w */
    public Format f18655w;
    @Nullable

    /* renamed from: x */
    public AudioProcessor.AudioFormat f18656x;

    /* renamed from: q */
    public final DecoderInputBuffer f18649q = new DecoderInputBuffer(0);

    /* renamed from: r */
    public final DecoderInputBuffer f18650r = new DecoderInputBuffer(0);

    /* renamed from: s */
    public final SonicAudioProcessor f18651s = new SonicAudioProcessor();

    /* renamed from: y */
    public ByteBuffer f18657y = AudioProcessor.f14561a;

    /* renamed from: z */
    public long f18658z = 0;

    /* renamed from: A */
    public float f18645A = -1.0f;

    public TransformerAudioRenderer(MuxerWrapper muxerWrapper, TransformerMediaClock transformerMediaClock, Transformation transformation) {
        super(1, muxerWrapper, transformerMediaClock, transformation);
    }

    /* renamed from: A */
    public final boolean m26440A() {
        MediaCodecAdapterWrapper mediaCodecAdapterWrapper = this.f18653u;
        Assertions.m25717a(mediaCodecAdapterWrapper);
        if (!mediaCodecAdapterWrapper.m26487a(this.f18650r)) {
            return false;
        }
        if (!this.f18657y.hasRemaining()) {
            this.f18657y = this.f18651s.mo29616a();
            if (!this.f18657y.hasRemaining()) {
                MediaCodecAdapterWrapper mediaCodecAdapterWrapper2 = this.f18652t;
                Assertions.m25717a(mediaCodecAdapterWrapper2);
                if (mediaCodecAdapterWrapper2.m26481e() && this.f18651s.mo29612c()) {
                    m26436E();
                }
                return false;
            }
        }
        m26431a(this.f18657y);
        return true;
    }

    /* renamed from: B */
    public final boolean m26439B() throws ExoPlaybackException {
        if (this.f18652t != null) {
            return true;
        }
        FormatHolder p = m30780p();
        if (m30785a(p, this.f18649q, 2) != -5) {
            return false;
        }
        Format format = p.f13978b;
        Assertions.m25717a(format);
        this.f18655w = format;
        try {
            this.f18652t = MediaCodecAdapterWrapper.m26488a(this.f18655w);
            this.f18654v = new SegmentSpeedProvider(this.f18655w);
            this.f18645A = this.f18654v.mo26452a(0L);
            return true;
        } catch (IOException e) {
            throw m26432a(e);
        }
    }

    /* renamed from: C */
    public final boolean m26438C() throws ExoPlaybackException {
        if (this.f18653u != null) {
            return true;
        }
        MediaCodecAdapterWrapper mediaCodecAdapterWrapper = this.f18652t;
        Assertions.m25717a(mediaCodecAdapterWrapper);
        Format d = mediaCodecAdapterWrapper.m26482d();
        if (d == null) {
            return false;
        }
        AudioProcessor.AudioFormat audioFormat = new AudioProcessor.AudioFormat(d.f13946z, d.f13945y, d.f13915A);
        if (this.f18661o.f18629c) {
            try {
                audioFormat = this.f18651s.mo29627a(audioFormat);
                m26435a(this.f18645A);
            } catch (AudioProcessor.UnhandledAudioFormatException e) {
                throw m26432a(e);
            }
        }
        try {
            Format.Builder builder = new Format.Builder();
            Format format = this.f18655w;
            Assertions.m25717a(format);
            this.f18653u = MediaCodecAdapterWrapper.m26485b(builder.m30504f(format.f13932l).m30491m(audioFormat.f14563b).m30515c(audioFormat.f14564c).m30518b(VParceledListSlice.MAX_FIRST_IPC_SIZE).m30531a());
            this.f18656x = audioFormat;
            return true;
        } catch (IOException e2) {
            throw m26432a(e2);
        }
    }

    /* renamed from: D */
    public final boolean m26437D() {
        MediaCodecAdapterWrapper mediaCodecAdapterWrapper = this.f18652t;
        Assertions.m25717a(mediaCodecAdapterWrapper);
        MediaCodecAdapterWrapper mediaCodecAdapterWrapper2 = mediaCodecAdapterWrapper;
        if (!mediaCodecAdapterWrapper2.m26487a(this.f18649q)) {
            return false;
        }
        this.f18649q.mo26949c();
        int a = m30785a(m30780p(), this.f18649q, 0);
        if (a == -5) {
            throw new IllegalStateException("Format changes are not supported.");
        } else if (a != -4) {
            return false;
        } else {
            this.f18660n.m26426a(getTrackType(), this.f18649q.f14853e);
            this.f18649q.m29581h();
            mediaCodecAdapterWrapper2.m26484b(this.f18649q);
            return !this.f18649q.m29593f();
        }
    }

    /* renamed from: E */
    public final void m26436E() {
        MediaCodecAdapterWrapper mediaCodecAdapterWrapper = this.f18653u;
        Assertions.m25717a(mediaCodecAdapterWrapper);
        MediaCodecAdapterWrapper mediaCodecAdapterWrapper2 = mediaCodecAdapterWrapper;
        ByteBuffer byteBuffer = this.f18650r.f14851c;
        Assertions.m25717a(byteBuffer);
        Assertions.m25710b(byteBuffer.position() == 0);
        this.f18650r.m29599b(4);
        this.f18650r.m29581h();
        mediaCodecAdapterWrapper2.m26484b(this.f18650r);
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: a */
    public void mo25069a(long j, long j2) throws ExoPlaybackException {
        if (this.f18662p && !mo25063c() && m26439B()) {
            if (m26438C()) {
                do {
                } while (m26428z());
                if (this.f18651s.isActive()) {
                    do {
                    } while (m26440A());
                    do {
                    } while (m26429y());
                } else {
                    do {
                    } while (m26430x());
                }
                do {
                } while (m26437D());
            }
            do {
            } while (m26437D());
        }
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: c */
    public boolean mo25063c() {
        return this.f18646B;
    }

    @Override // com.google.android.exoplayer2.Renderer, com.google.android.exoplayer2.RendererCapabilities
    public String getName() {
        return "TransformerAudioRenderer";
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: u */
    public void mo25129u() {
        this.f18649q.mo26949c();
        this.f18649q.f14851c = null;
        this.f18650r.mo26949c();
        this.f18650r.f14851c = null;
        this.f18651s.reset();
        MediaCodecAdapterWrapper mediaCodecAdapterWrapper = this.f18652t;
        if (mediaCodecAdapterWrapper != null) {
            mediaCodecAdapterWrapper.m26479g();
            this.f18652t = null;
        }
        MediaCodecAdapterWrapper mediaCodecAdapterWrapper2 = this.f18653u;
        if (mediaCodecAdapterWrapper2 != null) {
            mediaCodecAdapterWrapper2.m26479g();
            this.f18653u = null;
        }
        this.f18654v = null;
        this.f18655w = null;
        this.f18656x = null;
        this.f18657y = AudioProcessor.f14561a;
        this.f18658z = 0L;
        this.f18645A = -1.0f;
        this.f18646B = false;
        this.f18647C = false;
        this.f18648D = false;
    }

    /* renamed from: x */
    public final boolean m26430x() {
        MediaCodecAdapterWrapper mediaCodecAdapterWrapper = this.f18652t;
        Assertions.m25717a(mediaCodecAdapterWrapper);
        MediaCodecAdapterWrapper mediaCodecAdapterWrapper2 = mediaCodecAdapterWrapper;
        MediaCodecAdapterWrapper mediaCodecAdapterWrapper3 = this.f18653u;
        Assertions.m25717a(mediaCodecAdapterWrapper3);
        if (!mediaCodecAdapterWrapper3.m26487a(this.f18650r)) {
            return false;
        }
        if (mediaCodecAdapterWrapper2.m26481e()) {
            m26436E();
            return false;
        }
        ByteBuffer b = mediaCodecAdapterWrapper2.m26486b();
        if (b == null) {
            return false;
        }
        MediaCodec.BufferInfo c = mediaCodecAdapterWrapper2.m26483c();
        Assertions.m25717a(c);
        if (m26433a(c)) {
            m26435a(this.f18645A);
            return false;
        }
        m26431a(b);
        if (b.hasRemaining()) {
            return true;
        }
        mediaCodecAdapterWrapper2.m26478h();
        return true;
    }

    /* renamed from: y */
    public final boolean m26429y() {
        MediaCodecAdapterWrapper mediaCodecAdapterWrapper = this.f18652t;
        Assertions.m25717a(mediaCodecAdapterWrapper);
        MediaCodecAdapterWrapper mediaCodecAdapterWrapper2 = mediaCodecAdapterWrapper;
        if (this.f18648D) {
            if (this.f18651s.mo29612c() && !this.f18657y.hasRemaining()) {
                m26435a(this.f18645A);
                this.f18648D = false;
            }
            return false;
        } else if (this.f18657y.hasRemaining()) {
            return false;
        } else {
            if (mediaCodecAdapterWrapper2.m26481e()) {
                this.f18651s.mo29626b();
                return false;
            }
            Assertions.m25710b(!this.f18651s.mo29612c());
            ByteBuffer b = mediaCodecAdapterWrapper2.m26486b();
            if (b == null) {
                return false;
            }
            MediaCodec.BufferInfo c = mediaCodecAdapterWrapper2.m26483c();
            Assertions.m25717a(c);
            if (m26433a(c)) {
                this.f18651s.mo29626b();
                this.f18648D = true;
                return false;
            }
            this.f18651s.mo29614a(b);
            if (!b.hasRemaining()) {
                mediaCodecAdapterWrapper2.m26478h();
            }
            return true;
        }
    }

    /* renamed from: z */
    public final boolean m26428z() {
        MediaCodecAdapterWrapper mediaCodecAdapterWrapper = this.f18653u;
        Assertions.m25717a(mediaCodecAdapterWrapper);
        MediaCodecAdapterWrapper mediaCodecAdapterWrapper2 = mediaCodecAdapterWrapper;
        if (!this.f18647C) {
            Format d = mediaCodecAdapterWrapper2.m26482d();
            if (d == null) {
                return false;
            }
            this.f18647C = true;
            this.f18659m.m26469a(d);
        }
        if (mediaCodecAdapterWrapper2.m26481e()) {
            this.f18659m.m26465b(getTrackType());
            this.f18646B = true;
            return false;
        }
        ByteBuffer b = mediaCodecAdapterWrapper2.m26486b();
        if (b == null) {
            return false;
        }
        MediaCodec.BufferInfo c = mediaCodecAdapterWrapper2.m26483c();
        Assertions.m25717a(c);
        if (!this.f18659m.m26470a(getTrackType(), b, true, c.presentationTimeUs)) {
            return false;
        }
        mediaCodecAdapterWrapper2.m26478h();
        return true;
    }

    /* renamed from: a */
    public final void m26431a(ByteBuffer byteBuffer) {
        AudioProcessor.AudioFormat audioFormat = this.f18656x;
        Assertions.m25717a(audioFormat);
        AudioProcessor.AudioFormat audioFormat2 = audioFormat;
        MediaCodecAdapterWrapper mediaCodecAdapterWrapper = this.f18653u;
        Assertions.m25717a(mediaCodecAdapterWrapper);
        ByteBuffer byteBuffer2 = this.f18650r.f14851c;
        Assertions.m25717a(byteBuffer2);
        ByteBuffer byteBuffer3 = byteBuffer2;
        int limit = byteBuffer.limit();
        byteBuffer.limit(Math.min(limit, byteBuffer.position() + byteBuffer3.capacity()));
        byteBuffer3.put(byteBuffer);
        DecoderInputBuffer decoderInputBuffer = this.f18650r;
        long j = this.f18658z;
        decoderInputBuffer.f14853e = j;
        this.f18658z = j + m26434a(byteBuffer3.position(), audioFormat2.f14566e, audioFormat2.f14563b);
        this.f18650r.m29594e(0);
        this.f18650r.m29581h();
        byteBuffer.limit(limit);
        mediaCodecAdapterWrapper.m26484b(this.f18650r);
    }

    /* renamed from: a */
    public final boolean m26433a(MediaCodec.BufferInfo bufferInfo) {
        boolean z = false;
        if (!this.f18661o.f18629c) {
            return false;
        }
        SpeedProvider speedProvider = this.f18654v;
        Assertions.m25717a(speedProvider);
        float a = speedProvider.mo26452a(bufferInfo.presentationTimeUs);
        if (a != this.f18645A) {
            z = true;
        }
        this.f18645A = a;
        return z;
    }

    /* renamed from: a */
    public final void m26435a(float f) {
        this.f18651s.m29625b(f);
        this.f18651s.m29629a(f);
        this.f18651s.flush();
    }

    /* renamed from: a */
    public final ExoPlaybackException m26432a(Throwable th) {
        return ExoPlaybackException.m30724a(th, "TransformerAudioRenderer", m30779q(), this.f18655w, 4);
    }

    /* renamed from: a */
    public static long m26434a(long j, int i, int i2) {
        return ((j / i) * 1000000) / i2;
    }
}
