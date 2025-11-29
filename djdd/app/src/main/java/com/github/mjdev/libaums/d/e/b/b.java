package com.github.mjdev.libaums.d.e.b;

import android.util.Log;
import com.pgl.sys.ces.out.ISdkLite;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: CommandStatusWrapper.java */
/* loaded from: classes.dex */
public class b {
    public static final int COMMAND_FAILED = 1;
    public static final int COMMAND_PASSED = 0;
    public static final int PHASE_ERROR = 2;
    public static final int SIZE = 13;

    /* renamed from: e  reason: collision with root package name */
    private static final String f5170e = "b";

    /* renamed from: f  reason: collision with root package name */
    private static final int f5171f = 1396855637;

    /* renamed from: a  reason: collision with root package name */
    private int f5172a;

    /* renamed from: b  reason: collision with root package name */
    private int f5173b;

    /* renamed from: c  reason: collision with root package name */
    private int f5174c;

    /* renamed from: d  reason: collision with root package name */
    private byte f5175d;

    /* renamed from: ٍَََُُِِِّّْْْْٕٖٖٖٜٖٟٜٚٞٞ٘ٞٙٝٔٚٗ٘ٓٚٛٗٗٙ  reason: not valid java name and contains not printable characters */
    private static String m4229(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 40383));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 6053));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 16259));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٍّّْٖٟٜٖٟٖٕٕٞٙٝٛٗٝ٘ٞ٘ٓٙٚٗٝٔٚٓٓ٘ٚ٘ٝٚٚ  reason: not valid java name and contains not printable characters */
    private static int m4230(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1316289625;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public void a(ByteBuffer byteBuffer) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        this.f5172a = byteBuffer.getInt();
        if (this.f5172a != f5171f) {
            String str = f5170e;
            Log.e(str, m4229("鷊់㿦ﾇ鷏ៀ㿠ﾋ鷚េ㾣ﾛ鷼៶㿔ﾬ鷖ែ㿭ﾞ鷋័㿱ﾚ鶟").intern() + this.f5172a);
        }
        this.f5173b = byteBuffer.getInt();
        this.f5174c = byteBuffer.getInt();
        this.f5175d = byteBuffer.get();
    }

    public int b() {
        return this.f5174c;
    }

    public int c() {
        return this.f5173b;
    }

    public byte a() {
        return this.f5175d;
    }
}
