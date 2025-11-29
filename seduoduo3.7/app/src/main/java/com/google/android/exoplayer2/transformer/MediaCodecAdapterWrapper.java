package com.google.android.exoplayer2.transformer;

import android.media.MediaCodec;
import android.media.MediaFormat;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.mediacodec.MediaCodecAdapter;
import com.google.android.exoplayer2.mediacodec.MediaCodecInfo;
import com.google.android.exoplayer2.mediacodec.SynchronousMediaCodecAdapter;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.MediaFormatUtil;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.nio.ByteBuffer;
import tv.danmaku.ijk.media.player.IjkMediaMeta;
import tv.danmaku.ijk.media.player.misc.IMediaFormat;

/* loaded from: classes.dex */
public final class MediaCodecAdapterWrapper {

    /* renamed from: b */
    public final MediaCodecAdapter f18590b;

    /* renamed from: c */
    public Format f18591c;
    @Nullable

    /* renamed from: d */
    public ByteBuffer f18592d;

    /* renamed from: g */
    public boolean f18595g;

    /* renamed from: h */
    public boolean f18596h;

    /* renamed from: a */
    public final MediaCodec.BufferInfo f18589a = new MediaCodec.BufferInfo();

    /* renamed from: e */
    public int f18593e = -1;

    /* renamed from: f */
    public int f18594f = -1;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class Factory extends SynchronousMediaCodecAdapter.Factory {

        /* renamed from: a */
        public final boolean f18597a;

        public Factory(boolean z) {
            this.f18597a = z;
        }

        @Override // com.google.android.exoplayer2.mediacodec.SynchronousMediaCodecAdapter.Factory
        /* renamed from: b */
        public MediaCodec mo26477b(MediaCodecAdapter.Configuration configuration) throws IOException {
            String string = configuration.f16086b.getString(IMediaFormat.KEY_MIME);
            Assertions.m25717a(string);
            String str = string;
            if (this.f18597a) {
                Assertions.m25717a(str);
                return MediaCodec.createDecoderByType(str);
            }
            Assertions.m25717a(str);
            return MediaCodec.createEncoderByType(str);
        }
    }

    public MediaCodecAdapterWrapper(MediaCodecAdapter mediaCodecAdapter) {
        this.f18590b = mediaCodecAdapter;
    }

    /* renamed from: a */
    public static MediaCodecInfo m26490a() {
        return MediaCodecInfo.m28648a("name-placeholder", "mime-type-placeholder", "mime-type-placeholder", null, false, false, false, false, false);
    }

    /* renamed from: b */
    public static MediaCodecAdapterWrapper m26485b(Format format) throws IOException {
        MediaCodecAdapter mediaCodecAdapter = null;
        try {
            String str = format.f13932l;
            Assertions.m25717a(str);
            MediaFormat createAudioFormat = MediaFormat.createAudioFormat(str, format.f13946z, format.f13945y);
            createAudioFormat.setInteger(IjkMediaMeta.IJKM_KEY_BITRATE, format.f13928h);
            mediaCodecAdapter = new Factory(false).mo28505a(new MediaCodecAdapter.Configuration(m26490a(), createAudioFormat, format, null, null, 1));
            return new MediaCodecAdapterWrapper(mediaCodecAdapter);
        } catch (Exception e) {
            if (mediaCodecAdapter != null) {
                mediaCodecAdapter.release();
            }
            throw e;
        }
    }

    @Nullable
    /* renamed from: c */
    public MediaCodec.BufferInfo m26483c() {
        if (m26480f()) {
            return this.f18589a;
        }
        return null;
    }

    @Nullable
    /* renamed from: d */
    public Format m26482d() {
        m26480f();
        return this.f18591c;
    }

    /* renamed from: e */
    public boolean m26481e() {
        return this.f18596h && this.f18594f == -1;
    }

    /* renamed from: f */
    public final boolean m26480f() {
        if (this.f18594f >= 0) {
            return true;
        }
        if (this.f18596h) {
            return false;
        }
        this.f18594f = this.f18590b.mo28513a(this.f18589a);
        int i = this.f18594f;
        if (i < 0) {
            if (i == -2) {
                this.f18591c = m26489a(this.f18590b.mo28519a());
            }
            return false;
        }
        MediaCodec.BufferInfo bufferInfo = this.f18589a;
        if ((bufferInfo.flags & 4) != 0) {
            this.f18596h = true;
            if (bufferInfo.size == 0) {
                m26478h();
                return false;
            }
        }
        if ((this.f18589a.flags & 2) != 0) {
            m26478h();
            return false;
        }
        ByteBuffer c = this.f18590b.mo28506c(this.f18594f);
        Assertions.m25717a(c);
        this.f18592d = c;
        this.f18592d.position(this.f18589a.offset);
        ByteBuffer byteBuffer = this.f18592d;
        MediaCodec.BufferInfo bufferInfo2 = this.f18589a;
        byteBuffer.limit(bufferInfo2.offset + bufferInfo2.size);
        return true;
    }

