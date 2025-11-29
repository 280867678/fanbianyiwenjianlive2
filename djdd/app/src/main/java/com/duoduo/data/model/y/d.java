package com.duoduo.data.model.y;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.duoduo.mobads.gdt.IGdtAdError;
import com.duoduo.mobads.gdt.nativ.IGdtNativeADEventListener;
import com.duoduo.mobads.gdt.nativ.IGdtNativeUnifiedADData;
import com.duoduo.util.o0;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.ArrayList;

/* compiled from: DDGDTFeedOnBannerAD.java */
/* loaded from: classes.dex */
public class d extends f {

    /* renamed from: h  reason: collision with root package name */
    private static final int f3784h = 30;

    /* renamed from: g  reason: collision with root package name */
    private Object f3785g;

    /* compiled from: DDGDTFeedOnBannerAD.java */
    /* loaded from: classes.dex */
    class a implements IGdtNativeADEventListener {
        a() {
        }

        /* renamed from: ٌٍٍٍٍََُِِّّّْٕٖٟٜٛٞٙٚٚ٘ٗٞٝٚٙٗ٘٘ٚٙٛٞٙٓٚٓ  reason: not valid java name and contains not printable characters */
        private static String m2645(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 36197));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 37004));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 29630));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٍٍَََُِِّّّْْٖٜٖٖٕٟٞٞٙٓٔٛٛٓٗٞٓٗٝٗٞٗٔٞٝ  reason: not valid java name and contains not printable characters */
        private static int m2646(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1655721752;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // com.duoduo.mobads.gdt.nativ.IGdtNativeADEventListener
        public void onADClicked() {
            o0.d(m2645("责郩珛ﾛ贤部珱ﾑ货郭珐ﾑ贀郾").intern(), m2645("账郠珗ﾜ贎郓").intern() + d.this.g());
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

    public d(IGdtNativeUnifiedADData iGdtNativeUnifiedADData, int i2) {
        this.f3785g = iGdtNativeUnifiedADData;
        if (i2 > 0) {
            this.f3789b = i2;
        }
    }

    /* renamed from: ًًًٌٍَََُِِّّّْٜٖٟٕٕٟٟٖٕٓٗٝٛٓ٘ٓٔٔٙٓٚٗٞٝٞ  reason: not valid java name and contains not printable characters */
    private static String m2643(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 25211));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 1231));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 36611));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٍٍََُّّْْْْٜٜٖٟٔٙٛٓٔٗٞٓٓٚ٘ٙٝٔٙ٘ٙ٘ٔٚٔ٘ٙ  reason: not valid java name and contains not printable characters */
    private static int m2644(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 151723219;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.duoduo.data.model.y.f
    protected void a(Context context, ViewGroup viewGroup, View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        ((IGdtNativeUnifiedADData) this.f3785g).bindAdToView(context, viewGroup, null, arrayList);
        ((IGdtNativeUnifiedADData) this.f3785g).setNativeAdEventListener(new a());
        o0.d(m2643("戽Ҫ车ﾛ戺ҫ轌ﾑ戹Ү轭ﾑ戞ҽ").intern(), m2643("戨ҧ转ﾈ戤").intern() + g());
    }

    @Override // com.duoduo.data.model.y.f
    public void a(View view) {
    }

    @Override // com.duoduo.data.model.y.f
    public String b() {
        return ((IGdtNativeUnifiedADData) this.f3785g).getIconUrl();
    }

    @Override // com.duoduo.data.model.y.f
    public void b(View view) {
    }

    @Override // com.duoduo.data.model.y.f
    public String c() {
        return ((IGdtNativeUnifiedADData) this.f3785g).getImgUrl();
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
        return 1;
    }

    @Override // com.duoduo.data.model.y.f
    public String h() {
        return ((IGdtNativeUnifiedADData) this.f3785g).getDesc();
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
    public String a() {
        return ((IGdtNativeUnifiedADData) this.f3785g).getTitle();
    }
}
