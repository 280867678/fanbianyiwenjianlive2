package com.limit.cache.p348ui.page.vip;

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
import com.basics.frame.widget.DialogC3413j;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.vip.MyVipPriceAdapter;
import com.limit.cache.adapter.vip.MyVipRightAdapter;
import com.limit.cache.bean.MyVipEntity;
import com.limit.cache.bean.UpdateBuyEvent;
import com.limit.cache.bean.VipBuyData;
import com.limit.cache.dialog.pay.VipSuccessDialog;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p341d.C5484n;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.p490wr.p491xf0493707.R;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.C8162c;
import p063c.p089d.p090a.p091j.C1457d;
import p063c.p089d.p090a.p093l.C1478j;
import p063c.p089d.p090a.p093l.C1479k;
import p063c.p089d.p090a.p093l.C1493w;
import p426f.C7487r;
import p426f.p429c0.C7455i;
import p426f.p429c0.C7464p;
import p426f.p440x.p441b.AbstractC7567a;
import p426f.p440x.p442c.AbstractC7605m;
import p426f.p440x.p442c.C7603l;

@SuppressLint({"SetTextI18n"})
/* renamed from: com.limit.cache.ui.page.vip.MyVipActivity */
/* loaded from: classes.dex */
public final class MyVipActivity extends BaseActivity {

    /* renamed from: A */
    private ImageView f25119A;

    /* renamed from: B */
    private View f25120B;

    /* renamed from: C */
    private int f25121C;

    /* renamed from: D */
    private TextView f25122D;

    /* renamed from: G */
    private String f25123G;

    /* renamed from: H */
    private String f25124H;

    /* renamed from: I */
    private TextView f25125I;

    /* renamed from: J */
    private WebView f25126J;

    /* renamed from: K */
    private List<? extends MyVipEntity.VipFirstEventItem> f25127K;

    /* renamed from: u */
    private MyVipPriceAdapter f25128u;

    /* renamed from: v */
    private MyVipRightAdapter f25129v;

    /* renamed from: w */
    private String f25130w;

    /* renamed from: x */
    private TextView f25131x;

    /* renamed from: y */
    private TextView f25132y;

    /* renamed from: z */
    private View f25133z;

