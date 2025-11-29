package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.util.Util;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes.dex */
public interface AudioProcessor {

    /* renamed from: a */
    public static final ByteBuffer f14561a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    /* loaded from: classes.dex */
    public static final class AudioFormat {

        /* renamed from: a */
        public static final AudioFormat f14562a = new AudioFormat(-1, -1, -1);

        /* renamed from: b */
        public final int f14563b;

        /* renamed from: c */
        public final int f14564c;

        /* renamed from: d */
        public final int f14565d;

        /* renamed from: e */
        public final int f14566e;

        public AudioFormat(int i, int i2, int i3) {
            this.f14563b = i;
            this.f14564c = i2;
            this.f14565d = i3;
            this.f14566e = Util.m25272e(i3) ? Util.m25306b(i3, i2) : -1;
        }

        public String toString() {
            int i = this.f14563b;
            int i2 = this.f14564c;
            int i3 = this.f14565d;
            StringBuilder sb = new StringBuilder(83);
            sb.append("AudioFormat[sampleRate=");
            sb.append(i);
            sb.append(", channelCount=");
            sb.append(i2);
            sb.append(", encoding=");
            sb.append(i3);
            sb.append(']');
            return sb.toString();
        }
    }

    /* loaded from: classes.dex */
    public static final class UnhandledAudioFormatException extends Exception {
        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public UnhandledAudioFormatException(com.google.android.exoplayer2.audio.AudioProcessor.AudioFormat r3) {
            /*
                r2 = this;
                java.lang.String r3 = java.lang.String.valueOf(r3)
                java.lang.String r0 = java.lang.String.valueOf(r3)
                int r0 = r0.length()
                int r0 = r0 + 18
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>(r0)
                java.lang.String r0 = "Unhandled format: "
                r1.append(r0)
                r1.append(r3)
                java.lang.String r3 = r1.toString()
                r2.<init>(r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.audio.AudioProcessor.UnhandledAudioFormatException.<init>(com.google.android.exoplayer2.audio.AudioProcessor$AudioFormat):void");
        }
    }

    /* renamed from: a */
    AudioFormat mo29627a(AudioFormat audioFormat) throws UnhandledAudioFormatException;

    /* renamed from: a */
    ByteBuffer mo29616a();

    /* renamed from: a */
    void mo29614a(ByteBuffer byteBuffer);

    /* renamed from: b */
    void mo29626b();

    /* renamed from: c */
    boolean mo29612c();

    void flush();

    boolean isActive();

    void reset();
}
