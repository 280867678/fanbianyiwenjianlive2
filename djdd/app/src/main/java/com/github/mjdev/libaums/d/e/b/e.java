package com.github.mjdev.libaums.d.e.b;

import com.github.mjdev.libaums.d.e.b.a;
import com.pgl.sys.ces.out.ISdkLite;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: ScsiRead10.java */
/* loaded from: classes.dex */
public class e extends a {
    private static final byte l = 10;
    private static final byte m = 40;

    /* renamed from: h  reason: collision with root package name */
    private int f5184h;

    /* renamed from: i  reason: collision with root package name */
    private int f5185i;

    /* renamed from: j  reason: collision with root package name */
    private int f5186j;

    /* renamed from: k  reason: collision with root package name */
    private short f5187k;

    public e() {
        super(0, a.EnumC0118a.IN, (byte) 0, l);
    }

    /* renamed from: ًٍَُّّْٟٟٟٖٕٜٕٕٕٟٞٚٚٚ٘ٓٚٚٚٞٔٚٚٝٙٝٝٗٞ٘ٝٚٔ  reason: not valid java name and contains not printable characters */
    private static int m4235(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 231121543;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٌٍَُُُِّّّّْْْٟٟٕٜٖٖٝٛٓٔٝٚٞٔٔٓٛٞ٘ٞٓٞ  reason: not valid java name and contains not printable characters */
    private static String m4236(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 12000));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 48514));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 40776));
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
        this.f5184h = i2;
        this.f5185i = i3;
        this.f5186j = i4;
        short s = (short) (i3 / i4);
        if (i3 % i4 == 0) {
            this.f5187k = s;
            return;
        }
        throw new IllegalArgumentException(m4236("⺔뷰鼩ﾑ⺓뷤鼭ﾍ⻀뷠鼱ﾋ⺅뷱齨ﾖ⺓붢鼦ﾐ⺔붢鼩\uffdf⺍뷷鼤ﾋ⺉뷲鼤ﾚ⻀뷭鼮\uffdf⺂뷮鼧ﾜ⺋붢鼻ﾖ\u2e9a뷧").intern());
    }

    public String toString() {
        return m4236("⺳뷡鼻ﾖ⺲뷧鼩ﾛ⻑붲齨ﾤ⺂뷮鼧ﾜ⺋뷃鼬ﾛ⺒뷧鼻ﾌ⻝").intern() + this.f5184h + m4236("⻌붢鼼ﾍ⺁뷬鼻ﾙ⺅뷰鼊ﾆ⺔뷧鼻ￂ").intern() + this.f5185i + m4236("⻌붢鼪ﾓ⺏뷡鼣ﾬ⺉뷸鼭ￂ").intern() + this.f5186j + m4236("⻌붢鼼ﾍ⺁뷬鼻ﾙ⺅뷰鼊ﾓ⺏뷡鼣ﾌ⻝").intern() + ((int) this.f5187k) + m4236("⻌붢鼯ﾚ⺔뷦鼋ﾝ⺗뷆鼩ﾋ⺁뷖鼺ﾞ⺎뷱鼮ﾚ⺒뷎鼭ﾑ⺇뷶鼠ￗ⻉붿").intern() + b() + m4236("⺽").intern();
    }

    public e(int i2, int i3, int i4) {
        super(i3, a.EnumC0118a.IN, (byte) 0, l);
        a(i2, i3, i4);
    }

    @Override // com.github.mjdev.libaums.d.e.b.a
    public void a(ByteBuffer byteBuffer) {
        super.a(byteBuffer);
        byteBuffer.order(ByteOrder.BIG_ENDIAN);
        byteBuffer.put(m);
        byteBuffer.put((byte) 0);
        byteBuffer.putInt(this.f5184h);
        byteBuffer.put((byte) 0);
        byteBuffer.putShort(this.f5187k);
    }
}
