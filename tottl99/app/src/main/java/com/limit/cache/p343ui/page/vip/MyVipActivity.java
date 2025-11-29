package com.limit.cache.p343ui.page.vip;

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
import com.basics.frame.widget.DialogC3324g;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.vip.MyVipPriceAdapter;
import com.limit.cache.adapter.vip.MyVipRightAdapter;
import com.limit.cache.bean.MyVipEntity;
import com.limit.cache.bean.UpdateBuyEvent;
import com.limit.cache.bean.VipBuyData;
import com.limit.cache.dialog.SVipDialog;
import com.limit.cache.dialog.pay.VipSuccessDialog;
import com.limit.cache.p337d.C5352i;
import com.limit.cache.p337d.C5358m;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.p486fq.p000x2d5a7ca1.R;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.C7759c;
import p063c.p089d.p090a.p091j.C1427c;
import p063c.p089d.p090a.p093l.C1444i;
import p063c.p089d.p090a.p093l.C1445j;
import p063c.p089d.p090a.p093l.C1459v;
import p423f.C7118r;
import p423f.p426c0.C7086i;
import p423f.p426c0.C7095p;
import p423f.p437x.p438b.AbstractC7198a;
import p423f.p437x.p439c.AbstractC7236m;
import p423f.p437x.p439c.C7234l;

@SuppressLint({"SetTextI18n"})
/* renamed from: com.limit.cache.ui.page.vip.MyVipActivity */
/* loaded from: classes.dex */
public final class MyVipActivity extends BaseActivity {

    /* renamed from: A */
    private ImageView f22222A;

    /* renamed from: B */
    private View f22223B;

    /* renamed from: C */
    private int f22224C;

    /* renamed from: D */
    private TextView f22225D;

    /* renamed from: G */
    private String f22226G;

    /* renamed from: H */
    private String f22227H;

    /* renamed from: I */
    private TextView f22228I;

    /* renamed from: J */
    private WebView f22229J;

    /* renamed from: K */
    private List<? extends MyVipEntity.VipFirstEventItem> f22230K;

    /* renamed from: u */
    private MyVipPriceAdapter f22231u;

    /* renamed from: v */
    private MyVipRightAdapter f22232v;

    /* renamed from: w */
    private String f22233w;

    /* renamed from: x */
    private TextView f22234x;

    /* renamed from: y */
    private TextView f22235y;

    /* renamed from: z */
    private View f22236z;

