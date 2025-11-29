package com.github.mjdev.libaums.e;

import a.b.a.g0;
import a.b.a.h0;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.Closeable;
import java.io.IOException;
import java.nio.ByteBuffer;

/* compiled from: UsbFile.java */
/* loaded from: classes.dex */
public interface e extends Closeable {
    public static final String separator = "/";

    /* renamed from: ٌٌٍٍَََُِِْْْٕٕٟٟٜٗٗٔٚٓ٘ٔ٘ٗٝٙٝٗٗٓٞٞٚٞٝٞٞ  reason: not valid java name and contains not printable characters */
    private static String m4257(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 13452));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 23417));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 16810));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٍٍَُّّّٖٖٜٕٕٜٜٖٜٕٖٙٙٓٛٔٔٓٗٛٝٝٞٓ٘ٞ٘ٝٚٛ٘  reason: not valid java name and contains not printable characters */
    private static int m4258(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1290567782;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    void a(long j2, ByteBuffer byteBuffer) throws IOException;

    void a(e eVar) throws IOException;

    e b(String str) throws IOException;

    void b(long j2, ByteBuffer byteBuffer) throws IOException;

    e c(String str) throws IOException;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close() throws IOException;

    @h0
    e d(@g0 String str) throws IOException;

    void delete() throws IOException;

    void flush() throws IOException;

    long getLength();

    String getName();

    e getParent();

    long r();

    String s();

    void setLength(long j2) throws IOException;

    void setName(String str) throws IOException;

    boolean t();

    String[] u() throws IOException;

    boolean v();

    e[] w() throws IOException;

    long x();

    long y();
}
