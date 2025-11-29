package com.google.android.exoplayer2.audio;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.audio.AudioProcessor;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2493ab;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* renamed from: com.google.android.exoplayer2.audio.o */
/* loaded from: classes.dex */
public final class SonicAudioProcessor implements AudioProcessor {

    /* renamed from: b */
    public static final float f13612b = 8.0f;

    /* renamed from: c */
    public static final float f13613c = 0.1f;

    /* renamed from: d */
    public static final float f13614d = 8.0f;

    /* renamed from: e */
    public static final float f13615e = 0.1f;

    /* renamed from: f */
    public static final int f13616f = -1;

    /* renamed from: g */
    private static final float f13617g = 0.01f;

    /* renamed from: h */
    private static final int f13618h = 1024;
    @Nullable

    /* renamed from: o */
    private Sonic f13625o;

    /* renamed from: s */
    private long f13629s;

    /* renamed from: t */
    private long f13630t;

    /* renamed from: u */
    private boolean f13631u;

    /* renamed from: k */
    private float f13621k = 1.0f;

    /* renamed from: l */
    private float f13622l = 1.0f;

    /* renamed from: i */
    private int f13619i = -1;

    /* renamed from: j */
    private int f13620j = -1;

    /* renamed from: m */
    private int f13623m = -1;

    /* renamed from: p */
    private ByteBuffer f13626p = f13323a;

    /* renamed from: q */
    private ShortBuffer f13627q = this.f13626p.asShortBuffer();

    /* renamed from: r */
    private ByteBuffer f13628r = f13323a;

    /* renamed from: n */
    private int f13624n = -1;

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: c */
    public int mo23424c() {
        return 2;
    }

    /* renamed from: a */
    public float m23433a(float f) {
        float a = C2493ab.m20392a(f, 0.1f, 8.0f);
        if (this.f13621k != a) {
            this.f13621k = a;
            this.f13625o = null;
        }
        mo23419h();
        return a;
    }

    /* renamed from: b */
    public float m23430b(float f) {
        float a = C2493ab.m20392a(f, 0.1f, 8.0f);
        if (this.f13622l != a) {
            this.f13622l = a;
            this.f13625o = null;
        }
        mo23419h();
        return a;
    }

    /* renamed from: a */
    public void m23432a(int i) {
        this.f13624n = i;
    }

    /* renamed from: a */
    public long m23431a(long j) {
        long j2 = this.f13630t;
        if (j2 < 1024) {
            return (long) (this.f13621k * j);
        }
        int i = this.f13623m;
        int i2 = this.f13620j;
        if (i == i2) {
            return C2493ab.m20331d(j, this.f13629s, j2);
        }
        return C2493ab.m20331d(j, this.f13629s * i, j2 * i2);
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public boolean mo23427a(int i, int i2, int i3) throws AudioProcessor.UnhandledFormatException {
        if (i3 == 2) {
            int i4 = this.f13624n;
            if (i4 == -1) {
                i4 = i;
            }
            if (this.f13620j == i && this.f13619i == i2 && this.f13623m == i4) {
                return false;
            }
            this.f13620j = i;
            this.f13619i = i2;
            this.f13623m = i4;
            this.f13625o = null;
            return true;
        }
        throw new AudioProcessor.UnhandledFormatException(i, i2, i3);
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public boolean mo23429a() {
        return this.f13620j != -1 && (Math.abs(this.f13621k - 1.0f) >= f13617g || Math.abs(this.f13622l - 1.0f) >= f13617g || this.f13623m != this.f13620j);
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: b */
    public int mo23425b() {
        return this.f13619i;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: d */
    public int mo23423d() {
        return this.f13623m;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public void mo23426a(ByteBuffer byteBuffer) {
        Assertions.m20400b(this.f13625o != null);
        if (byteBuffer.hasRemaining()) {
            ShortBuffer asShortBuffer = byteBuffer.asShortBuffer();
            int remaining = byteBuffer.remaining();
            this.f13629s += remaining;
            this.f13625o.m23449a(asShortBuffer);
            byteBuffer.position(byteBuffer.position() + remaining);
        }
        int c = this.f13625o.m23438c() * this.f13619i * 2;
        if (c > 0) {
            if (this.f13626p.capacity() < c) {
                this.f13626p = ByteBuffer.allocateDirect(c).order(ByteOrder.nativeOrder());
                this.f13627q = this.f13626p.asShortBuffer();
            } else {
                this.f13626p.clear();
                this.f13627q.clear();
            }
            this.f13625o.m23442b(this.f13627q);
            this.f13630t += c;
            this.f13626p.limit(c);
            this.f13628r = this.f13626p;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: e */
    public void mo23422e() {
        Assertions.m20400b(this.f13625o != null);
        this.f13625o.m23455a();
        this.f13631u = true;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: f */
    public ByteBuffer mo23421f() {
        ByteBuffer byteBuffer = this.f13628r;
        this.f13628r = f13323a;
        return byteBuffer;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: g */
    public boolean mo23420g() {
        Sonic nVar;
        return this.f13631u && ((nVar = this.f13625o) == null || nVar.m23438c() == 0);
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: h */
    public void mo23419h() {
        if (mo23429a()) {
            Sonic nVar = this.f13625o;
            if (nVar == null) {
                this.f13625o = new Sonic(this.f13620j, this.f13619i, this.f13621k, this.f13622l, this.f13623m);
            } else {
                nVar.m23444b();
            }
        }
        this.f13628r = f13323a;
        this.f13629s = 0L;
        this.f13630t = 0L;
        this.f13631u = false;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: i */
    public void mo23418i() {
        this.f13621k = 1.0f;
        this.f13622l = 1.0f;
        this.f13619i = -1;
        this.f13620j = -1;
        this.f13623m = -1;
        this.f13626p = f13323a;
        this.f13627q = this.f13626p.asShortBuffer();
        this.f13628r = f13323a;
        this.f13624n = -1;
        this.f13625o = null;
        this.f13629s = 0L;
        this.f13630t = 0L;
        this.f13631u = false;
    }
}
