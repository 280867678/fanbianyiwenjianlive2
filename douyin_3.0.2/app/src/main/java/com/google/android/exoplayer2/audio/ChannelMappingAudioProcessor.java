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
    private int[] f13492d;

    /* renamed from: e */
    private boolean f13493e;
    @Nullable

    /* renamed from: f */
    private int[] f13494f;

    /* renamed from: i */
    private boolean f13497i;

    /* renamed from: g */
    private ByteBuffer f13495g = f13323a;

    /* renamed from: h */
    private ByteBuffer f13496h = f13323a;

    /* renamed from: b */
    private int f13490b = -1;

    /* renamed from: c */
    private int f13491c = -1;

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: c */
    public int mo23424c() {
        return 2;
    }

    /* renamed from: a */
    public void m23510a(@Nullable int[] iArr) {
        this.f13492d = iArr;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public boolean mo23427a(int i, int i2, int i3) throws AudioProcessor.UnhandledFormatException {
        boolean z = !Arrays.equals(this.f13492d, this.f13494f);
        this.f13494f = this.f13492d;
        if (this.f13494f == null) {
            this.f13493e = false;
            return z;
        } else if (i3 != 2) {
            throw new AudioProcessor.UnhandledFormatException(i, i2, i3);
        } else if (!z && this.f13491c == i && this.f13490b == i2) {
            return false;
        } else {
            this.f13491c = i;
            this.f13490b = i2;
            this.f13493e = i2 != this.f13494f.length;
            int i4 = 0;
            while (true) {
                int[] iArr = this.f13494f;
                if (i4 >= iArr.length) {
                    return true;
                }
                int i5 = iArr[i4];
                if (i5 < i2) {
                    this.f13493e = (i5 != i4) | this.f13493e;
                    i4++;
                } else {
                    throw new AudioProcessor.UnhandledFormatException(i, i2, i3);
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public boolean mo23429a() {
        return this.f13493e;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: b */
    public int mo23425b() {
        int[] iArr = this.f13494f;
        return iArr == null ? this.f13490b : iArr.length;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: d */
    public int mo23423d() {
        return this.f13491c;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public void mo23426a(ByteBuffer byteBuffer) {
        Assertions.m20400b(this.f13494f != null);
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int length = ((limit - position) / (this.f13490b * 2)) * this.f13494f.length * 2;
        if (this.f13495g.capacity() < length) {
            this.f13495g = ByteBuffer.allocateDirect(length).order(ByteOrder.nativeOrder());
        } else {
            this.f13495g.clear();
        }
        while (position < limit) {
            for (int i : this.f13494f) {
                this.f13495g.putShort(byteBuffer.getShort((i * 2) + position));
            }
            position += this.f13490b * 2;
        }
        byteBuffer.position(limit);
        this.f13495g.flip();
        this.f13496h = this.f13495g;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: e */
    public void mo23422e() {
        this.f13497i = true;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: f */
    public ByteBuffer mo23421f() {
        ByteBuffer byteBuffer = this.f13496h;
        this.f13496h = f13323a;
        return byteBuffer;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: g */
    public boolean mo23420g() {
        return this.f13497i && this.f13496h == f13323a;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: h */
    public void mo23419h() {
        this.f13496h = f13323a;
        this.f13497i = false;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: i */
    public void mo23418i() {
        mo23419h();
        this.f13495g = f13323a;
        this.f13490b = -1;
        this.f13491c = -1;
        this.f13494f = null;
        this.f13492d = null;
        this.f13493e = false;
    }
}
