package com.slzhibo.library.p018ui.activity.mylive;

import android.content.Intent;
import android.os.Bundle;
import android.support.p001v4.content.ContextCompat;
import android.text.TextUtils;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.HJShopEntity;
import com.slzhibo.library.model.LiveHelperAppConfigEntity;
import com.slzhibo.library.model.MessageDetailEntity;
import com.slzhibo.library.model.MyLiveEntity;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.model.event.LoginEvent;
import com.slzhibo.library.model.event.NobilityOpenEvent;
import com.slzhibo.library.p018ui.activity.home.AnchorAuthActivity;
import com.slzhibo.library.p018ui.activity.home.AnchorAuthResultActivity;
import com.slzhibo.library.p018ui.activity.home.WebViewActivity;
import com.slzhibo.library.p018ui.activity.mylive.MyLiveActivity;
import com.slzhibo.library.p018ui.activity.noble.NobilityOpenActivity;
import com.slzhibo.library.p018ui.activity.noble.NobilityPrivilegeActivity;
import com.slzhibo.library.p018ui.activity.shelf.HJProductBuyActivity;
import com.slzhibo.library.p018ui.activity.shelf.HJProductConfigActivity;
import com.slzhibo.library.p018ui.view.dialog.alert.WarnDialog;
import com.slzhibo.library.p018ui.view.widget.StateView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.UserInfoManager;
import p067e.p304t.p305a.p316h.p327e.MyLivePresenter;
import p067e.p304t.p305a.p316h.p328f.p341g.IMyLiveView;
import p067e.p304t.p305a.p432i.RxViewUtils;

/* renamed from: com.slzhibo.library.ui.activity.mylive.MyLiveActivity */
/* loaded from: classes2.dex */
public class MyLiveActivity extends BaseActivity<MyLivePresenter> implements IMyLiveView {

    /* renamed from: A */
    public ImageView f5358A;

    /* renamed from: B */
    public ImageView f5359B;

    /* renamed from: C */
    public CheckBox f5360C;

    /* renamed from: D */
    public TextView f5361D;

    /* renamed from: E */
    public boolean f5362E = false;

    /* renamed from: F */
    public boolean f5363F = false;

    /* renamed from: G */
    public int f5364G = 500;

    /* renamed from: n */
    public TextView f5365n;

    /* renamed from: o */
    public TextView f5366o;

    /* renamed from: p */
    public TextView f5367p;

    /* renamed from: q */
    public TextView f5368q;

    /* renamed from: r */
    public TextView f5369r;

    /* renamed from: s */
    public LinearLayout f5370s;

    /* renamed from: t */
    public LinearLayout f5371t;

    /* renamed from: u */
    public LinearLayout f5372u;

    /* renamed from: v */
    public LinearLayout f5373v;

    /* renamed from: w */
    public FrameLayout f5374w;

    /* renamed from: x */
    public LinearLayout f5375x;

    /* renamed from: y */
    public ImageView f5376y;

    /* renamed from: z */
    public ImageView f5377z;

