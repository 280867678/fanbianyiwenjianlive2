package com.github.mjdev.libaums.d;

import com.pgl.sys.ces.out.ISdkLite;
import java.io.IOException;
import java.nio.ByteBuffer;

/* compiled from: ByteBlockDevice.java */
/* loaded from: classes.dex */
public class c implements a {

    /* renamed from: d  reason: collision with root package name */
    private static final String f5146d = "c";

    /* renamed from: a  reason: collision with root package name */
    private a f5147a;

    /* renamed from: b  reason: collision with root package name */
    private int f5148b;

    /* renamed from: c  reason: collision with root package name */
    private int f5149c;

    public c(a aVar, int i2) {
        this.f5147a = aVar;
        this.f5149c = aVar.a();
        this.f5148b = i2;
    }

    /* renamed from: ًٌٌٌٌٍٍُِِّّّْْٕٕٖٟٜٖٙٚٛٚٔٓ٘ٞٝ٘ٚ٘ٞٛٛٛٚٔٗ  reason: not valid java name and contains not printable characters */
    private static int m4219(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 374286649;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٍٍٍٍََُُِِّْْْٕٖٖٕٟٟٕٖٟٖٝٚٗٙٗٝٓٔٙٗٔٚٙ  reason: not valid java name and contains not printable characters */
    private static String m4220(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 63105));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 60035));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 18527));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.github.mjdev.libaums.d.a
    public void a(long j2, ByteBuffer byteBuffer) throws IOException {
        ByteBuffer byteBuffer2;
        int i2 = this.f5149c;
        long j3 = (j2 / i2) + this.f5148b;
        if (j2 % i2 != 0) {
            ByteBuffer allocate = ByteBuffer.allocate(i2);
            this.f5147a.a(j3, allocate);
            allocate.clear();
            allocate.position((int) (j2 % this.f5149c));
            allocate.limit(allocate.position() + Math.min(byteBuffer.remaining(), allocate.remaining()));
            byteBuffer.put(allocate);
            j3++;
        }
        if (byteBuffer.remaining() > 0) {
            int remaining = byteBuffer.remaining();
            int i3 = this.f5149c;
            if (remaining % i3 != 0) {
                int remaining2 = (i3 - (byteBuffer.remaining() % this.f5149c)) + byteBuffer.remaining();
                byteBuffer2 = ByteBuffer.allocate(remaining2);
                byteBuffer2.limit(remaining2);
            } else {
                byteBuffer2 = byteBuffer;
            }
            this.f5147a.a(j3, byteBuffer2);
            if (byteBuffer.remaining() % this.f5149c != 0) {
                System.arraycopy(byteBuffer2.array(), 0, byteBuffer.array(), byteBuffer.position(), byteBuffer.remaining());
            }
            byteBuffer.position(byteBuffer.limit());
        }
    }

    @Override // com.github.mjdev.libaums.d.a
    public void b(long j2, ByteBuffer byteBuffer) throws IOException {
        ByteBuffer byteBuffer2;
        int i2 = this.f5149c;
        long j3 = (j2 / i2) + this.f5148b;
        if (j2 % i2 != 0) {
            ByteBuffer allocate = ByteBuffer.allocate(i2);
            this.f5147a.a(j3, allocate);
            allocate.clear();
            allocate.position((int) (j2 % this.f5149c));
            int min = Math.min(allocate.remaining(), byteBuffer.remaining());
            allocate.put(byteBuffer.array(), byteBuffer.position(), min);
            byteBuffer.position(byteBuffer.position() + min);
            allocate.clear();
            this.f5147a.b(j3, allocate);
            j3++;
        }
        if (byteBuffer.remaining() > 0) {
            int remaining = byteBuffer.remaining();
            int i3 = this.f5149c;
            if (remaining % i3 != 0) {
                int remaining2 = (i3 - (byteBuffer.remaining() % this.f5149c)) + byteBuffer.remaining();
                byteBuffer2 = ByteBuffer.allocate(remaining2);
                byteBuffer2.limit(remaining2);
                System.arraycopy(byteBuffer.array(), byteBuffer.position(), byteBuffer2.array(), 0, byteBuffer.remaining());
                byteBuffer.position(byteBuffer.limit());
            } else {
                byteBuffer2 = byteBuffer;
            }
            this.f5147a.b(j3, byteBuffer2);
        }
    }

    @Override // com.github.mjdev.libaums.d.a
    public void init() throws IOException {
        this.f5147a.init();
    }

    public c(a aVar) {
        this(aVar, 0);
    }

    @Override // com.github.mjdev.libaums.d.a
    public int a() {
        return this.f5147a.a();
    }
}
