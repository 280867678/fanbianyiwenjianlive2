package com.github.mjdev.libaums.d.d;

import com.pgl.sys.ces.out.ISdkLite;
import e.a.a.c.b;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;

/* compiled from: FileBlockDeviceDriver.java */
/* loaded from: classes.dex */
public class a implements com.github.mjdev.libaums.d.a {

    /* renamed from: a  reason: collision with root package name */
    private RandomAccessFile f5150a;

    /* renamed from: b  reason: collision with root package name */
    private int f5151b;

    /* renamed from: c  reason: collision with root package name */
    private int f5152c;

    public a(File file, int i2, int i3) throws FileNotFoundException {
        this.f5150a = new RandomAccessFile(file, m4221("ꅨ횊").intern());
        this.f5151b = i2;
        this.f5152c = i3;
    }

    /* renamed from: ًًٌٌٍٍٍٍُِّْْْٕٖٟٕٜٜٟٟٜٖٚٓ٘ٚٙٞٓٔٓٞ٘ٔٛٚٛٙ  reason: not valid java name and contains not printable characters */
    private static String m4221(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 41242));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 55037));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 20830));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًٌٌٌٌََُِِِِّْْْٕٜٟٝٓٝٙٙٔٚٞ٘ٞٙٙٗٙٚٛٗٛ  reason: not valid java name and contains not printable characters */
    private static int m4222(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1705821677);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.github.mjdev.libaums.d.a
    public void a(long j2, ByteBuffer byteBuffer) throws IOException {
        this.f5150a.seek((j2 * this.f5151b) + this.f5152c);
        byteBuffer.position(byteBuffer.position() + this.f5150a.read(byteBuffer.array(), byteBuffer.position(), byteBuffer.remaining()));
    }

    @Override // com.github.mjdev.libaums.d.a
    public void b(long j2, ByteBuffer byteBuffer) throws IOException {
        this.f5150a.seek((j2 * this.f5151b) + this.f5152c);
        this.f5150a.write(byteBuffer.array(), byteBuffer.position(), byteBuffer.remaining());
        byteBuffer.position(byteBuffer.limit());
    }

    @Override // com.github.mjdev.libaums.d.a
    public void init() throws IOException {
    }

    @Override // com.github.mjdev.libaums.d.a
    public int a() {
        return this.f5151b;
    }

    public a(File file, int i2) throws FileNotFoundException {
        this(file, (int) b.FILTER_TYPE_OVERLAPPING, i2);
    }

    public a(File file) throws FileNotFoundException {
        this(file, (int) b.FILTER_TYPE_OVERLAPPING, 0);
    }

    public a(URL url, int i2, int i3) throws IOException {
        this.f5152c = i3;
        ReadableByteChannel newChannel = Channels.newChannel(url.openStream());
        File createTempFile = File.createTempFile(m4221("ꅸ횑儱ﾜꅱ횙儻ﾉꅳ횞儻").intern(), m4221("ꅸ횔儰").intern());
        new FileOutputStream(createTempFile).getChannel().transferFrom(newChannel, 0L, Long.MAX_VALUE);
        this.f5150a = new RandomAccessFile(createTempFile, m4221("ꅨ횊").intern());
        this.f5151b = i2;
    }

    public a(URL url, int i2) throws IOException {
        this(url, (int) b.FILTER_TYPE_OVERLAPPING, i2);
    }

    public a(URL url) throws IOException {
        this(url, (int) b.FILTER_TYPE_OVERLAPPING, 0);
    }
}
