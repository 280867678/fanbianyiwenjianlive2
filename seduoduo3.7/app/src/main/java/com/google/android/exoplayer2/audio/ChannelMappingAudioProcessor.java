package com.google.android.exoplayer2.audio;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.audio.AudioProcessor;
import com.google.android.exoplayer2.util.Assertions;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class ChannelMappingAudioProcessor extends BaseAudioProcessor {
    @Nullable

    /* renamed from: h */
    public int[] f14630h;
    @Nullable

    /* renamed from: i */
    public int[] f14631i;

    /* renamed from: a */
    public void m29821a(@Nullable int[] iArr) {
        this.f14630h = iArr;
    }

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor
    /* renamed from: b */
    public AudioProcessor.AudioFormat mo29613b(AudioProcessor.AudioFormat audioFormat) throws AudioProcessor.UnhandledAudioFormatException {
        int[] iArr = this.f14630h;
        if (iArr == null) {
            return AudioProcessor.AudioFormat.f14562a;
        }
        if (audioFormat.f14565d == 2) {
            boolean z = audioFormat.f14564c != iArr.length;
            int i = 0;
            while (i < iArr.length) {
                int i2 = iArr[i];
                if (i2 < audioFormat.f14564c) {
                    z |= i2 != i;
                    i++;
                } else {
                    throw new AudioProcessor.UnhandledAudioFormatException(audioFormat);
                }
            }
            if (z) {
                return new AudioProcessor.AudioFormat(audioFormat.f14563b, iArr.length, 2);
            }
            return AudioProcessor.AudioFormat.f14562a;
        }
        throw new AudioProcessor.UnhandledAudioFormatException(audioFormat);
    }

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor
    /* renamed from: e */
    public void mo29611e() {
        this.f14631i = this.f14630h;
    }

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor
    /* renamed from: g */
    public void mo29609g() {
        this.f14631i = null;
        this.f14630h = null;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public void mo29614a(ByteBuffer byteBuffer) {
        int[] iArr = this.f14631i;
        Assertions.m25717a(iArr);
        int[] iArr2 = iArr;
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        ByteBuffer a = m29823a(((limit - position) / this.f14623a.f14566e) * this.f14624b.f14566e);
        while (position < limit) {
            for (int i : iArr2) {
                a.putShort(byteBuffer.getShort((i * 2) + position));
            }
            position += this.f14623a.f14566e;
        }
        byteBuffer.position(limit);
        a.flip();
    }
}
