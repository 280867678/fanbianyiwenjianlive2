package p067e.p103c.p104a.p107e;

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
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p103c.p104a.p113k.GameJumpUtil;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.DpUtil;
import p067e.p130f.p131a.p135d.IntentUtil;
import p067e.p130f.p131a.p135d.LayoutParamsUtil;
import p067e.p130f.p131a.p135d.ObjUtil;
import p067e.p130f.p131a.p135d.ScreenUtil;
import us.ceubf.qeqeff.R;

/* renamed from: e.c.a.e.g0 */
/* loaded from: classes.dex */
public class GameAdBannerVHDelegate extends VHDelegateImpl<GameBannerDataBean> {

    /* renamed from: g */
    public ImageView f12404g;

    /* renamed from: h */
    public LinearLayout f12405h;

    /* renamed from: i */
    public LinearLayout f12406i;

    /* renamed from: j */
    public ImageView f12407j;

    /* renamed from: k */
    public LinearLayout f12408k;

    /* renamed from: l */
    public ImageView f12409l;

    /* renamed from: m */
    public CustomTextView f12410m;

    /* renamed from: n */
    public TextView f12411n;

    /* renamed from: o */
    public ImageView f12412o;

    /* renamed from: p */
    public LinearLayout f12413p;

    /* renamed from: b */
    public final void m10130b(View view) {
        this.f12409l = (ImageView) view.findViewById(R.id.img_bg_game_balance);
        LayoutParamsUtil.m9077a(this.f12409l, ScreenUtil.m9202b(m9232b()) - DpUtil.m9101a(m9232b(), 30), 345, 104);
        this.f12404g = (ImageView) view.findViewById(R.id.img_gift_vip);
        this.f12405h = (LinearLayout) view.findViewById(R.id.layout_recharge);
        this.f12406i = (LinearLayout) view.findViewById(R.id.layout_withdraw);
        this.f12407j = (ImageView) view.findViewById(R.id.img_gift_money);
        this.f12408k = (LinearLayout) view.findViewById(R.id.layout_enter_lobby);
        this.f12408k.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.e.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                GameAdBannerVHDelegate.this.m10129c(view2);
            }
        });
        this.f12406i.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.e.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                GameAdBannerVHDelegate.this.m10128d(view2);
            }
        });
        this.f12405h.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.e.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                GameAdBannerVHDelegate.this.m10127e(view2);
            }
        });
        this.f12410m = (CustomTextView) view.findViewById(R.id.tv_balance);
        this.f12411n = (TextView) view.findViewById(R.id.tv_tips);
        this.f12412o = (ImageView) view.findViewById(R.id.img_mul);
        this.f12413p = (LinearLayout) view.findViewById(R.id.layout_activity);
    }

    /* renamed from: c */
    public /* synthetic */ void m10129c(View view) {
        try {
            if (m9230c().getHasPhone() == 1) {
                GameJumpUtil.m9432a(m9232b(), 0);
            } else {
                RegisterLoginActivity.m20956a(m9232b());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: d */
    public /* synthetic */ void m10128d(View view) {
        try {
            IntentUtil.m9081a(m9232b(), GameWithdrawActivity.class);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_game_ad_banner;
    }

    /* renamed from: e */
    public /* synthetic */ void m10127e(View view) {
        try {
            IntentUtil.m9081a(m9232b(), GameRechargeActivity.class);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        m10130b(view);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(final GameBannerDataBean gameBannerDataBean, int i) {
        super.mo9233a((GameAdBannerVHDelegate) gameBannerDataBean, i);
        if (ObjUtil.m9224a(gameBannerDataBean)) {
            this.f12410m.setText(CustomWordUtil.m9462a(gameBannerDataBean.getBalance()));
            if (!TextUtils.isEmpty(gameBannerDataBean.getTipsText())) {
                this.f12411n.setText(gameBannerDataBean.getTipsText());
                this.f12412o.setImageResource(R.mipmap.ic_game_register_gift_money);
            } else {
                this.f12411n.setText(CustomWordUtil.m9463a((int) R.string.str_enter_lobby));
                this.f12412o.setImageResource(R.mipmap.ic_game_enter_lobby);
            }
            if (gameBannerDataBean.isShowVipIcon()) {
                this.f12404g.setVisibility(0);
            } else {
                this.f12404g.setVisibility(4);
            }
            if (gameBannerDataBean.isShowMoneyIcon()) {
                this.f12407j.setVisibility(0);
            } else {
                this.f12407j.setVisibility(4);
            }
            if (!TextUtils.isEmpty(gameBannerDataBean.getActivityUrl())) {
                this.f12413p.setVisibility(0);
                this.f12413p.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.e.b
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        GameAdBannerVHDelegate.this.m10131a(gameBannerDataBean, view);
                    }
                });
                return;
            }
            this.f12413p.setVisibility(8);
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m10131a(GameBannerDataBean gameBannerDataBean, View view) {
        WebViewActivity.m20642a(m9232b(), gameBannerDataBean.getActivityUrl());
    }
}
