package com.github.mjdev.libaums.d.e;

import android.util.Log;
import com.github.mjdev.libaums.d.e.b.a;
import com.github.mjdev.libaums.d.e.b.b;
import com.github.mjdev.libaums.d.e.b.d;
import com.github.mjdev.libaums.d.e.b.e;
import com.github.mjdev.libaums.d.e.b.f;
import com.github.mjdev.libaums.d.e.b.g;
import com.github.mjdev.libaums.d.e.b.i;
import com.github.mjdev.libaums.d.e.b.j;
import com.github.mjdev.libaums.g.c;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* compiled from: ScsiBlockDevice.java */
/* loaded from: classes.dex */
public class a implements com.github.mjdev.libaums.d.a {

    /* renamed from: i  reason: collision with root package name */
    private static final String f5153i = "a";

    /* renamed from: a  reason: collision with root package name */
    private c f5154a;

    /* renamed from: d  reason: collision with root package name */
    private int f5157d;

    /* renamed from: e  reason: collision with root package name */
    private int f5158e;

    /* renamed from: f  reason: collision with root package name */
    private j f5159f = new j();

    /* renamed from: g  reason: collision with root package name */
    private e f5160g = new e();

    /* renamed from: h  reason: collision with root package name */
    private b f5161h = new b();

    /* renamed from: b  reason: collision with root package name */
    private ByteBuffer f5155b = ByteBuffer.allocate(31);

    /* renamed from: c  reason: collision with root package name */
    private ByteBuffer f5156c = ByteBuffer.allocate(13);

    public a(c cVar) {
        this.f5154a = cVar;
    }

    private boolean a(com.github.mjdev.libaums.d.e.b.a aVar, ByteBuffer byteBuffer) throws IOException {
        byte[] array = this.f5155b.array();
        Arrays.fill(array, (byte) 0);
        this.f5155b.clear();
        aVar.a(this.f5155b);
        this.f5155b.clear();
        if (this.f5154a.b(this.f5155b) == array.length) {
            int b2 = aVar.b();
            if (b2 > 0) {
                if (aVar.a() == a.EnumC0118a.IN) {
                    int i2 = 0;
                    do {
                        i2 += this.f5154a.a(byteBuffer);
                    } while (i2 < b2);
                    if (i2 != b2) {
                        throw new IOException(m4223("\ueb97䎮\uf019ﾇ\uebb2䎥\uf01fﾋ\ueba7䎤\uf05cﾜ\uebad䎭\uf011ﾞ\uebac䎤\uf05cﾌ\uebab䎺\uf019\uffdf\uebea").intern() + i2 + m4223("\uebeb䏠\uf013ﾑ\uebe2䎲\uf019ﾌ\uebb2䎯\uf012ﾌ\ueba7䏠\uf008ﾐ\uebe2").intern() + aVar);
                    }
                } else {
                    int i3 = 0;
                    do {
                        i3 += this.f5154a.b(byteBuffer);
                    } while (i3 < b2);
                    if (i3 != b2) {
                        throw new IOException(m4223("\ueb81䎯\uf009ﾓ\ueba6䏠\uf012ﾐ\uebb6䏠\uf00bﾍ\uebab䎴\uf019\uffdf\ueba3䎬\uf010\uffdf\ueba0䎹\uf008ﾚ\uebb1䏺\uf05c").intern() + aVar);
                    }
                }
            }
            this.f5156c.clear();
            if (this.f5154a.a(this.f5156c) == 13) {
                this.f5156c.clear();
                this.f5161h.a(this.f5156c);
                if (this.f5161h.a() != 0) {
                    throw new IOException(m4223("\ueb97䎮\uf00fﾊ\ueba1䎣\uf019ﾌ\uebb1䎦\uf009ﾓ\uebe2䎃\uf00fﾈ\uebe2䎳\uf008ﾞ\uebb6䎵\uf00fￅ\uebe2").intern() + ((int) this.f5161h.a()));
                } else if (this.f5161h.c() == aVar.c()) {
                    return this.f5161h.a() == 0;
                } else {
                    throw new IOException(m4223("\uebb5䎲\uf013ﾑ\ueba5䏠\uf01fﾌ\uebb5䏠\uf008ﾞ\ueba5䏡").intern());
                }
            } else {
                throw new IOException(m4223("\ueb97䎮\uf019ﾇ\uebb2䎥\uf01fﾋ\ueba7䎤\uf05cﾜ\uebad䎭\uf011ﾞ\uebac䎤\uf05cﾌ\uebab䎺\uf019\uffdf\uebb5䎨\uf015ﾓ\ueba7䏠\uf019ﾇ\uebb2䎥\uf01fﾋ\uebab䎮\uf01b\uffdf\ueba1䎳\uf00b").intern());
            }
        } else {
            throw new IOException(m4223("\ueb95䎲\uf015ﾋ\uebab䎮\uf01b\uffdf\ueba3䎬\uf010\uffdf\ueba0䎹\uf008ﾚ\uebb1䏠\uf013ﾑ\uebe2䎣\uf013ﾒ\uebaf䎡\uf012ﾛ\uebe2").intern() + aVar + m4223("\uebe2䎦\uf01dﾖ\uebae䎥\uf018\uffde").intern());
        }
    }

