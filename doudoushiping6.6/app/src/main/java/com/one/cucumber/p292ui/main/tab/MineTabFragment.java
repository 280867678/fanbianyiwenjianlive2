package com.one.cucumber.p292ui.main.tab;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.base.BaseLazyFragment;
import com.one.cucumber.constants.C8911g;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.ADBean;
import com.one.cucumber.entity.UserFanUpFollowBean;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.entity.event.NoticeFlagEvent;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p281db.DataDB;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p287g.C8967c;
import com.one.cucumber.p290i.C8987b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.main.MyPayMovieListActivity;
import com.one.cucumber.p292ui.main.component.MineStyleItemBar;
import com.one.cucumber.p292ui.main.component.PlayLimitCountBar;
import com.one.cucumber.p292ui.main.component.UserInfoCountBar;
import com.one.cucumber.p292ui.mine.DownloadActivity;
import com.one.cucumber.p292ui.mine.ExchangeActivity;
import com.one.cucumber.p292ui.mine.FeedbackActivity;
import com.one.cucumber.p292ui.mine.HistoryActivity;
import com.one.cucumber.p292ui.mine.UserManagerActivity;
import com.one.cucumber.p292ui.mine.UserSpaceActivity;
import com.one.cucumber.p292ui.mine.promote.PromoteActivity;
import com.one.cucumber.p292ui.pay.game.GameExchangeActivity;
import com.one.cucumber.p292ui.pay.vip.VipRechargeActivity;
import com.one.cucumber.p292ui.pay.wallet.WalletActivity;
import com.one.cucumber.p292ui.seting.SettingActivity;
import com.one.cucumber.p292ui.usernotification.UserNotificationActivity;
import com.one.cucumber.p292ui.video.C10537c;
import com.one.cucumber.utils.C10606a;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10670b;
import com.one.cucumber.utils.C10721u;
import com.one.cucumber.utils.C10724x;
import com.one.cucumber.utils.p298a.C10611a;
import com.one.cucumber.widget.UserBadgeView;
import com.one.cucumber.widget.round.RoundImageView;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import com.tomatolive.library.TomatoLiveSDK;
import de.hdodenhof.circleimageview.CircleImageView;

/* renamed from: com.one.cucumber.ui.main.tab.MineTabFragment */
/* loaded from: classes4.dex */
public class MineTabFragment extends BaseLazyFragment {

    /* renamed from: a */
    private CircleImageView f32843a;

    /* renamed from: b */
    private TextView f32844b;

    /* renamed from: c */
    private TextView f32845c;

    /* renamed from: d */
    private RoundImageView f32846d;

    /* renamed from: e */
    private ImageView f32847e;

    /* renamed from: f */
    private ImageView f32848f;

    /* renamed from: g */
    private UserBadgeView f32849g;

    /* renamed from: j */
    private UserInfoBean f32852j;

    /* renamed from: k */
    private UserInfoCountBar f32853k;

    /* renamed from: l */
    private PlayLimitCountBar f32854l;

    /* renamed from: m */
    private PlayLimitCountBar f32855m;

    /* renamed from: n */
    private MineStyleItemBar f32856n;

    /* renamed from: p */
    private View f32858p;

    /* renamed from: h */
    private boolean f32850h = false;

    /* renamed from: i */
    private boolean f32851i = false;

    /* renamed from: o */
    private ADBean f32857o = null;

    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: f */
    protected int mo37950f() {
        return C8607R.C8611layout.fragment_mine_tab;
    }

