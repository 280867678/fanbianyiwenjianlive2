package e.c.a.e;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.blmvl.blvl.activity.GameRechargeActivity;
import com.blmvl.blvl.activity.GameWithdrawActivity;
import com.blmvl.blvl.activity.RegisterLoginActivity;
import com.blmvl.blvl.activity.WebViewActivity;
import com.blmvl.blvl.bean.GameBannerDataBean;
import com.comod.baselib.view.CustomTextView;
import e.c.a.k.r;
import e.f.a.b.d;
import e.f.a.d.a0;
import e.f.a.d.e0;
import e.f.a.d.n;
import e.f.a.d.s;
import e.f.a.d.u;
import me.pzyhe.gdlrup.R;

/* compiled from: GameAdBannerVHDelegate.java */
/* loaded from: classes.dex */
public class g0 extends d<GameBannerDataBean> {

    /* renamed from: g  reason: collision with root package name */
    public ImageView f8116g;

    /* renamed from: h  reason: collision with root package name */
    public LinearLayout f8117h;

    /* renamed from: i  reason: collision with root package name */
    public LinearLayout f8118i;
    public ImageView j;
    public LinearLayout k;
    public ImageView l;
    public CustomTextView m;
    public TextView n;
    public ImageView o;
    public LinearLayout p;

    public final void b(View view) {
        this.l = (ImageView) view.findViewById(R.id.img_bg_game_balance);
        u.a(this.l, e0.b(b()) - n.a(b(), 30), 345, 104);
        this.f8116g = (ImageView) view.findViewById(R.id.img_gift_vip);
        this.f8117h = (LinearLayout) view.findViewById(R.id.layout_recharge);
        this.f8118i = (LinearLayout) view.findViewById(R.id.layout_withdraw);
        this.j = (ImageView) view.findViewById(R.id.img_gift_money);
        this.k = (LinearLayout) view.findViewById(R.id.layout_enter_lobby);
        this.k.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.e.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                g0.this.c(view2);
            }
        });
        this.f8118i.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.e.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                g0.this.d(view2);
            }
        });
        this.f8117h.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.e.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                g0.this.e(view2);
            }
        });
        this.m = (CustomTextView) view.findViewById(R.id.tv_balance);
        this.n = (TextView) view.findViewById(R.id.tv_tips);
        this.o = (ImageView) view.findViewById(R.id.img_mul);
        this.p = (LinearLayout) view.findViewById(R.id.layout_activity);
    }

    public /* synthetic */ void c(View view) {
        try {
            if (c().getHasPhone() == 1) {
                r.a(b(), 0);
            } else {
                RegisterLoginActivity.a(b());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public /* synthetic */ void d(View view) {
        try {
            s.a(b(), GameWithdrawActivity.class);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_game_ad_banner;
    }

    public /* synthetic */ void e(View view) {
        try {
            s.a(b(), GameRechargeActivity.class);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        b(view);
    }

    public void a(final GameBannerDataBean gameBannerDataBean, int i2) {
        super.a((g0) gameBannerDataBean, i2);
        if (a0.a(gameBannerDataBean)) {
            this.m.setText(e.c.a.k.n.a(gameBannerDataBean.getBalance()));
            if (!TextUtils.isEmpty(gameBannerDataBean.getTipsText())) {
                this.n.setText(gameBannerDataBean.getTipsText());
                this.o.setImageResource(R.mipmap.ic_game_register_gift_money);
            } else {
                this.n.setText(e.c.a.k.n.a((int) R.string.str_enter_lobby));
                this.o.setImageResource(R.mipmap.ic_game_enter_lobby);
            }
            if (gameBannerDataBean.isShowVipIcon()) {
                this.f8116g.setVisibility(0);
            } else {
                this.f8116g.setVisibility(4);
            }
            if (gameBannerDataBean.isShowMoneyIcon()) {
                this.j.setVisibility(0);
            } else {
                this.j.setVisibility(4);
            }
            if (!TextUtils.isEmpty(gameBannerDataBean.getActivityUrl())) {
                this.p.setVisibility(0);
                this.p.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.e.b
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        g0.this.a(gameBannerDataBean, view);
                    }
                });
                return;
            }
            this.p.setVisibility(8);
        }
    }

    public /* synthetic */ void a(GameBannerDataBean gameBannerDataBean, View view) {
        WebViewActivity.a(b(), gameBannerDataBean.getActivityUrl());
    }
}
