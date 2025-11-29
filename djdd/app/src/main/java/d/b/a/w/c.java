package d.b.a.w;

import a.b.a.g0;
import a.b.a.h0;
import android.text.TextUtils;
import android.util.Log;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: ContentLengthInputStream.java */
/* loaded from: classes.dex */
public final class c extends FilterInputStream {

    /* renamed from: c  reason: collision with root package name */
    private static final String f7264c = "ContentLengthStream";

    /* renamed from: d  reason: collision with root package name */
    private static final int f7265d = -1;

    /* renamed from: a  reason: collision with root package name */
    private final long f7266a;

    /* renamed from: b  reason: collision with root package name */
    private int f7267b;

    private c(@g0 InputStream inputStream, long j2) {
        super(inputStream);
        this.f7266a = j2;
    }

    @g0
    public static InputStream a(@g0 InputStream inputStream, @h0 String str) {
        return a(inputStream, e(str));
    }

    private int d(int i2) throws IOException {
        if (i2 >= 0) {
            this.f7267b += i2;
        } else if (this.f7266a - this.f7267b > 0) {
            throw new IOException("Failed to read all expected data, expected: " + this.f7266a + ", but read: " + this.f7267b);
        }
        return i2;
    }

    private static int e(@h0 String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return Integer.parseInt(str);
            } catch (NumberFormatException e2) {
                if (Log.isLoggable(f7264c, 3)) {
                    Log.d(f7264c, "failed to parse content length header: " + str, e2);
                }
            }
        }
        return -1;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() throws IOException {
        return (int) Math.max(this.f7266a - this.f7267b, ((FilterInputStream) this).in.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() throws IOException {
        int read;
        read = super.read();
        d(read >= 0 ? 1 : -1);
        return read;
    }

    @g0
    public static InputStream a(@g0 InputStream inputStream, long j2) {
        return new c(inputStream, j2);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i2, int i3) throws IOException {
        return d(super.read(bArr, i2, i3));
    }
}
