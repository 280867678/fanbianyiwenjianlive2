package com.google.android.exoplayer2.audio;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.audio.AudioProcessor;
import com.google.android.exoplayer2.util.a;
import com.google.android.exoplayer2.util.b0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* compiled from: SonicAudioProcessor.java */
/* loaded from: classes.dex */
public final class o implements AudioProcessor {
    public static final float o = 8.0f;
    public static final float p = 0.1f;
    public static final float q = 8.0f;
    public static final float r = 0.1f;
    public static final int s = -1;
    private static final float t = 0.01f;
    private static final int u = 1024;
    @Nullable
    private n h;
    private long l;
    private long m;
    private boolean n;

    /* renamed from: d  reason: collision with root package name */
    private float f4525d = 1.0f;
    private float e = 1.0f;

    /* renamed from: b  reason: collision with root package name */
    private int f4523b = -1;

    /* renamed from: c  reason: collision with root package name */
    private int f4524c = -1;
    private int f = -1;
    private ByteBuffer i = AudioProcessor.f4460a;
    private ShortBuffer j = this.i.asShortBuffer();
    private ByteBuffer k = AudioProcessor.f4460a;
    private int g = -1;

    public float a(float f) {
        float a2 = b0.a(f, 0.1f, 8.0f);
        if (this.e != a2) {
            this.e = a2;
            this.h = null;
        }
        flush();
        return a2;
    }

    public float b(float f) {
        float a2 = b0.a(f, 0.1f, 8.0f);
        if (this.f4525d != a2) {
            this.f4525d = a2;
            this.h = null;
        }
        flush();
        return a2;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public ByteBuffer c() {
        ByteBuffer byteBuffer = this.k;
        this.k = AudioProcessor.f4460a;
        return byteBuffer;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public int d() {
        return this.f4523b;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public int e() {
        return this.f;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public int f() {
        return 2;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void flush() {
        if (isActive()) {
            n nVar = this.h;
            if (nVar == null) {
                this.h = new n(this.f4524c, this.f4523b, this.f4525d, this.e, this.f);
            } else {
                nVar.a();
            }
        }
        this.k = AudioProcessor.f4460a;
        this.l = 0L;
        this.m = 0L;
        this.n = false;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void g() {
        a.b(this.h != null);
        this.h.c();
        this.n = true;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public boolean isActive() {
        return this.f4524c != -1 && (Math.abs(this.f4525d - 1.0f) >= t || Math.abs(this.e - 1.0f) >= t || this.f != this.f4524c);
    }

    public void a(int i) {
        this.g = i;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public boolean b() {
        n nVar;
        return this.n && ((nVar = this.h) == null || nVar.b() == 0);
    }

    public long a(long j) {
        long j2 = this.m;
        if (j2 < 1024) {
            return (long) (this.f4525d * j);
        }
        int i = this.f;
        int i2 = this.f4524c;
        if (i == i2) {
            return b0.c(j, this.l, j2);
        }
        return b0.c(j, this.l * i, j2 * i2);
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public boolean a(int i, int i2, int i3) throws AudioProcessor.UnhandledFormatException {
        if (i3 == 2) {
            int i4 = this.g;
            if (i4 == -1) {
                i4 = i;
            }
            if (this.f4524c == i && this.f4523b == i2 && this.f == i4) {
                return false;
            }
            this.f4524c = i;
            this.f4523b = i2;
            this.f = i4;
            this.h = null;
            return true;
        }
        throw new AudioProcessor.UnhandledFormatException(i, i2, i3);
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void a(ByteBuffer byteBuffer) {
        a.b(this.h != null);
        if (byteBuffer.hasRemaining()) {
            ShortBuffer asShortBuffer = byteBuffer.asShortBuffer();
            int remaining = byteBuffer.remaining();
            this.l += remaining;
            this.h.b(asShortBuffer);
            byteBuffer.position(byteBuffer.position() + remaining);
        }
        int b2 = this.h.b() * this.f4523b * 2;
        if (b2 > 0) {
            if (this.i.capacity() < b2) {
                this.i = ByteBuffer.allocateDirect(b2).order(ByteOrder.nativeOrder());
                this.j = this.i.asShortBuffer();
            } else {
                this.i.clear();
                this.j.clear();
            }
            this.h.a(this.j);
            this.m += b2;
            this.i.limit(b2);
            this.k = this.i;
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void a() {
        this.f4525d = 1.0f;
        this.e = 1.0f;
        this.f4523b = -1;
        this.f4524c = -1;
        this.f = -1;
        this.i = AudioProcessor.f4460a;
        this.j = this.i.asShortBuffer();
        this.k = AudioProcessor.f4460a;
        this.g = -1;
        this.h = null;
        this.l = 0L;
        this.m = 0L;
        this.n = false;
    }
}
