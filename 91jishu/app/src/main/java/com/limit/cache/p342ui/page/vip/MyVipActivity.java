package com.limit.cache.p342ui.page.vip;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.BaseActivity;
import com.basics.frame.bean.UpdateUserLocalDataEvent;
import com.basics.frame.bean.UserInfo;
import com.basics.frame.widget.DialogC3342g;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.vip.MyVipPriceAdapter;
import com.limit.cache.adapter.vip.MyVipRightAdapter;
import com.limit.cache.bean.MyVipEntity;
import com.limit.cache.bean.UpdateBuyEvent;
import com.limit.cache.bean.VipBuyData;
import com.limit.cache.dialog.pay.VipSuccessDialog;
import com.limit.cache.p336d.C5377i;
import com.limit.cache.p336d.C5383m;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.p481cw.p482x173d658.R;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.C7786c;
import p063c.p089d.p090a.p091j.C1445c;
import p063c.p089d.p090a.p093l.C1462i;
import p063c.p089d.p090a.p093l.C1463j;
import p063c.p089d.p090a.p093l.C1477v;
import p421f.C7145r;
import p421f.p424c0.C7113i;
import p421f.p424c0.C7122p;
import p421f.p435x.p436b.AbstractC7225a;
import p421f.p435x.p437c.AbstractC7263m;
import p421f.p435x.p437c.C7261l;

@SuppressLint({"SetTextI18n"})
/* renamed from: com.limit.cache.ui.page.vip.MyVipActivity */
/* loaded from: classes.dex */
public final class MyVipActivity extends BaseActivity {

    /* renamed from: A */
    private ImageView f24374A;

    /* renamed from: B */
    private View f24375B;

    /* renamed from: C */
    private int f24376C;

    /* renamed from: D */
    private TextView f24377D;

    /* renamed from: G */
    private String f24378G;

    /* renamed from: H */
    private String f24379H;

    /* renamed from: I */
    private TextView f24380I;

    /* renamed from: J */
    private WebView f24381J;

    /* renamed from: K */
    private List<? extends MyVipEntity.VipFirstEventItem> f24382K;

    /* renamed from: u */
    private MyVipPriceAdapter f24383u;

    /* renamed from: v */
    private MyVipRightAdapter f24384v;

    /* renamed from: w */
    private String f24385w;

    /* renamed from: x */
    private TextView f24386x;

    /* renamed from: y */
    private TextView f24387y;

    /* renamed from: z */
    private View f24388z;

