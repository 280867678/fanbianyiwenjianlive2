package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.audio.AudioProcessor;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: com.google.android.exoplayer2.audio.k */
/* loaded from: classes.dex */
final class ResamplingAudioProcessor implements AudioProcessor {

    /* renamed from: b */
    private int f15558b = -1;

    /* renamed from: c */
    private int f15559c = -1;

    /* renamed from: d */
    private int f15560d = 0;

    /* renamed from: e */
    private ByteBuffer f15561e = f15349a;

    /* renamed from: f */
    private ByteBuffer f15562f = f15349a;

    /* renamed from: g */
    private boolean f15563g;

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: c */
    public int mo26009c() {
        return 2;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public boolean mo26012a(int i, int i2, int i3) throws AudioProcessor.UnhandledFormatException {
        if (i3 != 3 && i3 != 2 && i3 != Integer.MIN_VALUE && i3 != 1073741824) {
            throw new AudioProcessor.UnhandledFormatException(i, i2, i3);
        } else if (this.f15558b == i && this.f15559c == i2 && this.f15560d == i3) {
            return false;
        } else {
            this.f15558b = i;
            this.f15559c = i2;
            this.f15560d = i3;
            return true;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public boolean mo26014a() {
        int i = this.f15560d;
        return (i == 0 || i == 2) ? false : true;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: b */
    public int mo26010b() {
        return this.f15559c;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: d */
    public int mo26008d() {
        return this.f15558b;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public void mo26011a(ByteBuffer byteBuffer) {
        int i;
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i2 = limit - position;
        int i3 = this.f15560d;
        if (i3 == Integer.MIN_VALUE) {
            i = (i2 / 3) * 2;
        } else if (i3 == 3) {
            i = i2 * 2;
        } else if (i3 == 1073741824) {
            i = i2 / 2;
        } else {
            throw new IllegalStateException();
        }
        if (this.f15561e.capacity() < i) {
            this.f15561e = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        } else {
            this.f15561e.clear();
        }
        int i4 = this.f15560d;
        if (i4 == Integer.MIN_VALUE) {
            while (position < limit) {
                this.f15561e.put(byteBuffer.get(position + 1));
                this.f15561e.put(byteBuffer.get(position + 2));
                position += 3;
            }
        } else if (i4 == 3) {
            while (position < limit) {
                this.f15561e.put((byte) 0);
                this.f15561e.put((byte) ((byteBuffer.get(position) & 255) - 128));
                position++;
            }
        } else if (i4 == 1073741824) {
            while (position < limit) {
                this.f15561e.put(byteBuffer.get(position + 2));
                this.f15561e.put(byteBuffer.get(position + 3));
                position += 4;
            }
        } else {
            throw new IllegalStateException();
        }
        byteBuffer.position(byteBuffer.limit());
        this.f15561e.flip();
        this.f15562f = this.f15561e;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: e */
    public void mo26007e() {
        this.f15563g = true;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: f */
    public ByteBuffer mo26006f() {
        ByteBuffer byteBuffer = this.f15562f;
        this.f15562f = f15349a;
        return byteBuffer;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: g */
    public boolean mo26005g() {
        return this.f15563g && this.f15562f == f15349a;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: h */
    public void mo26004h() {
        this.f15562f = f15349a;
        this.f15563g = false;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: i */
    public void mo26003i() {
        mo26004h();
        this.f15558b = -1;
        this.f15559c = -1;
        this.f15560d = 0;
        this.f15561e = f15349a;
    }
}
