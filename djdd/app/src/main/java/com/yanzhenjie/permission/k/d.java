package com.yanzhenjie.permission.k;

import android.os.Build;
import com.pgl.sys.ces.out.ISdkLite;
import com.yanzhenjie.permission.k.h.c;
import com.yanzhenjie.permission.k.h.e;
import com.yanzhenjie.permission.k.h.f;

/* compiled from: Notify.java */
/* loaded from: classes.dex */
public class d implements com.yanzhenjie.permission.k.i.a {

    /* renamed from: b  reason: collision with root package name */
    private static final b f6169b;

    /* renamed from: c  reason: collision with root package name */
    private static final a f6170c;

    /* renamed from: a  reason: collision with root package name */
    private com.yanzhenjie.permission.p.d f6171a;

    /* compiled from: Notify.java */
    /* loaded from: classes.dex */
    public interface a {
        /* renamed from: ًًًًًٌََُُُُِِِّّّْٕٜٟٜٟٟٖٗٓٓٓٙٔٗٞ٘ٞٙٝٞٞ  reason: not valid java name and contains not printable characters */
        private static int m5496(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1187295920;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٌٌٌَََُُِّّّّّْْْٟٖٕٕٜٕٛ٘ٓٝٞٓٗٚٙ٘ٝٗٛ  reason: not valid java name and contains not printable characters */
        private static String m5497(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 46833));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 57726));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 26512));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        f a(com.yanzhenjie.permission.p.d dVar);
    }

    /* compiled from: Notify.java */
    /* loaded from: classes.dex */
    public interface b {
        /* renamed from: ًًًًٍٍََُُِِّْْٟٕٟٖٕٟٜٖٕٕٜٖٖ٘ٙٚٔٗٓٛٛٛٗٚ٘  reason: not valid java name and contains not printable characters */
        private static int m5498(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1249198346);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٌَََُُُُِْْٖٜٕٖٟٕٝٗٚٞٔٚٓٝٓٞٚٓ٘ٙ٘ٗٝٔٞٚ  reason: not valid java name and contains not printable characters */
        private static String m5499(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 57753));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 65345));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 32547));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        g a(com.yanzhenjie.permission.p.d dVar);
    }

    static {
        if (Build.VERSION.SDK_INT >= 26) {
            f6169b = new f();
        } else {
            f6169b = new c();
        }
        if (Build.VERSION.SDK_INT >= 18) {
            f6170c = new e();
        } else {
            f6170c = new c();
        }
    }

    public d(com.yanzhenjie.permission.p.d dVar) {
        this.f6171a = dVar;
    }

    /* renamed from: ًًٌٍَُِِّّّّٜٕٕٕٕٜٟٕٖٜٜٜ٘ٛٝٛٓٝ٘ٔٓٙٛٞٔ٘٘٘  reason: not valid java name and contains not printable characters */
    private static String m5494(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 15151));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 59913));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 7517));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٍِِِِِّّّْٟٕٕٟٜٜٟٕٕٚٗٔ٘ٝٓٞ٘ٞٔٛ٘٘ٛٝ٘ٝ  reason: not valid java name and contains not printable characters */
    private static int m5495(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1776973763);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.yanzhenjie.permission.k.i.a
    public g a() {
        return f6169b.a(this.f6171a);
    }

    @Override // com.yanzhenjie.permission.k.i.a
    public f b() {
        return f6170c.a(this.f6171a);
    }
}
