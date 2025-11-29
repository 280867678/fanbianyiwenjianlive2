package p067e.p170j.p171a.p172a.p174i0;

import android.support.annotation.Nullable;
import com.google.android.exoplayer2.audio.AudioProcessor;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import p067e.p170j.p171a.p172a.p219w0.Assertions;

/* renamed from: e.j.a.a.i0.p */
/* loaded from: classes.dex */
public final class ChannelMappingAudioProcessor implements AudioProcessor {

    /* renamed from: b */
    public int f13536b = -1;

    /* renamed from: c */
    public int f13537c = -1;
    @Nullable

    /* renamed from: d */
    public int[] f13538d;

    /* renamed from: e */
    public boolean f13539e;
    @Nullable

    /* renamed from: f */
    public int[] f13540f;

    /* renamed from: g */
    public ByteBuffer f13541g;

    /* renamed from: h */
    public ByteBuffer f13542h;

    /* renamed from: i */
    public boolean f13543i;

    public ChannelMappingAudioProcessor() {
        ByteBuffer byteBuffer = AudioProcessor.f3269a;
        this.f13541g = byteBuffer;
        this.f13542h = byteBuffer;
    }

    /* renamed from: a */
    public void m8599a(@Nullable int[] iArr) {
        this.f13538d = iArr;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: b */
    public ByteBuffer mo8532b() {
        ByteBuffer byteBuffer = this.f13542h;
        this.f13542h = AudioProcessor.f3269a;
        return byteBuffer;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: c */
    public int mo8531c() {
        int[] iArr = this.f13540f;
        return iArr == null ? this.f13536b : iArr.length;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: d */
    public int mo8530d() {
        return this.f13537c;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: e */
    public int mo8529e() {
        return 2;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: f */
    public void mo8528f() {
        this.f13543i = true;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void flush() {
        this.f13542h = AudioProcessor.f3269a;
        this.f13543i = false;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public boolean isActive() {
        return this.f13539e;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    public void reset() {
        flush();
        this.f13541g = AudioProcessor.f3269a;
        this.f13536b = -1;
        this.f13537c = -1;
        this.f13540f = null;
        this.f13538d = null;
        this.f13539e = false;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public boolean mo8534a(int i, int i2, int i3) throws AudioProcessor.UnhandledFormatException {
        boolean z = !Arrays.equals(this.f13538d, this.f13540f);
        this.f13540f = this.f13538d;
        if (this.f13540f == null) {
            this.f13539e = false;
            return z;
        } else if (i3 != 2) {
            throw new AudioProcessor.UnhandledFormatException(i, i2, i3);
        } else if (!z && this.f13537c == i && this.f13536b == i2) {
            return false;
        } else {
            this.f13537c = i;
            this.f13536b = i2;
            this.f13539e = i2 != this.f13540f.length;
            int i4 = 0;
            while (true) {
                int[] iArr = this.f13540f;
                if (i4 >= iArr.length) {
                    return true;
                }
                int i5 = iArr[i4];
                if (i5 < i2) {
                    this.f13539e = (i5 != i4) | this.f13539e;
                    i4++;
                } else {
                    throw new AudioProcessor.UnhandledFormatException(i, i2, i3);
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public void mo8533a(ByteBuffer byteBuffer) {
        Assertions.m6341b(this.f13540f != null);
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int length = ((limit - position) / (this.f13536b * 2)) * this.f13540f.length * 2;
        if (this.f13541g.capacity() < length) {
            this.f13541g = ByteBuffer.allocateDirect(length).order(ByteOrder.nativeOrder());
        } else {
            this.f13541g.clear();
        }
        while (position < limit) {
            for (int i : this.f13540f) {
                this.f13541g.putShort(byteBuffer.getShort((i * 2) + position));
            }
            position += this.f13536b * 2;
        }
        byteBuffer.position(limit);
        this.f13541g.flip();
        this.f13542h = this.f13541g;
    }

    @Override // com.google.android.exoplayer2.audio.AudioProcessor
    /* renamed from: a */
    public boolean mo8536a() {
        return this.f13543i && this.f13542h == AudioProcessor.f3269a;
    }
}
