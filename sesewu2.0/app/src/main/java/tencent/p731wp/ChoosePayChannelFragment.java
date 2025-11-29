package tencent.p731wp;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.qq.ssw.v2.api.model.BillingWayConfig;
import com.qq.ssw.v2.api.model.PayConfigKt;
import com.qq.ssw6.R;
import com.umeng.analytics.pro.UContent;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import tencent.p028a8.BottomSheetDialog;
import tencent.p028a8.BottomSheetDialogFragment;
import tencent.p179f0.ContextCompat;
import tencent.p486os.C4211b;
import tencent.p562rb.OkHttpUtils;
import tencent.p605sn.XJUtil;
import tencent.p703vs.C5964j;

/* renamed from: tencent.wp.o */
/* loaded from: classes.dex */
public final class ChoosePayChannelFragment extends BottomSheetDialogFragment {

    /* renamed from: x0 */
    public static final /* synthetic */ int f23908x0 = 0;

    /* renamed from: u0 */
    public Map<Integer, View> f23909u0 = new LinkedHashMap();

    /* renamed from: v0 */
    public ArrayList<BillingWayConfig> f23910v0;

    /* renamed from: w0 */
    public AbstractC6293a f23911w0;

    /* compiled from: ChoosePayChannelFragment.kt */
    /* renamed from: tencent.wp.o$a */
    /* loaded from: classes.dex */
    public interface AbstractC6293a {
        /* renamed from: j */
        void mo1749j(BillingWayConfig billingWayConfig);
    }

    public ChoosePayChannelFragment() {
        C5964j.m2154d(ChoosePayChannelFragment.class.getSimpleName(), "ChoosePayChannelFragment::class.java.simpleName");
    }

    @Override // tencent.p028a8.BottomSheetDialogFragment, tencent.p302j.AppCompatDialogFragment, tencent.p768y0.DialogFragment
    /* renamed from: a1 */
    public Dialog mo493a1(Bundle bundle) {
        if (m968B() != null) {
            return new BottomSheetDialog(m946M0(), R.style.RechargeBottomSheetStyle);
        }
        BottomSheetDialog dVar = new BottomSheetDialog(m968B(), this.f25975j0);
        C5964j.m2154d(dVar, "{\n            super.onCr…dInstanceState)\n        }");
        return dVar;
    }

    @Override // tencent.p768y0.DialogFragment, tencent.p768y0.Fragment
    /* renamed from: c0 */
    public void mo919c0(Context context) {
        C5964j.m2153e(context, UContent.f3484Q);
        super.mo919c0(context);
        if (context instanceof AbstractC6293a) {
            this.f23911w0 = (AbstractC6293a) context;
        }
    }

