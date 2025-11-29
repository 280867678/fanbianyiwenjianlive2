package com.github.mjdev.libaums.e.i;

import com.github.mjdev.libaums.e.a;
import com.github.mjdev.libaums.e.e;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.IOException;
import java.nio.ByteBuffer;

/* compiled from: FatFile.java */
/* loaded from: classes.dex */
public class h extends a {

    /* renamed from: b  reason: collision with root package name */
    private com.github.mjdev.libaums.d.a f5259b;

    /* renamed from: c  reason: collision with root package name */
    private b f5260c;

    /* renamed from: d  reason: collision with root package name */
    private c f5261d;

    /* renamed from: e  reason: collision with root package name */
    private f f5262e;

    /* renamed from: f  reason: collision with root package name */
    private a f5263f;

    /* renamed from: g  reason: collision with root package name */
    private i f5264g;

    private h(com.github.mjdev.libaums.d.a aVar, b bVar, c cVar, i iVar, f fVar) {
        this.f5259b = aVar;
        this.f5260c = bVar;
        this.f5261d = cVar;
        this.f5264g = iVar;
        this.f5262e = fVar;
    }

    public static h a(i iVar, com.github.mjdev.libaums.d.a aVar, b bVar, c cVar, f fVar) throws IOException {
        return new h(aVar, bVar, cVar, iVar, fVar);
    }

    /* renamed from: ًٌٌٌٌٍٍََُِِِّْٜٕٕٟٟٖٝٙٙ٘ٔٔٔٔٗٛٔٞٙٓٝٗٓٗٛ  reason: not valid java name and contains not printable characters */
    private static int m4279(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1943641000);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًًٍٍََََََُُُِّّّْْْٟٜٟٜٟٟٞٞٞٛٞ٘٘ٓ٘ٛٔ  reason: not valid java name and contains not printable characters */
    private static String m4280(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 884));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 31966));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 15386));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.github.mjdev.libaums.e.e
    public void b(long j2, ByteBuffer byteBuffer) throws IOException {
        a();
        long remaining = byteBuffer.remaining() + j2;
        if (remaining > getLength()) {
            setLength(remaining);
        }
        this.f5264g.i();
        this.f5263f.b(j2, byteBuffer);
    }

    @Override // com.github.mjdev.libaums.e.e
    public e c(String str) throws IOException {
        throw new UnsupportedOperationException(m4280("̠粶㱳ﾌ͔粷㱩\uffdf̕糾㱼ﾖ̘粻㰻").intern());
    }

    @Override // com.github.mjdev.libaums.e.e, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        flush();
    }

    @Override // com.github.mjdev.libaums.e.e
    public void delete() throws IOException {
        a();
        this.f5262e.a(this.f5264g);
        this.f5262e.b();
        this.f5263f.a(0L);
    }

    @Override // com.github.mjdev.libaums.e.e
    public void flush() throws IOException {
        this.f5262e.b();
    }

    @Override // com.github.mjdev.libaums.e.e
    public long getLength() {
        return this.f5264g.c();
    }

    @Override // com.github.mjdev.libaums.e.e
    public String getName() {
        return this.f5264g.d();
    }

    @Override // com.github.mjdev.libaums.e.e
    public e getParent() {
        return this.f5262e;
    }

    @Override // com.github.mjdev.libaums.e.e
    public long r() {
        return this.f5264g.a().c();
    }

    @Override // com.github.mjdev.libaums.e.e
    public void setLength(long j2) throws IOException {
        a();
        this.f5263f.a(j2);
        this.f5264g.a(j2);
    }

    @Override // com.github.mjdev.libaums.e.e
    public void setName(String str) throws IOException {
        this.f5262e.a(this.f5264g, str);
    }

    @Override // com.github.mjdev.libaums.e.e
    public boolean t() {
        return false;
    }

    @Override // com.github.mjdev.libaums.e.e
    public String[] u() {
        throw new UnsupportedOperationException(m4280("̠粶㱳ﾌ͔粷㱩\uffdf̕糾㱼ﾖ̘粻㰻").intern());
    }

    @Override // com.github.mjdev.libaums.e.e
    public boolean v() {
        return false;
    }

    @Override // com.github.mjdev.libaums.e.e
    public e[] w() throws IOException {
        throw new UnsupportedOperationException(m4280("̠粶㱳ﾌ͔粷㱩\uffdf̕糾㱼ﾖ̘粻㰻").intern());
    }

    @Override // com.github.mjdev.libaums.e.e
    public long x() {
        return this.f5264g.a().d();
    }

    @Override // com.github.mjdev.libaums.e.e
    public long y() {
        return this.f5264g.a().a();
    }

    private void a() throws IOException {
        if (this.f5263f == null) {
            this.f5263f = new a(this.f5264g.e(), this.f5259b, this.f5260c, this.f5261d);
        }
    }

    @Override // com.github.mjdev.libaums.e.e
    public void a(long j2, ByteBuffer byteBuffer) throws IOException {
        a();
        this.f5264g.h();
        this.f5263f.a(j2, byteBuffer);
    }

    @Override // com.github.mjdev.libaums.e.e
    public void a(e eVar) throws IOException {
        this.f5262e.a(this.f5264g, eVar);
        this.f5262e = (f) eVar;
    }

    @Override // com.github.mjdev.libaums.e.e
    public e b(String str) throws IOException {
        throw new UnsupportedOperationException(m4280("̠粶㱳ﾌ͔粷㱩\uffdf̕糾㱼ﾖ̘粻㰻").intern());
    }
}