    /* renamed from: com.limit.cache.ui.page.vip.MyVipActivity$a */
    /* loaded from: classes.dex */
    public static final class C6058a extends AbstractC5445c<MyVipEntity> {
        C6058a() {
            super(MyVipActivity.this, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(MyVipEntity myVipEntity) {
            MyVipActivity.this.m26503X0(myVipEntity);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.vip.MyVipActivity$b */
    /* loaded from: classes.dex */
    public static final class C6059b extends AbstractC7236m implements AbstractC7198a<C7118r> {
        C6059b() {
            super(0);
        }

        @Override // p423f.p437x.p438b.AbstractC7198a
        /* renamed from: b */
        public /* bridge */ /* synthetic */ C7118r mo21221b() {
            mo21740d();
            return C7118r.f26294a;
        }

        /* renamed from: d */
        public final void mo21740d() {
            C5352i.m23816R(MyVipActivity.this);
        }
    }

    /* renamed from: com.limit.cache.ui.page.vip.MyVipActivity$c */
    /* loaded from: classes.dex */
    public static final class C6060c extends AbstractC5445c<VipBuyData> {

        /* renamed from: d */
        final /* synthetic */ DialogC3324g f22239d;

        /* renamed from: e */
        final /* synthetic */ MyVipActivity f22240e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6060c(DialogC3324g dialogC3324g, MyVipActivity myVipActivity) {
            super(myVipActivity, true);
            this.f22239d = dialogC3324g;
            this.f22240e = myVipActivity;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: f */
        public void mo19353f(String str) {
            C7234l.m30617e(str, "msg");
            this.f22239d.dismiss();
            this.f22240e.m26507b1(str);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(VipBuyData vipBuyData) {
            String str = null;
            if (!C7234l.m30613a("4", vipBuyData == null ? null : vipBuyData.getType())) {
                if (vipBuyData != null) {
                    str = vipBuyData.getType();
                }
                if (!C7234l.m30613a(str, "5")) {
                    ApplicationC5319b.f20658h.mo12205h().setIs_vip(1);
                    this.f22239d.dismiss();
                    C7759c.m32683c().mo26425l(new UpdateBuyEvent());
                    C7759c.m32683c().mo26425l(new UpdateUserLocalDataEvent());
                    this.f22240e.m26490K0();
                    this.f22240e.m26509d1(vipBuyData);
                }
            }
            ApplicationC5319b.f20658h.mo12205h().setIs_super_vip(1);
            this.f22239d.dismiss();
            C7759c.m32683c().mo26425l(new UpdateBuyEvent());
            C7759c.m32683c().mo26425l(new UpdateUserLocalDataEvent());
            this.f22240e.m26490K0();
            this.f22240e.m26509d1(vipBuyData);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K0 */
    public final void m26490K0() {
        C5456i.m24297b().mo20986E().mo24599k(C1459v.m7424f(this)).mo24598d(new C6058a());
    }

    /* renamed from: L0 */
    private final void m26491L0() {
        this.f22225D = (TextView) findViewById(R.id.title);
        ((ImageView) findViewById(R$id.iv_back)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.vip.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyVipActivity.m26492M0(MyVipActivity.this, view);
            }
        });
        this.f22234x = (TextView) findViewById(R.id.tv_vip_date);
        this.f22236z = findViewById(R.id.tv_visitor_tips);
        this.f22222A = (ImageView) findViewById(R.id.iv_login_tips_vip);
        this.f22235y = (TextView) findViewById(R.id.tv_activity_my_vip_pay);
        this.f22223B = findViewById(R.id.tv_vip_open);
        this.f22228I = (TextView) findViewById(R.id.tv_vip_type);
        this.f22229J = (WebView) findViewById(R.id.tv_activity_my_vip_buy_hint);
        TextView textView = (TextView) findViewById(R.id.tv_nick);
        UserInfo mo12205h = ApplicationC5319b.f20658h.mo12205h();
        String str = null;
        textView.setText(mo12205h == null ? null : mo12205h.getNick_name());
        C1427c.C1428a c1428a = C1427c.f6839a;
        UserInfo mo12205h2 = ApplicationC5319b.f20658h.mo12205h();
        if (mo12205h2 != null) {
            str = mo12205h2.getAvatar();
        }
        ImageView imageView = (ImageView) findViewById(R$id.iv_head);
        C7234l.m30616d(imageView, "iv_head");
        c1428a.mo6738b(str, imageView, R.drawable.ic_head_l);
        ((TextView) findViewById(R$id.tv_activity_my_vip_pay)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.vip.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyVipActivity.m26493N0(MyVipActivity.this, view);
            }
        });
        ((TextView) findViewById(R$id.tv_vip_open)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.vip.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyVipActivity.m26494O0(MyVipActivity.this, view);
            }
        });
        m26504Y0();
        m26506a1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M0 */
    public static final void m26492M0(MyVipActivity myVipActivity, View view) {
        C7234l.m30617e(myVipActivity, "this$0");
        myVipActivity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N0 */
    public static final void m26493N0(MyVipActivity myVipActivity, View view) {
        C7234l.m30617e(myVipActivity, "this$0");
        myVipActivity.m26510e1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O0 */
    public static final void m26494O0(MyVipActivity myVipActivity, View view) {
        C7234l.m30617e(myVipActivity, "this$0");
        myVipActivity.m26510e1();
    }

    /* renamed from: U0 */
    private final void m26500U0() {
        MyVipEntity.MyVipItemEntity item;
        TextView textView = this.f22228I;
        if (textView == null) {
            return;
        }
        MyVipPriceAdapter myVipPriceAdapter = this.f22231u;
        String str = null;
        if (myVipPriceAdapter != null && (item = myVipPriceAdapter.getItem(this.f22224C)) != null) {
            str = item.getVip_text();
        }
        textView.setText(str);
    }

    /* renamed from: V0 */
    private final void m26501V0(int i) {
        List<? extends MyVipEntity.VipFirstEventItem> list = this.f22230K;
        if (list != null) {
            C7234l.m30615c(list);
            if (!list.isEmpty()) {
                WebView webView = this.f22229J;
                C7234l.m30615c(webView);
                webView.setVisibility(8);
                List<? extends MyVipEntity.VipFirstEventItem> list2 = this.f22230K;
                C7234l.m30615c(list2);
                int size = list2.size() - 1;
                if (size < 0) {
                    return;
                }
                int i2 = 0;
                while (true) {
                    int i3 = i2 + 1;
                    List<? extends MyVipEntity.VipFirstEventItem> list3 = this.f22230K;
                    C7234l.m30615c(list3);
                    if (list3.get(i2).getType() == i) {
                        WebView webView2 = this.f22229J;
                        C7234l.m30615c(webView2);
                        webView2.setVisibility(0);
                        WebView webView3 = this.f22229J;
                        C7234l.m30615c(webView3);
                        List<? extends MyVipEntity.VipFirstEventItem> list4 = this.f22230K;
                        C7234l.m30615c(list4);
                        webView3.loadDataWithBaseURL(null, C1444i.m7371d(list4.get(i2).getContent()), "text/html", "utf-8", null);
                        return;
                    } else if (i3 > size) {
                        return;
                    } else {
                        i2 = i3;
                    }
                }
            }
        }
        WebView webView4 = this.f22229J;
        C7234l.m30615c(webView4);
        webView4.setVisibility(8);
    }

    /* renamed from: W0 */
    private final void m26502W0(MyVipEntity myVipEntity) {
        boolean m30315m;
        boolean m30315m2;
        List<? extends MyVipEntity.VipFirstEventItem> list;
        UserInfo mo12205h = ApplicationC5319b.f20658h.mo12205h();
        if (mo12205h != null) {
            m30315m = C7095p.m30315m("0", mo12205h.getExpire_time1(), true);
            if (m30315m && myVipEntity != null) {
                m30315m2 = C7095p.m30315m(SdkVersion.MINI_VERSION, myVipEntity.getVip_first_event().getStatus(), true);
                if (m30315m2) {
                    this.f22230K = myVipEntity.getVip_first_event().getInfo();
                    MyVipPriceAdapter myVipPriceAdapter = this.f22231u;
                    C7234l.m30615c(myVipPriceAdapter);
                    int size = myVipPriceAdapter.getData().size();
                    if (this.f22231u != null && size > 0 && (list = this.f22230K) != null) {
                        C7234l.m30615c(list);
                        if (!list.isEmpty()) {
                            MyVipPriceAdapter myVipPriceAdapter2 = this.f22231u;
                            C7234l.m30615c(myVipPriceAdapter2);
                            m26501V0(myVipPriceAdapter2.getData().get(this.f22224C).getType());
                            return;
                        }
                    }
                }
            }
        }
        WebView webView = this.f22229J;
        C7234l.m30615c(webView);
        webView.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X0 */
    public final void m26503X0(MyVipEntity myVipEntity) {
        if (myVipEntity == null) {
            return;
        }
        List<MyVipEntity.MyVipItemEntity> vip = myVipEntity.getVip();
        C7234l.m30616d(vip, "entity.vip");
        if (!vip.isEmpty()) {
            this.f22224C = myVipEntity.getVip().size() - 1;
            myVipEntity.getVip().get(this.f22224C).setChecked(true);
            this.f22233w = C1445j.m7379a(myVipEntity.getVip().get(this.f22224C).getPrice());
            TextView textView = (TextView) findViewById(R$id.tv_price);
            C7234l.m30615c(textView);
            textView.setText(this.f22233w);
            MyVipPriceAdapter myVipPriceAdapter = this.f22231u;
            C7234l.m30615c(myVipPriceAdapter);
            myVipPriceAdapter.setNewData(myVipEntity.getVip());
        }
        MyVipRightAdapter myVipRightAdapter = this.f22232v;
        C7234l.m30615c(myVipRightAdapter);
        myVipRightAdapter.setNewData(myVipEntity.getInfo());
        this.f22226G = myVipEntity.getIs_vip().getExpire_time();
        MyVipEntity.MyVipTimeEntity is_super_vip = myVipEntity.getIs_super_vip();
        this.f22227H = is_super_vip == null ? null : is_super_vip.getSuper_vip_expire_time();
        ApplicationC5319b.f20658h.mo12205h().setIs_vip(myVipEntity.getIs_vip().getIs_vip());
        if (myVipEntity.getIs_super_vip() != null) {
            ApplicationC5319b.f20658h.mo12205h().setIs_super_vip(myVipEntity.getIs_super_vip().getIs_super_vip());
        }
        m26506a1();
        m26502W0(myVipEntity);
        m26500U0();
    }

    /* renamed from: Y0 */
    private final void m26504Y0() {
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.rlv_activity_my_vip_price);
        RecyclerView recyclerView2 = (RecyclerView) findViewById(R.id.rlv_vip_right);
        ArrayList arrayList = new ArrayList();
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 3);
        GridLayoutManager gridLayoutManager2 = new GridLayoutManager(this, 2);
        recyclerView.setLayoutManager(gridLayoutManager);
        recyclerView2.setLayoutManager(gridLayoutManager2);
        this.f22231u = new MyVipPriceAdapter(R.layout.item_my_vip_price, arrayList);
        this.f22232v = new MyVipRightAdapter();
        recyclerView.setAdapter(this.f22231u);
        recyclerView2.setAdapter(this.f22232v);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView2.setNestedScrollingEnabled(false);
        MyVipPriceAdapter myVipPriceAdapter = this.f22231u;
        C7234l.m30615c(myVipPriceAdapter);
        myVipPriceAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.vip.c
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                MyVipActivity.m26505Z0(MyVipActivity.this, baseQuickAdapter, view, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z0 */
    public static final void m26505Z0(MyVipActivity myVipActivity, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7234l.m30617e(myVipActivity, "this$0");
        MyVipPriceAdapter myVipPriceAdapter = myVipActivity.f22231u;
        C7234l.m30615c(myVipPriceAdapter);
        int itemCount = myVipPriceAdapter.getItemCount();
        if (itemCount > 0) {
            int i2 = 0;
            while (true) {
                int i3 = i2 + 1;
                MyVipPriceAdapter myVipPriceAdapter2 = myVipActivity.f22231u;
                C7234l.m30615c(myVipPriceAdapter2);
                myVipPriceAdapter2.getData().get(i2).setChecked(i2 == i);
                if (i3 >= itemCount) {
                    break;
                }
                i2 = i3;
            }
        }
        myVipActivity.f22224C = i;
        MyVipPriceAdapter myVipPriceAdapter3 = myVipActivity.f22231u;
        C7234l.m30615c(myVipPriceAdapter3);
        MyVipEntity.MyVipItemEntity item = myVipPriceAdapter3.getItem(i);
        C7234l.m30615c(item);
        myVipActivity.f22233w = C1445j.m7379a(item.getPrice());
        MyVipPriceAdapter myVipPriceAdapter4 = myVipActivity.f22231u;
        C7234l.m30615c(myVipPriceAdapter4);
        myVipPriceAdapter4.notifyDataSetChanged();
        TextView textView = (TextView) myVipActivity.findViewById(R$id.tv_price);
        C7234l.m30615c(textView);
        textView.setText(myVipActivity.f22233w);
        MyVipPriceAdapter myVipPriceAdapter5 = myVipActivity.f22231u;
        C7234l.m30615c(myVipPriceAdapter5);
        MyVipEntity.MyVipItemEntity item2 = myVipPriceAdapter5.getItem(i);
        C7234l.m30615c(item2);
        myVipActivity.m26501V0(item2.getType());
        myVipActivity.m26500U0();
    }

    /* renamed from: a1 */
    private final void m26506a1() {
        TextView textView;
        StringBuilder sb;
        String str;
        boolean mo12208k = ApplicationC5319b.f20658h.mo12208k();
        boolean mo12207j = ApplicationC5319b.f20658h.mo12207j();
        TextView textView2 = this.f22225D;
        C7234l.m30615c(textView2);
        textView2.setText(mo12207j ? R.string.kumi_super_vip_member : mo12208k ? R.string.kumi_vip_member : R.string.kumi_vip);
        View view = this.f22236z;
        C7234l.m30615c(view);
        int i = 4;
        view.setVisibility((mo12208k || mo12207j) ? 4 : 0);
        ImageView imageView = this.f22222A;
        C7234l.m30615c(imageView);
        imageView.setVisibility((mo12208k || mo12207j) ? 0 : 4);
        TextView textView3 = this.f22234x;
        C7234l.m30615c(textView3);
        textView3.setVisibility((mo12208k || mo12207j) ? 0 : 4);
        View view2 = this.f22223B;
        C7234l.m30615c(view2);
        if (!mo12208k && !mo12207j) {
            i = 0;
        }
        view2.setVisibility(i);
        if (ApplicationC5319b.f20658h.mo12205h().getSex() != 0) {
            int i2 = R$id.icon_sex;
            ImageView imageView2 = (ImageView) findViewById(i2);
            C7234l.m30615c(imageView2);
            imageView2.setVisibility(0);
            int sex = ApplicationC5319b.f20658h.mo12205h().getSex();
            ImageView imageView3 = (ImageView) findViewById(i2);
            C7234l.m30615c(imageView3);
            imageView3.setImageResource(sex == 2 ? R.drawable.icon_sex_woman : R.drawable.icon_sex_male);
        } else {
            ImageView imageView4 = (ImageView) findViewById(R$id.icon_sex);
            C7234l.m30615c(imageView4);
            imageView4.setVisibility(8);
        }
        if (mo12207j) {
            ImageView imageView5 = this.f22222A;
            C7234l.m30615c(imageView5);
            imageView5.setImageResource(R.drawable.super_vip);
            TextView textView4 = this.f22235y;
            C7234l.m30615c(textView4);
            textView4.setText(R.string.mine_vip_btn_now_buy);
            textView = this.f22234x;
            C7234l.m30615c(textView);
            sb = new StringBuilder();
            sb.append("SVIP会员至:");
            str = this.f22227H;
        } else if (!mo12208k) {
            TextView textView5 = this.f22235y;
            C7234l.m30615c(textView5);
            textView5.setText(R.string.open_now);
            return;
        } else {
            ImageView imageView6 = this.f22222A;
            C7234l.m30615c(imageView6);
            imageView6.setImageResource(R.drawable.icon_mine_name_vip);
            TextView textView6 = this.f22235y;
            C7234l.m30615c(textView6);
            textView6.setText(R.string.mine_vip_btn_now_buy);
            textView = this.f22234x;
            C7234l.m30615c(textView);
            sb = new StringBuilder();
            sb.append("VIP会员至:");
            str = this.f22226G;
        }
        sb.append((Object) str);
        sb.append("到期");
        textView.setText(sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b1 */
    public final void m26507b1(String str) {
        C5358m.f20746a.mo20837n(this, str, new C6059b());
    }

    /* renamed from: c1 */
    private final void m26508c1() {
        new SVipDialog().show(mo3155c0(), "SVipDialog");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d1 */
    public final void m26509d1(VipBuyData vipBuyData) {
        boolean m30315m;
        boolean m30315m2;
        boolean m30315m3;
        boolean m30315m4;
        boolean m30315m5;
        String str;
        String m30304f;
        if (vipBuyData != null) {
            m30315m = C7095p.m30315m(SdkVersion.MINI_VERSION, vipBuyData.getType(), true);
            String str2 = "";
            if (m30315m) {
                str = "黄金月卡";
            } else {
                m30315m2 = C7095p.m30315m("2", vipBuyData.getType(), true);
                if (m30315m2) {
                    str = "铂金季卡";
                } else {
                    m30315m3 = C7095p.m30315m("3", vipBuyData.getType(), true);
                    if (m30315m3) {
                        str = "钻石年卡";
                    } else {
                        m30315m4 = C7095p.m30315m("4", vipBuyData.getType(), true);
                        if (m30315m4) {
                            str = "超级至尊永久卡";
                        } else {
                            m30315m5 = C7095p.m30315m("5", vipBuyData.getType(), true);
                            str = m30315m5 ? "超级年卡" : str2;
                        }
                    }
                }
            }
            m30304f = C7086i.m30304f("\n                恭喜您！已开通" + str + ",畅享看片特权～\n                有效期至 " + vipBuyData.getExpire_time() + "\n                ");
            double give_amount = vipBuyData.getGive_amount();
            if (give_amount > 0.0d) {
                str2 = give_amount + str2;
            }
            new VipSuccessDialog(m30304f, str2).show(mo3155c0(), "VipSuccessDialog");
        }
    }

    /* renamed from: e1 */
    private final void m26510e1() {
        final DialogC3324g dialogC3324g = new DialogC3324g(this, Html.fromHtml("确认支付<br/>确认支付<font color='#FF940E'>" + ((Object) this.f22233w) + "</font>陌币?"));
        dialogC3324g.show();
        dialogC3324g.mo12558f("确认支付");
        dialogC3324g.mo12559g(new DialogC3324g.AbstractC3325a() { // from class: com.limit.cache.ui.page.vip.e
            @Override // com.basics.frame.widget.DialogC3324g.AbstractC3325a
            /* renamed from: a */
            public final void mo12564a() {
                MyVipActivity.m26511f1(MyVipActivity.this, dialogC3324g);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f1 */
    public static final void m26511f1(MyVipActivity myVipActivity, DialogC3324g dialogC3324g) {
        MyVipEntity.MyVipItemEntity item;
        C7234l.m30617e(myVipActivity, "this$0");
        C7234l.m30617e(dialogC3324g, "$confirmDialog");
        MyVipPriceAdapter myVipPriceAdapter = myVipActivity.f22231u;
        Integer num = null;
        if (myVipPriceAdapter != null && (item = myVipPriceAdapter.getItem(myVipActivity.f22224C)) != null) {
            num = Integer.valueOf(item.getType());
        }
        if (num != null) {
            C5456i.m24297b().mo21004N(num.intValue()).mo24599k(C1459v.m7424f(myVipActivity)).mo24598d(new C6060c(dialogC3324g, myVipActivity));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_my_vip);
        mo12187B0(findViewById(R.id.toolbar));
        m26491L0();
        m26490K0();
        m26508c1();
    }
}
