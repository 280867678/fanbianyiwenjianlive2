package com.yanzhenjie.permission;

import android.os.Build;
import com.pgl.sys.ces.out.ISdkLite;
import com.yanzhenjie.permission.m.e;
import com.yanzhenjie.permission.m.f;
import com.yanzhenjie.permission.n.g;
import com.yanzhenjie.permission.p.d;

/* compiled from: Boot.java */
/* loaded from: classes.dex */
public class c implements com.yanzhenjie.permission.l.a {

    /* renamed from: b  reason: collision with root package name */
    private static final a f6129b;

    /* renamed from: c  reason: collision with root package name */
    private static final b f6130c;

    /* renamed from: a  reason: collision with root package name */
    private d f6131a;

    /* compiled from: Boot.java */
    /* loaded from: classes.dex */
    public interface a {
        /* renamed from: ًًًًٌٍٍََُُُُِِّّْْٟٖٖٖٟٗٞٝٙٓٓٙٗٞٝٛٗٝٓٗ٘  reason: not valid java name and contains not printable characters */
        private static int m5386(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 609575830;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٌٍٍٍٍَُِِِِْٖٟٖٜٖٖٖٟٟٗٓٗٛٛٓٝٓ٘٘ٚٓٙٓٛ٘  reason: not valid java name and contains not printable characters */
        private static String m5387(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 51038));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 59107));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 28046));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        com.yanzhenjie.permission.j.b a(d dVar);
    }

    /* compiled from: Boot.java */
    /* loaded from: classes.dex */
    public interface b {
        /* renamed from: ًٌٌٍََُِِِّّْْْْْْٖٕٖٕٖٜٟٖٕٟٕٕٝٞ٘٘ٙٚٛٛٔٝ  reason: not valid java name and contains not printable characters */
        private static String m5388(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 12085));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 64982));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 5531));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٍٍٍََُُِِِِْٜٖٜٖٜٜٔٓٗٗ٘ٓٞٞٝٞٗ٘ٓٝٗٛٚٗٓٔ  reason: not valid java name and contains not printable characters */
        private static int m5389(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1943600300);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        f a(d dVar);
    }

    static {
        if (Build.VERSION.SDK_INT >= 26) {
            f6129b = new com.yanzhenjie.permission.j.f();
        } else {
            f6129b = new com.yanzhenjie.permission.j.d();
        }
        if (Build.VERSION.SDK_INT >= 23) {
            f6130c = new e();
        } else {
            f6130c = new com.yanzhenjie.permission.m.c();
        }
    }

    public c(d dVar) {
        this.f6131a = dVar;
    }

    /* renamed from: ٌَََُُّّّْْٕٜٕٟٜٜٜٟٟٟٖٜٔٚ٘ٞٚٝٝٝ٘ٗٞٔٙٔٗ٘ٗ  reason: not valid java name and contains not printable characters */
    private static String m5384(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 3464));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 11437));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 21435));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٍٍٍَُُِّّّْْْٕٕٜٕٜٜ٘ٔٓٝٚٞٝٞٔٞٔٗٙٞٝٞٗٚٞ  reason: not valid java name and contains not printable characters */
    private static int m5385(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1525847225;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.yanzhenjie.permission.l.a
    public com.yanzhenjie.permission.o.a a() {
        return new com.yanzhenjie.permission.o.a(this.f6131a);
    }

    @Override // com.yanzhenjie.permission.l.a
    public f b() {
        return f6130c.a(this.f6131a);
    }

    @Override // com.yanzhenjie.permission.l.a
    public com.yanzhenjie.permission.k.i.a c() {
        return new com.yanzhenjie.permission.k.d(this.f6131a);
    }

    @Override // com.yanzhenjie.permission.l.a
    public com.yanzhenjie.permission.n.h.a d() {
        return new g(this.f6131a);
    }

    @Override // com.yanzhenjie.permission.l.a
    public com.yanzhenjie.permission.j.b e() {
        return f6129b.a(this.f6131a);
    }
}
