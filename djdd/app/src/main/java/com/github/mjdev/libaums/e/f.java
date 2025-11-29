package com.github.mjdev.libaums.e;

import android.util.Log;
import com.pgl.sys.ces.out.ISdkLite;
import e.a.a.c.b;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* compiled from: UsbFileInputStream.java */
/* loaded from: classes.dex */
public class f extends InputStream {

    /* renamed from: c  reason: collision with root package name */
    private static final String f5205c = f.class.getSimpleName();

    /* renamed from: a  reason: collision with root package name */
    private e f5206a;

    /* renamed from: b  reason: collision with root package name */
    private long f5207b = 0;

    public f(e eVar) {
        if (!eVar.t()) {
            this.f5206a = eVar;
            return;
        }
        throw new UnsupportedOperationException(m4259("䑈ኩ螞ﾹ䑴\u12b6螙ﾶ䑳ኪ螉ﾋ䑎ኮ螎ﾚ䑼\u12b7蟜ﾜ䑼ኴ螒ﾐ䑩ዺ螞ﾚ䐽ኹ螎ﾚ䑼ኮ螙ﾛ䐽ኵ螒\uffdf䑹ኳ螎ﾚ䑾ኮ螓ﾍ䑤ዻ").intern());
    }

    /* renamed from: ٌٌٌٍٍٍَََُُُُِّٟٟٟٖٔٙٞٙٙٗٚٓٙٔٛٔٙٚٓٔٔٛٝٚٙ  reason: not valid java name and contains not printable characters */
    private static String m4259(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 17437));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 4826));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 34812));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًََُُِِِّّّْْْٖٜٟٟٕٕٟٜٜٜٛٞٞٔٓٓٓٛٞ٘ٚٗٚٚ  reason: not valid java name and contains not printable characters */
    private static int m4260(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1317447122);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        Log.d(f5205c, m4259("䑼ኬ螝ﾖ䑱ኻ螞ﾓ䑸").intern());
        return 0;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f5206a.close();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.f5207b >= this.f5206a.getLength()) {
            return -1;
        }
        ByteBuffer allocate = ByteBuffer.allocate(b.FILTER_TYPE_OVERLAPPING);
        allocate.limit(1);
        this.f5206a.a(this.f5207b, allocate);
        this.f5207b++;
        allocate.flip();
        return allocate.get();
    }

    @Override // java.io.InputStream
    public long skip(long j2) throws IOException {
        long min = Math.min(j2, this.f5206a.getLength() - this.f5207b);
        this.f5207b += min;
        return min;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        if (this.f5207b >= this.f5206a.getLength()) {
            return -1;
        }
        long min = Math.min(bArr.length, this.f5206a.getLength() - this.f5207b);
        ByteBuffer wrap = ByteBuffer.wrap(bArr);
        int i2 = (int) min;
        wrap.limit(i2);
        this.f5206a.a(this.f5207b, wrap);
        this.f5207b += min;
        return i2;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i2, int i3) throws IOException {
        if (this.f5207b >= this.f5206a.getLength()) {
            return -1;
        }
        long min = Math.min(i3, this.f5206a.getLength() - this.f5207b);
        ByteBuffer wrap = ByteBuffer.wrap(bArr);
        wrap.position(i2);
        int i4 = (int) min;
        wrap.limit(i2 + i4);
        this.f5206a.a(this.f5207b, wrap);
        this.f5207b += min;
        return i4;
    }
}