    /* renamed from: a */
    private void m39123a(Context context) {
        int statusBarHeight = CommonUtil.getStatusBarHeight(context);
        ViewGroup.LayoutParams layoutParams = this.f32858p.getLayoutParams();
        layoutParams.height = statusBarHeight;
        this.f32858p.setLayoutParams(layoutParams);
    }

    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: g */
    protected void mo37949g() {
        this.f32858p = m41497c(C8607R.C8610id.fake_status_bar);
        this.f32843a = (CircleImageView) m41497c(C8607R.C8610id.iv_avatar);
        this.f32844b = (TextView) m41497c(C8607R.C8610id.tv_nickname);
        this.f32845c = (TextView) m41497c(C8607R.C8610id.tv_balance);
        this.f32854l = (PlayLimitCountBar) m41497c(C8607R.C8610id.long_play_limit_count_bar);
        this.f32855m = (PlayLimitCountBar) m41497c(C8607R.C8610id.short_play_limit_count_bar);
        this.f32856n = (MineStyleItemBar) m41497c(C8607R.C8610id.item_bar_vip_recharge);
        this.f32849g = (UserBadgeView) m41497c(C8607R.C8610id.badge_view);
        this.f32848f = (ImageView) m41497c(C8607R.C8610id.iv_notice_flag);
        this.f32846d = (RoundImageView) m41497c(C8607R.C8610id.iv_ad);
        this.f32847e = (ImageView) m41497c(C8607R.C8610id.iv_wallet_balance_visible);
        this.f32853k = (UserInfoCountBar) m41497c(C8607R.C8610id.user_info_count_bar);
        m39123a(getActivity());
    }

    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: h */
    protected void mo37948h() {
        m41505a(C8607R.C8610id.iv_avatar, C8607R.C8610id.layout_user_info, C8607R.C8610id.iv_notice, C8607R.C8610id.layout_wallet, C8607R.C8610id.item_bar_vip_recharge, C8607R.C8610id.item_video_promote, C8607R.C8610id.iv_ad, C8607R.C8610id.layout_activation_code, C8607R.C8610id.layout_feedback, C8607R.C8610id.layout_communicate, C8607R.C8610id.layout_settings, C8607R.C8610id.iv_wallet_balance_visible, C8607R.C8610id.layout_my_download, C8607R.C8610id.layout_my_history, C8607R.C8610id.layout_my_live, C8607R.C8610id.layout_my_payed_video, C8607R.C8610id.layout_game_exchange);
    }

    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: k */
    public void mo37947k() {
        super.mo37947k();
        m39113n();
        C10721u.m36066a(this);
        m39111p();
        m39110q();
    }

    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: l */
    public void mo37946l() {
        super.mo37946l();
        C10721u.m36064c(this);
    }

    public void onEventMainThread(NoticeFlagEvent noticeFlagEvent) {
        this.f32848f.setVisibility(noticeFlagEvent.haveUnreadNotice() ? 0 : 4);
    }