    /* renamed from: com.slzhibo.library.ui.activity.mylive.MyLiveActivity$a */
    /* loaded from: classes2.dex */
    public class C2154a implements CompoundButton.OnCheckedChangeListener {
        public C2154a(MyLiveActivity myLiveActivity) {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            SysConfigInfoManager.getInstance().setEnableBackgroundPlay(z);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.mylive.MyLiveActivity$b */
    /* loaded from: classes2.dex */
    public class C2155b implements ResultCallBack<MessageDetailEntity> {
        public C2155b() {
        }

        /* renamed from: a */
        public void onSuccess(MessageDetailEntity messageDetailEntity) {
            if (messageDetailEntity != null && messageDetailEntity.isUnReadFlag()) {
                MyLiveActivity.this.f5359B.setVisibility(0);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.mylive.MyLiveActivity$c */
    /* loaded from: classes2.dex */
    public class C2156c implements ResultCallBack<MessageDetailEntity> {
        public C2156c() {
        }

        /* renamed from: a */
        public void onSuccess(MessageDetailEntity messageDetailEntity) {
            if (messageDetailEntity != null && messageDetailEntity.isUnReadFlag()) {
                MyLiveActivity.this.f5358A.setVisibility(0);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.mylive.MyLiveActivity$d */
    /* loaded from: classes2.dex */
    public class C2157d implements ResultCallBack<HJShopEntity> {
        public C2157d() {
        }

        /* renamed from: a */
        public void onSuccess(HJShopEntity hJShopEntity) {
            if (hJShopEntity == null || TextUtils.isEmpty(hJShopEntity.shelfId) || TextUtils.isEmpty(hJShopEntity.shopId)) {
                MyLiveActivity.this.m17420g(false);
            } else {
                MyLiveActivity.this.m17420g(true);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: B */
    public int mo17093B() {
        return R$layout.fq_activity_my_live;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: G */
    public void mo17092G() {
        super.mo17092G();
        this.f4604f.setOnRetryClickListener(new StateView.AbstractC2856e() { // from class: e.t.a.h.a.c.k2
            @Override // com.slzhibo.library.p018ui.view.widget.StateView.AbstractC2856e
            /* renamed from: a */
            public final void mo3390a() {
                MyLiveActivity.this.m17412k0();
            }
        });
        RxViewUtils.m1121a().m1120a(findViewById(R$id.rl_live_grade), this.f5364G, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.a.c.t1
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                MyLiveActivity.this.m17429a(obj);
            }
        });
        RxViewUtils.m1121a().m1120a(findViewById(R$id.rl_auth), this.f5364G, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.a.c.x1
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                MyLiveActivity.this.m17411l(obj);
            }
        });
        RxViewUtils.m1121a().m1120a(findViewById(R$id.tv_income_record), this.f5364G, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.a.c.u1
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                MyLiveActivity.this.m17406p(obj);
            }
        });
        RxViewUtils.m1121a().m1120a(findViewById(R$id.tv_watch_record), this.f5364G, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.a.c.j2
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                MyLiveActivity.this.m17405q(obj);
            }
        });
        RxViewUtils.m1121a().m1120a(findViewById(R$id.tv_my_title), this.f5364G, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.a.c.b2
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                MyLiveActivity.this.m17404r(obj);
            }
        });
        RxViewUtils.m1121a().m1120a(findViewById(R$id.tv_my_income), this.f5364G, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.a.c.y1
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                MyLiveActivity.this.m17403s(obj);
            }
        });
        RxViewUtils.m1121a().m1120a(findViewById(R$id.tv_dedicate), this.f5364G, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.a.c.p1
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                MyLiveActivity.this.m17402t(obj);
            }
        });
        RxViewUtils.m1121a().m1120a(findViewById(R$id.tv_house_setting), this.f5364G, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.a.c.z1
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                MyLiveActivity.this.m17401u(obj);
            }
        });
        RxViewUtils.m1121a().m1120a(findViewById(R$id.tv_banned_setting), this.f5364G, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.a.c.f2
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                MyLiveActivity.this.m17400v(obj);
            }
        });
        RxViewUtils.m1121a().m1120a(findViewById(R$id.tv_live_pre_notice), this.f5364G, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.a.c.q1
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                MyLiveActivity.this.m17427b(obj);
            }
        });
        RxViewUtils.m1121a().m1120a(findViewById(R$id.tv_live_give_awards), this.f5364G, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.a.c.g2
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                MyLiveActivity.this.m17426c(obj);
            }
        });
        RxViewUtils.m1121a().m1120a(findViewById(R$id.tv_my_ticket), this.f5364G, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.a.c.s1
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                MyLiveActivity.this.m17425d(obj);
            }
        });
        RxViewUtils.m1121a().m1120a(findViewById(R$id.tv_awards), this.f5364G, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.a.c.e2
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                MyLiveActivity.this.m17424e(obj);
            }
        });
        RxViewUtils.m1121a().m1120a(findViewById(R$id.rl_live_anchor_grade), this.f5364G, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.a.c.c2
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                MyLiveActivity.this.m17423f(obj);
            }
        });
        RxViewUtils.m1121a().m1120a(findViewById(R$id.tv_my_clan), this.f5364G, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.a.c.r1
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                MyLiveActivity.this.m17421g(obj);
            }
        });
        RxViewUtils.m1121a().m1120a(this.f5372u, this.f5364G, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.a.c.d2
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                MyLiveActivity.this.m17419h(obj);
            }
        });
        RxViewUtils.m1121a().m1120a(findViewById(R$id.rl_my_nobility), this.f5364G, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.a.c.l2
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                MyLiveActivity.this.m17417i(obj);
            }
        });
        RxViewUtils.m1121a().m1120a(findViewById(R$id.tv_anchor_college), this.f5364G, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.a.c.h2
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                MyLiveActivity.this.m17415j(obj);
            }
        });
        RxViewUtils.m1121a().m1120a(findViewById(R$id.tv_clan_business_income), this.f5364G, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.a.c.w1
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                MyLiveActivity.this.m17413k(obj);
            }
        });
        RxViewUtils.m1121a().m1120a(findViewById(R$id.tv_anchor_business_income), this.f5364G, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.a.c.a2
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                MyLiveActivity.this.m17409m(obj);
            }
        });
        RxViewUtils.m1121a().m1120a(findViewById(R$id.ll_buy_product), this.f5364G, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.a.c.v1
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                MyLiveActivity.this.m17408n(obj);
            }
        });
        RxViewUtils.m1121a().m1120a(findViewById(R$id.rl_live_hj), this.f5364G, new RxViewUtils.AbstractC6055c() { // from class: e.t.a.h.a.c.i2
            @Override // p067e.p304t.p305a.p432i.RxViewUtils.AbstractC6055c
            /* renamed from: a */
            public final void mo1118a(Object obj) {
                MyLiveActivity.this.m17407o(obj);
            }
        });
        this.f5360C.setOnCheckedChangeListener(new C2154a(this));
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: Q */
    public View mo17146Q() {
        return findViewById(R$id.fl_content_view);
    }

    /* renamed from: c */
    public /* synthetic */ void m17426c(Object obj) {
        this.f5359B.setVisibility(4);
        Intent intent = new Intent(this.f4601c, AwardHistoryActivity.class);
        intent.putExtra(ConstantUtils.RESULT_FLAG, false);
        startActivity(intent);
    }

    /* renamed from: d */
    public /* synthetic */ void m17425d(Object obj) {
        m18406b(MyTicketActivity.class);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IMyLiveView
    /* renamed from: e */
    public void mo3114e() {
    }

    /* renamed from: e */
    public /* synthetic */ void m17424e(Object obj) {
        this.f5358A.setVisibility(4);
        Intent intent = new Intent(this.f4601c, AwardHistoryActivity.class);
        intent.putExtra(ConstantUtils.RESULT_FLAG, true);
        startActivity(intent);
    }

    /* renamed from: f */
    public /* synthetic */ void m17423f(Object obj) {
        m18406b(AnchorGradeActivity.class);
    }

    /* renamed from: g */
    public /* synthetic */ void m17421g(Object obj) {
        m18406b(MyClanActivity.class);
    }

    /* renamed from: h */
    public /* synthetic */ void m17419h(Object obj) {
        if (AppUtils.isConsumptionPermissionUser(this.f4601c)) {
            Intent intent = new Intent(this.f4601c, CarMallActivity.class);
            intent.putExtra(ConstantUtils.RESULT_FLAG, false);
            startActivity(intent);
        }
    }

    /* renamed from: h0 */
    public final String m17418h0() {
        return AppUtils.getUploadUrl() + "html/dist/index.html?" + System.currentTimeMillis();
    }

    /* renamed from: i */
    public /* synthetic */ void m17417i(Object obj) {
        if (AppUtils.isConsumptionPermissionUser(this.f4601c)) {
            if (SysConfigInfoManager.getInstance().isEnableNobilityGuide()) {
                SysConfigInfoManager.getInstance().setEnableNobilityGuide(false);
                this.f5377z.setVisibility(4);
            }
            if (AppUtils.isNobilityUser()) {
                m18410a(NobilityPrivilegeActivity.class);
            } else {
                m18410a(NobilityOpenActivity.class);
            }
        }
    }

    /* renamed from: i0 */
    public final void m17416i0() {
        this.f5365n.setText(AppUtils.isNobilityUser() ? R$string.fq_nobility_my : R$string.fq_text_live_nobility);
        int i = 0;
        this.f5374w.setVisibility(AppUtils.isEnableNobility() ? 0 : 8);
        ImageView imageView = this.f5377z;
        if (!SysConfigInfoManager.getInstance().isEnableNobilityGuide()) {
            i = 4;
        }
        imageView.setVisibility(i);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        m18395i(R$string.fq_my_live);
        this.f5365n = (TextView) findViewById(R$id.tv_my_nobility);
        this.f5366o = (TextView) findViewById(R$id.tv_auth);
        this.f5367p = (TextView) findViewById(R$id.tv_live_grade);
        this.f5368q = (TextView) findViewById(R$id.tv_live_anchor_grade);
        this.f5369r = (TextView) findViewById(R$id.tv_my_income);
        LinearLayout linearLayout = (LinearLayout) findViewById(R$id.ll_my_ticket_bg);
        this.f5370s = (LinearLayout) findViewById(R$id.ll_anchor_bg);
        this.f5371t = (LinearLayout) findViewById(R$id.ll_anchor_grade_bg);
        this.f5372u = (LinearLayout) findViewById(R$id.ll_my_car);
        this.f5376y = (ImageView) findViewById(R$id.iv_badge);
        this.f5377z = (ImageView) findViewById(R$id.iv_dot);
        this.f5375x = (LinearLayout) findViewById(R$id.ll_nobility_car_bg);
        this.f5374w = (FrameLayout) findViewById(R$id.rl_my_nobility);
        this.f5373v = (LinearLayout) findViewById(R$id.ll_my_clan_bg);
        this.f5358A = (ImageView) findViewById(R$id.iv_awards_red);
        this.f5359B = (ImageView) findViewById(R$id.iv_give_awards_red);
        this.f5360C = (CheckBox) findViewById(R$id.cb_background_play);
        this.f5361D = (TextView) findViewById(R$id.tv_live_shelf);
        this.f5377z.setSelected(true);
        this.f5360C.setChecked(SysConfigInfoManager.getInstance().isEnableBackgroundPlay());
        m17416i0();
        m17412k0();
    }

    /* renamed from: j */
    public /* synthetic */ void m17415j(Object obj) {
        Intent intent = new Intent(this.f4601c, WebViewActivity.class);
        intent.putExtra("url", m17418h0());
        intent.putExtra("title", getString(R$string.fq_anchor_college));
        startActivity(intent);
    }

    /* renamed from: j0 */
    public final void m17414j0() {
        int nobilityType = UserInfoManager.getInstance().getNobilityType();
        if (SysConfigInfoManager.getInstance().isEnableNobilityGuide() || !AppUtils.isNobilityUser(nobilityType)) {
            this.f5376y.setImageResource(R$drawable.fq_ic_my_live_default_nobility);
        } else {
            this.f5376y.setImageResource(AppUtils.getNobilityBadgeDrawableRes(nobilityType));
        }
    }

    /* renamed from: k */
    public /* synthetic */ void m17413k(Object obj) {
        m17422f(true);
    }

    /* renamed from: l */
    public /* synthetic */ void m17411l(Object obj) {
        if (AppUtils.isLogin(this.f4601c)) {
            ((MyLivePresenter) this.f4602d).m3759l();
        }
    }

    /* renamed from: l0 */
    public final void m17412k0() {
        ((MyLivePresenter) this.f4602d).m3770a(this.f4604f, true);
        ((MyLivePresenter) this.f4602d).m3760k();
        ((MyLivePresenter) this.f4602d).m3768a(true, (ResultCallBack<MessageDetailEntity>) new C2156c());
        ((MyLivePresenter) this.f4602d).m3771a((ResultCallBack<HJShopEntity>) new C2157d(), false);
    }

    /* renamed from: m */
    public /* synthetic */ void m17409m(Object obj) {
        m17422f(false);
    }

    /* renamed from: n */
    public /* synthetic */ void m17408n(Object obj) {
        m18410a(HJProductBuyActivity.class);
    }

    /* renamed from: o */
    public /* synthetic */ void m17407o(Object obj) {
        if (this.f5363F) {
            m18406b(HJProductConfigActivity.class);
        } else {
            ((MyLivePresenter) this.f4602d).m3771a((ResultCallBack<HJShopEntity>) new p067e.p304t.p305a.p316h.p317a.p320c.MyLiveActivity(this), true);
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void onEventMainThread(BaseEvent baseEvent) {
        super.onEventMainThread(baseEvent);
        if (baseEvent instanceof LoginEvent) {
            m17416i0();
            m17412k0();
        } else if (baseEvent instanceof NobilityOpenEvent) {
            NobilityOpenEvent nobilityOpenEvent = (NobilityOpenEvent) baseEvent;
            if (nobilityOpenEvent.isOpenSuccess) {
                m18394i(nobilityOpenEvent.toastTips);
            }
            m17414j0();
        }
    }

    /* renamed from: p */
    public /* synthetic */ void m17406p(Object obj) {
        if (AppUtils.isConsumptionPermissionUser(this.f4601c)) {
            Intent intent = new Intent(this.f4601c, MyAccountActivity.class);
            intent.putExtra(ConstantUtils.IS_AUTH, this.f5362E);
            startActivity(intent);
        }
    }

    /* renamed from: q */
    public /* synthetic */ void m17405q(Object obj) {
        m18404c(WatchRecordActivity.class);
    }

    /* renamed from: r */
    public /* synthetic */ void m17404r(Object obj) {
        m18404c(WearCenterActivity.class);
    }

    /* renamed from: s */
    public /* synthetic */ void m17403s(Object obj) {
        if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
            SLLiveSDK.getSingleton().sdkCallbackListener.onIncomeWithdrawalListener(this.f4601c);
        }
    }

    /* renamed from: t */
    public /* synthetic */ void m17402t(Object obj) {
        m18406b(DedicateTopActivity.class);
    }

    /* renamed from: u */
    public /* synthetic */ void m17401u(Object obj) {
        m18406b(HouseSettingActivity.class);
    }

    /* renamed from: v */
    public /* synthetic */ void m17400v(Object obj) {
        m18406b(BannedSettingActivity.class);
    }

    /* renamed from: b */
    public /* synthetic */ void m17427b(Object obj) {
        m18406b(LivePreNoticeActivity.class);
    }

    /* renamed from: f */
    public final void m17422f(boolean z) {
        Intent intent = new Intent(this.f4601c, WebViewActivity.class);
        intent.putExtra("url", AppUtils.getImgDownloadURl() + "build/business-activity.html");
        intent.putExtra("title", getString(R$string.fq_yx_business_activity_income));
        startActivity(intent);
    }

    /* renamed from: g */
    public final void m17420g(boolean z) {
        this.f5363F = z;
        this.f5361D.setText(this.f5363F ? R$string.fq_hj_already_opened : R$string.fq_btn_open);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: z  reason: avoid collision after fix types in other method */
    public MyLivePresenter mo17085z() {
        return new MyLivePresenter(this.f4601c, this);
    }

    /* renamed from: a */
    public /* synthetic */ void m17429a(Object obj) {
        m18404c(UserGradeActivity.class);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IMyLiveView
    /* renamed from: b */
    public void mo3116b(UserEntity userEntity) {
        this.f5367p.setText(String.format(getString(R$string.fq_lv), AppUtils.formatExpGrade(userEntity.expGrade)));
        UserInfoManager.getInstance().setNobilityType(userEntity.nobilityType);
        UserInfoManager.getInstance().setExpGrade(userEntity.expGrade);
        m17414j0();
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IMyLiveView
    /* renamed from: a */
    public void mo3117a(MyLiveEntity myLiveEntity) {
        if (myLiveEntity != null) {
            SysConfigInfoManager.getInstance().setEnableCar(myLiveEntity.openCar);
            this.f5362E = TextUtils.equals("1", myLiveEntity.role);
            this.f5366o.setText(this.f5362E ? R$string.fq_already_identy : R$string.fq_no_identy);
            this.f5366o.setTextColor(ContextCompat.getColor(this.f4601c, this.f5362E ? R$color.fq_text_gray : R$color.fq_colorRed));
            if (this.f5362E) {
                ((MyLivePresenter) this.f4602d).m3762i();
                ((MyLivePresenter) this.f4602d).m3768a(false, (ResultCallBack<MessageDetailEntity>) new C2155b());
            }
            this.f5370s.setVisibility(this.f5362E ? 0 : 8);
            this.f5371t.setVisibility(this.f5362E ? 0 : 8);
            this.f5369r.setVisibility(this.f5362E ? 0 : 8);
            this.f5372u.setVisibility(myLiveEntity.openCar ? 0 : 8);
            if (AppUtils.isEnableNobility() || myLiveEntity.openCar) {
                this.f5375x.setVisibility(0);
            } else {
                this.f5375x.setVisibility(8);
            }
            if (TextUtils.equals(myLiveEntity.role, "4")) {
                this.f5370s.setVisibility(8);
                this.f5371t.setVisibility(8);
                this.f5369r.setVisibility(0);
                this.f5373v.setVisibility(0);
            }
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IMyLiveView
    /* renamed from: c */
    public void mo3115c(AnchorEntity anchorEntity) {
        this.f5368q.setText(String.format(getString(R$string.fq_lv), AppUtils.formatExpGrade(anchorEntity.expGrade)));
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IMyLiveView
    /* renamed from: a */
    public void mo3119a(AnchorEntity anchorEntity) {
        if (anchorEntity != null) {
            int i = anchorEntity.isChecked;
            if (i == -2) {
                Intent intent = new Intent(this.f4601c, AnchorAuthActivity.class);
                intent.putExtra(ConstantUtils.AUTH_TYPE, anchorEntity.isChecked);
                startActivity(intent);
            } else if (i == -1 || i == 0) {
                Intent intent2 = new Intent(this.f4601c, AnchorAuthResultActivity.class);
                intent2.putExtra(ConstantUtils.AUTH_TYPE, anchorEntity.isChecked);
                startActivity(intent2);
            } else if (i == 1) {
                if (anchorEntity.isFrozenFlag()) {
                    WarnDialog.m14685a("FROZEN_TIP").show(getSupportFragmentManager());
                } else {
                    ((MyLivePresenter) this.f4602d).m3761j();
                }
            }
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IMyLiveView
    /* renamed from: a */
    public void mo3118a(LiveHelperAppConfigEntity liveHelperAppConfigEntity) {
        if (liveHelperAppConfigEntity == null) {
            m18393j(R$string.fq_start_live_helper_error_tips);
        } else if (TextUtils.isEmpty(liveHelperAppConfigEntity.androidPackageName)) {
            m18393j(R$string.fq_start_live_helper_error_tips);
        } else {
            AppUtils.toLiveHelperApp(this.f4601c, liveHelperAppConfigEntity.androidPackageName, liveHelperAppConfigEntity.startLiveAppDownloadUrl, getSupportFragmentManager());
        }
    }
}