    /* renamed from: e1 */
    public final TextView m1750e1(String str, int i, final BillingWayConfig billingWayConfig) {
        TextView textView = new TextView(m968B());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        int r = (int) OkHttpUtils.m3777r(16.0f);
        layoutParams.setMargins(r, 0, 0, r);
        textView.setLayoutParams(layoutParams);
        textView.setText(str);
        textView.setTextSize(16.0f);
        textView.setGravity(16);
        textView.setTextColor(XJUtil.m3453y(R.color.self_color_AEAEAE));
        Context M0 = m946M0();
        Object obj = ContextCompat.f8603a;
        Drawable drawable = M0.getDrawable(i);
        C5964j.m2155c(drawable);
        C5964j.m2154d(drawable, "getDrawable(requireContext(), leftIconID)!!");
        drawable.setBounds(0, 0, (int) OkHttpUtils.m3777r(26.0f), (int) OkHttpUtils.m3777r(26.0f));
        textView.setCompoundDrawablePadding((int) OkHttpUtils.m3777r(8.0f));
        textView.setCompoundDrawables(drawable, null, null, null);
        textView.setOnClickListener(new View.OnClickListener() { // from class: tencent.wp.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChoosePayChannelFragment oVar = ChoosePayChannelFragment.this;
                BillingWayConfig billingWayConfig2 = billingWayConfig;
                int i2 = ChoosePayChannelFragment.f23908x0;
                C5964j.m2153e(oVar, "this$0");
                C5964j.m2153e(billingWayConfig2, "$billingConfig");
                oVar.mo975Y0();
                ChoosePayChannelFragment.AbstractC6293a aVar = oVar.f23911w0;
                if (aVar != null) {
                    aVar.mo1749j(billingWayConfig2);
                }
            }
        });
        return textView;
    }

    @Override // tencent.p768y0.DialogFragment, tencent.p768y0.Fragment
    /* renamed from: f0 */
    public void mo491f0(Bundle bundle) {
        super.mo491f0(bundle);
        this.f23910v0 = m948L0().getParcelableArrayList("PAY_CHANNELS_KEY");
    }

    @Override // tencent.p768y0.Fragment
    /* renamed from: j0 */
    public View mo490j0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C5964j.m2153e(layoutInflater, "inflater");
        LinearLayout linearLayout = new LinearLayout(m968B());
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        linearLayout.setOrientation(1);
        TextView textView = new TextView(m968B());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        int r = (int) OkHttpUtils.m3777r(12.0f);
        int i = 0;
        layoutParams.setMargins((int) OkHttpUtils.m3777r(16.0f), r, 0, r);
        textView.setLayoutParams(layoutParams);
        textView.setGravity(17);
        textView.setText("请选择支付渠道");
        textView.setTextSize(14.0f);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setTextColor(XJUtil.m3453y(R.color.self_color_AEAEAE));
        linearLayout.addView(textView);
        ArrayList<BillingWayConfig> arrayList = this.f23910v0;
        if (arrayList != null) {
            C5964j.m2155c(arrayList);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (((BillingWayConfig) obj).getPayPlatformType() == PayConfigKt.getPAY_WAY_ALI()) {
                    arrayList2.add(obj);
                }
            }
            ArrayList<BillingWayConfig> arrayList3 = this.f23910v0;
            C5964j.m2155c(arrayList3);
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : arrayList3) {
                if (((BillingWayConfig) obj2).getPayPlatformType() == PayConfigKt.getPAY_WAY_WX()) {
                    arrayList4.add(obj2);
                }
            }
            ArrayList<BillingWayConfig> arrayList5 = this.f23910v0;
            C5964j.m2155c(arrayList5);
            ArrayList<BillingWayConfig> arrayList6 = new ArrayList();
            for (Object obj3 : arrayList5) {
                if (((BillingWayConfig) obj3).getPayPlatformType() == PayConfigKt.getPAY_WAY_CODE()) {
                    arrayList6.add(obj3);
                }
            }
            int i2 = 0;
            for (Object obj4 : arrayList2) {
                int i3 = i2 + 1;
                if (i2 >= 0) {
                    linearLayout.addView(m1750e1(C5964j.m2149i(" 支付宝渠道", Integer.valueOf(i3)), R.drawable.icon_alipay, (BillingWayConfig) obj4));
                    i2 = i3;
                } else {
                    C4211b.m5260k();
                    throw null;
                }
            }
            for (Object obj5 : arrayList4) {
                int i4 = i + 1;
                if (i >= 0) {
                    linearLayout.addView(m1750e1(C5964j.m2149i(" 微信渠道", Integer.valueOf(i4)), R.drawable.icon_wechat_pay, (BillingWayConfig) obj5));
                    i = i4;
                } else {
                    C4211b.m5260k();
                    throw null;
                }
            }
            for (BillingWayConfig billingWayConfig : arrayList6) {
                linearLayout.addView(m1750e1("兑换码兑换", R.drawable.icon_ka_mi, billingWayConfig));
            }
        }
        return linearLayout;
    }

    @Override // tencent.p768y0.DialogFragment, tencent.p768y0.Fragment
    /* renamed from: l0 */
    public void mo39l0() {
        super.mo39l0();
        this.f23909u0.clear();
    }

    @Override // tencent.p768y0.DialogFragment, tencent.p768y0.Fragment
    /* renamed from: m0 */
    public void mo912m0() {
        this.f23911w0 = null;
        super.mo912m0();
    }
}
