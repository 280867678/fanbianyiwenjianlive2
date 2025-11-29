package com.google.android.exoplayer2.audio;

import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.audio.AudioProcessor;
import com.google.android.exoplayer2.util.C6808a;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.audio.h */
/* loaded from: classes4.dex */
final class C5994h implements AudioProcessor {
    @AbstractC0209ag

    /* renamed from: d */
    private int[] f17501d;

    /* renamed from: e */
    private boolean f17502e;
    @AbstractC0209ag

    /* renamed from: f */
    private int[] f17503f;

    /* renamed from: i */
    private boolean f17506i;

    /* renamed from: g */
    private ByteBuffer f17504g = f17312a;

    /* renamed from: h */
    private ByteBuffer f17505h = f17312a;

    /* renamed from: b */
    private int f17499b = -1;

    /* renamed from: c */
    private int f17500c = -1;

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: c */
    public int mo50790c() {
        return 2;
    }

    /* renamed from: a */
    public void m50876a(@AbstractC0209ag int[] iArr) {
        this.f17501d = iArr;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public boolean mo50793a(int i, int i2, int i3) throws AudioProcessor.UnhandledFormatException {
        boolean z = !Arrays.equals(this.f17501d, this.f17503f);
        this.f17503f = this.f17501d;
        if (this.f17503f == null) {
            this.f17502e = false;
            return z;
        } else if (i3 != 2) {
            throw new AudioProcessor.UnhandledFormatException(i, i2, i3);
        } else if (!z && this.f17500c == i && this.f17499b == i2) {
            return false;
        } else {
            this.f17500c = i;
            this.f17499b = i2;
            this.f17502e = i2 != this.f17503f.length;
            int i4 = 0;
            while (true) {
                int[] iArr = this.f17503f;
                if (i4 >= iArr.length) {
                    return true;
                }
                int i5 = iArr[i4];
                if (i5 < i2) {
                    this.f17502e = (i5 != i4) | this.f17502e;
                    i4++;
                } else {
                    throw new AudioProcessor.UnhandledFormatException(i, i2, i3);
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public boolean mo50795a() {
        return this.f17502e;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: b */
    public int mo50791b() {
        int[] iArr = this.f17503f;
        return iArr == null ? this.f17499b : iArr.length;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: d */
    public int mo50789d() {
        return this.f17500c;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public void mo50792a(ByteBuffer byteBuffer) {
        C6808a.m47822b(this.f17503f != null);
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int length = ((limit - position) / (this.f17499b * 2)) * this.f17503f.length * 2;
        if (this.f17504g.capacity() < length) {
            this.f17504g = ByteBuffer.allocateDirect(length).order(ByteOrder.nativeOrder());
        } else {
            this.f17504g.clear();
        }
        while (position < limit) {
            for (int i : this.f17503f) {
                this.f17504g.putShort(byteBuffer.getShort((i * 2) + position));
            }
            position += this.f17499b * 2;
        }
        byteBuffer.position(limit);
        this.f17504g.flip();
        this.f17505h = this.f17504g;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: e */
    public void mo50788e() {
        this.f17506i = true;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: f */
    public ByteBuffer mo50787f() {
        ByteBuffer byteBuffer = this.f17505h;
        this.f17505h = f17312a;
        return byteBuffer;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: g */
    public boolean mo50786g() {
        return this.f17506i && this.f17505h == f17312a;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: h */
    public void mo50785h() {
        this.f17505h = f17312a;
        this.f17506i = false;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: i */
    public void mo50784i() {
        mo50785h();
        this.f17504g = f17312a;
        this.f17499b = -1;
        this.f17500c = -1;
        this.f17503f = null;
        this.f17501d = null;
        this.f17502e = false;
    }
}
