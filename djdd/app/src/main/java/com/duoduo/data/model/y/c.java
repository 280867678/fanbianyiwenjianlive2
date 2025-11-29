package com.duoduo.data.model.y;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.duoduo.dj.App;
import com.duoduo.mobads.gdt.IGdtAdError;
import com.duoduo.mobads.gdt.IGdtNativeAdDataRef;
import com.duoduo.mobads.gdt.nativ.IGdtNativeADEventListener;
import com.duoduo.mobads.gdt.nativ.IGdtNativeUnifiedADData;
import com.pgl.sys.ces.out.ISdkLite;
import com.shoujiduoduo.dj.R;
import java.util.ArrayList;

/* compiled from: DDGDTFeedAD.java */
/* loaded from: classes.dex */
public class c extends f {

    /* renamed from: h  reason: collision with root package name */
    private static final int f3781h = 30;

    /* renamed from: g  reason: collision with root package name */
    private Object f3782g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DDGDTFeedAD.java */
    /* loaded from: classes.dex */
    public class a implements IGdtNativeADEventListener {
        a() {
        }

        /* renamed from: ًٌَََُّّْٜٖٟٟٕٟٟٟٟٕٖٖٓٙٚٛٚٞٞٝٓٙٛٔٝٚٚٔٞ٘ٔ  reason: not valid java name and contains not printable characters */
        private static int m2641(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-99982199);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٍََُِِِّّْْْْْٖٜٖٕٖٖٕٖٙٗٗٔٔٓٔٙٚٙٝٚٓٗٞ٘٘  reason: not valid java name and contains not printable characters */
        private static String m2642(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 55620));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 43337));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 21018));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // com.duoduo.mobads.gdt.nativ.IGdtNativeADEventListener
        public void onADClicked() {
            Runnable runnable = c.this.f3792e;
            if (runnable != null) {
                runnable.run();
            }
        }

        @Override // com.duoduo.mobads.gdt.nativ.IGdtNativeADEventListener
        public void onADError(IGdtAdError iGdtAdError) {
        }

        @Override // com.duoduo.mobads.gdt.nativ.IGdtNativeADEventListener
        public void onADExposed() {
        }

        @Override // com.duoduo.mobads.gdt.nativ.IGdtNativeADEventListener
        public void onADStatusChanged() {
        }
    }

    public c(IGdtNativeAdDataRef iGdtNativeAdDataRef) {
        this.f3782g = iGdtNativeAdDataRef;
    }

    /* renamed from: ًٌٌٌٌٌٍٍُُُِّّْْٖٟٖٕٖٖٞ٘ٞٝٔٞٓٝٙٚٛٗٝٙٓ٘ٔٗ  reason: not valid java name and contains not printable characters */
    private static String m2639(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 4795));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 50852));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 62897));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٌٌٍٍٍَُُُِِِّّّّٕٟٟٕٟٖٕٚٝٓٛٛٛٙ٘ٚٓ٘٘ٔ  reason: not valid java name and contains not printable characters */
    private static int m2640(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-460625223);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.duoduo.data.model.y.f
    protected void a(Context context, ViewGroup viewGroup, View view) {
        this.f3789b--;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        ((IGdtNativeUnifiedADData) this.f3782g).bindAdToView(context, viewGroup, null, arrayList);
        ((IGdtNativeUnifiedADData) this.f3782g).setNativeAdEventListener(new a());
    }

    @Override // com.duoduo.data.model.y.f
    public void a(View view) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.content.Context, com.duoduo.dj.App] */
    @Override // com.duoduo.data.model.y.f
    public void b(View view) {
        a((Context) App.d(), (ViewGroup) view, view.findViewById(R.id.layout_ad_content));
    }

    @Override // com.duoduo.data.model.y.f
    public String c() {
        return ((IGdtNativeUnifiedADData) this.f3782g).getImgUrl();
    }

    @Override // com.duoduo.data.model.y.f
    protected int e() {
        return 30;
    }

    @Override // com.duoduo.data.model.y.f
    protected String f() {
        return m2639("ዼ웠\uf5e5ﾹዞ웁\uf5d5ﾾዿ").intern();
    }

    @Override // com.duoduo.data.model.y.f
    public int g() {
        return 1;
    }

    @Override // com.duoduo.data.model.y.f
    public String h() {
        return ((IGdtNativeUnifiedADData) this.f3782g).getDesc();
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
    public void l() {
        super.l();
        ((IGdtNativeUnifiedADData) this.f3782g).destroy();
    }

    @Override // com.duoduo.data.model.y.f
    public String b() {
        return ((IGdtNativeUnifiedADData) this.f3782g).getIconUrl();
    }

    public c(IGdtNativeUnifiedADData iGdtNativeUnifiedADData, int i2) {
        this.f3782g = iGdtNativeUnifiedADData;
        if (i2 > 0) {
            this.f3789b = i2;
        }
    }

    @Override // com.duoduo.data.model.y.f
    public String a() {
        return ((IGdtNativeUnifiedADData) this.f3782g).getTitle();
    }
}
