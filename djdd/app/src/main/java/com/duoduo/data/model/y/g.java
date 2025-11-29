package com.duoduo.data.model.y;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bytedance.sdk.openadsdk.TTFeedAd;
import com.bytedance.sdk.openadsdk.TTImage;
import com.bytedance.sdk.openadsdk.TTNativeAd;
import com.duoduo.util.o0;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.ArrayList;
import java.util.List;

/* compiled from: TTFeedOnBannerAD.java */
/* loaded from: classes.dex */
public class g extends f {

    /* renamed from: h  reason: collision with root package name */
    private static final int f3793h = 30;

    /* renamed from: g  reason: collision with root package name */
    private Object f3794g;

    /* compiled from: TTFeedOnBannerAD.java */
    /* loaded from: classes.dex */
    class a implements TTNativeAd.AdInteractionListener {
        a() {
        }

        /* renamed from: ًًًٌٌٌٍُُُُِّّّّّْْْٟٜٜٕٜٕٙٝٔٙٓٙٞٓٝٚٝٝٝٓ  reason: not valid java name and contains not printable characters */
        private static int m2653(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-797339590);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٍَََُُُّْٟٟٕٟٕٕٖٕٟٜٕٜٞ٘٘ٔٛٓٔٚٓٚٛٙ٘ٔٛٞٛ  reason: not valid java name and contains not printable characters */
        private static String m2654(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 64517));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 18599));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 62069));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // com.bytedance.sdk.openadsdk.TTNativeAd.AdInteractionListener
        public void onAdClicked(View view, TTNativeAd tTNativeAd) {
            o0.d(m2654("ﱃ䣂\uf210ﾛﱄ䣃\uf23aﾑﱇ䣆\uf21bﾑﱠ䣕").intern(), m2654("ﱆ䣋\uf21cﾜﱮ䣸").intern() + g.this.g());
        }

        @Override // com.bytedance.sdk.openadsdk.TTNativeAd.AdInteractionListener
        public void onAdCreativeClick(View view, TTNativeAd tTNativeAd) {
        }

        @Override // com.bytedance.sdk.openadsdk.TTNativeAd.AdInteractionListener
        public void onAdShow(TTNativeAd tTNativeAd) {
            o0.d(m2654("ﱃ䣂\uf210ﾛﱄ䣃\uf23aﾑﱇ䣆\uf21bﾑﱠ䣕").intern(), m2654("ﱖ䣏\uf21aﾈﱚ").intern() + g.this.g());
        }
    }

    public g(TTFeedAd tTFeedAd) {
        this.f3794g = tTFeedAd;
    }

    /* renamed from: ًًٍٍٍَََِِّْٜٕٟٖٕٜٕٚٙٓٝٔ٘ٓ٘ٗٛٙٔٙ٘ٔٞٛ٘ٙٝٝ  reason: not valid java name and contains not printable characters */
    private static int m2651(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1871253048;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌَُِِّّْْٕٕٜٜٜٟٟٕٜٕٛٝٙٝٙٝٚٙٞٛٔٞٚٗٞٔٞٔٙ  reason: not valid java name and contains not printable characters */
    private static String m2652(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 16069));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 61898));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 4981));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.duoduo.data.model.y.f
    public String a() {
        return ((TTFeedAd) this.f3794g).getDescription();
    }

    @Override // com.duoduo.data.model.y.f
    public void a(View view) {
    }

    @Override // com.duoduo.data.model.y.f
    public void b(View view) {
        this.f3789b--;
        new ArrayList().add(view);
        ((TTFeedAd) this.f3794g).registerViewForInteraction((ViewGroup) view, view, new a());
    }

    @Override // com.duoduo.data.model.y.f
    public String c() {
        List<TTImage> imageList = ((TTFeedAd) this.f3794g).getImageList();
        if (imageList == null || imageList.size() <= 0) {
            return null;
        }
        return imageList.get(0).getImageUrl();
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
        return 2;
    }

    @Override // com.duoduo.data.model.y.f
    public String h() {
        return ((TTFeedAd) this.f3794g).getTitle();
    }

    @Override // com.duoduo.data.model.y.f
    public boolean i() {
        return false;
    }

    @Override // com.duoduo.data.model.y.f
    public boolean j() {
        return false;
    }

    @Override // com.duoduo.data.model.y.f
    public boolean k() {
        return this.f3789b <= 0 || d() >= 30;
    }

    @Override // com.duoduo.data.model.y.f
    protected void m() {
    }

    @Override // com.duoduo.data.model.y.f
    public void a(ImageView imageView) {
        imageView.setImageBitmap(((TTFeedAd) this.f3794g).getAdLogo());
    }

    public g(TTFeedAd tTFeedAd, int i2) {
        this.f3794g = tTFeedAd;
        if (i2 > 0) {
            this.f3789b = i2;
        }
    }

    @Override // com.duoduo.data.model.y.f
    public String b() {
        Object obj = this.f3794g;
        if (obj == null || ((TTFeedAd) obj).getIcon() == null) {
            return null;
        }
        return ((TTFeedAd) this.f3794g).getIcon().getImageUrl();
    }
}
