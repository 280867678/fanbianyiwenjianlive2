package com.duoduo.data.model.y;

import android.view.View;
import com.duoduo.dj.App;
import com.duoduo.mobads.baidu.INativeResponse;
import com.duoduo.util.k0;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.List;

/* compiled from: DDBaiduFeedAD.java */
/* loaded from: classes.dex */
public class b extends f {

    /* renamed from: h  reason: collision with root package name */
    private static final int f3779h = 30;

    /* renamed from: g  reason: collision with root package name */
    private Object f3780g;

    public b(INativeResponse iNativeResponse) {
        this.f3780g = iNativeResponse;
    }

    /* renamed from: ًًًٌٌٌٍَّّّْٕٕٟٟٖٟٜٖٜٜٟٓٚٝٓٚ٘ٗٔٙٞٚ٘ٞٓٙٔٔ  reason: not valid java name and contains not printable characters */
    private static String m2637(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 52449));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 38600));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 48453));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٍٍََُِِِِْْٖٜٟٖٟٗٝٓٔٗٙٛٝٛٛٝ٘ٛٙٙٓ٘ٙٝٓ  reason: not valid java name and contains not printable characters */
    private static int m2638(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1447490613);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.duoduo.data.model.y.f
    public void a(View view) {
        ((INativeResponse) this.f3780g).handleClick(view);
    }

    @Override // com.duoduo.data.model.y.f
    public void b(View view) {
        this.f3789b--;
        ((INativeResponse) this.f3780g).recordImpression(view);
    }

    @Override // com.duoduo.data.model.y.f
    public String c() {
        List<String> multiPicUrls;
        INativeResponse iNativeResponse = (INativeResponse) this.f3780g;
        String imageUrl = iNativeResponse.getImageUrl();
        if (k0.e(imageUrl) && (multiPicUrls = iNativeResponse.getMultiPicUrls()) != null && multiPicUrls.size() > 0) {
            imageUrl = multiPicUrls.get(0);
        }
        return k0.e(imageUrl) ? iNativeResponse.getIconUrl() : imageUrl;
    }

    @Override // com.duoduo.data.model.y.f
    protected int e() {
        return 30;
    }

    @Override // com.duoduo.data.model.y.f
    protected String f() {
        return m2637("첣隩봬ﾛ첔階봠ﾚ첅隉봁").intern();
    }

    @Override // com.duoduo.data.model.y.f
    public int g() {
        return 0;
    }

    @Override // com.duoduo.data.model.y.f
    public String h() {
        return ((INativeResponse) this.f3780g).getTitle();
    }

    @Override // com.duoduo.data.model.y.f
    public boolean i() {
        return ((INativeResponse) this.f3780g).isDownloadApp();
    }

    @Override // com.duoduo.data.model.y.f
    public boolean j() {
        return ((INativeResponse) this.f3780g).isDownloadApp();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.content.Context, com.duoduo.dj.App] */
    @Override // com.duoduo.data.model.y.f
    public boolean k() {
        return this.f3789b <= 0 || !((INativeResponse) this.f3780g).isAdAvailable(App.d()) || d() >= 30;
    }

    @Override // com.duoduo.data.model.y.f
    public String a() {
        INativeResponse iNativeResponse = (INativeResponse) this.f3780g;
        String desc = iNativeResponse.getDesc();
        return !k0.e(desc) ? desc : iNativeResponse.getTitle();
    }

    public b(INativeResponse iNativeResponse, int i2) {
        this.f3780g = iNativeResponse;
        if (i2 > 0) {
            this.f3789b = i2;
        }
    }

    @Override // com.duoduo.data.model.y.f
    public String b() {
        return ((INativeResponse) this.f3780g).getIconUrl();
    }
}