    /* renamed from: com.limit.cache.ui.page.vip.MyVipActivity$a */
    /* loaded from: classes.dex */
    public static final class C6425a extends AbstractC5583c<MyVipEntity> {
        C6425a() {
            super(MyVipActivity.this, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(MyVipEntity myVipEntity) {
            MyVipActivity.this.m5546h1(myVipEntity);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.vip.MyVipActivity$b */
    /* loaded from: classes.dex */
    public static final class C6426b extends AbstractC7605m implements AbstractC7567a<C7487r> {
        C6426b() {
            super(0);
        }

        @Override // p426f.p440x.p441b.AbstractC7567a
        /* renamed from: b */
        public /* bridge */ /* synthetic */ C7487r mo851b() {
            m5537d();
            return C7487r.f29901a;
        }

        /* renamed from: d */
        public final void m5537d() {
            C5477j.m8318Y(MyVipActivity.this);
        }
    }

    /* renamed from: com.limit.cache.ui.page.vip.MyVipActivity$c */
    /* loaded from: classes.dex */
    public static final class C6427c extends AbstractC5583c<VipBuyData> {

        /* renamed from: d */
        final /* synthetic */ DialogC3413j f25136d;

        /* renamed from: e */
        final /* synthetic */ MyVipActivity f25137e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6427c(DialogC3413j dialogC3413j, MyVipActivity myVipActivity) {
            super(myVipActivity, true);
            this.f25136d = dialogC3413j;
            this.f25137e = myVipActivity;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: f */
        public void mo5536f(String str) {
            C7603l.m1980e(str, "msg");
            this.f25136d.dismiss();
            this.f25137e.m5542l1(str);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(VipBuyData vipBuyData) {
            String str = null;
            if (!C7603l.m1984a("4", vipBuyData == null ? null : vipBuyData.getType())) {
                if (vipBuyData != null) {
                    str = vipBuyData.getType();
                }
                if (!C7603l.m1984a(str, "5")) {
                    ApplicationC5437b.f23061h.m15538h().setIs_vip(1);
                    this.f25136d.dismiss();
                    C8162c.m177c().m168l(new UpdateBuyEvent());
                    C8162c.m177c().m168l(new UpdateUserLocalDataEvent());
                    this.f25137e.m5559U0();
                    this.f25137e.m5541m1(vipBuyData);
                }
            }
            ApplicationC5437b.f23061h.m15538h().setIs_super_vip(1);
            this.f25136d.dismiss();
            C8162c.m177c().m168l(new UpdateBuyEvent());
            C8162c.m177c().m168l(new UpdateUserLocalDataEvent());
            this.f25137e.m5559U0();
            this.f25137e.m5541m1(vipBuyData);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U0 */
    public final void m5559U0() {
        C5594i.m7839b().m7952L().m2583k(C1493w.m21634f(this)).mo2505d(new C6425a());
    }

    /* renamed from: V0 */
    private final void m5558V0() {
        this.f25122D = (TextView) findViewById(R.id.title);
        ((ImageView) findViewById(R$id.iv_back)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.vip.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyVipActivity.m5557W0(MyVipActivity.this, view);
            }
        });
        this.f25131x = (TextView) findViewById(R.id.tv_vip_date);
        this.f25133z = findViewById(R.id.tv_visitor_tips);
        this.f25119A = (ImageView) findViewById(R.id.iv_login_tips_vip);
        this.f25132y = (TextView) findViewById(R.id.tv_activity_my_vip_pay);
        this.f25120B = findViewById(R.id.tv_vip_open);
        this.f25125I = (TextView) findViewById(R.id.tv_vip_type);
        this.f25126J = (WebView) findViewById(R.id.tv_activity_my_vip_buy_hint);
        TextView textView = (TextView) findViewById(R.id.tv_nick);
        UserInfo m15538h = ApplicationC5437b.f23061h.m15538h();
        String str = null;
        textView.setText(m15538h == null ? null : m15538h.getNick_name());
        C1457d.C1458a c1458a = C1457d.f6844a;
        UserInfo m15538h2 = ApplicationC5437b.f23061h.m15538h();
        if (m15538h2 != null) {
            str = m15538h2.getAvatar();
        }
        ImageView imageView = (ImageView) findViewById(R$id.iv_head);
        C7603l.m1981d(imageView, "iv_head");
        c1458a.m21749b(str, imageView, R.drawable.ic_head_l);
        ((TextView) findViewById(R$id.tv_activity_my_vip_pay)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.vip.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyVipActivity.m5556X0(MyVipActivity.this, view);
            }
        });
        ((TextView) findViewById(R$id.tv_vip_open)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.vip.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyVipActivity.m5555Y0(MyVipActivity.this, view);
            }
        });
        m5545i1();
        m5543k1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W0 */
    public static final void m5557W0(MyVipActivity myVipActivity, View view) {
        C7603l.m1980e(myVipActivity, "this$0");
        myVipActivity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X0 */
    public static final void m5556X0(MyVipActivity myVipActivity, View view) {
        C7603l.m1980e(myVipActivity, "this$0");
        myVipActivity.m5540n1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y0 */
    public static final void m5555Y0(MyVipActivity myVipActivity, View view) {
        C7603l.m1980e(myVipActivity, "this$0");
        myVipActivity.m5540n1();
    }

    /* renamed from: e1 */
    private final void m5549e1() {
        MyVipEntity.MyVipItemEntity item;
        TextView textView = this.f25125I;
        if (textView == null) {
            return;
        }
        MyVipPriceAdapter myVipPriceAdapter = this.f25128u;
        String str = null;
        if (myVipPriceAdapter != null && (item = myVipPriceAdapter.getItem(this.f25121C)) != null) {
            str = item.getVip_text();
        }
        textView.setText(str);
    }

    /* renamed from: f1 */
    private final void m5548f1(int i) {
        List<? extends MyVipEntity.VipFirstEventItem> list = this.f25127K;
        if (list != null) {
            C7603l.m1982c(list);
            if (!list.isEmpty()) {
                WebView webView = this.f25126J;
                C7603l.m1982c(webView);
                webView.setVisibility(8);
                List<? extends MyVipEntity.VipFirstEventItem> list2 = this.f25127K;
                C7603l.m1982c(list2);
                int size = list2.size() - 1;
                if (size < 0) {
                    return;
                }
                int i2 = 0;
                while (true) {
                    int i3 = i2 + 1;
                    List<? extends MyVipEntity.VipFirstEventItem> list3 = this.f25127K;
                    C7603l.m1982c(list3);
                    if (list3.get(i2).getType() == i) {
                        WebView webView2 = this.f25126J;
                        C7603l.m1982c(webView2);
                        webView2.setVisibility(0);
                        WebView webView3 = this.f25126J;
                        C7603l.m1982c(webView3);
                        List<? extends MyVipEntity.VipFirstEventItem> list4 = this.f25127K;
                        C7603l.m1982c(list4);
                        webView3.loadDataWithBaseURL(null, C1478j.m21688f(list4.get(i2).getContent()), "text/html", "utf-8", null);
                        return;
                    } else if (i3 > size) {
                        return;
                    } else {
                        i2 = i3;
                    }
                }
            }
        }
        WebView webView4 = this.f25126J;
        C7603l.m1982c(webView4);
        webView4.setVisibility(8);
    }

    /* renamed from: g1 */
    private final void m5547g1(MyVipEntity myVipEntity) {
        boolean m2271m;
        boolean m2271m2;
        List<? extends MyVipEntity.VipFirstEventItem> list;
        UserInfo m15538h = ApplicationC5437b.f23061h.m15538h();
        if (m15538h != null) {
            m2271m = C7464p.m2271m("0", m15538h.getExpire_time1(), true);
            if (m2271m && myVipEntity != null) {
                m2271m2 = C7464p.m2271m(SdkVersion.MINI_VERSION, myVipEntity.getVip_first_event().getStatus(), true);
                if (m2271m2) {
                    this.f25127K = myVipEntity.getVip_first_event().getInfo();
                    MyVipPriceAdapter myVipPriceAdapter = this.f25128u;
                    C7603l.m1982c(myVipPriceAdapter);
                    int size = myVipPriceAdapter.getData().size();
                    if (this.f25128u != null && size > 0 && (list = this.f25127K) != null) {
                        C7603l.m1982c(list);
                        if (!list.isEmpty()) {
                            MyVipPriceAdapter myVipPriceAdapter2 = this.f25128u;
                            C7603l.m1982c(myVipPriceAdapter2);
                            m5548f1(myVipPriceAdapter2.getData().get(this.f25121C).getType());
                            return;
                        }
                    }
                }
            }
        }
        WebView webView = this.f25126J;
        C7603l.m1982c(webView);
        webView.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h1 */
    public final void m5546h1(MyVipEntity myVipEntity) {
        if (myVipEntity == null) {
            return;
        }
        List<MyVipEntity.MyVipItemEntity> vip = myVipEntity.getVip();
        C7603l.m1981d(vip, "entity.vip");
        if (!vip.isEmpty()) {
            this.f25121C = myVipEntity.getVip().size() - 1;
            myVipEntity.getVip().get(this.f25121C).setChecked(true);
            this.f25130w = C1479k.m21678a(myVipEntity.getVip().get(this.f25121C).getPrice());
            TextView textView = (TextView) findViewById(R$id.tv_price);
            C7603l.m1982c(textView);
            textView.setText(this.f25130w);
            MyVipPriceAdapter myVipPriceAdapter = this.f25128u;
            C7603l.m1982c(myVipPriceAdapter);
            myVipPriceAdapter.setNewData(myVipEntity.getVip());
        }
        MyVipRightAdapter myVipRightAdapter = this.f25129v;
        C7603l.m1982c(myVipRightAdapter);
        myVipRightAdapter.setNewData(myVipEntity.getInfo());
        if (myVipEntity.getIs_vip() != null) {
            this.f25123G = myVipEntity.getIs_vip().getExpire_time();
            ApplicationC5437b.f23061h.m15538h().setIs_vip(myVipEntity.getIs_vip().getIs_vip());
        }
        if (myVipEntity.getIs_super_vip() != null) {
            this.f25124H = myVipEntity.getIs_super_vip().getSuper_vip_expire_time();
            ApplicationC5437b.f23061h.m15538h().setIs_super_vip(myVipEntity.getIs_super_vip().getIs_super_vip());
        }
        m5543k1();
        m5547g1(myVipEntity);
        m5549e1();
    }

    /* renamed from: i1 */
    private final void m5545i1() {
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.rlv_activity_my_vip_price);
        RecyclerView recyclerView2 = (RecyclerView) findViewById(R.id.rlv_vip_right);
        ArrayList arrayList = new ArrayList();
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 3);
        GridLayoutManager gridLayoutManager2 = new GridLayoutManager(this, 2);
        recyclerView.setLayoutManager(gridLayoutManager);
        recyclerView2.setLayoutManager(gridLayoutManager2);
        this.f25128u = new MyVipPriceAdapter(R.layout.item_my_vip_price, arrayList);
        this.f25129v = new MyVipRightAdapter();
        recyclerView.setAdapter(this.f25128u);
        recyclerView2.setAdapter(this.f25129v);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView2.setNestedScrollingEnabled(false);
        MyVipPriceAdapter myVipPriceAdapter = this.f25128u;
        C7603l.m1982c(myVipPriceAdapter);
        myVipPriceAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.vip.d
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                MyVipActivity.m5544j1(MyVipActivity.this, baseQuickAdapter, view, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j1 */
    public static final void m5544j1(MyVipActivity myVipActivity, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7603l.m1980e(myVipActivity, "this$0");
        MyVipPriceAdapter myVipPriceAdapter = myVipActivity.f25128u;
        C7603l.m1982c(myVipPriceAdapter);
        int itemCount = myVipPriceAdapter.getItemCount();
        if (itemCount > 0) {
            int i2 = 0;
            while (true) {
                int i3 = i2 + 1;
                MyVipPriceAdapter myVipPriceAdapter2 = myVipActivity.f25128u;
                C7603l.m1982c(myVipPriceAdapter2);
                myVipPriceAdapter2.getData().get(i2).setChecked(i2 == i);
                if (i3 >= itemCount) {
                    break;
                }
                i2 = i3;
            }
        }
        myVipActivity.f25121C = i;
        MyVipPriceAdapter myVipPriceAdapter3 = myVipActivity.f25128u;
        C7603l.m1982c(myVipPriceAdapter3);
        MyVipEntity.MyVipItemEntity item = myVipPriceAdapter3.getItem(i);
        C7603l.m1982c(item);
        myVipActivity.f25130w = C1479k.m21678a(item.getPrice());
        MyVipPriceAdapter myVipPriceAdapter4 = myVipActivity.f25128u;
        C7603l.m1982c(myVipPriceAdapter4);
        myVipPriceAdapter4.notifyDataSetChanged();
        TextView textView = (TextView) myVipActivity.findViewById(R$id.tv_price);
        C7603l.m1982c(textView);
        textView.setText(myVipActivity.f25130w);
        MyVipPriceAdapter myVipPriceAdapter5 = myVipActivity.f25128u;
        C7603l.m1982c(myVipPriceAdapter5);
        MyVipEntity.MyVipItemEntity item2 = myVipPriceAdapter5.getItem(i);
        C7603l.m1982c(item2);
        myVipActivity.m5548f1(item2.getType());
        myVipActivity.m5549e1();
    }

    /* renamed from: k1 */
    private final void m5543k1() {
        TextView textView;
        StringBuilder sb;
        String str;
        boolean m15535k = ApplicationC5437b.f23061h.m15535k();
        boolean m15536j = ApplicationC5437b.f23061h.m15536j();
        TextView textView2 = this.f25122D;
        C7603l.m1982c(textView2);
        textView2.setText(m15536j ? R.string.kumi_super_vip_member : m15535k ? R.string.kumi_vip_member : R.string.kumi_vip);
        View view = this.f25133z;
        C7603l.m1982c(view);
        int i = 4;
        view.setVisibility((m15535k || m15536j) ? 4 : 0);
        ImageView imageView = this.f25119A;
        C7603l.m1982c(imageView);
        imageView.setVisibility((m15535k || m15536j) ? 0 : 4);
        TextView textView3 = this.f25131x;
        C7603l.m1982c(textView3);
        textView3.setVisibility((m15535k || m15536j) ? 0 : 4);
        View view2 = this.f25120B;
        C7603l.m1982c(view2);
        if (!m15535k && !m15536j) {
            i = 0;
        }
        view2.setVisibility(i);
        if (ApplicationC5437b.f23061h.m15538h().getSex() != 0) {
            int i2 = R$id.icon_sex;
            ImageView imageView2 = (ImageView) findViewById(i2);
            C7603l.m1982c(imageView2);
            imageView2.setVisibility(0);
            int sex = ApplicationC5437b.f23061h.m15538h().getSex();
            ImageView imageView3 = (ImageView) findViewById(i2);
            C7603l.m1982c(imageView3);
            imageView3.setImageResource(sex == 2 ? R.drawable.icon_sex_woman : R.drawable.icon_sex_male);
        } else {
            ImageView imageView4 = (ImageView) findViewById(R$id.icon_sex);
            C7603l.m1982c(imageView4);
            imageView4.setVisibility(8);
        }
        if (m15536j) {
            ImageView imageView5 = this.f25119A;
            C7603l.m1982c(imageView5);
            imageView5.setImageResource(R.drawable.super_vip);
            TextView textView4 = this.f25132y;
            C7603l.m1982c(textView4);
            textView4.setText(R.string.mine_vip_btn_now_buy);
            textView = this.f25131x;
            C7603l.m1982c(textView);
            sb = new StringBuilder();
            sb.append("91萝莉 SVIP会员至:");
            str = this.f25124H;
        } else if (!m15535k) {
            TextView textView5 = this.f25132y;
            C7603l.m1982c(textView5);
            textView5.setText(R.string.open_now);
            return;
        } else {
            ImageView imageView6 = this.f25119A;
            C7603l.m1982c(imageView6);
            imageView6.setImageResource(R.drawable.icon_mine_name_vip);
            TextView textView6 = this.f25132y;
            C7603l.m1982c(textView6);
            textView6.setText(R.string.mine_vip_btn_now_buy);
            textView = this.f25131x;
            C7603l.m1982c(textView);
            sb = new StringBuilder();
            sb.append("91萝莉 VIP会员至:");
            str = this.f25123G;
        }
        sb.append((Object) str);
        sb.append("到期");
        textView.setText(sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l1 */
    public final void m5542l1(String str) {
        C5484n.f23179a.m8221n(this, str, new C6426b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m1 */
    public final void m5541m1(VipBuyData vipBuyData) {
        boolean m2271m;
        boolean m2271m2;
        boolean m2271m3;
        boolean m2271m4;
        boolean m2271m5;
        String m2281f;
        VipSuccessDialog vipSuccessDialog;
        String m2281f2;
        if (vipBuyData != null) {
            m2271m = C7464p.m2271m(SdkVersion.MINI_VERSION, vipBuyData.getType(), true);
            String str = "超级永久卡";
            String str2 = "";
            if (m2271m) {
                str = "白银月卡";
            } else {
                m2271m2 = C7464p.m2271m("2", vipBuyData.getType(), true);
                if (m2271m2) {
                    str = "钻石季卡";
                } else {
                    m2271m3 = C7464p.m2271m("3", vipBuyData.getType(), true);
                    if (m2271m3) {
                        str = "星耀永久会员卡";
                    } else {
                        m2271m4 = C7464p.m2271m("4", vipBuyData.getType(), true);
                        if (!m2271m4) {
                            m2271m5 = C7464p.m2271m("5", vipBuyData.getType(), true);
                            if (!m2271m5) {
                                str = str2;
                            }
                        }
                    }
                }
            }
            if (C7603l.m1984a(vipBuyData.getType(), "4") || C7603l.m1984a(vipBuyData.getType(), "5")) {
                m2281f = C7455i.m2281f("\n                恭喜您！已开通SVIP" + str + ",畅享看片特权～\n                有效期至 " + vipBuyData.getSuper_vip_expire_time() + "\n                ");
                double give_amount = vipBuyData.getGive_amount();
                if (give_amount > 0.0d) {
                    str2 = give_amount + str2;
                }
                vipSuccessDialog = new VipSuccessDialog(m2281f, str2);
            } else {
                m2281f2 = C7455i.m2281f("\n                恭喜您！已开通VIP" + str + ",畅享看片特权～\n                有效期至 " + vipBuyData.getExpire_time() + "\n                ");
                double give_amount2 = vipBuyData.getGive_amount();
                if (give_amount2 > 0.0d) {
                    str2 = give_amount2 + str2;
                }
                vipSuccessDialog = new VipSuccessDialog(m2281f2, str2);
            }
            vipSuccessDialog.show(m25370m0(), "VipSuccessDialog");
        }
    }

    /* renamed from: n1 */
    private final void m5540n1() {
        final DialogC3413j dialogC3413j = new DialogC3413j(this, Html.fromHtml("确认支付<br/>确认支付<font color='#FF940E'>" + ((Object) this.f25130w) + "</font>萝莉币?"));
        dialogC3413j.show();
        dialogC3413j.m15476f("确认支付");
        dialogC3413j.m15475g(new DialogC3413j.AbstractC3414a() { // from class: com.limit.cache.ui.page.vip.f
            @Override // com.basics.frame.widget.DialogC3413j.AbstractC3414a
            /* renamed from: a */
            public final void mo5478a() {
                MyVipActivity.m5539o1(MyVipActivity.this, dialogC3413j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o1 */
    public static final void m5539o1(MyVipActivity myVipActivity, DialogC3413j dialogC3413j) {
        C7603l.m1980e(myVipActivity, "this$0");
        C7603l.m1980e(dialogC3413j, "$confirmDialog");
        C5594i.m7839b().m7928X(myVipActivity.f25121C + 1).m2583k(C1493w.m21634f(myVipActivity)).mo2505d(new C6427c(dialogC3413j, myVipActivity));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_my_vip);
        m15552L0(findViewById(R.id.toolbar));
        m5558V0();
        m5559U0();
    }
}
