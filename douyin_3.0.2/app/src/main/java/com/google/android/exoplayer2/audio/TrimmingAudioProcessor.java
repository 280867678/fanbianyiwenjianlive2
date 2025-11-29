package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.audio.AudioProcessor;
import com.google.android.exoplayer2.util.C2493ab;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: com.google.android.exoplayer2.audio.p */
/* loaded from: classes.dex */
final class TrimmingAudioProcessor implements AudioProcessor {

    /* renamed from: b */
    private boolean f13632b;

    /* renamed from: c */
    private int f13633c;

    /* renamed from: d */
    private int f13634d;

    /* renamed from: g */
    private int f13637g;

    /* renamed from: k */
    private int f13641k;

    /* renamed from: l */
    private boolean f13642l;

    /* renamed from: h */
    private ByteBuffer f13638h = f13323a;

    /* renamed from: i */
    private ByteBuffer f13639i = f13323a;

    /* renamed from: e */
    private int f13635e = -1;

    /* renamed from: f */
    private int f13636f = -1;

    /* renamed from: j */
    private byte[] f13640j = new byte[0];

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: c */
    public int mo23424c() {
        return 2;
    }

    /* renamed from: a */
    public void m23428a(int i, int i2) {
        this.f13633c = i;
        this.f13634d = i2;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public boolean mo23427a(int i, int i2, int i3) throws AudioProcessor.UnhandledFormatException {
        if (i3 == 2) {
            this.f13635e = i2;
            this.f13636f = i;
            int i4 = this.f13634d;
            this.f13640j = new byte[i4 * i2 * 2];
            this.f13641k = 0;
            int i5 = this.f13633c;
            this.f13637g = i2 * i5 * 2;
            boolean z = this.f13632b;
            this.f13632b = (i5 == 0 && i4 == 0) ? false : true;
            return z != this.f13632b;
        }
        throw new AudioProcessor.UnhandledFormatException(i, i2, i3);
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public boolean mo23429a() {
        return this.f13632b;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: b */
    public int mo23425b() {
        return this.f13635e;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: d */
    public int mo23423d() {
        return this.f13636f;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public void mo23426a(ByteBuffer byteBuffer) {
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i = limit - position;
        int min = Math.min(i, this.f13637g);
        this.f13637g -= min;
        byteBuffer.position(position + min);
        if (this.f13637g <= 0) {
            int i2 = i - min;
            int length = (this.f13641k + i2) - this.f13640j.length;
            if (this.f13638h.capacity() < length) {
                this.f13638h = ByteBuffer.allocateDirect(length).order(ByteOrder.nativeOrder());
            } else {
                this.f13638h.clear();
            }
            int a = C2493ab.m20389a(length, 0, this.f13641k);
            this.f13638h.put(this.f13640j, 0, a);
            int a2 = C2493ab.m20389a(length - a, 0, i2);
            byteBuffer.limit(byteBuffer.position() + a2);
            this.f13638h.put(byteBuffer);
            byteBuffer.limit(limit);
            int i3 = i2 - a2;
            this.f13641k -= a;
            byte[] bArr = this.f13640j;
            System.arraycopy(bArr, a, bArr, 0, this.f13641k);
            byteBuffer.get(this.f13640j, this.f13641k, i3);
            this.f13641k += i3;
            this.f13638h.flip();
            this.f13639i = this.f13638h;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: e */
    public void mo23422e() {
        this.f13642l = true;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: f */
    public ByteBuffer mo23421f() {
        ByteBuffer byteBuffer = this.f13639i;
        this.f13639i = f13323a;
        return byteBuffer;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: g */
    public boolean mo23420g() {
        return this.f13642l && this.f13639i == f13323a;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: h */
    public void mo23419h() {
        this.f13639i = f13323a;
        this.f13642l = false;
        this.f13637g = 0;
        this.f13641k = 0;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: i */
    public void mo23418i() {
        mo23419h();
        this.f13638h = f13323a;
        this.f13635e = -1;
        this.f13636f = -1;
        this.f13640j = new byte[0];
    }
}
