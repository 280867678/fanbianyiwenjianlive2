package com.github.mjdev.libaums.d.e.b;

import com.github.mjdev.libaums.d.e.b.a;
import com.pgl.sys.ces.out.ISdkLite;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: ScsiWrite10.java */
/* loaded from: classes.dex */
public class j extends a {
    private static final byte l = 10;
    private static final byte m = 42;

    /* renamed from: h  reason: collision with root package name */
    private int f5198h;

    /* renamed from: i  reason: collision with root package name */
    private int f5199i;

    /* renamed from: j  reason: collision with root package name */
    private int f5200j;

    /* renamed from: k  reason: collision with root package name */
    private short f5201k;

    public j() {
        super(0, a.EnumC0118a.OUT, (byte) 0, l);
    }

    /* renamed from: ًًًًًٌُُُّّّْْٟٖٖٕٜٜٜٜٙ٘ٓٝٛٙٓٞ٘ٔٗٞٔٔٔٓٝ٘  reason: not valid java name and contains not printable characters */
    private static int m4245(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1064739326);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٍََُِْٕٖٕٜٖٟٕٟٕٖٝ٘٘ٝٚٔٚٔٝٗٚٚ٘ٚٞٙٓٚٞٚ  reason: not valid java name and contains not printable characters */
    private static String m4246(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 15788));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 14470));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 7579));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public void a(int i2, int i3, int i4) {
        this.f5164b = i3;
        this.f5198h = i2;
        this.f5199i = i3;
        this.f5200j = i4;
        short s = (short) (i3 / i4);
        if (i3 % i4 == 0) {
            this.f5201k = s;
            return;
        }
        throw new IllegalArgumentException(m4246("㷘㣴\u1dfaﾑ㷟㣠᷾ﾍ㶌㣤ᷢﾋ㷉㣵ᶻﾖ㷟㢦\u1df5ﾐ㷘㢦\u1dfa\uffdf㷁㣳\u1df7ﾋ㷅㣶\u1df7ﾚ㶌㣩᷽\uffdf㷎㣪\u1df4ﾜ㷇㢦\u1de8ﾖ㷖㣣").intern());
    }

    public String toString() {
        return m4246("㷿㣥\u1de8ﾖ㷻㣴\u1df2ﾋ㷉㢷ᶫ\uffdf㷷㣤\u1df7ﾐ㷏㣭ᷚﾛ㷈㣴᷾ﾌ㷟㢻").intern() + this.f5198h + m4246("㶀㢦\u1defﾍ㷍㣨\u1de8ﾙ㷉㣴ᷙﾆ㷘㣣\u1de8ￂ").intern() + this.f5199i + m4246("㶀㢦\u1df9ﾓ㷃㣥\u1df0ﾬ㷅㣼᷾ￂ").intern() + this.f5200j + m4246("㶀㢦\u1defﾍ㷍㣨\u1de8ﾙ㷉㣴ᷙﾓ㷃㣥\u1df0ﾌ㶑").intern() + ((int) this.f5201k) + m4246("㶀㢦᷼ﾚ㷘㣢ᷘﾝ㷛㣂\u1dfaﾋ㷍㣒\u1de9ﾞ㷂㣵᷽ﾚ㷞㣊᷾ﾑ㷋㣲\u1df3ￗ㶅㢻").intern() + b() + m4246("㷱").intern();
    }

    public j(int i2, int i3, int i4) {
        super(i3, a.EnumC0118a.OUT, (byte) 0, l);
        a(i2, i3, i4);
    }

    @Override // com.github.mjdev.libaums.d.e.b.a
    public void a(ByteBuffer byteBuffer) {
        super.a(byteBuffer);
        byteBuffer.order(ByteOrder.BIG_ENDIAN);
        byteBuffer.put(m);
        byteBuffer.put((byte) 0);
        byteBuffer.putInt(this.f5198h);
        byteBuffer.put((byte) 0);
        byteBuffer.putShort(this.f5201k);
    }
}
