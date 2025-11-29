package com.duoduo.data.model.y;

import android.view.View;
import com.duoduo.dj.App;
import com.duoduo.mobads.baidu.INativeResponse;
import com.duoduo.util.o0;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: DDBDFeedOnBannerAD.java */
/* loaded from: classes.dex */
public class a extends f {

    /* renamed from: h  reason: collision with root package name */
    private static final int f3777h = 30;

    /* renamed from: g  reason: collision with root package name */
    private Object f3778g;

    public a(INativeResponse iNativeResponse) {
        this.f3778g = iNativeResponse;
    }

    /* renamed from: ٌٌٍٍٍٍََُُِِِّّْْْٖٖٖٕٟٝٞٚٝٓٗٓٙٔٔٗٚٓٝٞٚٓ  reason: not valid java name and contains not printable characters */
    private static String m2635(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 41505));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 50424));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 35266));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًٍٍٍٍٍٍٍَُُُِِِْٕٟٕٜٜٕٖٟٕٛٝٓ٘ٓٝٞٗٝٞٞٞ  reason: not valid java name and contains not printable characters */
    private static int m2636(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-555581522);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.duoduo.data.model.y.f
    public void a(View view) {
        ((INativeResponse) this.f3778g).handleClick(view);
        o0.d(m2635("ꉧ쒝覧ﾛꉠ쒜覍ﾑꉣ쒙覬ﾑꉄ쒊").intern(), m2635("ꉢ쒔覫ﾜꉊ쒧").intern() + g());
    }

    @Override // com.duoduo.data.model.y.f
    public void b(View view) {
        this.f3789b--;
        ((INativeResponse) this.f3778g).recordImpression(view);
        o0.d(m2635("ꉧ쒝覧ﾛꉠ쒜覍ﾑꉣ쒙覬ﾑꉄ쒊").intern(), m2635("ꉲ쒐覭ﾈꉾ").intern() + g());
    }

    @Override // com.duoduo.data.model.y.f
    public String c() {
        return ((INativeResponse) this.f3778g).getImageUrl();
    }

    @Override // com.duoduo.data.model.y.f
    protected int e() {
        return 30;
    }

    @Override // com.duoduo.data.model.y.f
    protected String f() {
        return null;
    }

    @Override // com.duoduo.data.model.y.f
    public int g() {
        return 0;
    }

    @Override // com.duoduo.data.model.y.f
    public String h() {
        return ((INativeResponse) this.f3778g).getTitle();
    }

    @Override // com.duoduo.data.model.y.f
    public boolean i() {
        return ((INativeResponse) this.f3778g).isDownloadApp();
    }

    @Override // com.duoduo.data.model.y.f
    public boolean j() {
        return ((INativeResponse) this.f3778g).isDownloadApp();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.content.Context, com.duoduo.dj.App] */
    @Override // com.duoduo.data.model.y.f
    public boolean k() {
        return ((System.currentTimeMillis() - this.f3791d) / 1000) / 60 >= 30 || this.f3789b <= 0 || !((INativeResponse) this.f3778g).isAdAvailable(App.d());
    }

    @Override // com.duoduo.data.model.y.f
    protected void m() {
    }

    public a(INativeResponse iNativeResponse, int i2) {
        this.f3778g = iNativeResponse;
        if (i2 > 0) {
            this.f3789b = i2;
        }
    }

    @Override // com.duoduo.data.model.y.f
    public String a() {
        return ((INativeResponse) this.f3778g).getDesc();
    }

    @Override // com.duoduo.data.model.y.f
    public String b() {
        return ((INativeResponse) this.f3778g).getIconUrl();
    }
}
