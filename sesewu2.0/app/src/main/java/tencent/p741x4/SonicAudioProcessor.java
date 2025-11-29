package tencent.p741x4;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;
import java.util.Objects;
import tencent.p741x4.AudioProcessor;

/* renamed from: tencent.x4.h0 */
/* loaded from: classes.dex */
public final class SonicAudioProcessor implements AudioProcessor {

    /* renamed from: e */
    public AudioProcessor.C6705a f24992e;

    /* renamed from: f */
    public AudioProcessor.C6705a f24993f;

    /* renamed from: g */
    public AudioProcessor.C6705a f24994g;

    /* renamed from: h */
    public AudioProcessor.C6705a f24995h;

    /* renamed from: i */
    public boolean f24996i;

    /* renamed from: j */
    public Sonic f24997j;

    /* renamed from: k */
    public ByteBuffer f24998k;

    /* renamed from: l */
    public ShortBuffer f24999l;

    /* renamed from: m */
    public ByteBuffer f25000m;

    /* renamed from: n */
    public long f25001n;

    /* renamed from: o */
    public long f25002o;

    /* renamed from: p */
    public boolean f25003p;

    /* renamed from: c */
    public float f24990c = 1.0f;

    /* renamed from: d */
    public float f24991d = 1.0f;

    /* renamed from: b */
    public int f24989b = -1;

    public SonicAudioProcessor() {
        AudioProcessor.C6705a aVar = AudioProcessor.C6705a.f25050e;
        this.f24992e = aVar;
        this.f24993f = aVar;
        this.f24994g = aVar;
        this.f24995h = aVar;
        ByteBuffer byteBuffer = AudioProcessor.f25049a;
        this.f24998k = byteBuffer;
        this.f24999l = byteBuffer.asShortBuffer();
        this.f25000m = byteBuffer;
    }

    @Override // tencent.p741x4.AudioProcessor
    /* renamed from: a */
    public boolean mo1417a() {
        Sonic g0Var;
        return this.f25003p && ((g0Var = this.f24997j) == null || (g0Var.f24977m * g0Var.f24966b) * 2 == 0);
    }

    @Override // tencent.p741x4.AudioProcessor
    /* renamed from: b */
    public ByteBuffer mo1416b() {
        int i;
        Sonic g0Var = this.f24997j;
        if (g0Var != null && (i = g0Var.f24977m * g0Var.f24966b * 2) > 0) {
            if (this.f24998k.capacity() < i) {
                ByteBuffer order = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
                this.f24998k = order;
                this.f24999l = order.asShortBuffer();
            } else {
                this.f24998k.clear();
                this.f24999l.clear();
            }
            ShortBuffer shortBuffer = this.f24999l;
            int min = Math.min(shortBuffer.remaining() / g0Var.f24966b, g0Var.f24977m);
            shortBuffer.put(g0Var.f24976l, 0, g0Var.f24966b * min);
            int i2 = g0Var.f24977m - min;
            g0Var.f24977m = i2;
            short[] sArr = g0Var.f24976l;
            int i3 = g0Var.f24966b;
            System.arraycopy(sArr, min * i3, sArr, 0, i2 * i3);
            this.f25002o += i;
            this.f24998k.limit(i);
            this.f25000m = this.f24998k;
        }
        ByteBuffer byteBuffer = this.f25000m;
        this.f25000m = AudioProcessor.f25049a;
        return byteBuffer;
    }

    @Override // tencent.p741x4.AudioProcessor
    /* renamed from: c */
    public void mo1415c() {
        int i;
        Sonic g0Var = this.f24997j;
        if (g0Var != null) {
            int i2 = g0Var.f24975k;
            float f = g0Var.f24967c;
            float f2 = g0Var.f24968d;
            int i3 = g0Var.f24977m + ((int) ((((i2 / (f / f2)) + g0Var.f24979o) / (g0Var.f24969e * f2)) + 0.5f));
            g0Var.f24974j = g0Var.m1442c(g0Var.f24974j, i2, (g0Var.f24972h * 2) + i2);
            int i4 = 0;
            while (true) {
                i = g0Var.f24972h * 2;
                int i5 = g0Var.f24966b;
                if (i4 >= i * i5) {
                    break;
                }
                g0Var.f24974j[(i5 * i2) + i4] = 0;
                i4++;
            }
            g0Var.f24975k = i + g0Var.f24975k;
            g0Var.m1439f();
            if (g0Var.f24977m > i3) {
                g0Var.f24977m = i3;
            }
            g0Var.f24975k = 0;
            g0Var.f24982r = 0;
            g0Var.f24979o = 0;
        }
        this.f25003p = true;
    }