    /* renamed from: n */
    private void m39113n() {
        this.f32848f.setVisibility(C10670b.m36391a().m36383d() ? 0 : 4);
    }

    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: b */
    protected void mo37953b(View view) {
        if (!this.f32850h) {
            m39110q();
            return;
        }
        int id = view.getId();
        if (id != C8607R.C8610id.iv_avatar) {
            String str = "";
            if (id == C8607R.C8610id.layout_user_info) {
                if (m39112o() && this.f32852j != null) {
                    UserSpaceActivity.m38661a(getContext(), this.f32852j.getMyInviteCode(), str);
                }
            } else if (id == C8607R.C8610id.iv_notice) {
                C8967c.m41225a(C8987b.C8999d.C9000a.C9005c.C9006a.f29685b);
                C8932e.m41311a("我的", C9025c.C9102z.C9111i.f30131a, "通知");
                m41511a(UserNotificationActivity.class);
            } else if (id == C8607R.C8610id.layout_wallet) {
                C8967c.m41225a(C8987b.C8999d.C9000a.C9005c.C9006a.f29686c);
                C8932e.m41311a("我的", C9025c.C9102z.C9111i.f30131a, C9025c.C9102z.C9111i.f30146p);
                C8967c.m41225a(C8987b.C8999d.C9000a.C9009e.C9010a.f29696a);
                WalletActivity.m38330a(getContext());
            } else if (id == C8607R.C8610id.item_bar_vip_recharge) {
                C8967c.m41225a(C8987b.C8999d.C9000a.C9005c.C9006a.f29687d);
                C8932e.m41311a("我的", "VIP", C9025c.C9102z.C9119q.f30222b, C9025c.C9102z.C9119q.f30222b);
                C8932e.m41311a("我的", "VIP", C9025c.C9102z.C9111i.f30147q);
                C8932e.m41311a("我的", C9025c.C9102z.C9111i.f30131a, "VIP");
                VipRechargeActivity.m38389a(getContext());
            } else if (id == C8607R.C8610id.iv_ad) {
                C10606a.m36735a(getActivity(), this.f32857o);
            } else if (id == C8607R.C8610id.item_video_promote) {
                C8932e.m41311a("我的", C9025c.C9102z.C9111i.f30131a, C9025c.C9102z.C9111i.f30134d);
                C8967c.m41225a(C8987b.C8999d.C9000a.C9005c.C9006a.f29688e);
                PromoteActivity.m38495a(getContext());
            } else if (id == C8607R.C8610id.layout_activation_code) {
                if (m39112o()) {
                    C8932e.m41311a("我的", C9025c.C9102z.C9111i.f30131a, "兑换码兑换");
                    ExchangeActivity.m38950a(getContext());
                }
            } else if (id == C8607R.C8610id.layout_feedback) {
                C8932e.m41311a("我的", C9025c.C9102z.C9111i.f30131a, C9025c.C9102z.C9111i.f30140j);
                m41511a(FeedbackActivity.class);
            } else if (id == C8607R.C8610id.layout_communicate) {
                C8932e.m41311a("我的", C9025c.C9102z.C9111i.f30131a, C9025c.C9102z.C9111i.f30138h);
                UserInfoBean userInfoBean = this.f32852j;
                String potato_url = userInfoBean == null ? null : userInfoBean.getPotato_url();
                if (!TextUtils.isEmpty(potato_url)) {
                    C10606a.m36734a(getContext(), potato_url);
                } else {
                    m41494d(C8607R.string.cant_get_pt_link);
                }
            } else if (id == C8607R.C8610id.layout_settings) {
                C8932e.m41311a("我的", C9025c.C9102z.C9111i.f30131a, C9025c.C9102z.C9111i.f30142l);
                SettingActivity.m38098a(getContext(), this.f32852j);
            } else if (id == C8607R.C8610id.layout_my_download) {
                if (m39112o()) {
                    C8932e.m41311a("我的", C9025c.C9102z.C9111i.f30131a, C9025c.C9102z.C9111i.f30137g);
                    m41511a(DownloadActivity.class);
                }
            } else if (id == C8607R.C8610id.layout_my_history) {
                if (m39112o()) {
                    C8932e.m41311a("我的", C9025c.C9102z.C9111i.f30131a, C9025c.C9102z.C9111i.f30136f);
                    HistoryActivity.m38899a(getContext());
                }
            } else if (id == C8607R.C8610id.layout_my_live) {
                if (m39112o()) {
                    C8932e.m41311a("我的", C9025c.C9102z.C9111i.f30131a, C9025c.C9102z.C9111i.f30145o);
                    TomatoLiveSDK.getSingleton().toMyLiveActivity(getContext());
                }
            } else if (id == C8607R.C8610id.layout_my_payed_video) {
                if (m39112o()) {
                    C8932e.m41311a("我的", C9025c.C9102z.C9111i.f30131a, C9025c.C9102z.C9111i.f30151u);
                    m41511a(MyPayMovieListActivity.class);
                }
            } else if (id == C8607R.C8610id.layout_game_exchange) {
                GameExchangeActivity.m38424a(getContext());
            } else if (id == C8607R.C8610id.iv_wallet_balance_visible) {
                m39115b(!this.f32845c.isEnabled());
                DataDB a = DataDB.m41330a();
                if (!this.f32845c.isEnabled()) {
                    str = "1";
                }
                a.m41328a(DataDB.f29441a, str);
            }
        } else if (m39112o()) {
            Intent intent = new Intent(getActivity(), UserManagerActivity.class);
            intent.putExtra(C8911g.f28995E, this.f32852j);
            startActivity(intent);
        }
    }

    /* renamed from: b */
    private void m39115b(boolean z) {
        this.f32845c.setEnabled(z);
        if (z) {
            this.f32845c.setText("");
            this.f32847e.setImageResource(C8607R.C8609drawable.my_eye_open);
            return;
        }
        this.f32845c.setText(C8607R.string.invisible_balance);
        this.f32847e.setImageResource(C8607R.C8609drawable.my_eye_close);
    }

    /* renamed from: o */
    private boolean m39112o() {
        if (C10537c.m36867b(getContext())) {
            return true;
        }
        C8932e.m41311a("我的", C9025c.C9102z.C9111i.f30131a, C9025c.C9102z.C9111i.f30132b);
        C8967c.m41225a(C8987b.C8999d.C9000a.C9005c.C9006a.f29684a);
        return false;
    }

