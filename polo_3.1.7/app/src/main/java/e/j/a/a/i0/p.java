package e.j.a.a.i0;

import android.support.annotation.Nullable;
import com.google.android.exoplayer2.audio.AudioProcessor;
import e.j.a.a.w0.e;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* compiled from: ChannelMappingAudioProcessor.java */
/* loaded from: classes.dex */
public final class p implements AudioProcessor {

    /* renamed from: b  reason: collision with root package name */
    public int f9013b = -1;

    /* renamed from: c  reason: collision with root package name */
    public int f9014c = -1;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    public int[] f9015d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f9016e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    public int[] f9017f;

    /* renamed from: g  reason: collision with root package name */
    public ByteBuffer f9018g;

    /* renamed from: h  reason: collision with root package name */
    public ByteBuffer f9019h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f9020i;

    public p() {
        ByteBuffer byteBuffer = AudioProcessor.f2381a;
        this.f9018g = byteBuffer;
        this.f9019h = byteBuffer;
    }

    public void a(@Nullable int[] iArr) {
        this.f9015d = iArr;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public ByteBuffer b() {
        ByteBuffer byteBuffer = this.f9019h;
        this.f9019h = AudioProcessor.f2381a;
        return byteBuffer;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public int c() {
        int[] iArr = this.f9017f;
        return iArr == null ? this.f9013b : iArr.length;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public int d() {
        return this.f9014c;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public int e() {
        return 2;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void f() {
        this.f9020i = true;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void flush() {
        this.f9019h = AudioProcessor.f2381a;
        this.f9020i = false;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public boolean isActive() {
        return this.f9016e;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void reset() {
        flush();
        this.f9018g = AudioProcessor.f2381a;
        this.f9013b = -1;
        this.f9014c = -1;
        this.f9017f = null;
        this.f9015d = null;
        this.f9016e = false;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public boolean a(int i2, int i3, int i4) throws AudioProcessor.UnhandledFormatException {
        boolean z = !Arrays.equals(this.f9015d, this.f9017f);
        this.f9017f = this.f9015d;
        if (this.f9017f == null) {
            this.f9016e = false;
            return z;
        } else if (i4 != 2) {
            throw new AudioProcessor.UnhandledFormatException(i2, i3, i4);
        } else if (!z && this.f9014c == i2 && this.f9013b == i3) {
            return false;
        } else {
            this.f9014c = i2;
            this.f9013b = i3;
            this.f9016e = i3 != this.f9017f.length;
            int i5 = 0;
            while (true) {
                int[] iArr = this.f9017f;
                if (i5 >= iArr.length) {
                    return true;
                }
                int i6 = iArr[i5];
                if (i6 < i3) {
                    this.f9016e = (i6 != i5) | this.f9016e;
                    i5++;
                } else {
                    throw new AudioProcessor.UnhandledFormatException(i2, i3, i4);
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void a(ByteBuffer byteBuffer) {
        e.b(this.f9017f != null);
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int length = ((limit - position) / (this.f9013b * 2)) * this.f9017f.length * 2;
        if (this.f9018g.capacity() < length) {
            this.f9018g = ByteBuffer.allocateDirect(length).order(ByteOrder.nativeOrder());
        } else {
            this.f9018g.clear();
        }
        while (position < limit) {
            for (int i2 : this.f9017f) {
                this.f9018g.putShort(byteBuffer.getShort((i2 * 2) + position));
            }
            position += this.f9013b * 2;
        }
        byteBuffer.position(limit);
        this.f9018g.flip();
        this.f9019h = this.f9018g;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public boolean a() {
        return this.f9020i && this.f9019h == AudioProcessor.f2381a;
    }
}
