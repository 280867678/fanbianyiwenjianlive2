package com.google.android.exoplayer2.audio;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.audio.AudioProcessor;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class TeeAudioProcessor extends BaseAudioProcessor {

    /* renamed from: h */
    public final AudioBufferSink f14808h;

    /* loaded from: classes.dex */
    public interface AudioBufferSink {
        /* renamed from: a */
        void mo29622a(int i, int i2, int i3);

        /* renamed from: a */
        void mo29620a(ByteBuffer byteBuffer);
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public void mo29614a(ByteBuffer byteBuffer) {
        int remaining = byteBuffer.remaining();
        if (remaining != 0) {
            this.f14808h.mo29620a(byteBuffer.asReadOnlyBuffer());
            m29823a(remaining).put(byteBuffer).flip();
        }
    }

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor
    /* renamed from: b */
    public AudioProcessor.AudioFormat mo29613b(AudioProcessor.AudioFormat audioFormat) {
        return audioFormat;
    }

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor
    /* renamed from: e */
    public void mo29611e() {
        m29624h();
    }

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor
    /* renamed from: f */
    public void mo29610f() {
        m29624h();
    }

    @Override // com.google.android.exoplayer2.audio.BaseAudioProcessor
    /* renamed from: g */
    public void mo29609g() {
        m29624h();
    }

    /* renamed from: h */
    public final void m29624h() {
        if (isActive()) {
            AudioBufferSink audioBufferSink = this.f14808h;
            AudioProcessor.AudioFormat audioFormat = this.f14623a;
            audioBufferSink.mo29622a(audioFormat.f14563b, audioFormat.f14564c, audioFormat.f14565d);
        }
    }

    /* loaded from: classes.dex */
    public static final class WavFileAudioBufferSink implements AudioBufferSink {

        /* renamed from: a */
        public final String f14809a;

        /* renamed from: b */
        public final byte[] f14810b;

        /* renamed from: c */
        public final ByteBuffer f14811c;

        /* renamed from: d */
        public int f14812d;

        /* renamed from: e */
        public int f14813e;

        /* renamed from: f */
        public int f14814f;
        @Nullable

        /* renamed from: g */
        public RandomAccessFile f14815g;

        /* renamed from: h */
        public int f14816h;

        /* renamed from: i */
        public int f14817i;

        @Override // com.google.android.exoplayer2.audio.TeeAudioProcessor.AudioBufferSink
        /* renamed from: a */
        public void mo29622a(int i, int i2, int i3) {
            try {
                m29617c();
            } catch (IOException e) {
                Log.m25599a("WaveFileAudioBufferSink", "Error resetting", e);
            }
            this.f14812d = i;
            this.f14813e = i2;
            this.f14814f = i3;
        }

        /* renamed from: b */
        public final void m29619b() throws IOException {
            if (this.f14815g == null) {
                RandomAccessFile randomAccessFile = new RandomAccessFile(m29623a(), "rw");
                m29621a(randomAccessFile);
                this.f14815g = randomAccessFile;
                this.f14817i = 44;
            }
        }

        /* renamed from: c */
        public final void m29617c() throws IOException {
            RandomAccessFile randomAccessFile = this.f14815g;
            if (randomAccessFile != null) {
                try {
                    this.f14811c.clear();
                    this.f14811c.putInt(this.f14817i - 8);
                    randomAccessFile.seek(4L);
                    randomAccessFile.write(this.f14810b, 0, 4);
                    this.f14811c.clear();
                    this.f14811c.putInt(this.f14817i - 44);
                    randomAccessFile.seek(40L);
                    randomAccessFile.write(this.f14810b, 0, 4);
                } catch (IOException e) {
                    Log.m25595b("WaveFileAudioBufferSink", "Error updating file size", e);
                }
                try {
                    randomAccessFile.close();
                } finally {
                    this.f14815g = null;
                }
            }
        }

        @Override // com.google.android.exoplayer2.audio.TeeAudioProcessor.AudioBufferSink
        /* renamed from: a */
        public void mo29620a(ByteBuffer byteBuffer) {
            try {
                m29619b();
                m29618b(byteBuffer);
            } catch (IOException e) {
                Log.m25599a("WaveFileAudioBufferSink", "Error writing data", e);
            }
        }

        /* renamed from: b */
        public final void m29618b(ByteBuffer byteBuffer) throws IOException {
            RandomAccessFile randomAccessFile = this.f14815g;
            Assertions.m25717a(randomAccessFile);
            RandomAccessFile randomAccessFile2 = randomAccessFile;
            while (byteBuffer.hasRemaining()) {
                int min = Math.min(byteBuffer.remaining(), this.f14810b.length);
                byteBuffer.get(this.f14810b, 0, min);
                randomAccessFile2.write(this.f14810b, 0, min);
                this.f14817i += min;
            }
        }

        /* renamed from: a */
        public final void m29621a(RandomAccessFile randomAccessFile) throws IOException {
            randomAccessFile.writeInt(1380533830);
            randomAccessFile.writeInt(-1);
            randomAccessFile.writeInt(1463899717);
            randomAccessFile.writeInt(1718449184);
            this.f14811c.clear();
            this.f14811c.putInt(16);
            this.f14811c.putShort((short) WavUtil.m29606a(this.f14814f));
            this.f14811c.putShort((short) this.f14813e);
            this.f14811c.putInt(this.f14812d);
            int b = Util.m25306b(this.f14814f, this.f14813e);
            this.f14811c.putInt(this.f14812d * b);
            this.f14811c.putShort((short) b);
            this.f14811c.putShort((short) ((b * 8) / this.f14813e));
            randomAccessFile.write(this.f14810b, 0, this.f14811c.position());
            randomAccessFile.writeInt(1684108385);
            randomAccessFile.writeInt(-1);
        }

        /* renamed from: a */
        public final String m29623a() {
            int i = this.f14816h;
            this.f14816h = i + 1;
            return Util.m25329a("%s-%04d.wav", this.f14809a, Integer.valueOf(i));
        }
    }
}
