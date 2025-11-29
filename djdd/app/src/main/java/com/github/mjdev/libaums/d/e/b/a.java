package com.github.mjdev.libaums.d.e.b;

import com.pgl.sys.ces.out.ISdkLite;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: CommandBlockWrapper.java */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: g  reason: collision with root package name */
    private static final int f5162g = 1128420181;

    /* renamed from: a  reason: collision with root package name */
    private int f5163a;

    /* renamed from: b  reason: collision with root package name */
    protected int f5164b;

    /* renamed from: c  reason: collision with root package name */
    private byte f5165c;

    /* renamed from: d  reason: collision with root package name */
    private byte f5166d;

    /* renamed from: e  reason: collision with root package name */
    private byte f5167e;

    /* renamed from: f  reason: collision with root package name */
    private EnumC0118a f5168f;

    /* compiled from: CommandBlockWrapper.java */
    /* renamed from: com.github.mjdev.libaums.d.e.b.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public enum EnumC0118a {
        IN,
        OUT,
        NONE;

        /* renamed from: ًًٍٍُُُُِِْْْْٕٕٖٟٕٕٜٝٓٙٛٙٚٚٚٗٞٗٓٞٝ٘ٙٔٚٓ  reason: not valid java name and contains not printable characters */
        private static int m4227(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-37899601);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٍٍََُُِِّّّْْْٜٖٖٕٕٖٔٓ٘ٙ٘ٙٚٗٞٝٓٓٗٓٓ٘٘  reason: not valid java name and contains not printable characters */
        private static String m4228(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 57168));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 53661));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 15907));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public a(int i2, EnumC0118a aVar, byte b2, byte b3) {
        this.f5164b = i2;
        this.f5168f = aVar;
        if (aVar == EnumC0118a.IN) {
            this.f5165c = Byte.MIN_VALUE;
        }
        this.f5166d = b2;
        this.f5167e = b3;
    }

    /* renamed from: ًًًًٌٌٌٌٍََُّْْٖٖٕٕٕٟٜٟٝٗٝٔٔٗٚٗٓٚٓٗٚٓٓ٘٘  reason: not valid java name and contains not printable characters */
    private static String m4225(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 63056));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 5035));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 13199));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٍَََََََُّّّْٟٜٕٖٕٛ٘ٔٚٗٛٙٔٚٔٝٗٙٝٗٚٔٚٔٚ  reason: not valid java name and contains not printable characters */
    private static int m4226(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1269093177);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public void a(ByteBuffer byteBuffer) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        byteBuffer.putInt(f5162g);
        byteBuffer.putInt(this.f5163a);
        byteBuffer.putInt(this.f5164b);
        byteBuffer.put(this.f5165c);
        byteBuffer.put(this.f5166d);
        byteBuffer.put(this.f5167e);
    }

    public int b() {
        return this.f5164b;
    }

    public int c() {
        return this.f5163a;
    }

    public void a(int i2) {
        this.f5163a = i2;
    }

    public EnumC0118a a() {
        return this.f5168f;
    }
}
