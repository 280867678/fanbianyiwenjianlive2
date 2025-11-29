package com.yanzhenjie.permission.o;

import android.os.Build;
import com.pgl.sys.ces.out.ISdkLite;
import com.yanzhenjie.permission.o.b.c;
import com.yanzhenjie.permission.o.b.e;
import com.yanzhenjie.permission.o.b.f;
import com.yanzhenjie.permission.p.d;

/* compiled from: Setting.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: b  reason: collision with root package name */
    private static final AbstractC0160a f6213b;

    /* renamed from: a  reason: collision with root package name */
    private d f6214a;

    /* compiled from: Setting.java */
    /* renamed from: com.yanzhenjie.permission.o.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0160a {
        /* renamed from: ًًٌٍٍٍَََُِِّّْٖٜٕٕٕٗٔٙٚٙٛٞٙٞٚٛٔ٘ٛٛٙٝٚ٘ٔ  reason: not valid java name and contains not printable characters */
        private static String m5576(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 7828));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 2623));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 5098));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٌٍََََُِّّْْْٟٟٜٜٟٞٚٛ٘ٓٗٔٔٛٗٚٙٗ٘ٞ٘ٙٓ  reason: not valid java name and contains not printable characters */
        private static int m5577(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 253392749;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        f a(d dVar);
    }

    static {
        if (Build.VERSION.SDK_INT >= 23) {
            f6213b = new e();
        } else {
            f6213b = new c();
        }
    }

    public a(d dVar) {
        this.f6214a = dVar;
    }

    /* renamed from: ًٌٌٌٍٍٍَََََُِٜٜٕٜٜٕٖٖٗٞٝٙٛ٘ٚٗٔٓٞ٘ٗٚٗٗٗٝ  reason: not valid java name and contains not printable characters */
    private static int m5574(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1071890042);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٌٌٌٍٍٍُُّّْْْٕٟٜٜٕٖٕٜٛٙٛٛٚٓٔٚٓٛٚٞٔٛ٘  reason: not valid java name and contains not printable characters */
    private static String m5575(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 21173));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 42136));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 9889));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public f a() {
        return f6213b.a(this.f6214a);
    }
}
