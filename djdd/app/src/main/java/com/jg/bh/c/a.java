package com.jg.bh.c;

import com.github.mjdev.libaums.g.c;
import com.jg.bh.QVMProtect;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import java.util.Map;

@QVMProtect
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private String f5400a;

    /* renamed from: b  reason: collision with root package name */
    private int f5401b;

    /* renamed from: c  reason: collision with root package name */
    private int f5402c;

    /* renamed from: d  reason: collision with root package name */
    private Map<String, String> f5403d;

    /* renamed from: e  reason: collision with root package name */
    private String f5404e;

    static {
        StubApp.interface11(11127);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native /* synthetic */ void a(a aVar, int i2);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native /* synthetic */ void a(a aVar, String str);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native /* synthetic */ void a(a aVar, Map map);

    private static native byte[] a(String str, String str2, Map<String, String> map, int i2, int i3);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native /* synthetic */ void b(a aVar, int i2);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native /* synthetic */ void b(a aVar, String str);

    /* renamed from: ًًٌٌٍَََُّّّْْْْٕٖٖٟٕٗٙٝٔٗٓٚٚٗٓٙٗٓ٘ٙٔٗٔٗ  reason: not valid java name and contains not printable characters */
    private static int m4433(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-438311375);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌُُِِِّّْْْٕٟٕٟٕٜٟٟٕٝٔٝٙٞٔٚٔٔٗٔٚٞٝ٘ٛٔ  reason: not valid java name and contains not printable characters */
    private static String m4434(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 38448));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 12219));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 11563));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public final native byte[] a();

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ a(byte b2) {
        this();
    }

    private a() {
        this.f5400a = null;
        this.f5401b = c.TRANSFER_TIMEOUT;
        this.f5402c = c.TRANSFER_TIMEOUT;
        this.f5403d = null;
        this.f5404e = null;
    }
}
