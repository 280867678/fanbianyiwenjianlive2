package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.audio.AudioProcessor;
import com.google.android.exoplayer2.util.b0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: TrimmingAudioProcessor.java */
/* loaded from: classes.dex */
final class p implements AudioProcessor {

    /* renamed from: b  reason: collision with root package name */
    private boolean f4526b;

    /* renamed from: c  reason: collision with root package name */
    private int f4527c;

    /* renamed from: d  reason: collision with root package name */
    private int f4528d;
    private int g;
    private ByteBuffer h;
    private ByteBuffer i;
    private int k;
    private boolean l;
    private int e = -1;
    private int f = -1;
    private byte[] j = new byte[0];

    public p() {
        ByteBuffer byteBuffer = AudioProcessor.f4460a;
        this.h = byteBuffer;
        this.i = byteBuffer;
    }

    public void a(int i, int i2) {
        this.f4527c = i;
        this.f4528d = i2;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public boolean b() {
        return this.l && this.i == AudioProcessor.f4460a;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public ByteBuffer c() {
        ByteBuffer byteBuffer = this.i;
        this.i = AudioProcessor.f4460a;
        return byteBuffer;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public int d() {
        return this.e;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public int e() {
        return this.f;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public int f() {
        return 2;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void flush() {
        this.i = AudioProcessor.f4460a;
        this.l = false;
        this.g = 0;
        this.k = 0;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void g() {
        this.l = true;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public boolean isActive() {
        return this.f4526b;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public boolean a(int i, int i2, int i3) throws AudioProcessor.UnhandledFormatException {
        if (i3 == 2) {
            this.e = i2;
            this.f = i;
            int i4 = this.f4528d;
            this.j = new byte[i4 * i2 * 2];
            this.k = 0;
            int i5 = this.f4527c;
            this.g = i2 * i5 * 2;
            boolean z = this.f4526b;
            this.f4526b = (i5 == 0 && i4 == 0) ? false : true;
            return z != this.f4526b;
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
            int a2 = b0.a(length, 0, this.k);
            this.h.put(this.j, 0, a2);
            int a3 = b0.a(length - a2, 0, i2);
            byteBuffer.limit(byteBuffer.position() + a3);
            this.h.put(byteBuffer);
            byteBuffer.limit(limit);
            int i3 = i2 - a3;
            this.k -= a2;
            byte[] bArr = this.j;
            System.arraycopy(bArr, a2, bArr, 0, this.k);
            byteBuffer.get(this.j, this.k, i3);
            this.k += i3;
            this.h.flip();
            this.i = this.h;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void a() {
        flush();
        this.h = AudioProcessor.f4460a;
        this.e = -1;
        this.f = -1;
        this.j = new byte[0];
    }
}
