package d.b.a.q.o;

import a.b.a.g0;
import com.duoduo.ui.widgets.KeyboardListenRelativeLayout;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: ExifOrientationStream.java */
/* loaded from: classes.dex */
public final class g extends FilterInputStream {

    /* renamed from: c  reason: collision with root package name */
    private static final int f6430c = 2;

    /* renamed from: d  reason: collision with root package name */
    private static final byte[] f6431d = {-1, -31, 0, 28, 69, 120, 105, 102, 0, 0, 77, 77, 0, 0, 0, 0, 0, 8, 0, 1, 1, 18, 0, 2, 0, 0, 0, 1, 0};

    /* renamed from: e  reason: collision with root package name */
    private static final int f6432e = f6431d.length;

    /* renamed from: f  reason: collision with root package name */
    private static final int f6433f = f6432e + 2;

    /* renamed from: a  reason: collision with root package name */
    private final byte f6434a;

    /* renamed from: b  reason: collision with root package name */
    private int f6435b;

    public g(InputStream inputStream, int i2) {
        super(inputStream);
        if (i2 < -1 || i2 > 8) {
            throw new IllegalArgumentException("Cannot add invalid orientation: " + i2);
        }
        this.f6434a = (byte) i2;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void mark(int i2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int i2;
        int i3;
        int i4 = this.f6435b;
        if (i4 < 2 || i4 > (i3 = f6433f)) {
            i2 = super.read();
        } else if (i4 == i3) {
            i2 = this.f6434a;
        } else {
            i2 = f6431d[i4 - 2] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT;
        }
        if (i2 != -1) {
            this.f6435b++;
        }
        return i2;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void reset() throws IOException {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j2) throws IOException {
        long skip = super.skip(j2);
        if (skip > 0) {
            this.f6435b = (int) (this.f6435b + skip);
        }
        return skip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(@g0 byte[] bArr, int i2, int i3) throws IOException {
        int i4;
        int i5 = this.f6435b;
        int i6 = f6433f;
        if (i5 > i6) {
            i4 = super.read(bArr, i2, i3);
        } else if (i5 == i6) {
            bArr[i2] = this.f6434a;
            i4 = 1;
        } else if (i5 < 2) {
            i4 = super.read(bArr, i2, 2 - i5);
        } else {
            int min = Math.min(i6 - i5, i3);
            System.arraycopy(f6431d, this.f6435b - 2, bArr, i2, min);
            i4 = min;
        }
        if (i4 > 0) {
            this.f6435b += i4;
        }
        return i4;
    }
}