    @Override // tencent.p741x4.AudioProcessor
    /* renamed from: d */
    public boolean mo1414d() {
        return this.f24993f.f25051a != -1 && (Math.abs(this.f24990c - 1.0f) >= 1.0E-4f || Math.abs(this.f24991d - 1.0f) >= 1.0E-4f || this.f24993f.f25051a != this.f24992e.f25051a);
    }

    @Override // tencent.p741x4.AudioProcessor
    /* renamed from: e */
    public void mo1410e(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            Sonic g0Var = this.f24997j;
            Objects.requireNonNull(g0Var);
            ShortBuffer asShortBuffer = byteBuffer.asShortBuffer();
            int remaining = byteBuffer.remaining();
            this.f25001n += remaining;
            int remaining2 = asShortBuffer.remaining();
            int i = g0Var.f24966b;
            int i2 = remaining2 / i;
            short[] c = g0Var.m1442c(g0Var.f24974j, g0Var.f24975k, i2);
            g0Var.f24974j = c;
            asShortBuffer.get(c, g0Var.f24975k * g0Var.f24966b, ((i * i2) * 2) / 2);
            g0Var.f24975k += i2;
            g0Var.m1439f();
            byteBuffer.position(byteBuffer.position() + remaining);
        }
    }

    @Override // tencent.p741x4.AudioProcessor
    /* renamed from: f */
    public AudioProcessor.C6705a mo1413f(AudioProcessor.C6705a aVar) {
        if (aVar.f25053c == 2) {
            int i = this.f24989b;
            if (i == -1) {
                i = aVar.f25051a;
            }
            this.f24992e = aVar;
            AudioProcessor.C6705a aVar2 = new AudioProcessor.C6705a(i, aVar.f25052b, 2);
            this.f24993f = aVar2;
            this.f24996i = true;
            return aVar2;
        }
        throw new AudioProcessor.C6706b(aVar);
    }

    @Override // tencent.p741x4.AudioProcessor
    public void flush() {
        if (mo1414d()) {
            AudioProcessor.C6705a aVar = this.f24992e;
            this.f24994g = aVar;
            AudioProcessor.C6705a aVar2 = this.f24993f;
            this.f24995h = aVar2;
            if (this.f24996i) {
                this.f24997j = new Sonic(aVar.f25051a, aVar.f25052b, this.f24990c, this.f24991d, aVar2.f25051a);
            } else {
                Sonic g0Var = this.f24997j;
                if (g0Var != null) {
                    g0Var.f24975k = 0;
                    g0Var.f24977m = 0;
                    g0Var.f24979o = 0;
                    g0Var.f24980p = 0;
                    g0Var.f24981q = 0;
                    g0Var.f24982r = 0;
                    g0Var.f24983s = 0;
                    g0Var.f24984t = 0;
                    g0Var.f24985u = 0;
                    g0Var.f24986v = 0;
                }
            }
        }
        this.f25000m = AudioProcessor.f25049a;
        this.f25001n = 0L;
        this.f25002o = 0L;
        this.f25003p = false;
    }

    @Override // tencent.p741x4.AudioProcessor
    public void reset() {
        this.f24990c = 1.0f;
        this.f24991d = 1.0f;
        AudioProcessor.C6705a aVar = AudioProcessor.C6705a.f25050e;
        this.f24992e = aVar;
        this.f24993f = aVar;
        this.f24994g = aVar;
        this.f24995h = aVar;
        ByteBuffer byteBuffer = AudioProcessor.f25049a;
        this.f24998k = byteBuffer;
        this.f24999l = byteBuffer.asShortBuffer();
        this.f25000m = byteBuffer;
        this.f24989b = -1;
        this.f24996i = false;
        this.f24997j = null;
        this.f25001n = 0L;
        this.f25002o = 0L;
        this.f25003p = false;
    }
}
