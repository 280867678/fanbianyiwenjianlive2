package com.duoduo.ui.video;

import a.b.a.h0;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.TTDrawFeedAd;
import com.bytedance.sdk.openadsdk.TTNativeAd;
import com.duoduo.util.j;
import com.duoduo.util.o0;
import com.pgl.sys.ces.out.ISdkLite;
import com.shoujiduoduo.dj.R;
import d.e.b.f.c0.b;
import i.b.a.c;
import i.b.a.o;
import java.util.ArrayList;

/* compiled from: VideoAdFragment.java */
/* loaded from: classes.dex */
public class s extends Fragment {
    private int d0;
    private FrameLayout e0;
    Button f0;
    TextView g0;
    TextView h0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoAdFragment.java */
    /* loaded from: classes.dex */
    public class a implements TTNativeAd.AdInteractionListener {
        a() {
        }

        /* renamed from: ًٌٍٍٍٍٍٍَُُُّّٖٜٖٟٜٖٟٟٕٟٙٝٞٝٓٗٛٞٝٓٝٛٓٙٛٞ  reason: not valid java name and contains not printable characters */
        private static int m3429(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 2138887944;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٍٍٍَََُِِْْْٟٜٕٕٞٙٞٞٔٛٓٝٗٝٛٞٛٙٔٗٚٛٞٙ٘  reason: not valid java name and contains not printable characters */
        private static String m3430(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 4167));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 24163));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 62030));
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
            o0.d(m3430("ဓ希\uf23bﾋီ市\uf221ﾬထ帊\uf22aﾚဨ帢\uf22a").intern(), m3430("ဨ帍\uf20fﾛင帏\uf227ﾜာ帆\uf22a").intern());
        }

        @Override // com.bytedance.sdk.openadsdk.TTNativeAd.AdInteractionListener
        public void onAdCreativeClick(View view, TTNativeAd tTNativeAd) {
            o0.d(m3430("ဓ希\uf23bﾋီ市\uf221ﾬထ帊\uf22aﾚဨ帢\uf22a").intern(), m3430("ဨ帍\uf20fﾛင帑\uf22bﾞဳ帊\uf238ﾚင帏\uf227ﾜာ").intern());
        }

        @Override // com.bytedance.sdk.openadsdk.TTNativeAd.AdInteractionListener
        public void onAdShow(TTNativeAd tTNativeAd) {
            o0.d(m3430("ဓ希\uf23bﾋီ市\uf221ﾬထ帊\uf22aﾚဨ帢\uf22a").intern(), m3430("ဨ帍\uf20fﾛန帋\uf221ﾈ").intern());
        }
    }

    public static s g(int i2) {
        s sVar = new s();
        Bundle bundle = new Bundle();
        bundle.putInt(m3427("웋\udfb5谢ﾖ웏\udfb3谾ﾑ").intern(), i2);
        sVar.m(bundle);
        return sVar;
    }

    /* renamed from: ٌٍٍٍٍََُُُُِِّّْْٖٕٕٓٝٛٚٔٓٗٝٔٝ٘ٝٞٞٙٝٚٞٗ٘  reason: not valid java name and contains not printable characters */
    private static String m3427(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 50875));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 57306));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 35921));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٌٌٌٍٍَََُُِِْْٖٜٜٜٜٜٜٟٔٗٙٛٝٙ٘ٚٚٓٔٓٛٛ  reason: not valid java name and contains not printable characters */
    private static int m3428(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1704967300;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public View a(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        double d2;
        c.e().e(this);
        View inflate = layoutInflater.inflate(m3428(-74939371), viewGroup, false);
        this.e0 = (FrameLayout) inflate.findViewById(R.id.splash_container);
        ViewGroup.LayoutParams layoutParams = this.e0.getLayoutParams();
        Double.isNaN(j.c(i()));
        layoutParams.height = ((int) ((d2 * 16.0d) / 9.0d)) - 2;
        this.e0.setLayoutParams(layoutParams);
        View inflate2 = layoutInflater.inflate(m3428(-74938923), (ViewGroup) this.e0, false);
        this.g0 = (TextView) inflate2.findViewById(R.id.tv_ad_title);
        this.h0 = (TextView) inflate2.findViewById(R.id.tv_ad_intro);
        this.f0 = (Button) inflate2.findViewById(R.id.bt_ad_action);
        TTDrawFeedAd tTDrawFeedAd = d.e.b.a.CurShowFeedAD;
        this.g0.setText(tTDrawFeedAd.getTitle());
        this.h0.setText(tTDrawFeedAd.getDescription());
        this.e0.addView(tTDrawFeedAd.getAdView());
        this.f0.setText(tTDrawFeedAd.getButtonText());
        a(tTDrawFeedAd);
        this.e0.addView(inflate2);
        return inflate;
    }

    public void c(@h0 Bundle bundle) {
        s.super.c(bundle);
        Bundle g2 = g();
        if (g2 != null) {
            this.d0 = g2.getInt(m3427("웋\udfb5谢ﾖ웏\udfb3谾ﾑ").intern());
        }
    }

    public void c0() {
        s.super.c0();
        c.e().g(this);
    }

    @i.b.a.j(threadMode = o.MAIN)
    public void onEventCacheSuccess(b bVar) {
        if (this.d0 == bVar.f7834a + 1) {
            c.e().c(new b(-1, this.d0, 1));
        }
    }

    private void a(TTDrawFeedAd tTDrawFeedAd) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.g0);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(this.f0);
        tTDrawFeedAd.registerViewForInteraction(this.e0, arrayList, arrayList2, new a());
    }
}
