package com.slzhibo.library.p018ui.activity.home;

import android.os.Bundle;
import android.support.annotation.DrawableRes;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.LiveHelperAppConfigEntity;
import com.slzhibo.library.p018ui.activity.home.AnchorAuthResultActivity;
import com.slzhibo.library.p018ui.view.dialog.CommonRuleTipsDialog;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p067e.p304t.p305a.p316h.p327e.AnchorAuthResultPresenter;
import p067e.p304t.p305a.p316h.p328f.p341g.IAnchorAuthResultView;
import p481f.p482a.Observable;
import p481f.p482a.Observer;
import p481f.p482a.p504x.p506c.AndroidSchedulers;
import p481f.p482a.p507y.Disposable;

/* renamed from: com.slzhibo.library.ui.activity.home.AnchorAuthResultActivity */
/* loaded from: classes2.dex */
public class AnchorAuthResultActivity extends BaseActivity<AnchorAuthResultPresenter> implements IAnchorAuthResultView {

    /* renamed from: A */
    public LinearLayout f4682A;

    /* renamed from: B */
    public ImageView f4683B;

    /* renamed from: C */
    public TextView f4684C;

    /* renamed from: D */
    public int f4685D;

    /* renamed from: E */
    public String f4686E;

    /* renamed from: F */
    public String f4687F;

    /* renamed from: G */
    public List<LiveHelperAppConfigEntity.ChannelConfigEntity> f4688G;

    /* renamed from: n */
    public ImageView f4689n;

    /* renamed from: o */
    public TextView f4690o;

    /* renamed from: p */
    public TextView f4691p;

    /* renamed from: q */
    public TextView f4692q;

    /* renamed from: r */
    public TextView f4693r;

    /* renamed from: s */
    public LinearLayout f4694s;

    /* renamed from: t */
    public TextView f4695t;

    /* renamed from: u */
    public LinearLayout f4696u;

    /* renamed from: v */
    public ImageView f4697v;

    /* renamed from: w */
    public TextView f4698w;

    /* renamed from: x */
    public LinearLayout f4699x;

    /* renamed from: y */
    public ImageView f4700y;

    /* renamed from: z */
    public TextView f4701z;