    /* renamed from: g */
    public void m26479g() {
        this.f18592d = null;
        this.f18590b.release();
    }

    /* renamed from: h */
    public void m26478h() {
        this.f18592d = null;
        this.f18590b.mo28514a(this.f18594f, false);
        this.f18594f = -1;
    }

    /* renamed from: a */
    public static MediaCodecAdapterWrapper m26488a(Format format) throws IOException {
        MediaCodecAdapter mediaCodecAdapter = null;
        try {
            String str = format.f13932l;
            Assertions.m25717a(str);
            MediaFormat createAudioFormat = MediaFormat.createAudioFormat(str, format.f13946z, format.f13945y);
            MediaFormatUtil.m25585a(createAudioFormat, "max-input-size", format.f13933m);
            MediaFormatUtil.m25583a(createAudioFormat, format.f13934n);
            mediaCodecAdapter = new Factory(true).mo28505a(new MediaCodecAdapter.Configuration(m26490a(), createAudioFormat, format, null, null, 0));
            return new MediaCodecAdapterWrapper(mediaCodecAdapter);
        } catch (Exception e) {
            if (mediaCodecAdapter != null) {
                mediaCodecAdapter.release();
            }
            throw e;
        }
    }

    /* renamed from: b */
    public void m26484b(DecoderInputBuffer decoderInputBuffer) {
        int i;
        int i2;
        int i3;
        Assertions.m25709b(!this.f18595g, "Input buffer can not be queued after the input stream has ended.");
        ByteBuffer byteBuffer = decoderInputBuffer.f14851c;
        if (byteBuffer == null || !byteBuffer.hasRemaining()) {
            i2 = 0;
            i = 0;
        } else {
            i2 = decoderInputBuffer.f14851c.position();
            i = decoderInputBuffer.f14851c.remaining();
        }
        if (decoderInputBuffer.m29593f()) {
            this.f18595g = true;
            i3 = 4;
        } else {
            i3 = 0;
        }
        this.f18590b.mo28517a(this.f18593e, i2, i, decoderInputBuffer.f14853e, i3);
        this.f18593e = -1;
        decoderInputBuffer.f14851c = null;
    }

    /* renamed from: a */
    public boolean m26487a(DecoderInputBuffer decoderInputBuffer) {
        if (this.f18595g) {
            return false;
        }
        if (this.f18593e < 0) {
            this.f18593e = this.f18590b.mo28508b();
            int i = this.f18593e;
            if (i < 0) {
                return false;
            }
            decoderInputBuffer.f14851c = this.f18590b.mo28507b(i);
            decoderInputBuffer.mo26949c();
        }
        Assertions.m25717a(decoderInputBuffer.f14851c);
        return true;
    }

    /* renamed from: a */
    public static Format m26489a(MediaFormat mediaFormat) {
        ImmutableList.Builder builder = new ImmutableList.Builder();
        int i = 0;
        while (true) {
            StringBuilder sb = new StringBuilder(15);
            sb.append("csd-");
            sb.append(i);
            ByteBuffer byteBuffer = mediaFormat.getByteBuffer(sb.toString());
            if (byteBuffer == null) {
                break;
            }
            byte[] bArr = new byte[byteBuffer.remaining()];
            byteBuffer.get(bArr);
            builder.mo18319a((ImmutableList.Builder) bArr);
            i++;
        }
        String string = mediaFormat.getString(IMediaFormat.KEY_MIME);
        Format.Builder a = new Format.Builder().m30504f(mediaFormat.getString(IMediaFormat.KEY_MIME)).m30521a(builder.m18411a());
        if (MimeTypes.m25564n(string)) {
            a.m30485p(mediaFormat.getInteger("width")).m30506f(mediaFormat.getInteger("height"));
        } else if (MimeTypes.m25567k(string)) {
            a.m30515c(mediaFormat.getInteger("channel-count")).m30491m(mediaFormat.getInteger("sample-rate")).m30499i(2);
        }
        return a.m30531a();
    }

    @Nullable
    /* renamed from: b */
    public ByteBuffer m26486b() {
        if (m26480f()) {
            return this.f18592d;
        }
        return null;
    }
}
