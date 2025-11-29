package com.google.android.exoplayer2.audio;

import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.audio.AudioProcessor;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6812ad;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* renamed from: com.google.android.exoplayer2.audio.p */
/* loaded from: classes4.dex */
public final class C6006p implements AudioProcessor {

    /* renamed from: b */
    public static final float f17621b = 8.0f;

    /* renamed from: c */
    public static final float f17622c = 0.1f;

    /* renamed from: d */
    public static final float f17623d = 8.0f;

    /* renamed from: e */
    public static final float f17624e = 0.1f;

    /* renamed from: f */
    public static final int f17625f = -1;

    /* renamed from: g */
    private static final float f17626g = 0.01f;

    /* renamed from: h */
    private static final int f17627h = 1024;
    @AbstractC0209ag

    /* renamed from: o */
    private C6005o f17634o;

    /* renamed from: s */
    private long f17638s;

    /* renamed from: t */
    private long f17639t;

    /* renamed from: u */
    private boolean f17640u;

    /* renamed from: k */
    private float f17630k = 1.0f;

    /* renamed from: l */
    private float f17631l = 1.0f;

    /* renamed from: i */
    private int f17628i = -1;

    /* renamed from: j */
    private int f17629j = -1;

    /* renamed from: m */
    private int f17632m = -1;

    /* renamed from: p */
    private ByteBuffer f17635p = f17312a;

    /* renamed from: q */
    private ShortBuffer f17636q = this.f17635p.asShortBuffer();

    /* renamed from: r */
    private ByteBuffer f17637r = f17312a;

    /* renamed from: n */
    private int f17633n = -1;

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: c */
    public int mo50790c() {
        return 2;
    }

    /* renamed from: a */
    public float m50799a(float f) {
        float a = C6812ad.m47800a(f, 0.1f, 8.0f);
        if (this.f17630k != a) {
            this.f17630k = a;
            this.f17634o = null;
        }
        mo50785h();
        return a;
    }

    /* renamed from: b */
    public float m50796b(float f) {
        float a = C6812ad.m47800a(f, 0.1f, 8.0f);
        if (this.f17631l != a) {
            this.f17631l = a;
            this.f17634o = null;
        }
        mo50785h();
        return a;
    }

    /* renamed from: a */
    public void m50798a(int i) {
        this.f17633n = i;
    }

    /* renamed from: a */
    public long m50797a(long j) {
        long j2 = this.f17639t;
        if (j2 >= 1024) {
            int i = this.f17632m;
            int i2 = this.f17629j;
            if (i == i2) {
                return C6812ad.m47739d(j, this.f17638s, j2);
            }
            return C6812ad.m47739d(j, this.f17638s * i, j2 * i2);
        }
        double d = this.f17630k;
        double d2 = j;
        Double.isNaN(d);
        Double.isNaN(d2);
        return (long) (d * d2);
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public boolean mo50793a(int i, int i2, int i3) throws AudioProcessor.UnhandledFormatException {
        if (i3 == 2) {
            int i4 = this.f17633n;
            if (i4 == -1) {
                i4 = i;
            }
            if (this.f17629j == i && this.f17628i == i2 && this.f17632m == i4) {
                return false;
            }
            this.f17629j = i;
            this.f17628i = i2;
            this.f17632m = i4;
            this.f17634o = null;
            return true;
        }
        throw new AudioProcessor.UnhandledFormatException(i, i2, i3);
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public boolean mo50795a() {
        return this.f17629j != -1 && (Math.abs(this.f17630k - 1.0f) >= f17626g || Math.abs(this.f17631l - 1.0f) >= f17626g || this.f17632m != this.f17629j);
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: b */
    public int mo50791b() {
        return this.f17628i;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: d */
    public int mo50789d() {
        return this.f17632m;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public void mo50792a(ByteBuffer byteBuffer) {
        C6808a.m47822b(this.f17634o != null);
        if (byteBuffer.hasRemaining()) {
            ShortBuffer asShortBuffer = byteBuffer.asShortBuffer();
            int remaining = byteBuffer.remaining();
            this.f17638s += remaining;
            this.f17634o.m50815a(asShortBuffer);
            byteBuffer.position(byteBuffer.position() + remaining);
        }
        int c = this.f17634o.m50804c() * this.f17628i * 2;
        if (c > 0) {
            if (this.f17635p.capacity() < c) {
                this.f17635p = ByteBuffer.allocateDirect(c).order(ByteOrder.nativeOrder());
                this.f17636q = this.f17635p.asShortBuffer();
            } else {
                this.f17635p.clear();
                this.f17636q.clear();
            }
            this.f17634o.m50808b(this.f17636q);
            this.f17639t += c;
            this.f17635p.limit(c);
            this.f17637r = this.f17635p;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: e */
    public void mo50788e() {
        C6808a.m47822b(this.f17634o != null);
        this.f17634o.m50821a();
        this.f17640u = true;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: f */
    public ByteBuffer mo50787f() {
        ByteBuffer byteBuffer = this.f17637r;
        this.f17637r = f17312a;
        return byteBuffer;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: g */
    public boolean mo50786g() {
        C6005o oVar;
        return this.f17640u && ((oVar = this.f17634o) == null || oVar.m50804c() == 0);
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: h */
    public void mo50785h() {
        if (mo50795a()) {
            C6005o oVar = this.f17634o;
            if (oVar == null) {
                this.f17634o = new C6005o(this.f17629j, this.f17628i, this.f17630k, this.f17631l, this.f17632m);
            } else {
                oVar.m50810b();
            }
        }
        this.f17637r = f17312a;
        this.f17638s = 0L;
        this.f17639t = 0L;
        this.f17640u = false;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: i */
    public void mo50784i() {
        this.f17630k = 1.0f;
        this.f17631l = 1.0f;
        this.f17628i = -1;
        this.f17629j = -1;
        this.f17632m = -1;
        this.f17635p = f17312a;
        this.f17636q = this.f17635p.asShortBuffer();
        this.f17637r = f17312a;
        this.f17633n = -1;
        this.f17634o = null;
        this.f17638s = 0L;
        this.f17639t = 0L;
        this.f17640u = false;
    }
}