    /* renamed from: com.slzhibo.library.ui.activity.home.AnchorAuthResultActivity$a */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC1983a implements View.OnClickListener {
        public View$OnClickListenerC1983a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AnchorAuthResultActivity.this.m18340n(0);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.home.AnchorAuthResultActivity$b */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC1984b implements View.OnClickListener {
        public View$OnClickListenerC1984b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AnchorAuthResultActivity.this.m18340n(1);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.home.AnchorAuthResultActivity$c */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC1985c implements View.OnClickListener {
        public View$OnClickListenerC1985c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AnchorAuthResultActivity.this.m18340n(2);
        }
    }

    /* renamed from: com.slzhibo.library.ui.activity.home.AnchorAuthResultActivity$d */
    /* loaded from: classes2.dex */
    public class C1986d implements Observer<Long> {
        public C1986d() {
        }

        /* renamed from: a */
        public void onNext(Long l) {
            ((AnchorAuthResultPresenter) AnchorAuthResultActivity.this.f4602d).m3890i();
        }

        @Override // p481f.p482a.Observer
        public void onComplete() {
        }

        @Override // p481f.p482a.Observer
        public void onError(Throwable th) {
        }

        @Override // p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: B */
    public int mo17093B() {
        return R$layout.fq_activity_identy_result;
    }

    /* renamed from: b */
    public /* synthetic */ void m18346b(View view) {
        m18410a(AnchorAuthActivity.class);
        finish();
    }

    /* renamed from: h0 */
    public final void m18345h0() {
        int i = this.f4685D;
        int i2 = 4;
        if (i == -1) {
            this.f4689n.setImageResource(R$drawable.fq_identy_failure);
            this.f4690o.setText(R$string.fq_complete_identy);
            this.f4691p.setVisibility(0);
            this.f4691p.setText(R$string.fq_identity_information_does_not_match);
            this.f4693r.setVisibility(0);
            this.f4694s.setVisibility(0);
            this.f4692q.setVisibility(4);
            this.f4695t.setVisibility(4);
        } else if (i == 0) {
            this.f4689n.setImageResource(R$drawable.fq_anchor_identy);
            this.f4690o.setText(R$string.fq_complete_identy);
            this.f4691p.setVisibility(0);
            this.f4691p.setText(R$string.fq_wait_identy);
            this.f4693r.setVisibility(4);
            this.f4694s.setVisibility(0);
            this.f4692q.setVisibility(4);
            this.f4695t.setVisibility(4);
        } else if (i == 1) {
            this.f4689n.setImageResource(R$drawable.fq_identy_succ);
            this.f4690o.setText(R$string.fq_already_identy);
            this.f4691p.setVisibility(0);
            this.f4691p.setText(R$string.fq_anchor_auth_success_tips);
            this.f4693r.setVisibility(4);
            this.f4694s.setVisibility(4);
            this.f4692q.setVisibility(0);
            TextView textView = this.f4695t;
            if (AppUtils.isEnableLiveHelperJump()) {
                i2 = 0;
            }
            textView.setVisibility(i2);
        }
    }

    /* renamed from: i0 */
    public final void m18344i0() {
        Observable.m477e(5L, TimeUnit.SECONDS).m508a(bindToLifecycle()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C1986d());
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        m18395i(R$string.fq_anchor_identy);
        this.f4689n = (ImageView) findViewById(R$id.iv_auth_logo);
        this.f4690o = (TextView) findViewById(R$id.tv_result_info);
        this.f4691p = (TextView) findViewById(R$id.tv_fail_info);
        this.f4692q = (TextView) findViewById(R$id.tv_start_live);
        this.f4693r = (TextView) findViewById(R$id.tv_re_auth);
        this.f4694s = (LinearLayout) findViewById(R$id.ll_contact_bg);
        this.f4695t = (TextView) findViewById(R$id.tv_download_tips);
        this.f4696u = (LinearLayout) findViewById(R$id.ll_contact_item_bg_1);
        this.f4697v = (ImageView) findViewById(R$id.iv_contact_logo);
        this.f4698w = (TextView) findViewById(R$id.tv_contact_title);
        this.f4699x = (LinearLayout) findViewById(R$id.ll_contact_item_bg_2);
        this.f4700y = (ImageView) findViewById(R$id.iv_contact_logo_2);
        this.f4701z = (TextView) findViewById(R$id.tv_contact_title_2);
        this.f4682A = (LinearLayout) findViewById(R$id.ll_contact_item_bg_3);
        this.f4683B = (ImageView) findViewById(R$id.iv_contact_logo_3);
        this.f4684C = (TextView) findViewById(R$id.tv_contact_title_3);
        this.f4685D = getIntent().getIntExtra(ConstantUtils.AUTH_TYPE, 0);
        m18345h0();
        if (this.f4685D == 0) {
            ((AnchorAuthResultPresenter) this.f4602d).m3890i();
        }
        if (this.f4685D != 1) {
            ((AnchorAuthResultPresenter) this.f4602d).m3889j();
            CommonRuleTipsDialog.m15852a(ConstantUtils.APP_PARAM_AUTH_PROMPT, getString(R$string.fq_contact_warm_tips), true, 0.32d).show(getSupportFragmentManager());
        }
        this.f4692q.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.a.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AnchorAuthResultActivity.this.m18349a(view);
            }
        });
        this.f4693r.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.a.a.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AnchorAuthResultActivity.this.m18346b(view);
            }
        });
        this.f4696u.setOnClickListener(new View$OnClickListenerC1983a());
        this.f4699x.setOnClickListener(new View$OnClickListenerC1984b());
        this.f4682A.setOnClickListener(new View$OnClickListenerC1985c());
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IAnchorAuthResultView
    /* renamed from: k */
    public void mo3176k() {
        m18344i0();
    }

    /* renamed from: l */
    public final String m18342l(int i) {
        LiveHelperAppConfigEntity.ChannelConfigEntity k = m18343k(i);
        return k == null ? "" : k.channelName;
    }

    @DrawableRes
    /* renamed from: m */
    public final int m18341m(int i) {
        LiveHelperAppConfigEntity.ChannelConfigEntity k = m18343k(i);
        if (k == null) {
            return R$drawable.fq_ic_placeholder_avatar;
        }
        String str = k.channelType;
        char c = 65535;
        int hashCode = str.hashCode();
        if (hashCode != -982438873) {
            if (hashCode != -792723642) {
                if (hashCode == 3616 && str.equals("qq")) {
                    c = 1;
                }
            } else if (str.equals("weChat")) {
                c = 0;
            }
        } else if (str.equals("potato")) {
            c = 2;
        }
        if (c == 0) {
            return R$drawable.fq_ic_contact_logo_wechat;
        }
        if (c == 1) {
            return R$drawable.fq_ic_contact_logo_qq;
        }
        if (c != 2) {
            return R$drawable.fq_ic_placeholder_avatar;
        }
        return R$drawable.fq_ic_contact_logo_potato;
    }

    /* renamed from: n */
    public final void m18340n(int i) {
        LiveHelperAppConfigEntity.ChannelConfigEntity k = m18343k(i);
        if (k != null) {
            AppUtils.onSysWebView(this.f4601c, k.channelUrl);
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IAnchorAuthResultView
    /* renamed from: r */
    public void mo3175r() {
    }

    /* renamed from: k */
    public final LiveHelperAppConfigEntity.ChannelConfigEntity m18343k(int i) {
        List<LiveHelperAppConfigEntity.ChannelConfigEntity> list = this.f4688G;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return this.f4688G.get(i);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    /* renamed from: z  reason: avoid collision after fix types in other method */
    public AnchorAuthResultPresenter mo17085z() {
        return new AnchorAuthResultPresenter(this.f4601c, this);
    }

    /* renamed from: a */
    public /* synthetic */ void m18349a(View view) {
        AppUtils.toLiveHelperApp(this.f4601c, this.f4687F, this.f4686E, getSupportFragmentManager());
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IAnchorAuthResultView
    /* renamed from: b */
    public void mo3177b(LiveHelperAppConfigEntity liveHelperAppConfigEntity) {
        if (liveHelperAppConfigEntity == null) {
            this.f4694s.setVisibility(4);
            return;
        }
        this.f4686E = liveHelperAppConfigEntity.startLiveAppDownloadUrl;
        this.f4687F = liveHelperAppConfigEntity.androidPackageName;
        this.f4688G = liveHelperAppConfigEntity.customerChannelConfigs;
        List<LiveHelperAppConfigEntity.ChannelConfigEntity> list = this.f4688G;
        if (list == null || list.isEmpty()) {
            this.f4694s.setVisibility(4);
            return;
        }
        this.f4694s.setVisibility(0);
        if (this.f4688G.size() >= 3) {
            this.f4696u.setVisibility(0);
            this.f4698w.setText(m18342l(0));
            this.f4697v.setImageResource(m18341m(0));
            this.f4699x.setVisibility(0);
            this.f4701z.setText(m18342l(1));
            this.f4700y.setImageResource(m18341m(1));
            this.f4682A.setVisibility(0);
            this.f4684C.setText(m18342l(2));
            this.f4683B.setImageResource(m18341m(2));
        } else if (this.f4688G.size() >= 2) {
            this.f4696u.setVisibility(0);
            this.f4698w.setText(m18342l(0));
            this.f4697v.setImageResource(m18341m(0));
            this.f4699x.setVisibility(0);
            this.f4701z.setText(m18342l(1));
            this.f4700y.setImageResource(m18341m(1));
            this.f4682A.setVisibility(8);
        } else {
            this.f4696u.setVisibility(0);
            this.f4698w.setText(m18342l(0));
            this.f4697v.setImageResource(m18341m(0));
            this.f4699x.setVisibility(8);
            this.f4682A.setVisibility(8);
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IAnchorAuthResultView
    /* renamed from: a */
    public void mo3178a(AnchorEntity anchorEntity) {
        this.f4685D = anchorEntity.isChecked;
        m18345h0();
        int i = this.f4685D;
        if (i != 1 && i != -1) {
            m18344i0();
        }
    }
}