    /* renamed from: ًًٌٌٍٍٍَُِّّٖٕٟٟٜٖٕٕٜٔٝٞٓٚٙٙٓ٘ٓٝٞٔٗ٘ٗٚٛٛ  reason: not valid java name and contains not printable characters */
    private static String m4223(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 60354));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 17344));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 61564));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًٌٍَُُُِّْْْْٜٕٖٕٖٜٖٜٕٕٖ٘ٛٛٓٓٔٝٚٔٞٗٙٛ  reason: not valid java name and contains not printable characters */
    private static int m4224(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1864831321;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.github.mjdev.libaums.d.a
    public synchronized void b(long j2, ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer.remaining() % this.f5157d == 0) {
            this.f5159f.a((int) j2, byteBuffer.remaining(), this.f5157d);
            a(this.f5159f, byteBuffer);
            byteBuffer.position(byteBuffer.limit());
        } else {
            throw new IllegalArgumentException(m4223("\uebb1䎲\uf01f\uffd1\uebb0䎥\uf011ﾞ\uebab䎮\uf015ﾑ\ueba5䏨\uf055\uffdf\uebaf䎵\uf00fﾋ\uebe2䎢\uf019\uffdf\uebaf䎵\uf010ﾋ\uebab䎰\uf010ﾚ\uebe2䎯\uf01a\uffdf\ueba0䎬\uf013ﾜ\ueba9䎓\uf015ﾅ\ueba7䏡").intern());
        }
    }

    @Override // com.github.mjdev.libaums.d.a
    public void init() throws IOException {
        ByteBuffer allocate = ByteBuffer.allocate(36);
        a(new com.github.mjdev.libaums.d.e.b.c((byte) allocate.array().length), allocate);
        allocate.clear();
        d a2 = d.a(allocate);
        String str = f5153i;
        Log.d(str, m4223("\uebab䎮\uf00dﾊ\uebab䎲\uf005\uffdf\uebb0䎥\uf00fﾏ\uebad䎮\uf00fﾚ\uebf8䏠").intern() + a2);
        if (a2.b() == 0 && a2.a() == 0) {
            if (!a(new i(), (ByteBuffer) null)) {
                Log.w(f5153i, m4223("\uebb7䎮\uf015ﾋ\uebe2䎮\uf013ﾋ\uebe2䎲\uf019ﾞ\ueba6䎹\uf05d").intern());
            }
            f fVar = new f();
            allocate.clear();
            a(fVar, allocate);
            allocate.clear();
            g a3 = g.a(allocate);
            this.f5157d = a3.a();
            this.f5158e = a3.b();
            String str2 = f5153i;
            Log.i(str2, m4223("\ueb80䎬\uf013ﾜ\ueba9䏠\uf00fﾖ\uebb8䎥\uf046\uffdf").intern() + this.f5157d);
            String str3 = f5153i;
            Log.i(str3, m4223("\ueb8e䎡\uf00fﾋ\uebe2䎢\uf010ﾐ\ueba1䎫\uf05cﾞ\ueba6䎤\uf00eﾚ\uebb1䎳\uf046\uffdf").intern() + this.f5158e);
            return;
        }
        throw new IOException(m4223("\uebb7䎮\uf00fﾊ\uebb2䎰\uf013ﾍ\uebb6䎥\uf018\uffdf\ueb92䎥\uf00eﾖ\uebb2䎨\uf019ﾍ\ueba3䎬\uf02dﾊ\ueba3䎬\uf015ﾙ\uebab䎥\uf00e\uffdf\uebad䎲\uf05cﾯ\ueba7䎲\uf015ﾏ\uebaa䎥\uf00eﾞ\uebae䎄\uf019ﾉ\uebab䎣\uf019ﾫ\uebbb䎰\uf019").intern());
    }

    @Override // com.github.mjdev.libaums.d.a
    public synchronized void a(long j2, ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer.remaining() % this.f5157d == 0) {
            this.f5160g.a((int) j2, byteBuffer.remaining(), this.f5157d);
            a(this.f5160g, byteBuffer);
            byteBuffer.position(byteBuffer.limit());
        } else {
            throw new IllegalArgumentException(m4223("\ueba6䎥\uf00fﾋ\uebec䎲\uf019ﾒ\ueba3䎩\uf012ﾖ\uebac䎧\uf054ￖ\uebe2䎭\uf009ﾌ\uebb6䏠\uf01eﾚ\uebe2䎭\uf009ﾓ\uebb6䎩\uf00cﾓ\ueba7䏠\uf013ﾙ\uebe2䎢\uf010ﾐ\ueba1䎫\uf02fﾖ\uebb8䎥\uf05d").intern());
        }
    }

    @Override // com.github.mjdev.libaums.d.a
    public int a() {
        return this.f5157d;
    }
}