    /* renamed from: com.limit.cache.ui.page.vip.MyVipActivity$a */
    /* loaded from: classes.dex */
    public static final class C6085a extends AbstractC5471c<MyVipEntity> {
        C6085a() {
            super(MyVipActivity.this, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(MyVipEntity myVipEntity) {
            MyVipActivity.this.m5415X0(myVipEntity);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.vip.MyVipActivity$b */
    /* loaded from: classes.dex */
    public static final class C6086b extends AbstractC7263m implements AbstractC7225a<C7145r> {
        C6086b() {
            super(0);
        }

        @Override // p421f.p435x.p436b.AbstractC7225a
        /* renamed from: b */
        public /* bridge */ /* synthetic */ C7145r mo803b() {
            m5406d();
            return C7145r.f29143a;
        }

        /* renamed from: d */
        public final void m5406d() {
            C5377i.m7520R(MyVipActivity.this);
        }
    }

    /* renamed from: com.limit.cache.ui.page.vip.MyVipActivity$c */
    /* loaded from: classes.dex */
    public static final class C6087c extends AbstractC5471c<VipBuyData> {

        /* renamed from: d */
        final /* synthetic */ DialogC3342g f24391d;

        /* renamed from: e */
        final /* synthetic */ MyVipActivity f24392e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6087c(DialogC3342g dialogC3342g, MyVipActivity myVipActivity) {
            super(myVipActivity, true);
            this.f24391d = dialogC3342g;
            this.f24392e = myVipActivity;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: f */
        public void mo5405f(String str) {
            C7261l.m1863e(str, "msg");
            this.f24391d.dismiss();
            this.f24392e.m5411b1(str);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(VipBuyData vipBuyData) {
            String str = null;
            if (!C7261l.m1867a("4", vipBuyData == null ? null : vipBuyData.getType())) {
                if (vipBuyData != null) {
                    str = vipBuyData.getType();
                }
                if (!C7261l.m1867a(str, "5")) {
                    ApplicationC5344b.f22811h.m14601h().setIs_vip(1);
                    this.f24391d.dismiss();
                    C7786c.m177c().m168l(new UpdateBuyEvent());
                    C7786c.m177c().m168l(new UpdateUserLocalDataEvent());
                    this.f24392e.m5428K0();
                    this.f24392e.m5410c1(vipBuyData);
                }
            }
            ApplicationC5344b.f22811h.m14601h().setIs_super_vip(1);
            this.f24391d.dismiss();
            C7786c.m177c().m168l(new UpdateBuyEvent());
            C7786c.m177c().m168l(new UpdateUserLocalDataEvent());
            this.f24392e.m5428K0();
            this.f24392e.m5410c1(vipBuyData);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K0 */
    public final void m5428K0() {
        C5482i.m7101b().m7205E().m2454k(C1477v.m20621f(this)).mo2376d(new C6085a());
    }

    /* renamed from: L0 */
    private final void m5427L0() {
        this.f24377D = (TextView) findViewById(R.id.title);
        ((ImageView) findViewById(R$id.iv_back)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.vip.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyVipActivity.m5426M0(MyVipActivity.this, view);
            }
        });
        this.f24386x = (TextView) findViewById(R.id.tv_vip_date);
        this.f24388z = findViewById(R.id.tv_visitor_tips);
        this.f24374A = (ImageView) findViewById(R.id.iv_login_tips_vip);
        this.f24387y = (TextView) findViewById(R.id.tv_activity_my_vip_pay);
        this.f24375B = findViewById(R.id.tv_vip_open);
        this.f24380I = (TextView) findViewById(R.id.tv_vip_type);
        this.f24381J = (WebView) findViewById(R.id.tv_activity_my_vip_buy_hint);
        TextView textView = (TextView) findViewById(R.id.tv_nick);
        UserInfo m14601h = ApplicationC5344b.f22811h.m14601h();
        String str = null;
        textView.setText(m14601h == null ? null : m14601h.getNick_name());
        C1445c.C1446a c1446a = C1445c.f6845a;
        UserInfo m14601h2 = ApplicationC5344b.f22811h.m14601h();
        if (m14601h2 != null) {
            str = m14601h2.getAvatar();
        }
        ImageView imageView = (ImageView) findViewById(R$id.iv_head);
        C7261l.m1864d(imageView, "iv_head");
        c1446a.m20706b(str, imageView, R.drawable.ic_head_l);
        ((TextView) findViewById(R$id.tv_activity_my_vip_pay)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.vip.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyVipActivity.m5425N0(MyVipActivity.this, view);
            }
        });
        ((TextView) findViewById(R$id.tv_vip_open)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.vip.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyVipActivity.m5424O0(MyVipActivity.this, view);
            }
        });
        m5414Y0();
        m5412a1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M0 */
    public static final void m5426M0(MyVipActivity myVipActivity, View view) {
        C7261l.m1863e(myVipActivity, "this$0");
        myVipActivity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N0 */
    public static final void m5425N0(MyVipActivity myVipActivity, View view) {
        C7261l.m1863e(myVipActivity, "this$0");
        myVipActivity.m5409d1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O0 */
    public static final void m5424O0(MyVipActivity myVipActivity, View view) {
        C7261l.m1863e(myVipActivity, "this$0");
        myVipActivity.m5409d1();
    }

    /* renamed from: U0 */
    private final void m5418U0() {
        MyVipEntity.MyVipItemEntity item;
        TextView textView = this.f24380I;
        if (textView == null) {
            return;
        }
        MyVipPriceAdapter myVipPriceAdapter = this.f24383u;
        String str = null;
        if (myVipPriceAdapter != null && (item = myVipPriceAdapter.getItem(this.f24376C)) != null) {
            str = item.getVip_text();
        }
        textView.setText(str);
    }

    /* renamed from: V0 */
    private final void m5417V0(int i) {
        List<? extends MyVipEntity.VipFirstEventItem> list = this.f24382K;
        if (list != null) {
            C7261l.m1865c(list);
            if (!list.isEmpty()) {
                WebView webView = this.f24381J;
                C7261l.m1865c(webView);
                webView.setVisibility(8);
                List<? extends MyVipEntity.VipFirstEventItem> list2 = this.f24382K;
                C7261l.m1865c(list2);
                int size = list2.size() - 1;
                if (size < 0) {
                    return;
                }
                int i2 = 0;
                while (true) {
                    int i3 = i2 + 1;
                    List<? extends MyVipEntity.VipFirstEventItem> list3 = this.f24382K;
                    C7261l.m1865c(list3);
                    if (list3.get(i2).getType() == i) {
                        WebView webView2 = this.f24381J;
                        C7261l.m1865c(webView2);
                        webView2.setVisibility(0);
                        WebView webView3 = this.f24381J;
                        C7261l.m1865c(webView3);
                        List<? extends MyVipEntity.VipFirstEventItem> list4 = this.f24382K;
                        C7261l.m1865c(list4);
                        webView3.loadDataWithBaseURL(null, C1462i.m20669d(list4.get(i2).getContent()), "text/html", "utf-8", null);
                        return;
                    } else if (i3 > size) {
                        return;
                    } else {
                        i2 = i3;
                    }
                }
            }
        }
        WebView webView4 = this.f24381J;
        C7261l.m1865c(webView4);
        webView4.setVisibility(8);
    }

    /* renamed from: W0 */
    private final void m5416W0(MyVipEntity myVipEntity) {
        boolean m2145m;
        boolean m2145m2;
        List<? extends MyVipEntity.VipFirstEventItem> list;
        UserInfo m14601h = ApplicationC5344b.f22811h.m14601h();
        if (m14601h != null) {
            m2145m = C7122p.m2145m("0", m14601h.getExpire_time1(), true);
            if (m2145m && myVipEntity != null) {
                m2145m2 = C7122p.m2145m(SdkVersion.MINI_VERSION, myVipEntity.getVip_first_event().getStatus(), true);
                if (m2145m2) {
                    this.f24382K = myVipEntity.getVip_first_event().getInfo();
                    MyVipPriceAdapter myVipPriceAdapter = this.f24383u;
                    C7261l.m1865c(myVipPriceAdapter);
                    int size = myVipPriceAdapter.getData().size();
                    if (this.f24383u != null && size > 0 && (list = this.f24382K) != null) {
                        C7261l.m1865c(list);
                        if (!list.isEmpty()) {
                            MyVipPriceAdapter myVipPriceAdapter2 = this.f24383u;
                            C7261l.m1865c(myVipPriceAdapter2);
                            m5417V0(myVipPriceAdapter2.getData().get(this.f24376C).getType());
                            return;
                        }
                    }
                }
            }
        }
        WebView webView = this.f24381J;
        C7261l.m1865c(webView);
        webView.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X0 */
    public final void m5415X0(MyVipEntity myVipEntity) {
        if (myVipEntity == null) {
            return;
        }
        List<MyVipEntity.MyVipItemEntity> vip = myVipEntity.getVip();
        C7261l.m1864d(vip, "entity.vip");
        if (!vip.isEmpty()) {
            this.f24376C = myVipEntity.getVip().size() - 1;
            myVipEntity.getVip().get(this.f24376C).setChecked(true);
            this.f24385w = C1463j.m20661a(myVipEntity.getVip().get(this.f24376C).getPrice());
            TextView textView = (TextView) findViewById(R$id.tv_price);
            C7261l.m1865c(textView);
            textView.setText(this.f24385w);
            MyVipPriceAdapter myVipPriceAdapter = this.f24383u;
            C7261l.m1865c(myVipPriceAdapter);
            myVipPriceAdapter.setNewData(myVipEntity.getVip());
        }
        MyVipRightAdapter myVipRightAdapter = this.f24384v;
        C7261l.m1865c(myVipRightAdapter);
        myVipRightAdapter.setNewData(myVipEntity.getInfo());
        this.f24378G = myVipEntity.getIs_vip().getExpire_time();
        MyVipEntity.MyVipTimeEntity is_super_vip = myVipEntity.getIs_super_vip();
        this.f24379H = is_super_vip == null ? null : is_super_vip.getSuper_vip_expire_time();
        ApplicationC5344b.f22811h.m14601h().setIs_vip(myVipEntity.getIs_vip().getIs_vip());
        if (myVipEntity.getIs_super_vip() != null) {
            ApplicationC5344b.f22811h.m14601h().setIs_super_vip(myVipEntity.getIs_super_vip().getIs_super_vip());
        }
        m5412a1();
        m5416W0(myVipEntity);
        m5418U0();
    }

    /* renamed from: Y0 */
    private final void m5414Y0() {
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.rlv_activity_my_vip_price);
        RecyclerView recyclerView2 = (RecyclerView) findViewById(R.id.rlv_vip_right);
        ArrayList arrayList = new ArrayList();
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 3);
        GridLayoutManager gridLayoutManager2 = new GridLayoutManager(this, 2);
        recyclerView.setLayoutManager(gridLayoutManager);
        recyclerView2.setLayoutManager(gridLayoutManager2);
        this.f24383u = new MyVipPriceAdapter(R.layout.item_my_vip_price, arrayList);
        this.f24384v = new MyVipRightAdapter();
        recyclerView.setAdapter(this.f24383u);
        recyclerView2.setAdapter(this.f24384v);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView2.setNestedScrollingEnabled(false);
        MyVipPriceAdapter myVipPriceAdapter = this.f24383u;
        C7261l.m1865c(myVipPriceAdapter);
        myVipPriceAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.vip.c
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                MyVipActivity.m5413Z0(MyVipActivity.this, baseQuickAdapter, view, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z0 */
    public static final void m5413Z0(MyVipActivity myVipActivity, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7261l.m1863e(myVipActivity, "this$0");
        MyVipPriceAdapter myVipPriceAdapter = myVipActivity.f24383u;
        C7261l.m1865c(myVipPriceAdapter);
        int itemCount = myVipPriceAdapter.getItemCount();
        if (itemCount > 0) {
            int i2 = 0;
            while (true) {
                int i3 = i2 + 1;
                MyVipPriceAdapter myVipPriceAdapter2 = myVipActivity.f24383u;
                C7261l.m1865c(myVipPriceAdapter2);
                myVipPriceAdapter2.getData().get(i2).setChecked(i2 == i);
                if (i3 >= itemCount) {
                    break;
                }
                i2 = i3;
            }
        }
        myVipActivity.f24376C = i;
        MyVipPriceAdapter myVipPriceAdapter3 = myVipActivity.f24383u;
        C7261l.m1865c(myVipPriceAdapter3);
        MyVipEntity.MyVipItemEntity item = myVipPriceAdapter3.getItem(i);
        C7261l.m1865c(item);
        myVipActivity.f24385w = C1463j.m20661a(item.getPrice());
        MyVipPriceAdapter myVipPriceAdapter4 = myVipActivity.f24383u;
        C7261l.m1865c(myVipPriceAdapter4);
        myVipPriceAdapter4.notifyDataSetChanged();
        TextView textView = (TextView) myVipActivity.findViewById(R$id.tv_price);
        C7261l.m1865c(textView);
        textView.setText(myVipActivity.f24385w);
        MyVipPriceAdapter myVipPriceAdapter5 = myVipActivity.f24383u;
        C7261l.m1865c(myVipPriceAdapter5);
        MyVipEntity.MyVipItemEntity item2 = myVipPriceAdapter5.getItem(i);
        C7261l.m1865c(item2);
        myVipActivity.m5417V0(item2.getType());
        myVipActivity.m5418U0();
    }

    /* renamed from: a1 */
    private final void m5412a1() {
        TextView textView;
        StringBuilder sb;
        String str;
        boolean m14598k = ApplicationC5344b.f22811h.m14598k();
        boolean m14599j = ApplicationC5344b.f22811h.m14599j();
        TextView textView2 = this.f24377D;
        C7261l.m1865c(textView2);
        textView2.setText(m14599j ? R.string.kumi_super_vip_member : m14598k ? R.string.kumi_vip_member : R.string.kumi_vip);
        View view = this.f24388z;
        C7261l.m1865c(view);
        int i = 4;
        view.setVisibility((m14598k || m14599j) ? 4 : 0);
        ImageView imageView = this.f24374A;
        C7261l.m1865c(imageView);
        imageView.setVisibility((m14598k || m14599j) ? 0 : 4);
        TextView textView3 = this.f24386x;
        C7261l.m1865c(textView3);
        textView3.setVisibility((m14598k || m14599j) ? 0 : 4);
        View view2 = this.f24375B;
        C7261l.m1865c(view2);
        if (!m14598k && !m14599j) {
            i = 0;
        }
        view2.setVisibility(i);
        if (ApplicationC5344b.f22811h.m14601h().getSex() != 0) {
            int i2 = R$id.icon_sex;
            ImageView imageView2 = (ImageView) findViewById(i2);
            C7261l.m1865c(imageView2);
            imageView2.setVisibility(0);
            int sex = ApplicationC5344b.f22811h.m14601h().getSex();
            ImageView imageView3 = (ImageView) findViewById(i2);
            C7261l.m1865c(imageView3);
            imageView3.setImageResource(sex == 2 ? R.drawable.icon_sex_woman : R.drawable.icon_sex_male);
        } else {
            ImageView imageView4 = (ImageView) findViewById(R$id.icon_sex);
            C7261l.m1865c(imageView4);
            imageView4.setVisibility(8);
        }
        if (m14599j) {
            ImageView imageView5 = this.f24374A;
            C7261l.m1865c(imageView5);
            imageView5.setImageResource(R.drawable.super_vip);
            TextView textView4 = this.f24387y;
            C7261l.m1865c(textView4);
            textView4.setText(R.string.mine_vip_btn_now_buy);
            textView = this.f24386x;
            C7261l.m1865c(textView);
            sb = new StringBuilder();
            sb.append("SVIP会员至:");
            str = this.f24379H;
        } else if (!m14598k) {
            TextView textView5 = this.f24387y;
            C7261l.m1865c(textView5);
            textView5.setText(R.string.open_now);
            return;
        } else {
            ImageView imageView6 = this.f24374A;
            C7261l.m1865c(imageView6);
            imageView6.setImageResource(R.drawable.icon_mine_name_vip);
            TextView textView6 = this.f24387y;
            C7261l.m1865c(textView6);
            textView6.setText(R.string.mine_vip_btn_now_buy);
            textView = this.f24386x;
            C7261l.m1865c(textView);
            sb = new StringBuilder();
            sb.append("VIP会员至:");
            str = this.f24378G;
        }
        sb.append((Object) str);
        sb.append("到期");
        textView.setText(sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b1 */
    public final void m5411b1(String str) {
        C5383m.f22899a.m7429n(this, str, new C6086b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c1 */
    public final void m5410c1(VipBuyData vipBuyData) {
        boolean m2145m;
        boolean m2145m2;
        boolean m2145m3;
        boolean m2145m4;
        boolean m2145m5;
        String str;
        String m2154f;
        VipSuccessDialog vipSuccessDialog;
        String m2154f2;
        if (vipBuyData != null) {
            m2145m = C7122p.m2145m(SdkVersion.MINI_VERSION, vipBuyData.getType(), true);
            String str2 = "";
            if (m2145m) {
                str = "月卡";
            } else {
                m2145m2 = C7122p.m2145m("2", vipBuyData.getType(), true);
                if (m2145m2) {
                    str = "季卡";
                } else {
                    m2145m3 = C7122p.m2145m("3", vipBuyData.getType(), true);
                    if (m2145m3) {
                        str = "永久卡";
                    } else {
                        m2145m4 = C7122p.m2145m("4", vipBuyData.getType(), true);
                        if (m2145m4) {
                            str = "超级年卡";
                        } else {
                            m2145m5 = C7122p.m2145m("5", vipBuyData.getType(), true);
                            str = m2145m5 ? "超级永久卡" : str2;
                        }
                    }
                }
            }
            if (C7261l.m1867a(vipBuyData.getType(), "4") || C7261l.m1867a(vipBuyData.getType(), "5")) {
                m2154f = C7113i.m2154f("\n                恭喜您！已开通SVIP" + str + ",畅享看片特权～\n                有效期至 " + vipBuyData.getSuper_vip_expire_time() + "\n                ");
                double give_amount = vipBuyData.getGive_amount();
                if (give_amount > 0.0d) {
                    str2 = give_amount + str2;
                }
                vipSuccessDialog = new VipSuccessDialog(m2154f, str2);
            } else {
                m2154f2 = C7113i.m2154f("\n                恭喜您！已开通VIP" + str + ",畅享看片特权～\n                有效期至 " + vipBuyData.getExpire_time() + "\n                ");
                double give_amount2 = vipBuyData.getGive_amount();
                if (give_amount2 > 0.0d) {
                    str2 = give_amount2 + str2;
                }
                vipSuccessDialog = new VipSuccessDialog(m2154f2, str2);
            }
            vipSuccessDialog.show(m24335c0(), "VipSuccessDialog");
        }
    }

    /* renamed from: d1 */
    private final void m5409d1() {
        final DialogC3342g dialogC3342g = new DialogC3342g(this, Html.fromHtml("确认支付<br/>确认支付<font color='#FF940E'>" + ((Object) this.f24385w) + "</font>陌币?"));
        dialogC3342g.show();
        dialogC3342g.m14552f("确认支付");
        dialogC3342g.m14551g(new DialogC3342g.AbstractC3343a() { // from class: com.limit.cache.ui.page.vip.e
            @Override // com.basics.frame.widget.DialogC3342g.AbstractC3343a
            /* renamed from: a */
            public final void mo5347a() {
                MyVipActivity.m5408e1(MyVipActivity.this, dialogC3342g);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e1 */
    public static final void m5408e1(MyVipActivity myVipActivity, DialogC3342g dialogC3342g) {
        MyVipEntity.MyVipItemEntity item;
        C7261l.m1863e(myVipActivity, "this$0");
        C7261l.m1863e(dialogC3342g, "$confirmDialog");
        MyVipPriceAdapter myVipPriceAdapter = myVipActivity.f24383u;
        Integer num = null;
        if (myVipPriceAdapter != null && (item = myVipPriceAdapter.getItem(myVipActivity.f24376C)) != null) {
            num = Integer.valueOf(item.getType());
        }
        if (num != null) {
            C5482i.m7101b().m7187N(num.intValue()).m2454k(C1477v.m20621f(myVipActivity)).mo2376d(new C6087c(dialogC3342g, myVipActivity));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_my_vip);
        m14616B0(findViewById(R.id.toolbar));
        m5427L0();
        m5428K0();
    }
}
