package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.audio.AudioProcessor;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: com.google.android.exoplayer2.audio.k */
/* loaded from: classes.dex */
final class ResamplingAudioProcessor implements AudioProcessor {

    /* renamed from: b */
    private int f13532b = -1;

    /* renamed from: c */
    private int f13533c = -1;

    /* renamed from: d */
    private int f13534d = 0;

    /* renamed from: e */
    private ByteBuffer f13535e = f13323a;

    /* renamed from: f */
    private ByteBuffer f13536f = f13323a;

    /* renamed from: g */
    private boolean f13537g;

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: c */
    public int mo23424c() {
        return 2;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public boolean mo23427a(int i, int i2, int i3) throws AudioProcessor.UnhandledFormatException {
        if (i3 != 3 && i3 != 2 && i3 != Integer.MIN_VALUE && i3 != 1073741824) {
            throw new AudioProcessor.UnhandledFormatException(i, i2, i3);
        } else if (this.f13532b == i && this.f13533c == i2 && this.f13534d == i3) {
            return false;
        } else {
            this.f13532b = i;
            this.f13533c = i2;
            this.f13534d = i3;
            return true;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public boolean mo23429a() {
        int i = this.f13534d;
        return (i == 0 || i == 2) ? false : true;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: b */
    public int mo23425b() {
        return this.f13533c;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: d */
    public int mo23423d() {
        return this.f13532b;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public void mo23426a(ByteBuffer byteBuffer) {
        int i;
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i2 = limit - position;
        int i3 = this.f13534d;
        if (i3 == Integer.MIN_VALUE) {
            i = (i2 / 3) * 2;
        } else if (i3 == 3) {
            i = i2 * 2;
        } else if (i3 == 1073741824) {
            i = i2 / 2;
        } else {
            throw new IllegalStateException();
        }
        if (this.f13535e.capacity() < i) {
            this.f13535e = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        } else {
            this.f13535e.clear();
        }
        int i4 = this.f13534d;
        if (i4 == Integer.MIN_VALUE) {
            while (position < limit) {
                this.f13535e.put(byteBuffer.get(position + 1));
                this.f13535e.put(byteBuffer.get(position + 2));
                position += 3;
            }
        } else if (i4 == 3) {
            while (position < limit) {
                this.f13535e.put((byte) 0);
                this.f13535e.put((byte) ((byteBuffer.get(position) & 255) - 128));
                position++;
            }
        } else if (i4 == 1073741824) {
            while (position < limit) {
                this.f13535e.put(byteBuffer.get(position + 2));
                this.f13535e.put(byteBuffer.get(position + 3));
                position += 4;
            }
        } else {
            throw new IllegalStateException();
        }
        byteBuffer.position(byteBuffer.limit());
        this.f13535e.flip();
        this.f13536f = this.f13535e;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: e */
    public void mo23422e() {
        this.f13537g = true;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: f */
    public ByteBuffer mo23421f() {
        ByteBuffer byteBuffer = this.f13536f;
        this.f13536f = f13323a;
        return byteBuffer;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: g */
    public boolean mo23420g() {
        return this.f13537g && this.f13536f == f13323a;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: h */
    public void mo23419h() {
        this.f13536f = f13323a;
        this.f13537g = false;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: i */
    public void mo23418i() {
        mo23419h();
        this.f13532b = -1;
        this.f13533c = -1;
        this.f13534d = 0;
        this.f13535e = f13323a;
    }
}
