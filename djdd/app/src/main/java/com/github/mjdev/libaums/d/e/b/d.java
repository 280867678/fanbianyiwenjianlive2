package com.github.mjdev.libaums.d.e.b;

import com.pgl.sys.ces.out.ISdkLite;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: ScsiInquiryResponse.java */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private byte f5179a;

    /* renamed from: b  reason: collision with root package name */
    private byte f5180b;

    /* renamed from: c  reason: collision with root package name */
    boolean f5181c;

    /* renamed from: d  reason: collision with root package name */
    byte f5182d;

    /* renamed from: e  reason: collision with root package name */
    byte f5183e;

    private d() {
    }

    public static d a(ByteBuffer byteBuffer) {
        d dVar = new d();
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        byte b2 = byteBuffer.get();
        dVar.f5179a = (byte) (b2 & (-32));
        dVar.f5180b = (byte) (b2 & 31);
        dVar.f5181c = byteBuffer.get() == 128;
        dVar.f5182d = byteBuffer.get();
        dVar.f5183e = (byte) (byteBuffer.get() & 7);
        return dVar;
    }

    /* renamed from: ًٌٌٌٍٍٍٍَِِْٜٖٖٖٟٕٜٟٔٝٚٚٚٔ٘ٛٞٔٛٚٔ٘٘ٝٙ٘ٔٞ  reason: not valid java name and contains not printable characters */
    private static String m4233(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 15434));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 38312));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 62680));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٍٍٍَََََُُِّّْٕٟٟٛٚٛٓٗٔٝٞٞٓٛٞٗٝٓٝٝٞٓٛ  reason: not valid java name and contains not printable characters */
    private static int m4234(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 310701275;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public byte b() {
        return this.f5179a;
    }

    public byte c() {
        return this.f5183e;
    }

    public byte d() {
        return this.f5182d;
    }

    public boolean e() {
        return this.f5181c;
    }

    public String toString() {
        return m4233("㰙闋\uf4abﾖ㰃闆\uf4a9ﾊ㰣闚\uf4a1ﾭ㰯闛\uf4a8ﾐ㰤闛\uf4bd\uffdf㰑闘\uf4bdﾍ㰣闘\uf4b0ﾚ㰸闉\uf4b4ﾮ㰿闉\uf4b4ﾖ㰬闁\uf4bdﾍ㱷").intern() + ((int) this.f5179a) + m4233("㱦閈\uf4a8ﾚ㰸闁\uf4a8ﾗ㰯闚\uf4b9ﾓ㰎闍\uf4aeﾖ㰩闍\uf48cﾆ㰺闍\uf4e5").intern() + ((int) this.f5180b) + m4233("㱦閈\uf4aaﾚ㰧闇\uf4aeﾞ㰨闄\uf4bdﾲ㰯闌\uf4b1ﾞ㱷").intern() + this.f5181c + m4233("㱦閈\uf4abﾏ㰩闾\uf4bdﾍ㰹闁\uf4b7ﾑ㱷").intern() + ((int) this.f5182d) + m4233("㱦閈\uf4aaﾚ㰹闘\uf4b7ﾑ㰹闍\uf49cﾞ㰾闉\uf49eﾐ㰸闅\uf4b9ﾋ㱷").intern() + ((int) this.f5183e) + m4233("㰗").intern();
    }

    public byte a() {
        return this.f5180b;
    }
}
