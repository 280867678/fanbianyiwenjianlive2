package com.bytedance.sdk.openadsdk.h;

import com.pgl.sys.ces.out.ISdkLite;
import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.Collections;
import java.util.List;

/* compiled from: SkipProxySelector.java */
/* loaded from: classes.dex */
class j extends ProxySelector {

    /* renamed from: a  reason: collision with root package name */
    private static final List<Proxy> f3332a = Collections.singletonList(Proxy.NO_PROXY);

    /* renamed from: b  reason: collision with root package name */
    private final ProxySelector f3333b = ProxySelector.getDefault();

    /* renamed from: c  reason: collision with root package name */
    private final String f3334c;

    /* renamed from: d  reason: collision with root package name */
    private final int f3335d;

    private j(String str, int i2) {
        this.f3334c = str;
        this.f3335d = i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(String str, int i2) {
        ProxySelector.setDefault(new j(str, i2));
    }

    /* renamed from: ًًٌٌٌٍٍُُِّّّْْٟٕٜٟٙٝٓٚٙ٘ٗ٘ٗٝٛٗٗٛٗٚٞٗٞٓ٘  reason: not valid java name and contains not printable characters */
    private static int m2263(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1772999985);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٍٍََُْٕٕٕٖٟٟٞٔٚ٘ٗٔٙٔٛٞ٘ٓٞٚ٘ٓٗٓٞٗٝٗٙٞ  reason: not valid java name and contains not printable characters */
    private static String m2264(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 3788));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 20382));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 40134));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // java.net.ProxySelector
    public void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
        this.f3333b.connectFailed(uri, socketAddress, iOException);
    }

    @Override // java.net.ProxySelector
    public List<Proxy> select(URI uri) {
        if (uri != null) {
            return (!this.f3334c.equalsIgnoreCase(uri.getHost()) || this.f3335d != uri.getPort()) ? this.f3333b.select(uri) : f3332a;
        }
        throw new IllegalArgumentException(m2264("ນ俌鲏\uffdfຯ俿鲨\uffd8ຸ侾鲤ﾚ\u0eec俰鲳ﾓ\u0ea0").intern());
    }
}
