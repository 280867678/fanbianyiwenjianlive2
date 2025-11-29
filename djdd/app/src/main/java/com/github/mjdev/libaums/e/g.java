package com.github.mjdev.libaums.e;

import a.b.a.g0;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;

/* compiled from: UsbFileOutputStream.java */
/* loaded from: classes.dex */
public class g extends OutputStream {

    /* renamed from: a  reason: collision with root package name */
    private e f5208a;

    /* renamed from: b  reason: collision with root package name */
    private long f5209b = 0;

    public g(@g0 e eVar) {
        if (!eVar.t()) {
            this.f5208a = eVar;
            return;
        }
        throw new UnsupportedOperationException(m4262("烡᧵滸ﾹ烝᧪滿ﾰ烁᧲滪ﾊ烀᧕滮ﾍ烑᧧滷\uffdf烗᧧滴ﾑ烛᧲溺ﾝ烑ᦦ滹ﾍ烑᧧滮ﾚ烐ᦦ滵ﾑ炔᧢滳ﾍ烑᧥滮ﾐ烆᧿溻").intern());
    }

    /* renamed from: ًًٌٌٌٍََُُُِْْٖٕٜٕٕٕٟٙٓٚٛٗٞٛٚٛٙٝٛٗٞٞٓٚٝٛ  reason: not valid java name and contains not printable characters */
    private static int m4261(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1284173304);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٌٍٍٍُِّْٖٟٕٟٕٛٙٝٚٚٛٚٔٚٛٓٚ٘ٗٓٙٓٗٗٙ٘ٗٗ  reason: not valid java name and contains not printable characters */
    private static String m4262(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 28852));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 6534));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 28314));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f5208a.setLength(this.f5209b);
        this.f5208a.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        this.f5208a.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i2) throws IOException {
        this.f5208a.b(this.f5209b, ByteBuffer.wrap(new byte[]{(byte) i2}));
        this.f5209b++;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        this.f5208a.b(this.f5209b, ByteBuffer.wrap(bArr));
        this.f5209b += bArr.length;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i2, int i3) throws IOException {
        ByteBuffer wrap = ByteBuffer.wrap(bArr);
        wrap.position(i2);
        wrap.limit(i2 + i3);
        this.f5208a.b(this.f5209b, wrap);
        this.f5209b += i3;
    }
}
