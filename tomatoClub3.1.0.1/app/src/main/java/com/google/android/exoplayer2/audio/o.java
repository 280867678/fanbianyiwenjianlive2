package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.audio.AudioProcessor;
import com.google.android.exoplayer2.util.a0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: TrimmingAudioProcessor.java */
/* loaded from: classes.dex */
final class o implements AudioProcessor {
    private boolean b;
    private int c;
    private int d;
    private int g;
    private ByteBuffer h;
    private ByteBuffer i;
    private int k;
    private boolean l;
    private int e = -1;
    private int f = -1;
    private byte[] j = new byte[0];

    public o() {
        ByteBuffer byteBuffer = AudioProcessor.a;
        this.h = byteBuffer;
        this.i = byteBuffer;
    }

    public void a(int i, int i2) {
        this.c = i;
        this.d = i2;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public ByteBuffer b() {
        ByteBuffer byteBuffer = this.i;
        this.i = AudioProcessor.a;
        return byteBuffer;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public int c() {
        return this.e;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public int d() {
        return this.f;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public int e() {
        return 2;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void f() {
        this.l = true;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void flush() {
        this.i = AudioProcessor.a;
        this.l = false;
        this.g = 0;
        this.k = 0;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public boolean isActive() {
        return this.b;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void reset() {
        flush();
        this.h = AudioProcessor.a;
        this.e = -1;
        this.f = -1;
        this.j = new byte[0];
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public boolean a(int i, int i2, int i3) throws AudioProcessor.UnhandledFormatException {
        if (i3 == 2) {
            this.e = i2;
            this.f = i;
            int i4 = this.d;
            this.j = new byte[i4 * i2 * 2];
            this.k = 0;
            int i5 = this.c;
            this.g = i2 * i5 * 2;
            boolean z = this.b;
            this.b = (i5 == 0 && i4 == 0) ? false : true;
            return z != this.b;
        }
        throw new AudioProcessor.UnhandledFormatException(i, i2, i3);
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void a(ByteBuffer byteBuffer) {
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i = limit - position;
        int min = Math.min(i, this.g);
        this.g -= min;
        byteBuffer.position(position + min);
        if (this.g <= 0) {
            int i2 = i - min;
            int length = (this.k + i2) - this.j.length;
            if (this.h.capacity() < length) {
                this.h = ByteBuffer.allocateDirect(length).order(ByteOrder.nativeOrder());
            } else {
                this.h.clear();
            }
            int a = a0.a(length, 0, this.k);
            this.h.put(this.j, 0, a);
            int a2 = a0.a(length - a, 0, i2);
            byteBuffer.limit(byteBuffer.position() + a2);
            this.h.put(byteBuffer);
            byteBuffer.limit(limit);
            int i3 = i2 - a2;
            this.k -= a;
            byte[] bArr = this.j;
            System.arraycopy(bArr, a, bArr, 0, this.k);
            byteBuffer.get(this.j, this.k, i3);
            this.k += i3;
            this.h.flip();
            this.i = this.h;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public boolean a() {
        return this.l && this.i == AudioProcessor.a;
    }
}
