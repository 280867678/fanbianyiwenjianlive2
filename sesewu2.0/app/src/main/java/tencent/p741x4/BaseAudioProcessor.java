package tencent.p741x4;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import tencent.p741x4.AudioProcessor;

/* renamed from: tencent.x4.x */
/* loaded from: classes.dex */
public abstract class BaseAudioProcessor implements AudioProcessor {

    /* renamed from: b */
    public AudioProcessor.C6705a f25102b;

    /* renamed from: c */
    public AudioProcessor.C6705a f25103c;

    /* renamed from: d */
    public AudioProcessor.C6705a f25104d;

    /* renamed from: e */
    public AudioProcessor.C6705a f25105e;

    /* renamed from: f */
    public ByteBuffer f25106f;

    /* renamed from: g */
    public ByteBuffer f25107g;

    /* renamed from: h */
    public boolean f25108h;

    public BaseAudioProcessor() {
        ByteBuffer byteBuffer = AudioProcessor.f25049a;
        this.f25106f = byteBuffer;
        this.f25107g = byteBuffer;
        AudioProcessor.C6705a aVar = AudioProcessor.C6705a.f25050e;
        this.f25104d = aVar;
        this.f25105e = aVar;
        this.f25102b = aVar;
        this.f25103c = aVar;
    }

    @Override // tencent.p741x4.AudioProcessor
    /* renamed from: a */
    public boolean mo1417a() {
        return this.f25108h && this.f25107g == AudioProcessor.f25049a;
    }

    @Override // tencent.p741x4.AudioProcessor
    /* renamed from: b */
    public ByteBuffer mo1416b() {
        ByteBuffer byteBuffer = this.f25107g;
        this.f25107g = AudioProcessor.f25049a;
        return byteBuffer;
    }

    @Override // tencent.p741x4.AudioProcessor
    /* renamed from: c */
    public final void mo1415c() {
        this.f25108h = true;
        mo1412i();
    }

    @Override // tencent.p741x4.AudioProcessor
    /* renamed from: d */
    public boolean mo1414d() {
        return this.f25105e != AudioProcessor.C6705a.f25050e;
    }

    @Override // tencent.p741x4.AudioProcessor
    /* renamed from: f */
    public final AudioProcessor.C6705a mo1413f(AudioProcessor.C6705a aVar) {
        this.f25104d = aVar;
        this.f25105e = mo1409g(aVar);
        return mo1414d() ? this.f25105e : AudioProcessor.C6705a.f25050e;
    }

    @Override // tencent.p741x4.AudioProcessor
    public final void flush() {
        this.f25107g = AudioProcessor.f25049a;
        this.f25108h = false;
        this.f25102b = this.f25104d;
        this.f25103c = this.f25105e;
        mo1408h();
    }

    /* renamed from: g */
    public abstract AudioProcessor.C6705a mo1409g(AudioProcessor.C6705a aVar);

    /* renamed from: h */
    public void mo1408h() {
    }

    /* renamed from: i */
    public void mo1412i() {
    }

    /* renamed from: j */
    public void mo1407j() {
    }

    /* renamed from: k */
    public final ByteBuffer m1411k(int i) {
        if (this.f25106f.capacity() < i) {
            this.f25106f = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        } else {
            this.f25106f.clear();
        }
        ByteBuffer byteBuffer = this.f25106f;
        this.f25107g = byteBuffer;
        return byteBuffer;
    }

    @Override // tencent.p741x4.AudioProcessor
    public final void reset() {
        flush();
        this.f25106f = AudioProcessor.f25049a;
        AudioProcessor.C6705a aVar = AudioProcessor.C6705a.f25050e;
        this.f25104d = aVar;
        this.f25105e = aVar;
        this.f25102b = aVar;
        this.f25103c = aVar;
        mo1407j();
    }
}
