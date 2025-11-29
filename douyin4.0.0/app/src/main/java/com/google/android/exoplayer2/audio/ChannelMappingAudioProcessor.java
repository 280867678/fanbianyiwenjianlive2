package com.google.android.exoplayer2.audio;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.audio.AudioProcessor;
import com.google.android.exoplayer2.util.Assertions;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.audio.g */
/* loaded from: classes.dex */
final class ChannelMappingAudioProcessor implements AudioProcessor {
    @Nullable

    /* renamed from: d */
    private int[] f15518d;

    /* renamed from: e */
    private boolean f15519e;
    @Nullable

    /* renamed from: f */
    private int[] f15520f;

    /* renamed from: i */
    private boolean f15523i;

    /* renamed from: g */
    private ByteBuffer f15521g = f15349a;

    /* renamed from: h */
    private ByteBuffer f15522h = f15349a;

    /* renamed from: b */
    private int f15516b = -1;

    /* renamed from: c */
    private int f15517c = -1;

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: c */
    public int mo26009c() {
        return 2;
    }

    /* renamed from: a */
    public void m26095a(@Nullable int[] iArr) {
        this.f15518d = iArr;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public boolean mo26012a(int i, int i2, int i3) throws AudioProcessor.UnhandledFormatException {
        boolean z = !Arrays.equals(this.f15518d, this.f15520f);
        this.f15520f = this.f15518d;
        if (this.f15520f == null) {
            this.f15519e = false;
            return z;
        } else if (i3 != 2) {
            throw new AudioProcessor.UnhandledFormatException(i, i2, i3);
        } else if (!z && this.f15517c == i && this.f15516b == i2) {
            return false;
        } else {
            this.f15517c = i;
            this.f15516b = i2;
            this.f15519e = i2 != this.f15520f.length;
            int i4 = 0;
            while (true) {
                int[] iArr = this.f15520f;
                if (i4 >= iArr.length) {
                    return true;
                }
                int i5 = iArr[i4];
                if (i5 < i2) {
                    this.f15519e = (i5 != i4) | this.f15519e;
                    i4++;
                } else {
                    throw new AudioProcessor.UnhandledFormatException(i, i2, i3);
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public boolean mo26014a() {
        return this.f15519e;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: b */
    public int mo26010b() {
        int[] iArr = this.f15520f;
        return iArr == null ? this.f15516b : iArr.length;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: d */
    public int mo26008d() {
        return this.f15517c;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public void mo26011a(ByteBuffer byteBuffer) {
        Assertions.m22985b(this.f15520f != null);
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int length = ((limit - position) / (this.f15516b * 2)) * this.f15520f.length * 2;
        if (this.f15521g.capacity() < length) {
            this.f15521g = ByteBuffer.allocateDirect(length).order(ByteOrder.nativeOrder());
        } else {
            this.f15521g.clear();
        }
        while (position < limit) {
            for (int i : this.f15520f) {
                this.f15521g.putShort(byteBuffer.getShort((i * 2) + position));
            }
            position += this.f15516b * 2;
        }
        byteBuffer.position(limit);
        this.f15521g.flip();
        this.f15522h = this.f15521g;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: e */
    public void mo26007e() {
        this.f15523i = true;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: f */
    public ByteBuffer mo26006f() {
        ByteBuffer byteBuffer = this.f15522h;
        this.f15522h = f15349a;
        return byteBuffer;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: g */
    public boolean mo26005g() {
        return this.f15523i && this.f15522h == f15349a;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: h */
    public void mo26004h() {
        this.f15522h = f15349a;
        this.f15523i = false;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: i */
    public void mo26003i() {
        mo26004h();
        this.f15521g = f15349a;
        this.f15516b = -1;
        this.f15517c = -1;
        this.f15520f = null;
        this.f15518d = null;
        this.f15519e = false;
    }
}