    /* renamed from: p */
    private void m39111p() {
        UserInfoBean l = C10633an.m36595a().m36558l();
        if (l == null) {
            this.f32853k.m39127a();
            this.f32844b.setText("");
            this.f32843a.setImageBitmap(null);
            this.f32849g.m35148a();
            this.f32856n.setItemDesc(getString(C8607R.string.open_vip_tip));
            this.f32845c.setText("");
            this.f32854l.m39128b();
            this.f32855m.m39128b();
            m39115b(true);
        } else {
            UserInfoBean userInfoBean = this.f32852j;
            if (userInfoBean == null) {
                m39122a(l);
            } else if (!(userInfoBean.getUserId() == l.getUserId() && this.f32852j.getUserCls() == l.getUserCls() && TextUtils.equals(this.f32852j.getMyInviteCode(), l.getMyInviteCode()))) {
                this.f32850h = false;
                this.f32853k.m39127a();
                m39122a(l);
            }
        }
        if (this.f32857o == null) {
            this.f32857o = C10606a.m36737a(4);
            ADBean aDBean = this.f32857o;
            if (aDBean != null) {
                C8930b.m41336b(this.f32846d, aDBean.getThumbnail());
            } else {
                this.f32846d.setImageResource(C8607R.C8609drawable.ic_mine_ad_default);
            }
        }
    }

    /* renamed from: q */
    private void m39110q() {
        if (!this.f32851i) {
            this.f32851i = true;
            C8940b.m41304b(C8915i.f29165ah, UserInfoBean.class).m41253a(new RequestCallback<UserInfoBean>() { // from class: com.one.cucumber.ui.main.tab.MineTabFragment.1
                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onSuccess(BaseModel2<UserInfoBean> baseModel2, boolean z) {
                    if (baseModel2.dataList != null && !baseModel2.dataList.isEmpty()) {
                        MineTabFragment.this.f32850h = true;
                        UserInfoBean userInfoBean = baseModel2.dataList.get(0);
                        C10633an.m36595a().m36587a(userInfoBean);
                        MineTabFragment.this.m39122a(userInfoBean);
                        MineTabFragment.this.m39109r();
                    }
                }

                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onFail(BaseModel2<UserInfoBean> baseModel2, Throwable th) {
                    super.onFail(baseModel2, th);
                    if (!MineTabFragment.this.f32850h) {
                        MineTabFragment.this.m41508a(baseModel2.msg, C8607R.string.load_failed_please_retry);
                    }
                }

                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onFinish() {
                    super.onFinish();
                    MineTabFragment.this.f32851i = false;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public void m39109r() {
        C8940b.m41306a(C8915i.f29205bU, UserFanUpFollowBean.class).m41253a(new RequestCallback<UserFanUpFollowBean>() { // from class: com.one.cucumber.ui.main.tab.MineTabFragment.2
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<UserFanUpFollowBean> baseModel2, boolean z) {
                if (baseModel2.dataList != null && !baseModel2.dataList.isEmpty()) {
                    MineTabFragment.this.f32853k.m39126a(baseModel2.dataList.get(0));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m39122a(UserInfoBean userInfoBean) {
        if (userInfoBean != null) {
            m39115b(TextUtils.isEmpty(DataDB.m41330a().m41329a(DataDB.f29441a)));
            this.f32852j = userInfoBean;
            this.f32853k.m39125a(this.f32852j);
            if (userInfoBean.getUserCls() == 2) {
                this.f32844b.setText(C10633an.m36595a().m36578b(userInfoBean));
                C8930b.m41342a(this.f32843a, userInfoBean.getIcon());
            } else {
                this.f32843a.setImageBitmap(null);
                this.f32844b.setText("");
            }
            this.f32849g.m35137a(userInfoBean);
            this.f32854l.m39129a(userInfoBean);
            this.f32855m.m39129a(userInfoBean);
            this.f32845c.setHint(C10724x.m35990c(userInfoBean.getTotalBalance()));
            this.f32856n.setItemDesc(C10611a.m36711a(getContext(), userInfoBean));
        }
    }
}
