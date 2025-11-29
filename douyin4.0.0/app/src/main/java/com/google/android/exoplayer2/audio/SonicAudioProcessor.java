package com.google.android.exoplayer2.audio;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.audio.AudioProcessor;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2855ab;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* renamed from: com.google.android.exoplayer2.audio.o */
/* loaded from: classes.dex */
public final class SonicAudioProcessor implements AudioProcessor {

    /* renamed from: b */
    public static final float f15638b = 8.0f;

    /* renamed from: c */
    public static final float f15639c = 0.1f;

    /* renamed from: d */
    public static final float f15640d = 8.0f;

    /* renamed from: e */
    public static final float f15641e = 0.1f;

    /* renamed from: f */
    public static final int f15642f = -1;

    /* renamed from: g */
    private static final float f15643g = 0.01f;

    /* renamed from: h */
    private static final int f15644h = 1024;
    @Nullable

    /* renamed from: o */
    private Sonic f15651o;

    /* renamed from: s */
    private long f15655s;

    /* renamed from: t */
    private long f15656t;

    /* renamed from: u */
    private boolean f15657u;

    /* renamed from: k */
    private float f15647k = 1.0f;

    /* renamed from: l */
    private float f15648l = 1.0f;

    /* renamed from: i */
    private int f15645i = -1;

    /* renamed from: j */
    private int f15646j = -1;

    /* renamed from: m */
    private int f15649m = -1;

    /* renamed from: p */
    private ByteBuffer f15652p = f15349a;

    /* renamed from: q */
    private ShortBuffer f15653q = this.f15652p.asShortBuffer();

    /* renamed from: r */
    private ByteBuffer f15654r = f15349a;

    /* renamed from: n */
    private int f15650n = -1;

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: c */
    public int mo26009c() {
        return 2;
    }

    /* renamed from: a */
    public float m26018a(float f) {
        float a = C2855ab.m22977a(f, 0.1f, 8.0f);
        if (this.f15647k != a) {
            this.f15647k = a;
            this.f15651o = null;
        }
        mo26004h();
        return a;
    }

    /* renamed from: b */
    public float m26015b(float f) {
        float a = C2855ab.m22977a(f, 0.1f, 8.0f);
        if (this.f15648l != a) {
            this.f15648l = a;
            this.f15651o = null;
        }
        mo26004h();
        return a;
    }

    /* renamed from: a */
    public void m26017a(int i) {
        this.f15650n = i;
    }

    /* renamed from: a */
    public long m26016a(long j) {
        long j2 = this.f15656t;
        if (j2 < 1024) {
            return (long) (this.f15647k * j);
        }
        int i = this.f15649m;
        int i2 = this.f15646j;
        if (i == i2) {
            return C2855ab.m22916d(j, this.f15655s, j2);
        }
        return C2855ab.m22916d(j, this.f15655s * i, j2 * i2);
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public boolean mo26012a(int i, int i2, int i3) throws AudioProcessor.UnhandledFormatException {
        if (i3 == 2) {
            int i4 = this.f15650n;
            if (i4 == -1) {
                i4 = i;
            }
            if (this.f15646j == i && this.f15645i == i2 && this.f15649m == i4) {
                return false;
            }
            this.f15646j = i;
            this.f15645i = i2;
            this.f15649m = i4;
            this.f15651o = null;
            return true;
        }
        throw new AudioProcessor.UnhandledFormatException(i, i2, i3);
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public boolean mo26014a() {
        return this.f15646j != -1 && (Math.abs(this.f15647k - 1.0f) >= f15643g || Math.abs(this.f15648l - 1.0f) >= f15643g || this.f15649m != this.f15646j);
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: b */
    public int mo26010b() {
        return this.f15645i;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: d */
    public int mo26008d() {
        return this.f15649m;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public void mo26011a(ByteBuffer byteBuffer) {
        Assertions.m22985b(this.f15651o != null);
        if (byteBuffer.hasRemaining()) {
            ShortBuffer asShortBuffer = byteBuffer.asShortBuffer();
            int remaining = byteBuffer.remaining();
            this.f15655s += remaining;
            this.f15651o.m26034a(asShortBuffer);
            byteBuffer.position(byteBuffer.position() + remaining);
        }
        int c = this.f15651o.m26023c() * this.f15645i * 2;
        if (c > 0) {
            if (this.f15652p.capacity() < c) {
                this.f15652p = ByteBuffer.allocateDirect(c).order(ByteOrder.nativeOrder());
                this.f15653q = this.f15652p.asShortBuffer();
            } else {
                this.f15652p.clear();
                this.f15653q.clear();
            }
            this.f15651o.m26027b(this.f15653q);
            this.f15656t += c;
            this.f15652p.limit(c);
            this.f15654r = this.f15652p;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: e */
    public void mo26007e() {
        Assertions.m22985b(this.f15651o != null);
        this.f15651o.m26040a();
        this.f15657u = true;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: f */
    public ByteBuffer mo26006f() {
        ByteBuffer byteBuffer = this.f15654r;
        this.f15654r = f15349a;
        return byteBuffer;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: g */
    public boolean mo26005g() {
        Sonic nVar;
        return this.f15657u && ((nVar = this.f15651o) == null || nVar.m26023c() == 0);
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: h */
    public void mo26004h() {
        if (mo26014a()) {
            Sonic nVar = this.f15651o;
            if (nVar == null) {
                this.f15651o = new Sonic(this.f15646j, this.f15645i, this.f15647k, this.f15648l, this.f15649m);
            } else {
                nVar.m26029b();
            }
        }
        this.f15654r = f15349a;
        this.f15655s = 0L;
        this.f15656t = 0L;
        this.f15657u = false;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: i */
    public void mo26003i() {
        this.f15647k = 1.0f;
        this.f15648l = 1.0f;
        this.f15645i = -1;
        this.f15646j = -1;
        this.f15649m = -1;
        this.f15652p = f15349a;
        this.f15653q = this.f15652p.asShortBuffer();
        this.f15654r = f15349a;
        this.f15650n = -1;
        this.f15651o = null;
        this.f15655s = 0L;
        this.f15656t = 0L;
        this.f15657u = false;
    }
}
