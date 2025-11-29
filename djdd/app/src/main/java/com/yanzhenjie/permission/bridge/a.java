package com.yanzhenjie.permission.bridge;

import com.pgl.sys.ces.out.ISdkLite;
import com.yanzhenjie.permission.p.d;

/* compiled from: BridgeRequest.java */
/* loaded from: classes.dex */
public final class a {
    public static final int TYPE_ALERT_WINDOW = 5;
    public static final int TYPE_APP_DETAILS = 1;
    public static final int TYPE_INSTALL = 3;
    public static final int TYPE_NOTIFY = 6;
    public static final int TYPE_NOTIFY_LISTENER = 7;
    public static final int TYPE_OVERLAY = 4;
    public static final int TYPE_PERMISSION = 2;
    public static final int TYPE_WRITE_SETTING = 8;

    /* renamed from: a  reason: collision with root package name */
    private final d f6117a;

    /* renamed from: b  reason: collision with root package name */
    private int f6118b;

    /* renamed from: c  reason: collision with root package name */
    private AbstractC0153a f6119c;

    /* renamed from: d  reason: collision with root package name */
    private String[] f6120d;

    /* compiled from: BridgeRequest.java */
    /* renamed from: com.yanzhenjie.permission.bridge.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0153a {
        /* renamed from: ًًٌٍٍَُُِِِّّْٟٕٜٟٜٜٖٓٞٗٚٓٝٓٗٗٓٙٗٞٙٓٚٝٛٛ  reason: not valid java name and contains not printable characters */
        private static int m5374(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 663967190;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٌٍَُُُّّّٜٜٕٜٕٟٜٖٕٕٕٕٙٛ٘٘٘ٙٗٙٓ٘ٙٙٔٚ٘ٚٝٝٚ  reason: not valid java name and contains not printable characters */
        private static String m5375(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 46153));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 15337));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 32675));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        void a();
    }

    public a(d dVar) {
        this.f6117a = dVar;
    }

    /* renamed from: ًًًًٌٍََُُُُِّّْْٕٟٜٕٟٟٞٔٗٝٔٗٝٔٛٚٚ٘ٙٔٞٙ٘  reason: not valid java name and contains not printable characters */
    private static int m5372(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-472336808);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ٌٌٍٍَُُُُِِِّّّّْْْْْٜٟٜٜٟٜٖٕٙٝٚٝٞٚٔٝٞٙٚ  reason: not valid java name and contains not printable characters */
    private static String m5373(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 45599));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 25916));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 46055));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public void a(int i2) {
        this.f6118b = i2;
    }

    public String[] b() {
        return this.f6120d;
    }

    public d c() {
        return this.f6117a;
    }

    public int d() {
        return this.f6118b;
    }

    public AbstractC0153a a() {
        return this.f6119c;
    }

    public void a(AbstractC0153a aVar) {
        this.f6119c = aVar;
    }

    public void a(String[] strArr) {
        this.f6120d = strArr;
    }
}
