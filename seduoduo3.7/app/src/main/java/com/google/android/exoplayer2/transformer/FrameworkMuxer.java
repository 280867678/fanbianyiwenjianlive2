package com.google.android.exoplayer2.transformer;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.transformer.Muxer;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.MediaFormatUtil;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class FrameworkMuxer implements Muxer {

    /* renamed from: a */
    public final MediaMuxer f18585a;

    /* renamed from: b */
    public final String f18586b;

    /* renamed from: c */
    public final MediaCodec.BufferInfo f18587c;

    /* renamed from: d */
    public boolean f18588d;

    /* loaded from: classes.dex */
    public static final class Factory implements Muxer.Factory {
    }

    @Override // com.google.android.exoplayer2.transformer.Muxer
    /* renamed from: a */
    public boolean mo26474a(@Nullable String str) {
        boolean k = MimeTypes.m25567k(str);
        boolean n = MimeTypes.m25564n(str);
        if (this.f18586b.equals("video/mp4")) {
            if (n) {
                if ("video/3gpp".equals(str) || "video/avc".equals(str) || "video/mp4v-es".equals(str)) {
                    return true;
                }
                return Util.f19577a >= 24 && "video/hevc".equals(str);
            } else if (k) {
                return "audio/mp4a-latm".equals(str) || "audio/3gpp".equals(str) || "audio/amr-wb".equals(str);
            }
        } else if (this.f18586b.equals("video/webm") && Util.f19577a >= 21) {
            if (n) {
                if (!"video/x-vnd.on2.vp8".equals(str)) {
                    return Util.f19577a >= 24 && "video/x-vnd.on2.vp9".equals(str);
                }
                return true;
            } else if (k) {
                return "audio/vorbis".equals(str);
            }
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.transformer.Muxer
    /* renamed from: a */
    public int mo26475a(Format format) {
        MediaFormat mediaFormat;
        String str = format.f13932l;
        Assertions.m25717a(str);
        String str2 = str;
        if (MimeTypes.m25567k(str2)) {
            Util.m25335a(str2);
            mediaFormat = MediaFormat.createAudioFormat(str2, format.f13946z, format.f13945y);
        } else {
            Util.m25335a(str2);
            mediaFormat = MediaFormat.createVideoFormat(str2, format.f13937q, format.f13938r);
            this.f18585a.setOrientationHint(format.f13940t);
        }
        MediaFormatUtil.m25583a(mediaFormat, format.f13934n);
        return this.f18585a.addTrack(mediaFormat);
    }

    @Override // com.google.android.exoplayer2.transformer.Muxer
    /* renamed from: a */
    public void mo26476a(int i, ByteBuffer byteBuffer, boolean z, long j) {
        if (!this.f18588d) {
            this.f18588d = true;
            this.f18585a.start();
        }
        int position = byteBuffer.position();
        this.f18587c.set(position, byteBuffer.limit() - position, j, z ? 1 : 0);
        this.f18585a.writeSampleData(i, byteBuffer, this.f18587c);
    }

    @Override // com.google.android.exoplayer2.transformer.Muxer
    /* renamed from: a */
    public void mo26473a(boolean z) {
        if (this.f18588d) {
            this.f18588d = false;
            try {
                try {
                    this.f18585a.stop();
                } catch (IllegalStateException e) {
                    if (Util.f19577a < 30) {
                        try {
                            Field declaredField = MediaMuxer.class.getDeclaredField("MUXER_STATE_STOPPED");
                            declaredField.setAccessible(true);
                            Integer num = (Integer) declaredField.get(this.f18585a);
                            Util.m25335a(num);
                            int intValue = num.intValue();
                            Field declaredField2 = MediaMuxer.class.getDeclaredField("mState");
                            declaredField2.setAccessible(true);
                            declaredField2.set(this.f18585a, Integer.valueOf(intValue));
                        } catch (Exception unused) {
                        }
                    }
                    if (!z) {
                        throw e;
                    }
                }
            } finally {
                this.f18585a.release();
            }
        }
    }
}
