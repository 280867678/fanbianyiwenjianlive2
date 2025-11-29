package com.qq.ssw.v2.giftcard;

import android.os.Bundle;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.qq.ssw.v2.api.model.GiftCard;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import tencent.p160ed.GiftCardFragment;
import tencent.p191fc.AbstractActivityC1951m;
import tencent.p191fc.BaseFragment;
import tencent.p299ir.UltimateBarX;
import tencent.p330jr.BarConfig;
import tencent.p455ns.Unit;
import tencent.p672us.AbstractC5675l;
import tencent.p703vs.C5964j;
import tencent.p703vs.Lambda;

/* compiled from: GiftCardActivity.kt */
/* renamed from: com.qq.ssw.v2.giftcard.GiftCardActivity */
/* loaded from: classes.dex */
public final class GiftCardActivity extends AbstractActivityC1951m<GiftCardFragment> {

    /* renamed from: s */
    public ArrayList<GiftCard> f2671s;

    /* compiled from: GiftCardActivity.kt */
    /* renamed from: com.qq.ssw.v2.giftcard.GiftCardActivity$a */
    /* loaded from: classes.dex */
    public static final class C0464a extends Lambda implements AbstractC5675l<BarConfig, Unit> {

        /* renamed from: a */
        public static final C0464a f2672a = new C0464a();

        public C0464a() {
            super(1);
        }

        @Override // tencent.p672us.AbstractC5675l
        /* renamed from: a */
        public Unit mo49a(BarConfig bVar) {
            BarConfig bVar2 = bVar;
            C5964j.m2153e(bVar2, "$this$statusBarOnly");
            bVar2.m7691a();
            return Unit.f15028a;
        }
    }

    public GiftCardActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: B */
    public void mo8581B() {
        ArrayList<GiftCard> parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("key_activity_param_1");
        C5964j.m2155c(parcelableArrayListExtra);
        this.f2671s = parcelableArrayListExtra;
    }

    @Override // tencent.p191fc.AbstractActivityC1951m
    /* renamed from: C */
    public void mo8578C(FrameLayout frameLayout, ImageView imageView, TextView textView) {
        C5964j.m2153e(frameLayout, "navContainerUI");
        C5964j.m2153e(imageView, "navBackUI");
        C5964j.m2153e(textView, "navTitleUI");
        frameLayout.setBackgroundColor(getColor(R.color.self_color_000000));
        textView.setText("会员兑换码");
    }

    @Override // tencent.p191fc.AbstractActivityC1951m, tencent.p191fc.SingleFragmentActivity, tencent.p112ct.SwipeBackActivity, tencent.p768y0.ActivityC6903p, androidx.activity.ComponentActivity, tencent.p147e0.ActivityC1683e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        UltimateBarX.m8092c(this, C0464a.f2672a);
    }

    @Override // tencent.p191fc.SingleFragmentActivity
    /* renamed from: z */
    public BaseFragment mo8580z() {
        ArrayList<GiftCard> arrayList = this.f2671s;
        if (arrayList != null) {
            C5964j.m2153e(arrayList, "giftCards");
            GiftCardFragment dVar = new GiftCardFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("key_activity_param_1", new ArrayList<>(arrayList));
            dVar.m936R0(bundle);
            return dVar;
        }
        C5964j.m2147k("giftCards");
        throw null;
    }
}
