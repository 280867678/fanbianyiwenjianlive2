package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.audio.AudioProcessor;
import com.google.android.exoplayer2.util.C6812ad;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: com.google.android.exoplayer2.audio.q */
/* loaded from: classes4.dex */
final class C6007q implements AudioProcessor {

    /* renamed from: b */
    private boolean f17641b;

    /* renamed from: c */
    private int f17642c;

    /* renamed from: d */
    private int f17643d;

    /* renamed from: g */
    private int f17646g;

    /* renamed from: k */
    private int f17650k;

    /* renamed from: l */
    private boolean f17651l;

    /* renamed from: h */
    private ByteBuffer f17647h = f17312a;

    /* renamed from: i */
    private ByteBuffer f17648i = f17312a;

    /* renamed from: e */
    private int f17644e = -1;

    /* renamed from: f */
    private int f17645f = -1;

    /* renamed from: j */
    private byte[] f17649j = new byte[0];

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: c */
    public int mo50790c() {
        return 2;
    }

    /* renamed from: a */
    public void m50794a(int i, int i2) {
        this.f17642c = i;
        this.f17643d = i2;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public boolean mo50793a(int i, int i2, int i3) throws AudioProcessor.UnhandledFormatException {
        if (i3 == 2) {
            this.f17644e = i2;
            this.f17645f = i;
            int i4 = this.f17643d;
            this.f17649j = new byte[i4 * i2 * 2];
            this.f17650k = 0;
            int i5 = this.f17642c;
            this.f17646g = i2 * i5 * 2;
            boolean z = this.f17641b;
            this.f17641b = (i5 == 0 && i4 == 0) ? false : true;
            return z != this.f17641b;
        }
        throw new AudioProcessor.UnhandledFormatException(i, i2, i3);
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public boolean mo50795a() {
        return this.f17641b;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: b */
    public int mo50791b() {
        return this.f17644e;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: d */
    public int mo50789d() {
        return this.f17645f;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public void mo50792a(ByteBuffer byteBuffer) {
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i = limit - position;
        int min = Math.min(i, this.f17646g);
        this.f17646g -= min;
        byteBuffer.position(position + min);
        if (this.f17646g <= 0) {
            int i2 = i - min;
            int length = (this.f17650k + i2) - this.f17649j.length;
            if (this.f17647h.capacity() < length) {
                this.f17647h = ByteBuffer.allocateDirect(length).order(ByteOrder.nativeOrder());
            } else {
                this.f17647h.clear();
            }
            int a = C6812ad.m47797a(length, 0, this.f17650k);
            this.f17647h.put(this.f17649j, 0, a);
            int a2 = C6812ad.m47797a(length - a, 0, i2);
            byteBuffer.limit(byteBuffer.position() + a2);
            this.f17647h.put(byteBuffer);
            byteBuffer.limit(limit);
            int i3 = i2 - a2;
            this.f17650k -= a;
            byte[] bArr = this.f17649j;
            System.arraycopy(bArr, a, bArr, 0, this.f17650k);
            byteBuffer.get(this.f17649j, this.f17650k, i3);
            this.f17650k += i3;
            this.f17647h.flip();
            this.f17648i = this.f17647h;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: e */
    public void mo50788e() {
        this.f17651l = true;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: f */
    public ByteBuffer mo50787f() {
        ByteBuffer byteBuffer = this.f17648i;
        this.f17648i = f17312a;
        return byteBuffer;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: g */
    public boolean mo50786g() {
        return this.f17651l && this.f17648i == f17312a;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: h */
    public void mo50785h() {
        this.f17648i = f17312a;
        this.f17651l = false;
        this.f17646g = 0;
        this.f17650k = 0;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: i */
    public void mo50784i() {
        mo50785h();
        this.f17647h = f17312a;
        this.f17644e = -1;
        this.f17645f = -1;
        this.f17649j = new byte[0];
    }
}
